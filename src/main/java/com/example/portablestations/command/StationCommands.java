package com.example.portablestations.command;

import com.example.portablestations.config.StationConfig;
import com.example.portablestations.menu.VirtualStationMenus;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permissions;

import java.util.List;
import java.util.Map;

public final class StationCommands {
    private static final List<String> STATIONS = List.of(
            "craft", "anvil", "etable", "echest", "grindstone",
            "loom", "stonecutter", "cartography", "smithing"
    );
    private static final SuggestionProvider<CommandSourceStack> STATION_NAMES =
            (context, builder) -> {
                STATIONS.forEach(builder::suggest);
                return builder.buildFuture();
            };
    private static final SuggestionProvider<CommandSourceStack> BOOLEAN_VALUES =
            (context, builder) -> {
                builder.suggest("true");
                builder.suggest("false");
                return builder.buildFuture();
            };
    private static final SuggestionProvider<CommandSourceStack> POWER_VALUES =
            (context, builder) -> {
                for (int power = 0; power <= 15; power++) {
                    builder.suggest(power);
                }
                return builder.buildFuture();
            };

    private StationCommands() {
    }

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            for (String station : STATIONS) {
                dispatcher.register(Commands.literal(station)
                        .requires(source -> true)
                        .executes(context -> openStation(context.getSource(), station)));
            }

            LiteralArgumentBuilder<CommandSourceStack> configure = Commands.literal("configure");
            configure.then(Commands.literal("list")
                    .executes(context -> listConfig(context.getSource())));
            configure.then(Commands.literal("station")
                    .then(Commands.argument("station", StringArgumentType.word())
                            .suggests(STATION_NAMES)
                            .then(Commands.argument("enabled", BoolArgumentType.bool())
                                    .suggests(BOOLEAN_VALUES)
                                    .executes(context -> setStation(
                                            context.getSource(),
                                            StringArgumentType.getString(context, "station"),
                                            BoolArgumentType.getBool(context, "enabled")
                                    )))));
            configure.then(Commands.literal("enchantingBookshelfPower")
                    .then(Commands.argument("power", IntegerArgumentType.integer(0, 15))
                            .suggests(POWER_VALUES)
                            .executes(context -> setEnchantingPower(
                                    context.getSource(),
                                    IntegerArgumentType.getInteger(context, "power")
                            ))));
            configure.then(Commands.literal("preventAnvilDamage")
                    .then(Commands.argument("enabled", BoolArgumentType.bool())
                            .suggests(BOOLEAN_VALUES)
                            .executes(context -> setPreventAnvilDamage(
                                    context.getSource(),
                                    BoolArgumentType.getBool(context, "enabled")
                            ))));

            dispatcher.register(Commands.literal("stations")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER))
                    .then(Commands.literal("reload")
                            .executes(context -> reload(context.getSource())))
                    .then(configure));
        });
    }

    private static int openStation(CommandSourceStack source, String station) throws CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        if (!StationConfig.isStationEnabled(station)) {
            source.sendFailure(Component.literal("The " + station + " station is disabled."));
            return 0;
        }
        player.openMenu(VirtualStationMenus.provider(station, player));
        return 1;
    }

    private static int reload(CommandSourceStack source) {
        try {
            StationConfig.load();
            source.sendSuccess(() -> Component.literal("PortableStations configuration reloaded."), false);
            return 1;
        } catch (IllegalStateException exception) {
            source.sendFailure(Component.literal(exception.getMessage()));
            return 0;
        }
    }

    private static int setStation(CommandSourceStack source, String station, boolean enabled) {
        if (!STATIONS.contains(station)) {
            source.sendFailure(Component.literal("Unknown station: " + station));
            return 0;
        }
        try {
            StationConfig.setStationEnabled(station, enabled);
            source.sendSuccess(() -> Component.literal(
                    station + " " + (enabled ? "enabled" : "disabled") + "."
            ), false);
            return 1;
        } catch (IllegalStateException exception) {
            source.sendFailure(Component.literal(exception.getMessage()));
            return 0;
        }
    }

    private static int setEnchantingPower(CommandSourceStack source, int power) {
        try {
            StationConfig.setEnchantingBookshelfPower(power);
            source.sendSuccess(() -> Component.literal("Enchanting bookshelf power set to " + power + "."), false);
            return 1;
        } catch (IllegalStateException exception) {
            source.sendFailure(Component.literal(exception.getMessage()));
            return 0;
        }
    }

    private static int setPreventAnvilDamage(CommandSourceStack source, boolean enabled) {
        try {
            StationConfig.setPreventAnvilDamage(enabled);
            source.sendSuccess(() -> Component.literal(
                    "Prevent anvil damage " + (enabled ? "enabled" : "disabled") + "."
            ), false);
            return 1;
        } catch (IllegalStateException exception) {
            source.sendFailure(Component.literal(exception.getMessage()));
            return 0;
        }
    }

    private static int listConfig(CommandSourceStack source) {
        Map<String, Boolean> stations = StationConfig.getStations();
        source.sendSuccess(() -> Component.literal("PortableStations configuration:"), false);
        for (String station : STATIONS) {
            source.sendSuccess(() -> Component.literal(
                    "  " + station + ": " + stations.get(station)
            ), false);
        }
        source.sendSuccess(() -> Component.literal(
                "  enchantingBookshelfPower: " + StationConfig.getEnchantingBookshelfPower()
        ), false);
        source.sendSuccess(() -> Component.literal(
                "  preventAnvilDamage: " + StationConfig.isPreventAnvilDamage()
        ), false);
        return 1;
    }
}
