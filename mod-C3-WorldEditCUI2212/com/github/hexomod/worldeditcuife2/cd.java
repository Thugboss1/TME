// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import java.awt.Color;

public class cd extends bK
{
    protected Color f;
    private float g;
    
    public cd() {
        this.f = new Color(40, 255, 240, 180);
        this.g = 1.8f;
        this.b(this.f);
        this.b(this.g);
        this.f(true);
        this.b(true);
        this.g(true);
    }
    
    public cd(final BlockPos pos1, final BlockPos pos2) {
        this();
        this.a(pos1, pos2);
    }
    
    public cd(final AxisAlignedBB axisAlignedBB) {
        this();
        this.a(axisAlignedBB);
    }
    
    public cd b(final double x, final double yMin, final double yMax, final double z) {
        this.a(new bD(new BlockPos(x, yMin, z), new BlockPos(x, yMax, z)).a());
        return this;
    }
    
    public cd b(final Color color) {
        super.a(color);
        return this;
    }
    
    public cd b(final float width) {
        super.a(width);
        return this;
    }
    
    public cd f(final boolean blend) {
        super.d(blend);
        return this;
    }
    
    public cd g(final boolean depth) {
        super.e(depth);
        return this;
    }
    
    @Override
    protected void a(final bI viewPos) {
        super.a(viewPos);
    }
}
