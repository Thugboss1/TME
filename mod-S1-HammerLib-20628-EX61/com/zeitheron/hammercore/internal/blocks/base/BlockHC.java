// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.blocks.base;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public class BlockHC extends Block
{
    public BlockHC(final Material material, final String name) {
        super(material);
        this.func_149663_c(name);
        this.func_149752_b(2.0f);
        this.func_149711_c(1.5f);
    }
    
    public BlockHC(final Material mat, final String name, final SoundType st) {
        this(mat, name);
        this.func_149672_a(st);
    }
    
    public int func_180651_a(final IBlockState state) {
        return 0;
    }
}
