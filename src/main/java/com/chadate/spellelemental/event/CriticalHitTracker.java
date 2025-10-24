package com.chadate.spellelemental.event;

import net.minecraft.world.entity.Entity;

import java.util.Map;
import java.util.WeakHashMap;

/**
 * 暴击追踪器
 * 用于在伤害事件之间传递暴击信息
 * 使用WeakHashMap避免内存泄漏
 */
public class CriticalHitTracker {
    // 存储最近受到暴击的实体及其时间戳
    private static final Map<Entity, Long> CRITICAL_HITS = new WeakHashMap<>();
    
    // 暴击标记的有效期（毫秒），足够短以确保不会误判
    private static final long VALIDITY_DURATION = 50; // 50ms
    
    /**
     * 标记一个实体受到了暴击
     */
    public static void markCritical(Entity target) {
        CRITICAL_HITS.put(target, System.currentTimeMillis());
    }
    
    /**
     * 检查实体是否刚刚受到暴击，并清除标记
     * @param target 要检查的实体
     * @return 如果是暴击则返回true
     */
    public static boolean checkAndConsumeCritical(Entity target) {
        Long timestamp = CRITICAL_HITS.remove(target);
        if (timestamp == null) {
            return false;
        }
        
        // 检查时间戳是否在有效期内
        long currentTime = System.currentTimeMillis();
        return (currentTime - timestamp) <= VALIDITY_DURATION;
    }
    
    /**
     * 清理过期的标记（定期调用）
     */
    public static void cleanupExpired() {
        long currentTime = System.currentTimeMillis();
        CRITICAL_HITS.entrySet().removeIf(entry -> 
            (currentTime - entry.getValue()) > VALIDITY_DURATION
        );
    }
}

