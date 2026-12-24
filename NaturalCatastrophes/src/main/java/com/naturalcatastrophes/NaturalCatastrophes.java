package com.naturalcatastrophes;

import com.naturalcatastrophes.disaster.DisasterManager;
import com.naturalcatastrophes.command.DisasterCommands;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class NaturalCatastrophes implements ModInitializer {
    public static final String MOD_ID = "naturalcatastrophes";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Natural Catastrophes for Minecraft 26.3");
        ServerTickEvents.END_SERVER_TICK.register(DisasterManager::tick);
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                DisasterCommands.register(dispatcher));
    }
}
