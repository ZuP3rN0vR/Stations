package com.example.portablestations;

import com.example.portablestations.command.StationCommands;
import com.example.portablestations.config.StationConfig;
import net.fabricmc.api.ModInitializer;

public final class PortableStations implements ModInitializer {
    @Override
    public void onInitialize() {
        StationConfig.load();
        StationCommands.register();
    }
}
