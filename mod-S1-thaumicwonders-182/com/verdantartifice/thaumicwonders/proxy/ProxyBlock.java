// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.proxy;

import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;

public class ProxyBlock
{
    private static ModelResourceLocation fluidQuicksilverLocation;
    
    public static void setupBlocksClient(final IForgeRegistry<Block> forgeRegistry) {
        final Block fluidQuicksilverBlock = (Block)forgeRegistry.getValue(new ResourceLocation("thaumicwonders", "fluid_quicksilver"));
        final Item fluidQuicksilverItem = Item.func_150898_a(fluidQuicksilverBlock);
        ModelBakery.registerItemVariants(fluidQuicksilverItem, new ResourceLocation[0]);
        ModelLoader.setCustomMeshDefinition(fluidQuicksilverItem, (ItemMeshDefinition)new ItemMeshDefinition() {
            public ModelResourceLocation func_178113_a(final ItemStack stack) {
                return ProxyBlock.fluidQuicksilverLocation;
            }
        });
        ModelLoader.setCustomStateMapper(fluidQuicksilverBlock, (IStateMapper)new StateMapperBase() {
            protected ModelResourceLocation func_178132_a(final IBlockState state) {
                return ProxyBlock.fluidQuicksilverLocation;
            }
        });
    }
    
    static {
        ProxyBlock.fluidQuicksilverLocation = new ModelResourceLocation(new ResourceLocation("thaumicwonders", "fluid_quicksilver"), "fluid");
    }
}
