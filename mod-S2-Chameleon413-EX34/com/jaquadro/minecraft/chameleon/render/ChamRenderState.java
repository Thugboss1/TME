// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.render;

import net.minecraft.util.EnumFacing;

public class ChamRenderState
{
    public static final int ROTATE0 = 0;
    public static final int ROTATE90 = 1;
    public static final int ROTATE180 = 2;
    public static final int ROTATE270 = 3;
    public static final int[][] ROTATION_BY_FACE_FACE;
    public static final int[][] FACE_BY_FACE_ROTATION;
    public double renderMinX;
    public double renderMinY;
    public double renderMinZ;
    public double renderMaxX;
    public double renderMaxY;
    public double renderMaxZ;
    public double renderOffsetX;
    public double renderOffsetY;
    public double renderOffsetZ;
    public boolean autoFlipTexture;
    public boolean flipTexture;
    public boolean renderFromInside;
    public boolean enableAO;
    public int rotateTransform;
    public float shiftU;
    public float shiftV;
    public final int[] uvRotate;
    public float colorMultYNeg;
    public float colorMultYPos;
    public float colorMultZNeg;
    public float colorMultZPos;
    public float colorMultXNeg;
    public float colorMultXPos;
    public int brightness;
    public int brightnessTopLeft;
    public int brightnessBottomLeft;
    public int brightnessBottomRight;
    public int brightnessTopRight;
    public final float[] normal;
    public final float[] color;
    public final float[] colorTopLeft;
    public final float[] colorBottomLeft;
    public final float[] colorBottomRight;
    public final float[] colorTopRight;
    private final double[] scratchIn;
    private final double[] scratchOut;
    
    public ChamRenderState() {
        this.uvRotate = new int[6];
        this.normal = new float[3];
        this.color = new float[3];
        this.colorTopLeft = new float[3];
        this.colorBottomLeft = new float[3];
        this.colorBottomRight = new float[3];
        this.colorTopRight = new float[3];
        this.scratchIn = new double[3];
        this.scratchOut = new double[3];
        this.resetColorMult();
    }
    
    public void setRenderBounds(final double xMin, final double yMin, final double zMin, final double xMax, final double yMax, final double zMax) {
        this.renderMinX = xMin;
        this.renderMinY = yMin;
        this.renderMinZ = zMin;
        this.renderMaxX = xMax;
        this.renderMaxY = yMax;
        this.renderMaxZ = zMax;
        if (this.rotateTransform != 0) {
            this.transformRenderBound(this.rotateTransform);
        }
    }
    
    public void setRenderOffset(final double xOffset, final double yOffset, final double zOffset) {
        this.renderOffsetX = xOffset;
        this.renderOffsetY = yOffset;
        this.renderOffsetZ = zOffset;
        if (this.rotateTransform != 0) {
            this.transformRenderOffset(this.rotateTransform);
        }
    }
    
    public void clearRenderOffset() {
        this.renderOffsetX = 0.0;
        this.renderOffsetY = 0.0;
        this.renderOffsetZ = 0.0;
    }
    
    public void setColorMult(final float yPos, final float z, final float x, final float yNeg) {
        this.colorMultYNeg = yNeg;
        this.colorMultYPos = yPos;
        this.colorMultZNeg = z;
        this.colorMultZPos = z;
        this.colorMultXNeg = x;
        this.colorMultXPos = x;
    }
    
    public void resetColorMult() {
        this.colorMultYNeg = 0.5f;
        this.colorMultYPos = 1.0f;
        this.colorMultZNeg = 0.8f;
        this.colorMultZPos = 0.8f;
        this.colorMultXNeg = 0.6f;
        this.colorMultXPos = 0.6f;
    }
    
    public float getColorMult(final EnumFacing side) {
        switch (side.func_176745_a()) {
            case 0: {
                return this.colorMultYNeg;
            }
            case 1: {
                return this.colorMultYPos;
            }
            case 2: {
                return this.colorMultZNeg;
            }
            case 3: {
                return this.colorMultZPos;
            }
            case 4: {
                return this.colorMultXNeg;
            }
            case 5: {
                return this.colorMultXPos;
            }
            default: {
                return 0.0f;
            }
        }
    }
    
    public void setTextureOffset(final float u, final float v) {
        this.shiftU = u;
        this.shiftV = v;
    }
    
    public void resetTextureOffset() {
        this.shiftU = 0.0f;
        this.shiftV = 0.0f;
    }
    
    public void setUVRotation(final int face, final int rotation) {
        this.uvRotate[face] = rotation;
    }
    
    public void clearUVRotation(final int face) {
        this.uvRotate[face] = 0;
    }
    
    public void setColor(final float r, final float g, final float b) {
        this.color[0] = r;
        this.color[1] = r;
        this.color[2] = r;
        this.colorTopLeft[0] = r;
        this.colorTopLeft[1] = g;
        this.colorTopLeft[2] = b;
        this.colorBottomLeft[0] = r;
        this.colorBottomLeft[1] = g;
        this.colorBottomLeft[2] = b;
        this.colorBottomRight[0] = r;
        this.colorBottomRight[1] = g;
        this.colorBottomRight[2] = b;
        this.colorTopRight[0] = r;
        this.colorTopRight[1] = g;
        this.colorTopRight[2] = b;
    }
    
    public void setColor(final float[] color) {
        this.setColor(color[0], color[1], color[2]);
    }
    
    public void scaleColor(final float[] color, final float scale) {
        for (int i = 0; i < color.length; ++i) {
            final int n = i;
            color[n] *= scale;
        }
    }
    
    public void setNormal(final float nx, final float ny, final float nz) {
        this.normal[0] = nx;
        this.normal[1] = ny;
        this.normal[2] = nz;
    }
    
    public void setNormal(final float[] normal) {
        this.setNormal(normal[0], normal[1], normal[2]);
    }
    
    public void setBrightness(final int brightness) {
        this.brightness = brightness;
    }
    
    public void setRotateTransform(final int faceFrom, final int faceTo) {
        this.rotateTransform = ChamRenderState.ROTATION_BY_FACE_FACE[faceFrom][faceTo];
        if (this.rotateTransform != 0) {
            this.transformRenderBound(this.rotateTransform);
            this.transformRenderOffset(this.rotateTransform);
        }
    }
    
    public void undoRotateTransform() {
        if (this.rotateTransform != 0) {
            this.transformRenderBound(4 - this.rotateTransform);
            this.transformRenderOffset(4 - this.rotateTransform);
        }
        this.clearRotateTransform();
    }
    
    public void clearRotateTransform() {
        this.rotateTransform = 0;
    }
    
    private void transformRenderBound(final int rotation) {
        this.scratchIn[0] = this.renderMinX;
        this.scratchIn[1] = this.renderMinY;
        this.scratchIn[2] = this.renderMinZ;
        this.transformCoord(this.scratchIn, this.scratchOut, this.rotateTransform);
        this.renderMinX = this.scratchOut[0];
        this.renderMinY = this.scratchOut[1];
        this.renderMinZ = this.scratchOut[2];
        this.scratchIn[0] = this.renderMaxX;
        this.scratchIn[1] = this.renderMaxY;
        this.scratchIn[2] = this.renderMaxZ;
        this.transformCoord(this.scratchIn, this.scratchOut, this.rotateTransform);
        this.renderMaxX = this.scratchOut[0];
        this.renderMaxY = this.scratchOut[1];
        this.renderMaxZ = this.scratchOut[2];
        if (this.renderMinX > this.renderMaxX) {
            final double temp = this.renderMinX;
            this.renderMinX = this.renderMaxX;
            this.renderMaxX = temp;
        }
        if (this.renderMinZ > this.renderMaxZ) {
            final double temp = this.renderMinZ;
            this.renderMinZ = this.renderMaxZ;
            this.renderMaxZ = temp;
        }
    }
    
    private void transformRenderOffset(final int rotation) {
        switch (rotation) {
            case 1: {
                final double scratch = this.renderOffsetX;
                this.renderOffsetX = -this.renderOffsetZ;
                this.renderOffsetZ = scratch;
                break;
            }
            case 2: {
                this.renderOffsetX = -this.renderOffsetX;
                this.renderOffsetZ = -this.renderOffsetZ;
                break;
            }
            case 3: {
                final double scratch = this.renderOffsetX;
                this.renderOffsetX = this.renderOffsetZ;
                this.renderOffsetZ = -scratch;
                break;
            }
        }
    }
    
    public void transformCoord(final double[] coordIn, final double[] coordOut, final int rotation) {
        coordOut[1] = coordIn[1];
        switch (rotation) {
            case 1: {
                coordOut[0] = 1.0 - coordIn[2];
                coordOut[2] = coordIn[0];
                break;
            }
            case 2: {
                coordOut[0] = 1.0 - coordIn[0];
                coordOut[2] = 1.0 - coordIn[2];
                break;
            }
            case 3: {
                coordOut[0] = coordIn[2];
                coordOut[2] = 1.0 - coordIn[0];
                break;
            }
            default: {
                coordOut[0] = coordIn[0];
                coordOut[2] = coordIn[2];
                break;
            }
        }
    }
    
    static {
        ROTATION_BY_FACE_FACE = new int[][] { { 0, 0, 0, 0, 0, 0 }, { 0, 0, 0, 0, 0, 0 }, { 0, 0, 0, 2, 3, 1 }, { 0, 0, 2, 0, 1, 3 }, { 0, 0, 1, 3, 0, 2 }, { 0, 0, 3, 1, 2, 0 } };
        FACE_BY_FACE_ROTATION = new int[][] { { 0, 0, 0, 0 }, { 1, 1, 1, 1 }, { 2, 5, 3, 4 }, { 3, 4, 2, 5 }, { 4, 2, 5, 3 }, { 5, 3, 4, 2 } };
    }
}
