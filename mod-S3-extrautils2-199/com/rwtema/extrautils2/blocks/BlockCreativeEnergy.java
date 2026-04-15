// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.tile.TileCreativeEnergy;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.ExtraUtils2;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockCreativeEnergy extends XUBlockStatic
{
    public BlockCreativeEnergy() {
        if (!ExtraUtils2.allowNonCreativeHarvest) {
            this.func_149722_s();
        }
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        return BoxModel.newStandardBlock("creative_energy");
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileCreativeEnergy();
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
}
