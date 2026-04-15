// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.AxisAlignedBB;
import java.awt.Color;
import net.minecraft.util.math.BlockPos;

public class bK extends br<bK>
{
    private BlockPos f;
    private BlockPos g;
    private by h;
    protected Color e;
    private float i;
    
    public bK() {
        this(null);
    }
    
    public bK(final BlockPos pos1, final BlockPos pos2) {
        this(new bD(pos1, pos2).a());
    }
    
    public bK(final AxisAlignedBB axisAlignedBB) {
        this.e = new Color(255, 255, 255, 170);
        this.i = 1.8f;
        this.f = ((axisAlignedBB != null) ? new BlockPos(axisAlignedBB.field_72340_a, axisAlignedBB.field_72338_b, axisAlignedBB.field_72339_c) : null);
        this.g = ((axisAlignedBB != null) ? new BlockPos(axisAlignedBB.field_72336_d, axisAlignedBB.field_72337_e, axisAlignedBB.field_72334_f) : null);
        this.h = new by((axisAlignedBB != null) ? new Vec3d((double)this.f.func_177958_n(), (double)this.f.func_177956_o(), (double)this.f.func_177952_p()) : null, (axisAlignedBB != null) ? new Vec3d((double)this.g.func_177958_n(), (double)this.g.func_177956_o(), (double)this.g.func_177952_p()) : null).a(false).c(true).h(this.i, this.e);
    }
    
    public bK a(final BlockPos pos1, final BlockPos pos2) {
        this.a(new bD(pos1, pos2).a());
        return this;
    }
    
    public bK a(final double x, final double yMin, final double yMax, final double z) {
        this.a(new bD(new BlockPos(x, yMin, z), new BlockPos(x + 1.0, yMax, z + 1.0)).a());
        return this;
    }
    
    public bK a(final AxisAlignedBB axisAlignedBB) {
        this.f = ((axisAlignedBB != null) ? new BlockPos(axisAlignedBB.field_72340_a, axisAlignedBB.field_72338_b, axisAlignedBB.field_72339_c) : null);
        this.g = ((axisAlignedBB != null) ? new BlockPos(axisAlignedBB.field_72336_d, axisAlignedBB.field_72337_e, axisAlignedBB.field_72334_f) : null);
        this.h = this.h.a(new Vec3d((double)this.f.func_177958_n(), (double)this.f.func_177956_o(), (double)this.f.func_177952_p()), new Vec3d((double)this.g.func_177958_n(), (double)this.g.func_177956_o(), (double)this.g.func_177952_p()));
        return this;
    }
    
    public bK a(final Color color) {
        this.e = color;
        this.h.h(this.i, color);
        return this;
    }
    
    public bK a(final float width) {
        this.i = width;
        this.h.h(width, this.e);
        return this;
    }
    
    public bK d(final boolean blend) {
        this.h.a(blend);
        return super.a(blend);
    }
    
    public bK e(final boolean depth) {
        this.h.c(depth);
        return super.c(depth);
    }
    
    public BlockPos d() {
        return this.f;
    }
    
    public BlockPos e() {
        return this.g;
    }
    
    @Override
    protected void a(final bI viewPos) {
        this.h.a(viewPos);
    }
}
