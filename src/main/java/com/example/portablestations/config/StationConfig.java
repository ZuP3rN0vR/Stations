package com.example.portablestations.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public final class StationConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger("PortableStations");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final ReentrantReadWriteLock LOCK = new ReentrantReadWriteLock();
    private static final Path CONFIG_PATH = FabricLoader.getInstance()
            .getConfigDir()
            .resolve("portablestations.json");
    private static Config current = defaults();

    private StationConfig() {
    }

    public static void load() {
        LOCK.writeLock().lock();
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            if (Files.notExists(CONFIG_PATH)) {
                current = defaults();
                saveLocked();
                return;
            }

            try {
                Config loaded = GSON.fromJson(Files.readString(CONFIG_PATH), Config.class);
                current = normalize(loaded);
            } catch (IOException | JsonParseException exception) {
                LOGGER.error("Unable to load configuration from {}", CONFIG_PATH, exception);
                throw new IllegalStateException("Could not load PortableStations configuration.", exception);
            }
        } catch (IOException exception) {
            LOGGER.error("Unable to prepare configuration file {}", CONFIG_PATH, exception);
            throw new IllegalStateException("Could not prepare PortableStations configuration.", exception);
        } finally {
            LOCK.writeLock().unlock();
        }
    }

    public static boolean isStationEnabled(String name) {
        LOCK.readLock().lock();
        try {
            return Boolean.TRUE.equals(current.stations.get(name));
        } finally {
            LOCK.readLock().unlock();
        }
    }

    public static int getEnchantingBookshelfPower() {
        LOCK.readLock().lock();
        try {
            return current.enchantingBookshelfPower;
        } finally {
            LOCK.readLock().unlock();
        }
    }

    public static boolean isPreventAnvilDamage() {
        LOCK.readLock().lock();
        try {
            return current.preventAnvilDamage;
        } finally {
            LOCK.readLock().unlock();
        }
    }

    public static Map<String, Boolean> getStations() {
        LOCK.readLock().lock();
        try {
            return Map.copyOf(current.stations);
        } finally {
            LOCK.readLock().unlock();
        }
    }

    public static void setStationEnabled(String name, boolean enabled) {
        LOCK.writeLock().lock();
        try {
            if (!current.stations.containsKey(name)) {
                throw new IllegalArgumentException("Unknown station: " + name);
            }
            current.stations.put(name, enabled);
            saveLocked();
        } finally {
            LOCK.writeLock().unlock();
        }
    }

    public static void setEnchantingBookshelfPower(int power) {
        if (power < 0 || power > 15) {
            throw new IllegalArgumentException("Enchanting bookshelf power must be from 0 through 15.");
        }
        LOCK.writeLock().lock();
        try {
            current.enchantingBookshelfPower = power;
            saveLocked();
        } finally {
            LOCK.writeLock().unlock();
        }
    }

    public static void setPreventAnvilDamage(boolean prevent) {
        LOCK.writeLock().lock();
        try {
            current.preventAnvilDamage = prevent;
            saveLocked();
        } finally {
            LOCK.writeLock().unlock();
        }
    }

    private static void saveLocked() {
        Path temporaryPath = CONFIG_PATH.resolveSibling(CONFIG_PATH.getFileName() + ".tmp");
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            Files.writeString(temporaryPath, GSON.toJson(current));
            try {
                Files.move(temporaryPath, CONFIG_PATH, StandardCopyOption.ATOMIC_MOVE,
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException exception) {
                Files.move(temporaryPath, CONFIG_PATH, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException exception) {
            LOGGER.error("Unable to save configuration to {}", CONFIG_PATH, exception);
            throw new IllegalStateException("Could not save PortableStations configuration.", exception);
        }
    }

    private static Config normalize(Config config) {
        Config normalized = defaults();
        if (config == null) {
            return normalized;
        }
        if (config.stations != null) {
            normalized.stations.replaceAll((name, defaultValue) -> {
                Boolean configuredValue = config.stations.get(name);
                return configuredValue == null ? defaultValue : configuredValue;
            });
        }
        if (config.enchantingBookshelfPower != null
                && config.enchantingBookshelfPower >= 0
                && config.enchantingBookshelfPower <= 15) {
            normalized.enchantingBookshelfPower = config.enchantingBookshelfPower;
        }
        if (config.preventAnvilDamage != null) {
            normalized.preventAnvilDamage = config.preventAnvilDamage;
        }
        return normalized;
    }

    private static Config defaults() {
        Config config = new Config();
        config.stations = new LinkedHashMap<>();
        for (String name : new String[]{
                "craft", "anvil", "etable", "echest", "grindstone",
                "loom", "stonecutter", "cartography", "smithing"
        }) {
            config.stations.put(name, true);
        }
        config.enchantingBookshelfPower = 15;
        config.preventAnvilDamage = true;
        return config;
    }

    private static final class Config {
        private Map<String, Boolean> stations;
        private Integer enchantingBookshelfPower;
        private Boolean preventAnvilDamage;
    }
}
