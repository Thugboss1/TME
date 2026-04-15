// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockCell extends XUBlockStatic
{
    @Override
    public BoxModel getModel(final IBlockState state) {
        final BoxModel model = BoxModel.newStandardBlock("cell_basic");
        final float f = 9.765625E-4f;
        model.addBox(9.765625E-4f, 9.765625E-4f, 9.765625E-4f, 0.99902344f, 0.99902344f, 0.99902344f, "minecraft:redstone_block");
        return model;
    }
}
