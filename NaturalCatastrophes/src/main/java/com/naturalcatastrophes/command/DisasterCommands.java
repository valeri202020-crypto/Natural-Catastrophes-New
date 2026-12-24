package com.naturalcatastrophes.command;

import com.naturalcatastrophes.disaster.DisasterManager;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class DisasterCommands {
    private DisasterCommands() {}

    public static void register(com.mojang.brigadier.CommandDispatcher<net.minecraft.commands.CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("catastrophe")
                .then(Commands.literal("earthquake")
                        .executes(context -> {
                            DisasterManager.startEarthquake(context.getSource().getServer(), 20, 200);
                            context.getSource().sendSuccess(
                                    () -> Component.literal("Earthquake started (moderate intensity, 10 seconds)."),
                                    true
                            );
                            return 1;
                        })
                        .then(Commands.literal("strong")
                                .executes(context -> {
                                    DisasterManager.startEarthquake(context.getSource().getServer(), 32, 300);
                                    context.getSource().sendSuccess(
                                            () -> Component.literal("Strong earthquake started (15 seconds)."),
                                            true
                                    );
                                    return 1;
                                })))
                .then(Commands.literal("stop")
                        .executes(context -> {
                            boolean stopped = DisasterManager.stopEarthquake();
                            context.getSource().sendSuccess(
                                    () -> Component.literal(stopped ? "Earthquake stopped." : "No earthquake is active."),
                                    true
                            );
                            return 1;
                        }))
                .then(Commands.literal("status")
                        .executes(context -> {
                            context.getSource().sendSuccess(
                                    () -> Component.literal(DisasterManager.getStatus()),
                                    false
                            );
                            return 1;
                        })));
    }
}
