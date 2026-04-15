// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render;

import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraftforge.fluids.BlockFluidBase;

public final class FluidModelUtils$
{
    public static final FluidModelUtils$ MODULE$;
    
    static {
        new FluidModelUtils$();
    }
    
    public void registerFluidModel(final BlockFluidBase block, final String blockStatesLocation) {
        final Item item = Item.func_150898_a((Block)block);
        final ModelResourceLocation modelResourceLocation = new ModelResourceLocation(blockStatesLocation, block.getFluid().getName());
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { (ResourceLocation)modelResourceLocation });
        ModelLoader.setCustomMeshDefinition(item, (ItemMeshDefinition)new FluidModelUtils$$anon.FluidModelUtils$$anon$2(modelResourceLocation));
        ModelLoader.setCustomStateMapper((Block)block, (IStateMapper)new FluidModelUtils$$anon.FluidModelUtils$$anon$1(modelResourceLocation));
    }
    
    private FluidModelUtils$() {
        MODULE$ = this;
    }
}
