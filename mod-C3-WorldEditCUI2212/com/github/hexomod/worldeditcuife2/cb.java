// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import java.awt.Color;

public class cb extends bK
{
    protected Color f;
    private float g;
    
    public cb() {
        this.f = new Color(245, 0, 0, 80);
        this.g = 1.0f;
        this.b(this.f);
        this.b(this.g);
        this.f(true);
        this.b(true);
        this.g(true);
    }
    
    public cb(final BlockPos pos1, final BlockPos pos2) {
        this();
        this.a(new bD(pos1, pos2).a());
    }
    
    public cb(final AxisAlignedBB axisAlignedBB) {
        super(axisAlignedBB);
        this.f = new Color(245, 0, 0, 80);
        this.g = 1.0f;
        this.b(this.f);
        this.b(this.g);
        this.g(false);
    }
    
    public cb b(final double x, final double yMin, final double yMax, final double z) {
        this.a(new bD(new BlockPos(x, yMin, z), new BlockPos(x, yMax, z)).a());
        return this;
    }
    
    public cb b(final Color color) {
        super.a(color);
        return this;
    }
    
    public cb b(final float width) {
        super.a(width);
        return this;
    }
    
    public cb f(final boolean blend) {
        super.d(blend);
        return this;
    }
    
    public cb g(final boolean depth) {
        super.e(depth);
        return this;
    }
    
    @Override
    protected void a(final bI viewPos) {
        super.a(viewPos);
    }
}
