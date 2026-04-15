// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.geometry;

import binnie.core.api.gui.IPoint;

public class Point implements IPoint
{
    public static final Point ZERO;
    private final int xPos;
    private final int yPos;
    
    public Point(final int xPos, final int yPos) {
        this.xPos = xPos;
        this.yPos = yPos;
    }
    
    public Point(final IPoint point) {
        this.xPos = point.xPos();
        this.yPos = point.yPos();
    }
    
    public static IPoint add(final IPoint firstPoint, final IPoint secondPoint) {
        return new Point(firstPoint.xPos() + secondPoint.xPos(), firstPoint.yPos() + secondPoint.yPos());
    }
    
    public static IPoint sub(final IPoint firstPoint, final IPoint secondPoint) {
        return new Point(firstPoint.xPos() - secondPoint.xPos(), firstPoint.yPos() - secondPoint.yPos());
    }
    
    @Override
    public IPoint sub(final IPoint point) {
        return sub(this, point);
    }
    
    @Override
    public IPoint sub(final int xPos, final int yPos) {
        return new Point(this.xPos() - xPos, this.yPos() - yPos);
    }
    
    @Override
    public IPoint add(final IPoint other) {
        return add(this, other);
    }
    
    @Override
    public IPoint add(final int xPos, final int yPos) {
        return new Point(this.xPos() + xPos, this.yPos() + yPos);
    }
    
    @Override
    public IPoint copy() {
        return new Point(this);
    }
    
    @Override
    public int xPos() {
        return this.xPos;
    }
    
    @Override
    public int yPos() {
        return this.yPos;
    }
    
    @Override
    public boolean equals(final IPoint other) {
        return this.xPos() == other.xPos() && this.yPos() == other.yPos();
    }
    
    static {
        ZERO = new Point(0, 0);
    }
}
