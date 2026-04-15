// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.geometry;

public class Area2D
{
    public static final Area2D EMPTY;
    private double x;
    private double y;
    private double w;
    private double h;
    
    public Area2D(final double x, final double y, final double w, final double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }
    
    public double getX() {
        return this.x;
    }
    
    public double getY() {
        return this.y;
    }
    
    public double getWidth() {
        return this.w;
    }
    
    public double getHeight() {
        return this.h;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null || obj.getClass() != this.getClass()) {
            return false;
        }
        final Area2D that = (Area2D)obj;
        return this.x == that.x && this.y == that.y && this.w == that.w && this.h == that.h;
    }
    
    @Override
    public int hashCode() {
        int hash = 23;
        hash = hash * 31 + (int)this.x;
        hash = hash * 31 + (int)this.y;
        hash = hash * 31 + (int)this.w;
        hash = hash * 31 + (int)this.h;
        return hash;
    }
    
    public static Area2D From(final double startX, final double startY, final double stopX, final double stopY) {
        return new Area2D(startX, startY, stopX - startX, stopY - startY);
    }
    
    static {
        EMPTY = new Area2D(0.0, 0.0, 0.0, 0.0);
    }
}
