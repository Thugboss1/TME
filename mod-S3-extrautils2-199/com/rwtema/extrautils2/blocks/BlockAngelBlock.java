// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.XUBlockFull;

public class BlockAngelBlock extends XUBlockFull
{
    public BlockAngelBlock() {
        super(Material.field_151576_e);
    }
    
    @Override
    public String getTexture(final IBlockState state, final EnumFacing side) {
        return "angel_block";
    }
}
