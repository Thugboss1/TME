// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.core;

import com.jaquadro.minecraft.chameleon.resources.ModelRegistry;
import com.jaquadro.minecraft.chameleon.Chameleon;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.jaquadro.minecraft.storagedrawers.config.ConfigManager;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import com.jaquadro.minecraft.storagedrawers.item.ItemTape;
import com.jaquadro.minecraft.storagedrawers.item.ItemQuantifyKey;
import com.jaquadro.minecraft.storagedrawers.item.ItemPersonalKey;
import com.jaquadro.minecraft.storagedrawers.item.ItemShroudKey;
import com.jaquadro.minecraft.storagedrawers.item.ItemUpgradeRedstone;
import com.jaquadro.minecraft.storagedrawers.item.ItemUpgradeCreative;
import com.jaquadro.minecraft.storagedrawers.item.ItemDrawerKey;
import com.jaquadro.minecraft.storagedrawers.item.ItemUpgradeStatus;
import com.jaquadro.minecraft.storagedrawers.item.ItemUpgrade;
import com.jaquadro.minecraft.storagedrawers.item.ItemUpgradeStorage;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;

public class ModItems
{
    @GameRegistry.ObjectHolder("storagedrawers:upgrade_template")
    public static Item upgradeTemplate;
    @GameRegistry.ObjectHolder("storagedrawers:upgrade_storage")
    public static ItemUpgradeStorage upgradeStorage;
    @GameRegistry.ObjectHolder("storagedrawers:upgrade_one_stack")
    public static ItemUpgrade upgradeOneStack;
    @GameRegistry.ObjectHolder("storagedrawers:upgrade_status")
    public static ItemUpgradeStatus upgradeStatus;
    @GameRegistry.ObjectHolder("storagedrawers:drawer_key")
    public static ItemDrawerKey drawerKey;
    @GameRegistry.ObjectHolder("storagedrawers:upgrade_void")
    public static ItemUpgrade upgradeVoid;
    @GameRegistry.ObjectHolder("storagedrawers:upgrade_conversion")
    public static ItemUpgrade upgradeConversion;
    @GameRegistry.ObjectHolder("storagedrawers:upgrade_creative")
    public static ItemUpgradeCreative upgradeCreative;
    @GameRegistry.ObjectHolder("storagedrawers:upgrade_redstone")
    public static ItemUpgradeRedstone upgradeRedstone;
    @GameRegistry.ObjectHolder("storagedrawers:shroud_key")
    public static ItemShroudKey shroudKey;
    @GameRegistry.ObjectHolder("storagedrawers:personal_key")
    public static ItemPersonalKey personalKey;
    @GameRegistry.ObjectHolder("storagedrawers:quantify_key")
    public static ItemQuantifyKey quantifyKey;
    @GameRegistry.ObjectHolder("storagedrawers:tape")
    public static ItemTape tape;
    
    public static String makeName(final String name) {
        return "storagedrawers".toLowerCase() + "." + name;
    }
    
    @Mod.EventBusSubscriber(modid = "storagedrawers")
    public static class Registration
    {
        @SubscribeEvent
        public static void registerItems(final RegistryEvent.Register<Item> event) {
            final IForgeRegistry<Item> itemRegistry = (IForgeRegistry<Item>)event.getRegistry();
            final ConfigManager config = StorageDrawers.config;
            itemRegistry.register((IForgeRegistryEntry)((Item)new Item().func_77655_b(ModItems.makeName("upgradeTemplate")).setRegistryName("upgrade_template")).func_77637_a(ModCreativeTabs.tabStorageDrawers));
            if (config.cache.enableStorageUpgrades) {
                itemRegistry.register((IForgeRegistryEntry)new ItemUpgradeStorage("upgrade_storage", ModItems.makeName("upgradeStorage")));
                itemRegistry.register((IForgeRegistryEntry)new ItemUpgrade("upgrade_one_stack", ModItems.makeName("upgradeOneStack")));
            }
            if (StorageDrawers.config.cache.enableIndicatorUpgrades) {
                itemRegistry.register((IForgeRegistryEntry)new ItemUpgradeStatus("upgrade_status", ModItems.makeName("upgradeStatus")));
            }
            if (StorageDrawers.config.cache.enableVoidUpgrades) {
                itemRegistry.register((IForgeRegistryEntry)new ItemUpgrade("upgrade_void", ModItems.makeName("upgradeVoid")));
            }
            if (StorageDrawers.config.cache.enableItemConversion) {
                itemRegistry.register((IForgeRegistryEntry)new ItemUpgrade("upgrade_conversion", ModItems.makeName("upgradeConversion")));
            }
            if (StorageDrawers.config.cache.enableCreativeUpgrades) {
                itemRegistry.register((IForgeRegistryEntry)new ItemUpgradeCreative("upgrade_creative", ModItems.makeName("upgradeCreative")));
            }
            if (StorageDrawers.config.cache.enableRedstoneUpgrades) {
                itemRegistry.register((IForgeRegistryEntry)new ItemUpgradeRedstone("upgrade_redstone", ModItems.makeName("upgradeRedstone")));
            }
            if (StorageDrawers.config.cache.enableLockUpgrades) {
                itemRegistry.register((IForgeRegistryEntry)new ItemDrawerKey("drawer_key", ModItems.makeName("drawerKey")));
            }
            if (StorageDrawers.config.cache.enableShroudUpgrades) {
                itemRegistry.register((IForgeRegistryEntry)new ItemShroudKey("shroud_key", ModItems.makeName("shroudKey")));
            }
            if (StorageDrawers.config.cache.enablePersonalUpgrades) {
                itemRegistry.register((IForgeRegistryEntry)new ItemPersonalKey("personal_key", ModItems.makeName("personalKey")));
            }
            if (StorageDrawers.config.cache.enableQuantifiableUpgrades) {
                itemRegistry.register((IForgeRegistryEntry)new ItemQuantifyKey("quantify_key", ModItems.makeName("quantifyKey")));
            }
            if (StorageDrawers.config.cache.enableTape) {
                itemRegistry.register((IForgeRegistryEntry)new ItemTape("tape", ModItems.makeName("tape")));
            }
        }
        
        @SubscribeEvent
        public static void registerModels(final ModelRegistryEvent event) {
            final ModelRegistry modelRegistry = Chameleon.instance.modelRegistry;
            modelRegistry.registerItemVariants(ModItems.upgradeTemplate);
            modelRegistry.registerItemVariants((Item)ModItems.upgradeVoid);
            modelRegistry.registerItemVariants((Item)ModItems.upgradeConversion);
            modelRegistry.registerItemVariants((Item)ModItems.tape);
            modelRegistry.registerItemVariants((Item)ModItems.drawerKey);
            modelRegistry.registerItemVariants((Item)ModItems.shroudKey);
            modelRegistry.registerItemVariants((Item)ModItems.personalKey);
            modelRegistry.registerItemVariants((Item)ModItems.quantifyKey);
            modelRegistry.registerItemVariants((Item)ModItems.upgradeStorage);
            modelRegistry.registerItemVariants((Item)ModItems.upgradeOneStack);
            modelRegistry.registerItemVariants((Item)ModItems.upgradeStatus);
            modelRegistry.registerItemVariants((Item)ModItems.upgradeCreative);
            modelRegistry.registerItemVariants((Item)ModItems.upgradeRedstone);
        }
    }
}
