// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraft.block.state.BlockStateContainer;
import com.rwtema.extrautils2.tile.TileChunkLoader;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.tile.TilePower;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;

public class BlockWardChunkLoader extends BlockWardBase
{
    public BlockWardChunkLoader() {
        super(-1, 1);
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return new XUBlockStateCreator.Builder(this).addWorldPropertyWithDefault((net.minecraft.block.properties.IProperty<EnumFacing>)XUBlockStateCreator.ROTATION_HORIZONTAL, EnumFacing.SOUTH).addMetaProperty(TilePower.ENABLED_STATE).build();
    }
    
    @Nonnull
    @Override
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileChunkLoader();
    }
}
