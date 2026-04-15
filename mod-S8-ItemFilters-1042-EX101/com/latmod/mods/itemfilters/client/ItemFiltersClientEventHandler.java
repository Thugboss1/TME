// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.client;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.latmod.mods.itemfilters.item.ItemFiltersItems;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "itemfilters", value = { Side.CLIENT })
public class ItemFiltersClientEventHandler
{
    private static void addModel(final Item item, final String variant) {
        ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), variant));
    }
    
    @SubscribeEvent
    public static void registerModels(final ModelRegistryEvent event) {
        addModel(ItemFiltersItems.FILTER, "inventory");
        addModel(ItemFiltersItems.MISSING, "inventory");
    }
}
