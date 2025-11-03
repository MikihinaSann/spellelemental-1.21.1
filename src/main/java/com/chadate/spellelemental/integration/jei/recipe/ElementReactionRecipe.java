package com.chadate.spellelemental.integration.jei.recipe;

import net.minecraft.resources.ResourceLocation;

import java.util.List;

/**
 * JEI 元素反应配方数据类
 */
public class ElementReactionRecipe {
    private final String reactionId;
    private final String reactionName;
    private final String element1;
    private final String element2;
    private final boolean isDirectional;
    private final String triggerType;
    private final List<EffectInfo> effects;
    private final String description;
    
    public ElementReactionRecipe(
            String reactionId,
            String reactionName,
            String element1,
            String element2,
            boolean isDirectional,
            String triggerType,
            List<EffectInfo> effects,
            String description) {
        this.reactionId = reactionId;
        this.reactionName = reactionName;
        this.element1 = element1;
        this.element2 = element2;
        this.isDirectional = isDirectional;
        this.triggerType = triggerType;
        this.effects = effects;
        this.description = description;
    }
    
    public String getReactionId() {
        return reactionId;
    }
    
    public String getReactionName() {
        return reactionName;
    }
    
    public String getElement1() {
        return element1;
    }
    
    public String getElement2() {
        return element2;
    }
    
    public boolean isDirectional() {
        return isDirectional;
    }
    
    public String getTriggerType() {
        return triggerType;
    }
    
    public List<EffectInfo> getEffects() {
        return effects;
    }
    
    public String getDescription() {
        return description;
    }
    
    /**
     * 获取元素1的图标资源位置
     */
    public ResourceLocation getElement1Icon() {
        // 激化元素使用雷电图标作为临时替代（因为激化 = 雷 + 草）
        String iconElement = element1.equalsIgnoreCase("quicken") ? "lightning" : element1.toLowerCase();
        return ResourceLocation.fromNamespaceAndPath("spellelemental", 
            "textures/elements/" + iconElement + "_element.png");
    }
    
    /**
     * 获取元素2的图标资源位置
     */
    public ResourceLocation getElement2Icon() {
        // 激化元素使用雷电图标作为临时替代
        String iconElement = element2.equalsIgnoreCase("quicken") ? "lightning" : element2.toLowerCase();
        return ResourceLocation.fromNamespaceAndPath("spellelemental", 
            "textures/elements/" + iconElement + "_element.png");
    }
    
    /**
     * 效果信息类
     */
    public static class EffectInfo {
        private final String type;
        private final String value;
        private final String description;
        
        public EffectInfo(String type, String value, String description) {
            this.type = type;
            this.value = value;
            this.description = description;
        }
        
        public String getType() {
            return type;
        }
        
        public String getValue() {
            return value;
        }
        
        public String getDescription() {
            return description;
        }
    }
}
