// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.BlockPos;
import java.awt.Color;

public class bO extends bJ
{
    protected Color g;
    private float h;
    
    public bO() {
        this.g = new Color(0, 170, 170, 210);
        this.h = 1.8f;
        this.d(true);
        this.e(true);
        this.f(true);
        this.a(this.g);
        this.b((Color)null);
        this.a(this.h);
        this.b(0.0f);
    }
    
    public bO(final BlockPos pos) {
        this();
        this.b(pos);
    }
    
    public bO b(final BlockPos pos) {
        super.a(pos);
        return this;
    }
}
