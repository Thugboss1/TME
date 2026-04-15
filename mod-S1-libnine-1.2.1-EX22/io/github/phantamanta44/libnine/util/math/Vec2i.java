// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.math;

public class Vec2i
{
    private final int x;
    private final int y;
    
    public Vec2i(final int x, final int y) {
        this.x = x;
        this.y = y;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public Vec2i add(final int xAddend, final int yAddend) {
        return new Vec2i(this.x + xAddend, this.y + yAddend);
    }
    
    public Vec2i add(final Vec2i vec) {
        return this.add(vec.x, vec.y);
    }
    
    public int dot(final Vec2i vec) {
        return this.x * vec.x + this.y * vec.y;
    }
    
    public int getMagnitudeSq() {
        return this.x * this.x + this.y * this.y;
    }
    
    public double getMagnitude() {
        return Math.sqrt(this.getMagnitudeSq());
    }
    
    public double getDistance(final Vec2i vec) {
        return Math.hypot(vec.x - this.x, vec.y - this.y);
    }
}
