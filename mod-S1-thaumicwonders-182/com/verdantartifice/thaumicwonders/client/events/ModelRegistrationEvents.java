// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.client.events;

import com.verdantartifice.thaumicwonders.common.items.base.IVariantItem;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.verdantartifice.thaumicwonders.common.init.InitItems;
import java.util.Iterator;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import com.verdantartifice.thaumicwonders.common.init.InitBlocks;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "thaumicwonders")
public class ModelRegistrationEvents
{
    @SubscribeEvent
    public static void registerAllModels(final ModelRegistryEvent event) {
        registerItemBlockModels();
        registerItemModels();
        registerVariantModels();
    }
    
    private static void registerItemBlockModels() {
        for (final ItemBlock itemBlock : InitBlocks.ITEM_BLOCKS) {
            registerItemModel((Item)itemBlock);
        }
    }
    
    private static void registerItemModels() {
        for (final Item item : InitItems.ITEMS) {
            registerItemModel(item);
        }
    }
    
    private static void registerItemModel(final Item item) {
        ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
    }
    
    private static void registerVariantModels() {
        for (final IVariantItem variantHolder : InitItems.ITEM_VARIANT_HOLDERS) {
            registerVariantModel(variantHolder);
        }
    }
    
    private static void registerVariantModel(final IVariantItem item) {
        for (int i = 0; i < item.getVariantNames().length; ++i) {
            ModelLoader.setCustomModelResourceLocation(item.getItem(), item.getVariantMeta()[i], item.getCustomModelResourceLocation(item.getVariantNames()[i]));
        }
    }
}
