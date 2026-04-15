// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.interfaces.pushbox;

import xaero.common.interfaces.Interface;
import xaero.common.interfaces.InterfaceInstance;

public class PushBox
{
    private int x;
    private int y;
    protected int w;
    protected int h;
    private float anchorX;
    private float anchorY;
    protected boolean active;
    private int verticalBias;
    
    public PushBox(final int x, final int y, final int w, final int h, final float anchorX, final float anchorY, final int verticalBias) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.anchorX = anchorX;
        this.anchorY = anchorY;
        this.verticalBias = verticalBias;
    }
    
    public boolean isActive() {
        return this.active;
    }
    
    public void setActive(final boolean active) {
        this.active = active;
    }
    
    public int getX(final int width, final int height) {
        return this.x;
    }
    
    public int getY(final int width, final int height) {
        return this.y;
    }
    
    public int getW(final int width, final int height) {
        return this.w;
    }
    
    public int getH(final int width, final int height) {
        return this.h;
    }
    
    public float getAnchorX() {
        return this.anchorX;
    }
    
    public float getAnchorY() {
        return this.anchorY;
    }
    
    public int getVerticalBias() {
        return this.verticalBias;
    }
    
    public void update() {
    }
    
    public void postUpdate() {
    }
    
    public void push(final InterfaceInstance ii, final Interface i, final int interfaceX, final int interfaceY, final int interfaceW, final int interfaceH, final int pushX, final int pushY, final int width, final int height) {
        i.setX(interfaceX + pushX);
        i.setY(interfaceY + pushY);
    }
}
