// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.api;

import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;

public interface IFoamFixHelper
{
    BlockStateContainer createBlockState(final Block p0, final IProperty<?>... p1);
    
    BlockStateContainer createExtendedBlockState(final Block p0, final IProperty<?>[] p1, final IUnlistedProperty<?>[] p2);
    
    public static class Default implements IFoamFixHelper
    {
        @Override
        public BlockStateContainer createBlockState(final Block block, final IProperty<?>... properties) {
            return new BlockStateContainer(block, (IProperty[])properties);
        }
        
        @Override
        public BlockStateContainer createExtendedBlockState(final Block block, final IProperty<?>[] properties, final IUnlistedProperty<?>[] unlistedProperties) {
            return (BlockStateContainer)new ExtendedBlockState(block, (IProperty[])properties, (IUnlistedProperty[])unlistedProperties);
        }
    }
}
