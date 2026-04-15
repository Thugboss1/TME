// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.vec;

import javax.vecmath.Tuple3d;
import com.creativemd.creativecore.common.utils.math.collision.MatrixUtils;
import javax.vecmath.Matrix3d;
import javax.vecmath.Vector3d;

public class VecOrigin implements IVecOrigin
{
    protected boolean rotated;
    private Vector3d center;
    private Vector3d translation;
    private Matrix3d rotation;
    private Matrix3d rotationInv;
    protected double rotX;
    protected double rotY;
    protected double rotZ;
    protected double rotXLast;
    protected double rotYLast;
    protected double rotZLast;
    protected double offsetX;
    protected double offsetY;
    protected double offsetZ;
    protected double offsetXLast;
    protected double offsetYLast;
    protected double offsetZLast;
    
    public VecOrigin(final Vector3d center) {
        this.rotated = false;
        this.translation = new Vector3d(0.0, 0.0, 0.0);
        this.rotation = MatrixUtils.createIdentityMatrix();
        this.rotationInv = this.rotation;
        this.center = center;
    }
    
    @Override
    public double offX() {
        return this.offsetX;
    }
    
    @Override
    public double offY() {
        return this.offsetY;
    }
    
    @Override
    public double offZ() {
        return this.offsetZ;
    }
    
    @Override
    public double rotX() {
        return this.rotX;
    }
    
    @Override
    public double rotY() {
        return this.rotY;
    }
    
    @Override
    public double rotZ() {
        return this.rotZ;
    }
    
    @Override
    public boolean isRotated() {
        return this.rotated;
    }
    
    protected void updateRotated() {
        this.rotated = (this.rotX % 360.0 != 0.0 || this.rotY % 360.0 != 0.0 || this.rotZ % 360.0 != 0.0);
        this.rotation = MatrixUtils.createRotationMatrix(this.rotX, this.rotY, this.rotZ);
        this.rotationInv.invert(this.rotation);
    }
    
    protected void updateTranslation() {
        this.translation.set(this.offsetX, this.offsetY, this.offsetZ);
    }
    
    @Override
    public void offX(final double value) {
        this.offsetX = value;
        this.updateTranslation();
    }
    
    @Override
    public void offY(final double value) {
        this.offsetY = value;
        this.updateTranslation();
    }
    
    @Override
    public void offZ(final double value) {
        this.offsetZ = value;
        this.updateTranslation();
    }
    
    @Override
    public void off(final double x, final double y, final double z) {
        this.offsetX = x;
        this.offsetY = y;
        this.offsetZ = z;
        this.updateTranslation();
    }
    
    @Override
    public void rotX(final double value) {
        this.rotX = value;
        this.updateRotated();
    }
    
    @Override
    public void rotY(final double value) {
        this.rotY = value;
        this.updateRotated();
    }
    
    @Override
    public void rotZ(final double value) {
        this.rotZ = value;
        this.updateRotated();
    }
    
    @Override
    public void rot(final double x, final double y, final double z) {
        this.rotX = x;
        this.rotY = y;
        this.rotZ = z;
        this.updateRotated();
    }
    
    @Override
    public Vector3d center() {
        return this.center;
    }
    
    @Override
    public Matrix3d rotation() {
        return this.rotation;
    }
    
    @Override
    public Matrix3d rotationInv() {
        return this.rotationInv;
    }
    
    @Override
    public Vector3d translation() {
        return this.translation;
    }
    
    @Override
    public void setCenter(final Vector3d vec) {
        this.center.set((Tuple3d)vec);
    }
    
    @Override
    public double offXLast() {
        return this.offsetXLast;
    }
    
    @Override
    public double offYLast() {
        return this.offsetYLast;
    }
    
    @Override
    public double offZLast() {
        return this.offsetZLast;
    }
    
    @Override
    public double rotXLast() {
        return this.rotXLast;
    }
    
    @Override
    public double rotYLast() {
        return this.rotYLast;
    }
    
    @Override
    public double rotZLast() {
        return this.rotZLast;
    }
    
    @Override
    public void tick() {
        this.rotXLast = this.rotX;
        this.rotYLast = this.rotY;
        this.rotZLast = this.rotZ;
        this.offsetXLast = this.offsetX;
        this.offsetYLast = this.offsetY;
        this.offsetZLast = this.offsetZ;
    }
    
    @Override
    public IVecOrigin getParent() {
        return null;
    }
}
