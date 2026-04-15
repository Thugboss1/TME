// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.base;

import net.minecraft.block.state.IBlockState;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public class BlockTW extends Block
{
    public BlockTW(final Material material, final String name) {
        super(material);
        this.setRegistryName("thaumicwonders", name);
        this.func_149663_c("thaumicwonders." + this.getRegistryName().func_110623_a());
        this.func_149647_a(ThaumicWonders.CREATIVE_TAB);
        this.func_149752_b(2.0f);
        this.func_149711_c(1.5f);
    }
    
    public int func_180651_a(final IBlockState state) {
        return 0;
    }
}
