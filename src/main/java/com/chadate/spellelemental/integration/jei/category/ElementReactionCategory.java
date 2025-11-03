package com.chadate.spellelemental.integration.jei.category;

import com.chadate.spellelemental.SpellElemental;
import com.chadate.spellelemental.integration.jei.recipe.ElementReactionRecipe;
import com.chadate.spellelemental.register.ModItems;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

/**
 * 元素反应 JEI 展示类别
 */
public class ElementReactionCategory implements IRecipeCategory<ElementReactionRecipe> {
    public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(SpellElemental.MODID, "element_reaction");
    public static final RecipeType<ElementReactionRecipe> RECIPE_TYPE = 
        RecipeType.create(SpellElemental.MODID, "element_reaction", ElementReactionRecipe.class);
    
    private final IDrawable background;
    private final IDrawable icon;
    
    public ElementReactionCategory(IGuiHelper guiHelper) {
        // 创建背景（160x100 像素）
        this.background = guiHelper.createBlankDrawable(160, 100);
        // 使用星辉碎片作为类别图标（象征元素力量）
        this.icon = guiHelper.createDrawableIngredient(
            VanillaTypes.ITEM_STACK, 
            new net.minecraft.world.item.ItemStack(ModItems.STELLAR_FRAGMENT.get())
        );
    }
    
    @Override
    public @NotNull RecipeType<ElementReactionRecipe> getRecipeType() {
        return RECIPE_TYPE;
    }
    
    @Override
    public @NotNull Component getTitle() {
        return Component.translatable("jei.spellelemental.category.element_reaction");
    }
    
    @Override
    public @NotNull IDrawable getBackground() {
        return background;
    }
    
    @Override
    public @NotNull IDrawable getIcon() {
        return icon;
    }
    
    @SuppressWarnings("null")
    @Override
    public void setRecipe(@NotNull IRecipeLayoutBuilder builder, 
                         @NotNull ElementReactionRecipe recipe, 
                         @NotNull IFocusGroup focuses) {
        // JEI 不需要物品槽，我们用自定义渲染
        // 所有内容在 draw 方法中绘制
    }
    
    @SuppressWarnings("null")
    @Override
    public void draw(@NotNull ElementReactionRecipe recipe, 
                     @NotNull IRecipeSlotsView recipeSlotsView, 
                     @NotNull GuiGraphics guiGraphics, 
                     double mouseX, 
                     double mouseY) {
        Minecraft mc = Minecraft.getInstance();
        Font font = mc.font;
        
        int yOffset = 5;
        
        // 绘制反应名称（居中，加粗）
        Component titleComponent = Component.translatable("reaction.spellelemental." + recipe.getReactionId());
        int titleWidth = font.width(titleComponent);
        guiGraphics.drawString(font, titleComponent, (160 - titleWidth) / 2, yOffset, 0xFFFFFF, true);
        yOffset += 15;
        
        // 绘制元素组合（图标 + 文字）
        drawElementCombination(guiGraphics, font, recipe, yOffset);
        yOffset += 25;
        
        // 绘制触发方式
        Component triggerText = Component.translatable("jei.spellelemental.trigger_type." + recipe.getTriggerType());
        guiGraphics.drawString(font, triggerText, 5, yOffset, 0xAAAAAA, false);
        yOffset += 12;
        
        // 绘制效果列表
        for (ElementReactionRecipe.EffectInfo effect : recipe.getEffects()) {
            // 如果是翻译键，使用 translatable，否则直接显示
            Component effectDesc = effect.getDescription().startsWith("jei.") 
                ? Component.translatable(effect.getDescription())
                : Component.literal(effect.getDescription());
            Component effectText = Component.literal("• ").append(effectDesc);
            guiGraphics.drawString(font, effectText, 5, yOffset, 0xFFDD44, false);
            yOffset += 10;
        }
        
        // 绘制描述（如果有）
        if (recipe.getDescription() != null && !recipe.getDescription().isEmpty()) {
            yOffset += 3;
            // 如果是翻译键，使用 translatable
            Component descText = recipe.getDescription().startsWith("jei.") 
                ? Component.translatable(recipe.getDescription())
                : Component.literal(recipe.getDescription());
            
            // 直接绘制翻译后的文本，让 Minecraft 自动处理换行
            String descString = descText.getString();
            if (font.width(descString) > 150) {
                // 简单分行
                String[] words = descString.split(" ");
                StringBuilder line = new StringBuilder();
                for (String word : words) {
                    if (font.width(line + word) > 150) {
                        guiGraphics.drawString(font, Component.literal(line.toString()), 5, yOffset, 0x888888, false);
                        yOffset += 9;
                        line = new StringBuilder(word + " ");
                    } else {
                        line.append(word).append(" ");
                    }
                }
                if (line.length() > 0) {
                    guiGraphics.drawString(font, Component.literal(line.toString()), 5, yOffset, 0x888888, false);
                }
            } else {
                guiGraphics.drawString(font, descText, 5, yOffset, 0x888888, false);
            }
        }
    }
    
    /**
     * 绘制元素组合（元素1 + 元素2 = 反应）
     */
    private void drawElementCombination(GuiGraphics guiGraphics, Font font, ElementReactionRecipe recipe, int yOffset) {
        int xStart = 20;
        
        // 绘制元素1图标
        try {
            guiGraphics.blit(recipe.getElement1Icon(), xStart, yOffset, 0, 0, 16, 16, 16, 16);
        } catch (Exception e) {
            // 如果图标加载失败，显示文字
            guiGraphics.drawString(font, Component.literal(recipe.getElement1()), xStart, yOffset, 0xFFFFFF, false);
        }
        
        // 绘制 "+" 符号或 "→"（如果是方向性反应）
        String symbol = recipe.isDirectional() ? "→" : "+";
        guiGraphics.drawString(font, Component.literal(symbol), xStart + 20, yOffset + 4, 0xFFFFFF, false);
        
        // 绘制元素2图标
        try {
            guiGraphics.blit(recipe.getElement2Icon(), xStart + 35, yOffset, 0, 0, 16, 16, 16, 16);
        } catch (Exception e) {
            guiGraphics.drawString(font, Component.literal(recipe.getElement2()), xStart + 35, yOffset, 0xFFFFFF, false);
        }
        
        // 绘制 "=" 符号
        guiGraphics.drawString(font, Component.literal("="), xStart + 55, yOffset + 4, 0xFFFFFF, false);
        
        // 绘制反应名称
        Component reactionName = Component.translatable("reaction.spellelemental." + recipe.getReactionId());
        guiGraphics.drawString(font, reactionName, xStart + 70, yOffset + 4, 0xFFDD00, false);
    }
}
