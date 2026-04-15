// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.backend.model.Box;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;

public abstract class XUBlockFull extends XUBlockStatic
{
    boolean rotates;
    
    public XUBlockFull(final Material materialIn) {
        super(materialIn);
    }
    
    @Override
    public void setBlockState(final XUBlockStateCreator creator) {
        super.setBlockState(creator);
        this.rotates = creator.func_177623_d().contains(XUBlockStateCreator.ROTATION_HORIZONTAL);
    }
    
    @Override
    public boolean func_149686_d(final IBlockState state) {
        return true;
    }
    
    @Override
    public boolean func_149730_j(final IBlockState state) {
        return true;
    }
    
    @Override
    public boolean func_149662_c(final IBlockState state) {
        return true;
    }
    
    @Override
    public boolean func_149721_r(final IBlockState state) {
        return true;
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final BoxModel boxes = BoxModel.newStandardBlock();
        final Box box = boxes.get(0);
        for (final EnumFacing side : EnumFacing.values()) {
            box.textureSide[side.func_176745_a()] = this.getTexture(state, side);
        }
        if (this.rotates) {
            boxes.rotateY((EnumFacing)state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_HORIZONTAL));
        }
        return boxes;
    }
    
    public abstract String getTexture(final IBlockState p0, final EnumFacing p1);
}
