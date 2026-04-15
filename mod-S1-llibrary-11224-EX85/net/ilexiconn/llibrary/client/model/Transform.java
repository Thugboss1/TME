// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class Transform
{
    private float rotationX;
    private float rotationY;
    private float rotationZ;
    private float offsetX;
    private float offsetY;
    private float offsetZ;
    
    public float getRotationX() {
        return this.rotationX;
    }
    
    public float getRotationY() {
        return this.rotationY;
    }
    
    public float getRotationZ() {
        return this.rotationZ;
    }
    
    public float getOffsetX() {
        return this.offsetX;
    }
    
    public float getOffsetY() {
        return this.offsetY;
    }
    
    public float getOffsetZ() {
        return this.offsetZ;
    }
    
    public void addRotation(final float x, final float y, final float z) {
        this.rotationX += x;
        this.rotationY += y;
        this.rotationZ += z;
    }
    
    public void addOffset(final float x, final float y, final float z) {
        this.offsetX += x;
        this.offsetY += y;
        this.offsetZ += z;
    }
    
    public void resetRotation() {
        this.rotationX = 0.0f;
        this.rotationY = 0.0f;
        this.rotationZ = 0.0f;
    }
    
    public void resetOffset() {
        this.offsetX = 0.0f;
        this.offsetY = 0.0f;
        this.offsetZ = 0.0f;
    }
    
    public void setRotation(final float x, final float y, final float z) {
        this.resetRotation();
        this.addRotation(x, y, z);
    }
    
    public void setOffset(final float x, final float y, final float z) {
        this.resetOffset();
        this.addOffset(x, y, z);
    }
}
