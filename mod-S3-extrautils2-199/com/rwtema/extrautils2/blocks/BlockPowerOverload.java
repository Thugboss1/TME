// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockPowerOverload extends XUBlockStatic
{
    public BlockPowerOverload() {
        super(Material.field_151576_e);
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final BoxModel boxes = new BoxModel();
        boxes.addBoxI(1, 1, 1, 15, 15, 15, "power_overloader");
        return boxes;
    }
}
