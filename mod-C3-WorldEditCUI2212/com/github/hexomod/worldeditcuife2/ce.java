// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;

public class ce extends bZ
{
    public ce() {
        this(null, 0.0);
    }
    
    public ce(final BlockPos center, final double radius) {
        super(center, new Vec3d(radius, radius, radius));
    }
    
    public ce a(final BlockPos pos, final double radius) {
        super.a(pos, new Vec3d(radius, radius, radius));
        return this;
    }
    
    public ce b(final BlockPos pos) {
        super.a(pos);
        return this;
    }
    
    public ce a(final double radius) {
        super.a(new Vec3d(radius, radius, radius));
        return this;
    }
}
