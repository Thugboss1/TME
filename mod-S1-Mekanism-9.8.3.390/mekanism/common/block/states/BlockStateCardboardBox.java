// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block.states;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import mekanism.common.block.BlockCardboardBox;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockStateContainer;

public class BlockStateCardboardBox extends BlockStateContainer
{
    public static PropertyBool storageProperty;
    
    public BlockStateCardboardBox(final BlockCardboardBox block) {
        super((Block)block, new IProperty[] { (IProperty)BlockStateCardboardBox.storageProperty });
    }
    
    static {
        BlockStateCardboardBox.storageProperty = PropertyBool.func_177716_a("storage");
    }
    
    public static class CardboardBoxStateMapper extends StateMapperBase
    {
        @Nonnull
        protected ModelResourceLocation func_178132_a(@Nonnull final IBlockState state) {
            final String property = "storage=" + state.func_177229_b((IProperty)BlockStateCardboardBox.storageProperty);
            final ResourceLocation baseLocation = new ResourceLocation("mekanism", "CardboardBox");
            return new ModelResourceLocation(baseLocation, property);
        }
    }
}
