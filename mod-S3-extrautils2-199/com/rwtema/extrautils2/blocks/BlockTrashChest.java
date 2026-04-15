// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import javax.annotation.Nullable;
import com.rwtema.extrautils2.tile.TileTrashChest;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.XUBlockStaticRotation;

public class BlockTrashChest extends XUBlockStaticRotation
{
    public BlockTrashChest() {
        super(Material.field_151576_e);
        this.func_149711_c(3.5f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    @Override
    protected BoxModel createBaseModel(final IBlockState baseState) {
        final BoxModel boxes = new BoxModel();
        boxes.addBoxI(1, 0, 1, 15, 14, 15, "trashchest_side").setTextureSides(0, "trashchest_bottom", 1, "trashchest_top", 3, "trashchest_front");
        boxes.addBoxI(6, 6, 15, 10, 11, 16, "trashchest_side").setTextureSides(0, "trashchest_bottom", 1, "trashchest_top", 3, "trashchest_front");
        boxes.addBoxI(5, 14, 7, 11, 15, 9, "trashchest_side").setTextureSides(0, "trashchest_bottom", 1, "trashchest_top");
        return boxes;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileTrashChest();
    }
}
