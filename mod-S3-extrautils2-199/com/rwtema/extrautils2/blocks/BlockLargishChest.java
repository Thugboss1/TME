// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.tile.TileLargishChest;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.XUBlockStaticRotation;

public class BlockLargishChest extends XUBlockStaticRotation
{
    public BlockLargishChest() {
        super(Material.field_151575_d);
        this.func_149711_c(2.5f);
    }
    
    @Override
    protected BoxModel createBaseModel(final IBlockState baseState) {
        final BoxModel model = BoxModel.newStandardBlock("large_chest");
        model.setTextures(2, "large_chest_side");
        model.setTextures(3, "large_chest_front");
        model.setTextures(4, "large_chest_side");
        model.setTextures(5, "large_chest_side");
        return model;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileLargishChest();
    }
}
