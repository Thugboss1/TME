// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;

public class bD
{
    private final BlockPos a;
    private final BlockPos b;
    
    public bD(final BlockPos minBlockPos, final BlockPos maxBlockPos) {
        this.a = minBlockPos;
        this.b = maxBlockPos;
    }
    
    public AxisAlignedBB a() {
        return this.a(true);
    }
    
    public AxisAlignedBB a(final boolean extendMaxByOne) {
        final AxisAlignedBB axisAlignedBB = new AxisAlignedBB(this.a, this.b);
        return extendMaxByOne ? axisAlignedBB.func_72321_a(1.0, 1.0, 1.0) : axisAlignedBB;
    }
    
    public BlockPos b() {
        return this.a;
    }
    
    public BlockPos c() {
        return this.b;
    }
}
