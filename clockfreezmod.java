package com.example.clockfreeze;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.item.Items;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;

public class ClockFreezeMod implements ModInitializer {

    private boolean frozen = false;

    @Override
    public void onInitialize() {
        ServerTickEvents.START_SERVER_TICK.register(this::onServerTick);
    }

    private void onServerTick(MinecraftServer server) {
        boolean holdingClock = false;

        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            if (player.getMainHandStack().isOf(Items.CLOCK)) {
                holdingClock = true;
                break;
            }
        }

        if (holdingClock && !frozen) {
            server.getTickManager().setFrozen(true);
            frozen = true;
        } else if (!holdingClock && frozen) {
            server.getTickManager().setFrozen(false);
            frozen = false;
        }
    }
}