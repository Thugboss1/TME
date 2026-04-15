// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber({ Side.CLIENT })
public class ClientProxy
{
    @SubscribeEvent
    public static void registerModels(final ModelRegistryEvent e) {
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(TrashCans.item_trash_can), 0, new ModelResourceLocation(TrashCans.item_trash_can.getRegistryName(), "inventory"));
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(TrashCans.liquid_trash_can), 0, new ModelResourceLocation(TrashCans.liquid_trash_can.getRegistryName(), "inventory"));
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(TrashCans.energy_trash_can), 0, new ModelResourceLocation(TrashCans.energy_trash_can.getRegistryName(), "inventory"));
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(TrashCans.ultimate_trash_can), 0, new ModelResourceLocation(TrashCans.ultimate_trash_can.getRegistryName(), "inventory"));
    }
}
