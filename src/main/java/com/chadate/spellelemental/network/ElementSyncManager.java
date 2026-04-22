package com.chadate.spellelemental.network;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

public final class ElementSyncManager {
    private static final int CORRECTION_INTERVAL_TICKS = 10;
    private static final int CORRECTION_DELTA = 10;
    private static final Map<LivingEntity, Map<String, SyncState>> LAST_SENT =
            Collections.synchronizedMap(new WeakHashMap<>());

    private ElementSyncManager() {}

    public static void syncApplied(LivingEntity entity, String elementId, int value) {
        sync(entity, elementId, value, true);
    }

    public static void syncChanged(LivingEntity entity, String elementId, int value) {
        sync(entity, elementId, value, false);
    }

    private static void sync(LivingEntity entity, String elementId, int value, boolean force) {
        if (entity == null || entity.level().isClientSide() || elementId == null || elementId.isBlank()) {
            return;
        }

        String key = elementId.toLowerCase();
        int normalizedValue = Math.max(0, value);
        long gameTime = entity.level().getGameTime();

        Map<String, SyncState> stateByElement = LAST_SENT.computeIfAbsent(entity, ignored -> new HashMap<>());
        SyncState previous = stateByElement.get(key);
        if (!force && !shouldSend(previous, normalizedValue, gameTime)) {
            return;
        }

        ElementData payload = new ElementData(entity.getId(), key, normalizedValue);
        PacketDistributor.sendToPlayersTrackingEntity(entity, payload);
        if (entity instanceof ServerPlayer player) {
            PacketDistributor.sendToPlayer(player, payload);
        }

        if (normalizedValue == 0) {
            stateByElement.remove(key);
            if (stateByElement.isEmpty()) {
                LAST_SENT.remove(entity);
            }
            return;
        }

        stateByElement.put(key, new SyncState(normalizedValue, gameTime));
    }

    private static boolean shouldSend(SyncState previous, int value, long gameTime) {
        if (value == 0 || previous == null) {
            return true;
        }
        if (value > previous.value) {
            return true;
        }
        if ((previous.value - value) >= CORRECTION_DELTA) {
            return true;
        }
        return (gameTime - previous.gameTime) >= CORRECTION_INTERVAL_TICKS;
    }

    private record SyncState(int value, long gameTime) {}
}
