package com.chadate.spellelemental.integration.jei.data;

import com.chadate.spellelemental.integration.jei.recipe.ElementReactionRecipe;

import java.util.ArrayList;
import java.util.List;

/**
 * 元素反应 JEI 数据生成器
 * 从元素反应注册表读取数据并生成 JEI 展示配方
 */
public class ElementReactionJEIData {
    
    /**
     * 生成所有元素反应的 JEI 配方
     */
    public static List<ElementReactionRecipe> generateReactionRecipes() {
        List<ElementReactionRecipe> recipes = new ArrayList<>();
        
        // 融化反应
        recipes.add(createMeltRecipe());
        
        // 超载反应
        recipes.add(createOverloadRecipe());
        
        // 超导反应
        recipes.add(createSuperconductRecipe());
        
        // 激化反应
        recipes.add(createQuickenRecipe());
        
        // 超激化反应
        recipes.add(createAggravateRecipe());
        
        // 蔓延反应
        recipes.add(createSpreadRecipe());
        
        // 凝血反应
        recipes.add(createCoagulationRecipe());
        
        // 燃烧反应
        recipes.add(createBurningRecipe());
        
        // 沸腾反应
        recipes.add(createBoilingRecipe());
        
        return recipes;
    }
    
    private static ElementReactionRecipe createMeltRecipe() {
        List<ElementReactionRecipe.EffectInfo> effects = new ArrayList<>();
        effects.add(new ElementReactionRecipe.EffectInfo(
            "damage_amplify", 
            "2.0x / 1.5x", 
            "jei.spellelemental.melt.effect.damage"
        ));
        effects.add(new ElementReactionRecipe.EffectInfo(
            "formula", 
            "AmplifiedReactionBonus", 
            "jei.spellelemental.melt.effect.astral"
        ));
        
        return new ElementReactionRecipe(
            "melt",
            "Melt / 融化",
            "fire",
            "ice",
            true,  // 方向性
            "damage",
            effects,
            ""  // 移除描述
        );
    }
    
    private static ElementReactionRecipe createOverloadRecipe() {
        List<ElementReactionRecipe.EffectInfo> effects = new ArrayList<>();
        effects.add(new ElementReactionRecipe.EffectInfo(
            "aoe", 
            "1.5 blocks", 
            "jei.spellelemental.overload.effect.aoe"
        ));
        effects.add(new ElementReactionRecipe.EffectInfo(
            "formula", 
            "CalculateOverloadDamage", 
            "jei.spellelemental.overload.effect.formula"
        ));
        
        return new ElementReactionRecipe(
            "overload",
            "Overload / 超载",
            "fire",
            "lightning",
            false,  // 双向
            "damage",
            effects,
            ""  // 移除描述
        );
    }
    
    private static ElementReactionRecipe createSuperconductRecipe() {
        List<ElementReactionRecipe.EffectInfo> effects = new ArrayList<>();
        effects.add(new ElementReactionRecipe.EffectInfo(
            "aoe", 
            "1.5 blocks", 
            "jei.spellelemental.superconduct.effect.aoe"
        ));
        effects.add(new ElementReactionRecipe.EffectInfo(
            "debuff", 
            "-40% Physical Resist", 
            "jei.spellelemental.superconduct.effect.debuff"
        ));
        
        return new ElementReactionRecipe(
            "superconduct",
            "Superconduct / 超导",
            "ice",
            "lightning",
            false,
            "damage",
            effects,
            ""  // 移除描述
        );
    }
    
    private static ElementReactionRecipe createQuickenRecipe() {
        List<ElementReactionRecipe.EffectInfo> effects = new ArrayList<>();
        effects.add(new ElementReactionRecipe.EffectInfo(
            "transformation", 
            "Quicken Element", 
            "jei.spellelemental.quicken.effect.transform"
        ));
        
        return new ElementReactionRecipe(
            "quicken",
            "Quicken / 激化",
            "lightning",
            "nature",
            false,
            "damage",
            effects,
            ""  // 移除描述
        );
    }
    
    private static ElementReactionRecipe createAggravateRecipe() {
        List<ElementReactionRecipe.EffectInfo> effects = new ArrayList<>();
        effects.add(new ElementReactionRecipe.EffectInfo(
            "damage_amplify", 
            "1.15x", 
            "jei.spellelemental.aggravate.effect.damage"
        ));
        effects.add(new ElementReactionRecipe.EffectInfo(
            "repeatable", 
            "Non-consuming", 
            "jei.spellelemental.aggravate.effect.repeatable"
        ));
        
        return new ElementReactionRecipe(
            "aggravate",
            "Aggravate / 超激化",
            "lightning",
            "nature",  // 显示为草元素，但实际需要激化元素
            true,
            "damage",
            effects,
            ""  // 移除描述
        );
    }
    
    private static ElementReactionRecipe createSpreadRecipe() {
        List<ElementReactionRecipe.EffectInfo> effects = new ArrayList<>();
        effects.add(new ElementReactionRecipe.EffectInfo(
            "damage_amplify", 
            "1.25x", 
            "jei.spellelemental.spread.effect.damage"
        ));
        effects.add(new ElementReactionRecipe.EffectInfo(
            "repeatable", 
            "Non-consuming", 
            "jei.spellelemental.spread.effect.repeatable"
        ));
        
        return new ElementReactionRecipe(
            "spread",
            "Spread / 蔓延",
            "nature",
            "quicken",
            true,
            "damage",
            effects,
            ""  // 移除描述
        );
    }
    
    private static ElementReactionRecipe createCoagulationRecipe() {
        List<ElementReactionRecipe.EffectInfo> effects = new ArrayList<>();
        effects.add(new ElementReactionRecipe.EffectInfo(
            "damage_amplify", 
            "1.25x", 
            "jei.spellelemental.coagulation.effect.damage"
        ));
        effects.add(new ElementReactionRecipe.EffectInfo(
            "debuff", 
            "-50% Healing", 
            "jei.spellelemental.coagulation.effect.debuff"
        ));
        
        return new ElementReactionRecipe(
            "coagulation",
            "Coagulation / 凝血",
            "blood",
            "ice",
            false,
            "damage",
            effects,
            ""  // 移除描述
        );
    }
    
    private static ElementReactionRecipe createBurningRecipe() {
        List<ElementReactionRecipe.EffectInfo> effects = new ArrayList<>();
        effects.add(new ElementReactionRecipe.EffectInfo(
            "dot", 
            "Every 3 ticks", 
            "jei.spellelemental.burning.effect.dot"
        ));
        effects.add(new ElementReactionRecipe.EffectInfo(
            "attachment", 
            "Fire Element", 
            "jei.spellelemental.burning.effect.attachment"
        ));
        
        return new ElementReactionRecipe(
            "burning",
            "Burning / 燃烧",
            "fire",
            "nature",
            false,
            "tick",
            effects,
            ""  // 移除描述
        );
    }
    
    private static ElementReactionRecipe createBoilingRecipe() {
        List<ElementReactionRecipe.EffectInfo> effects = new ArrayList<>();
        effects.add(new ElementReactionRecipe.EffectInfo(
            "dot", 
            "Every 5 ticks", 
            "jei.spellelemental.boiling.effect.dot"
        ));
        effects.add(new ElementReactionRecipe.EffectInfo(
            "debuff", 
            "Weakness I", 
            "jei.spellelemental.boiling.effect.debuff"
        ));
        effects.add(new ElementReactionRecipe.EffectInfo(
            "attachment", 
            "Blood Element", 
            "jei.spellelemental.boiling.effect.attachment"
        ));
        
        return new ElementReactionRecipe(
            "boiling",
            "Boiling / 沸腾",
            "fire",
            "blood",
            false,
            "tick",
            effects,
            ""  // 移除描述
        );
    }
}
