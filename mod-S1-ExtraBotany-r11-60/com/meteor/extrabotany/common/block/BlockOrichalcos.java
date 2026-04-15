// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;

public class BlockOrichalcos extends BlockMod
{
    public BlockOrichalcos() {
        super(Material.field_151573_f, "blockorichalcos");
        this.func_149711_c(5.5f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    public boolean isBeaconBase(final IBlockAccess worldObj, final BlockPos pos, final BlockPos beacon) {
        return true;
    }
}
