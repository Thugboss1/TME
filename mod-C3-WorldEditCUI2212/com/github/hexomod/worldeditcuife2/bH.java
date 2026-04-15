// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class bH
{
    public double a;
    public double b;
    
    public bH() {
    }
    
    public bH(final double x, final double y) {
        this.a = x;
        this.b = y;
    }
    
    public bH(final bH v) {
        this.a(v);
    }
    
    public void a(final bH v) {
        this.a = v.a;
        this.b = v.b;
    }
    
    public void a(final double x, final double y) {
        this.a = x;
        this.b = y;
    }
    
    public static double a(double x1, double y1, final double x2, final double y2) {
        x1 -= x2;
        y1 -= y2;
        return x1 * x1 + y1 * y1;
    }
    
    public static double b(double x1, double y1, final double x2, final double y2) {
        x1 -= x2;
        y1 -= y2;
        return Math.sqrt(x1 * x1 + y1 * y1);
    }
    
    public double b(double vx, double vy) {
        vx -= this.a;
        vy -= this.b;
        return vx * vx + vy * vy;
    }
    
    public double b(final bH v) {
        final double vx = v.a - this.a;
        final double vy = v.b - this.b;
        return vx * vx + vy * vy;
    }
    
    public double c(double vx, double vy) {
        vx -= this.a;
        vy -= this.b;
        return Math.sqrt(vx * vx + vy * vy);
    }
    
    public double c(final bH v) {
        final double vx = v.a - this.a;
        final double vy = v.b - this.b;
        return Math.sqrt(vx * vx + vy * vy);
    }
    
    @Override
    public int hashCode() {
        long bits = 7L;
        bits = 31L * bits + Double.doubleToLongBits(this.a);
        bits = 31L * bits + Double.doubleToLongBits(this.b);
        return (int)(bits ^ bits >> 32);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bH) {
            final bH v = (bH)obj;
            return this.a == v.a && this.b == v.b;
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "Vec2d[" + this.a + ", " + this.b + "]";
    }
}
