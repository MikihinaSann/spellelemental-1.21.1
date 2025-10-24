package com.chadate.spellelemental.event;

import com.chadate.spellelemental.SpellElemental;
import com.chadate.spellelemental.registries.ItemRegistry;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;


@Mod.EventBusSubscriber(modid = SpellElemental.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CreativeModeTabsHandler {

    /**
     * 添加物品到创造模式物品栏
     * 物品同时存在于自定义物品栏和原版物品栏中，方便玩家查找
     */
    @SubscribeEvent
    public static void buildContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(new ItemStack(ItemRegistry.SWORD_STAND.get()));
        }
        
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(new ItemStack(ItemRegistry.STELLAR_FRAGMENT_ORE.get()));
            event.accept(new ItemStack(ItemRegistry.DEEPSLATE_STELLAR_FRAGMENT_ORE.get()));
        }
        
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(new ItemStack(ItemRegistry.STELLAR_FRAGMENT.get()));
            event.accept(new ItemStack(ItemRegistry.FIRE_SWORD_OIL.get()));
            event.accept(new ItemStack(ItemRegistry.ICE_SWORD_OIL.get()));
            event.accept(new ItemStack(ItemRegistry.LIGHTNING_SWORD_OIL.get()));
            event.accept(new ItemStack(ItemRegistry.BLOOD_SWORD_OIL.get()));
            event.accept(new ItemStack(ItemRegistry.NATURE_SWORD_OIL.get()));
        }
    }
}
