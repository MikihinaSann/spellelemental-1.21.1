package com.chadate.spellelemental.event;

import com.chadate.spellelemental.data.ElementContainerAttachment;
import com.chadate.spellelemental.util.CapabilityUtils;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.TickEvent;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

public final class ElementDecayHandler {
    private static final Set<LivingEntity> TRACKED = Collections.newSetFromMap(new WeakHashMap<>());

    private ElementDecayHandler() {}

    public static void track(LivingEntity entity) {
        if (entity != null && !entity.level().isClientSide()) {
            TRACKED.add(entity);
        }
    }

    public static void elementDecay(TickEvent.ServerTickEvent event) {
        event.getServer().overworld();
        if (TRACKED.isEmpty()) return;

        TRACKED.removeIf(entity -> entity == null || !entity.isAlive() || entity.level().isClientSide());
        for (LivingEntity entity : TRACKED) {
            ElementContainerAttachment container = CapabilityUtils.getElementContainer(entity);
            Map<String, Integer> snap = container.snapshot();
            if (snap.isEmpty()) continue;
            for (Map.Entry<String, Integer> e : snap.entrySet()) {
                String key = e.getKey();
                int value = e.getValue();
                if (value <= 0) continue;
                value -= 1;
                container.setValue(key, value);
                // TODO: 需要实现网络包发送逻辑
                // PacketDistributor.sendToAllPlayers(new ElementData(entity.getId(), key, value));
            }
        }
    }
}