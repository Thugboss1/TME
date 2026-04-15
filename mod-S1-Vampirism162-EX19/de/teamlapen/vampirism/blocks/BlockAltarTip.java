// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;

public class BlockAltarTip extends VampirismBlock
{
    private static final String name = "altar_tip";
    
    public BlockAltarTip() {
        super("altar_tip", Material.field_151573_f);
        this.setHarvestLevel("pickaxe", 1);
        this.func_149711_c(1.0f);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
}
