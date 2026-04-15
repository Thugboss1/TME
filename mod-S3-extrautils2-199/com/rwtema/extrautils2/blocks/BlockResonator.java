// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraft.block.state.BlockStateContainer;
import com.rwtema.extrautils2.tile.TilePower;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import com.rwtema.extrautils2.tile.TileResonator;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockResonator extends XUBlockStatic
{
    public BlockResonator() {
        super(Material.field_151576_e);
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final BoxModel boxes = new BoxModel();
        boxes.addBoxI(0, 0, 0, 16, 15, 16, "resonator_side").setTextureSides(0, "resonator_bottom", 1, "resonator_top");
        return boxes;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileResonator();
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return new XUBlockStateCreator.Builder(this).addMetaProperty(TilePower.ENABLED_STATE).build();
    }
}
