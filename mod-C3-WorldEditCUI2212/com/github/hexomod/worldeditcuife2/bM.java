// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.BlockPos;
import java.awt.Color;

public class bM extends bJ
{
    protected Color g;
    protected Color h;
    private float i;
    
    public bM() {
        this.g = new Color(0, 170, 0, 170);
        this.h = new Color(0, 170, 0, 80);
        this.i = 1.8f;
        this.d(true);
        this.e(true);
        this.f(true);
        this.a(this.g);
        this.b(this.h);
        this.a(this.i);
        this.b(this.i);
    }
    
    public bM(final BlockPos pos) {
        this();
        this.b(pos);
    }
    
    public bM b(final BlockPos pos) {
        super.a(pos);
        return this;
    }
}
