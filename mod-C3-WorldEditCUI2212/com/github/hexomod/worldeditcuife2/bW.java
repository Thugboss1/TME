// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.BlockPos;
import java.awt.Color;

public class bW extends bJ
{
    protected Color g;
    private float h;
    
    public bW() {
        this.g = new Color(245, 0, 0, 80);
        this.h = 1.4f;
        this.d(true);
        this.e(true);
        this.f(true);
        this.a(this.g);
        this.b((Color)null);
        this.a(this.h);
        this.b(0.0f);
        this.f(false);
    }
    
    public bW(final BlockPos pos) {
        this();
        this.b(pos);
    }
    
    public bW b(final BlockPos pos) {
        super.a(pos);
        return this;
    }
}
