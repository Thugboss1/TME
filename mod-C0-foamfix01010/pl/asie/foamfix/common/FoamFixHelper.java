// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.common;

import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import pl.asie.foamfix.api.IFoamFixHelper;

public class FoamFixHelper implements IFoamFixHelper
{
    @Override
    public BlockStateContainer createBlockState(final Block block, final IProperty<?>... properties) {
        return new FoamyBlockStateContainer(block, properties);
    }
    
    @Override
    public BlockStateContainer createExtendedBlockState(final Block block, final IProperty<?>[] properties, final IUnlistedProperty<?>[] unlistedProperties) {
        return (BlockStateContainer)new FoamyExtendedBlockStateContainer(block, properties, unlistedProperties);
    }
}
