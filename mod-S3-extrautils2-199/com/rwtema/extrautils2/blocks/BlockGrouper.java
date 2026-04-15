// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import javax.annotation.Nullable;
import com.rwtema.extrautils2.machine.TileGrouper;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import com.rwtema.extrautils2.backend.model.Box;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.BlockRenderLayer;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.XUBlockStaticRotation;

public class BlockGrouper extends XUBlockStaticRotation
{
    public BlockGrouper() {
        super(Material.field_151576_e);
    }
    
    @Override
    protected BoxModel createBaseModel(final IBlockState baseState) {
        final BoxModel model = BoxModel.newStandardBlock("extrautils2:machine/machine_base_side");
        model.setLayer(BlockRenderLayer.SOLID);
        model.setTextures(EnumFacing.UP, "extrautils2:machine/machine_base");
        model.setTextures(EnumFacing.DOWN, "extrautils2:machine/machine_base_bottom");
        final Box box = model.addBox(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        box.layer = BlockRenderLayer.TRANSLUCENT;
        box.setTexture("extrautils2:machine/machine_grouper");
        for (final EnumFacing facing : EnumFacing.values()) {
            if (facing != EnumFacing.SOUTH) {
                box.setInvisible(facing);
            }
        }
        return model;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileGrouper();
    }
}
