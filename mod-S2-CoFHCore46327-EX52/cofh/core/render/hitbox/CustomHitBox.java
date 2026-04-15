// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render.hitbox;

public class CustomHitBox
{
    public boolean[] drawSide;
    public double[] sideLength;
    public double middleHeight;
    public double middleWidth;
    public double middleDepth;
    public double minX;
    public double minY;
    public double minZ;
    
    public CustomHitBox(final double middleHeight, final double middleWidth, final double middleDepth, final double minX, final double minY, final double minZ) {
        this.drawSide = new boolean[] { false, false, false, false, false, false };
        this.sideLength = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0 };
        this.middleHeight = 0.0;
        this.middleWidth = 0.0;
        this.middleDepth = 0.0;
        this.minX = 0.0;
        this.minY = 0.0;
        this.minZ = 0.0;
        this.middleDepth = middleDepth;
        this.middleHeight = middleHeight;
        this.middleWidth = middleWidth;
        this.minX = minX;
        this.minY = minY;
        this.minZ = minZ;
    }
    
    public CustomHitBox drawSide(final int side, final boolean draw) {
        if (this.drawSide.length > side) {
            this.drawSide[side] = draw;
        }
        return this;
    }
    
    public CustomHitBox setSideLength(final int side, final double length) {
        if (this.sideLength.length > side) {
            this.sideLength[side] = length;
        }
        return this;
    }
    
    public CustomHitBox offsetForDraw(final double x, final double y, final double z) {
        this.minX += x;
        this.minY += y;
        this.minZ += z;
        return this;
    }
    
    public CustomHitBox addExtraSpace(final double extraSpace) {
        this.minX -= extraSpace;
        this.minY -= extraSpace;
        this.minZ -= extraSpace;
        this.middleDepth += extraSpace;
        this.middleHeight += extraSpace;
        this.middleWidth += extraSpace;
        for (int i = 0; i < this.sideLength.length; ++i) {
            final double[] sideLength = this.sideLength;
            final int n = i;
            sideLength[n] += extraSpace;
        }
        return this;
    }
}
