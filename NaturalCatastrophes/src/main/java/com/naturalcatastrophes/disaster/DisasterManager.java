package com.naturalcatastrophes.disaster;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

import java.util.Random;

public final class DisasterManager {
    private static final Random RANDOM = new Random();
    private static boolean earthquakeActive;
    private static int ticksRemaining;
    private static int radius;
    private static int elapsedTicks;

    private DisasterManager() {}

    public static void startEarthquake(MinecraftServer server, int affectedRadius, int durationTicks) {
        earthquakeActive = true;
        radius = affectedRadius;
        ticksRemaining = durationTicks;
        elapsedTicks = 0;
        server.getPlayerList().broadcastSystemMessage(
                Component.literal("§6[DISASTER WARNING] §eSeismic activity detected! Find a safe place."),
                false
        );
    }

    public static boolean stopEarthquake() {
        if (!earthquakeActive) return false;
        earthquakeActive = false;
        ticksRemaining = 0;
        return true;
    }

    public static String getStatus() {
        return earthquakeActive
                ? "Earthquake active — " + (ticksRemaining / 20) + " seconds remaining."
                : "No disaster is currently active.";
    }

    public static void tick(MinecraftServer server) {
        if (!earthquakeActive) return;

        elapsedTicks++;
        ticksRemaining--;

        if (elapsedTicks % 40 == 0) {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                if (!(player.level() instanceof ServerLevel level)) continue;

                // Visual-only ground disturbance. It deliberately does not alter terrain.
                double px = player.getX();
                double py = player.getY() + 0.15;
                double pz = player.getZ();

                level.sendParticles(
                        ParticleTypes.CLOUD,
                        px, py, pz,
                        18,
                        radius / 12.0, 0.08, radius / 12.0,
                        0.015
                );

                level.sendParticles(
                        ParticleTypes.CRIT,
                        px, py + 0.2, pz,
                        8,
                        2.0, 0.2, 2.0,
                        0.04
                );
            }
        }

        if (elapsedTicks == 100) {
            server.getPlayerList().broadcastSystemMessage(
                    Component.literal("§c[EARTHQUAKE] §fStrong shaking is underway!"),
                    false
            );
        }

        if (ticksRemaining <= 0) {
            earthquakeActive = false;
            server.getPlayerList().broadcastSystemMessage(
                    Component.literal("§a[DISASTER UPDATE] §fThe earthquake has ended."),
                    false
            );
        }
    }
}
