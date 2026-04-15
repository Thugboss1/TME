// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.BlockPos;
import java.awt.Color;

public class bT extends bJ
{
    protected Color g;
    private float h;
    
    public bT() {
        this.g = new Color(0, 0, 170, 80);
        this.h = 1.8f;
        this.d(true);
        this.e(true);
        this.f(true);
        this.a(this.g);
        this.b((Color)null);
        this.a(this.h);
        this.b(0.0f);
    }
    
    public bT(final BlockPos pos) {
        this();
        this.b(pos);
    }
    
    public bT b(final BlockPos pos) {
        super.a(pos);
        return this;
    }
}
