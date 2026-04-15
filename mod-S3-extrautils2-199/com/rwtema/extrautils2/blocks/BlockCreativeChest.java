// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.tile.TileCreativeChest;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.XUBlockStaticRotation;

public class BlockCreativeChest extends XUBlockStaticRotation
{
    public BlockCreativeChest() {
        super(Material.field_151576_e);
        if (!ExtraUtils2.allowNonCreativeHarvest) {
            this.func_149722_s();
        }
    }
    
    @Override
    protected BoxModel createBaseModel(final IBlockState baseState) {
        final BoxModel boxes = new BoxModel();
        boxes.addBoxI(1, 0, 1, 15, 14, 15, "chest_creative_side").setTextureSides(0, "chest_creative", 1, "chest_creative", 3, "chest_creative_front");
        boxes.addBoxI(6, 6, 15, 10, 11, 16, "chest_creative_side").setTextureSides(0, "chest_creative", 1, "chest_creative", 3, "chest_creative_front");
        return boxes;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileCreativeChest();
    }
}
