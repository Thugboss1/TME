// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client;

import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import com.buuz135.industrial.fluid.IFCustomFluidBlock;
import com.buuz135.industrial.proxy.BlockRegistry;

public class FluidsRenderRegistry
{
    public static void registerRender() {
        register(BlockRegistry.BLOCK_ESSENCE);
        register(BlockRegistry.BLOCK_MILK);
        register(BlockRegistry.BLOCK_MEAT);
        register(BlockRegistry.BLOCK_LATEX);
        register(BlockRegistry.BLOCK_SEWAGE);
        register(BlockRegistry.BLOCK_SLUDGE);
        register(BlockRegistry.BLOCK_BIOFUEL);
        register(BlockRegistry.BLOCK_PINK_SLIME);
        register(BlockRegistry.BLOCK_PROTEIN);
    }
    
    public static void register(final IFCustomFluidBlock base) {
        final Item fluid = Item.func_150898_a((Block)base);
        ModelBakery.registerItemVariants(fluid, new ResourceLocation[0]);
        final FluidStateMapper mapper = new FluidStateMapper(base.getName());
        ModelLoader.setCustomMeshDefinition(fluid, (ItemMeshDefinition)mapper);
        ModelLoader.setCustomStateMapper((Block)base, (IStateMapper)mapper);
    }
    
    public static class FluidStateMapper extends StateMapperBase implements ItemMeshDefinition
    {
        public final ModelResourceLocation location;
        
        public FluidStateMapper(final String name) {
            this.location = new ModelResourceLocation("industrialforegoing:fluids", name);
        }
        
        protected ModelResourceLocation func_178132_a(final IBlockState state) {
            return this.location;
        }
        
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            return this.location;
        }
    }
}
