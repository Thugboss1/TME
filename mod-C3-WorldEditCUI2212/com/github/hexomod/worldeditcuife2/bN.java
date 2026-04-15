// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.Vec3d;
import java.awt.Color;

public class bN extends bx
{
    protected Color e;
    private float f;
    
    public bN() {
        this.e = new Color(170, 47, 136, 170);
        this.f = 1.8f;
        this.a(true);
        this.b(true);
        this.c(true);
        this.a(this.f, this.e);
    }
    
    public bN(final Vec3d firstPoint, final Vec3d secondPoint) {
        this();
        this.b(firstPoint, secondPoint);
    }
    
    public bN b(final Vec3d firstPoint, final Vec3d secondPoint) {
        super.a(firstPoint, secondPoint);
        return this;
    }
}
