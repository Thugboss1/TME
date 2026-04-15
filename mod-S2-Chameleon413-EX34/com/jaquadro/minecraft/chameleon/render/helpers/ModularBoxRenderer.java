// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.render.helpers;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.jaquadro.minecraft.chameleon.render.ChamRender;

public class ModularBoxRenderer
{
    public static final int CONNECT_YNEG = 1;
    public static final int CONNECT_YPOS = 2;
    public static final int CONNECT_ZNEG = 4;
    public static final int CONNECT_ZPOS = 8;
    public static final int CONNECT_XNEG = 16;
    public static final int CONNECT_XPOS = 32;
    public static final int CONNECT_YNEG_ZNEG = 64;
    public static final int CONNECT_YNEG_ZPOS = 128;
    public static final int CONNECT_YNEG_XNEG = 256;
    public static final int CONNECT_YNEG_XPOS = 512;
    public static final int CONNECT_YPOS_ZNEG = 1024;
    public static final int CONNECT_YPOS_ZPOS = 2048;
    public static final int CONNECT_YPOS_XNEG = 4096;
    public static final int CONNECT_YPOS_XPOS = 8192;
    public static final int CONNECT_ZNEG_XNEG = 16384;
    public static final int CONNECT_ZNEG_XPOS = 32768;
    public static final int CONNECT_ZPOS_XNEG = 65536;
    public static final int CONNECT_ZPOS_XPOS = 131072;
    public static final int CUT_YNEG = 1;
    public static final int CUT_YPOS = 2;
    public static final int CUT_ZNEG = 4;
    public static final int CUT_ZPOS = 8;
    public static final int CUT_XNEG = 16;
    public static final int CUT_XPOS = 32;
    public static final int CUT_ALL = 63;
    private static final int TEST_YNEG_ZNEG = 5;
    private static final int TEST_YNEG_ZPOS = 9;
    private static final int TEST_YNEG_XNEG = 17;
    private static final int TEST_YNEG_XPOS = 33;
    private static final int TEST_YPOS_ZNEG = 6;
    private static final int TEST_YPOS_ZPOS = 10;
    private static final int TEST_YPOS_XNEG = 18;
    private static final int TEST_YPOS_XPOS = 34;
    private static final int TEST_ZNEG_XNEG = 20;
    private static final int TEST_ZNEG_XPOS = 36;
    private static final int TEST_ZPOS_XNEG = 24;
    private static final int TEST_ZPOS_XPOS = 40;
    private static final int TEST_YNEG_ZNEG_XNEG = 21;
    private static final int TEST_YNEG_ZNEG_XPOS = 37;
    private static final int TEST_YNEG_ZPOS_XNEG = 25;
    private static final int TEST_YNEG_ZPOS_XPOS = 41;
    private static final int TEST_YPOS_ZNEG_XNEG = 22;
    private static final int TEST_YPOS_ZNEG_XPOS = 38;
    private static final int TEST_YPOS_ZPOS_XNEG = 26;
    private static final int TEST_YPOS_ZPOS_XPOS = 42;
    private static final int PLANE_YNEG = 961;
    private static final int PLANE_YPOS = 15362;
    public static final float[] COLOR_WHITE;
    public static final int[] sideCut;
    private ChamRender renderHelper;
    private double unit;
    private float[][] exteriorColor;
    private float[][] interiorColor;
    private float[][] cutColor;
    private TextureAtlasSprite[] exteriorIcon;
    private TextureAtlasSprite[] interiorIcon;
    private TextureAtlasSprite[] cutIcon;
    public boolean flipOpposite;
    
    public ModularBoxRenderer(final ChamRender renderer) {
        this.unit = 0.0625;
        this.exteriorColor = new float[6][3];
        this.interiorColor = new float[6][3];
        this.cutColor = new float[6][3];
        this.exteriorIcon = new TextureAtlasSprite[6];
        this.interiorIcon = new TextureAtlasSprite[6];
        this.cutIcon = new TextureAtlasSprite[6];
        this.renderHelper = renderer;
    }
    
    private void copyFrom(final float[] target, final float[] source) {
        target[0] = source[0];
        target[1] = source[1];
        target[2] = source[2];
    }
    
    private void copyFrom(final float[] target, final float r, final float g, final float b) {
        target[0] = r;
        target[1] = g;
        target[2] = b;
    }
    
    public void setColor(final float[] color) {
        this.setExteriorColor(color);
        this.setInteriorColor(color);
        this.setCutColor(color);
    }
    
    public void setScaledColor(final float[] color, final float scale) {
        this.setScaledExteriorColor(color, scale);
        this.setScaledInteriorColor(color, scale);
        this.setScaledCutColor(color, scale);
    }
    
    public void setExteriorColor(final float[] color) {
        for (int i = 0; i < 6; ++i) {
            this.copyFrom(this.exteriorColor[i], color);
        }
    }
    
    public void setExteriorColor(final float[] color, final int side) {
        this.copyFrom(this.exteriorColor[side], color);
    }
    
    public void setScaledExteriorColor(final float[] color, final float scale) {
        for (int i = 0; i < 6; ++i) {
            this.copyFrom(this.exteriorColor[i], color[0] * scale, color[1] * scale, color[2] * scale);
        }
    }
    
    public void setScaledExteriorColor(final float[] color, final float scale, final int side) {
        this.copyFrom(this.exteriorColor[side], color[0] * scale, color[1] * scale, color[2] * scale);
    }
    
    public void setInteriorColor(final float[] color) {
        for (int i = 0; i < 6; ++i) {
            this.copyFrom(this.interiorColor[i], color);
        }
    }
    
    public void setInteriorColor(final float[] color, int side) {
        side = ((side % 2 == 0) ? (side + 1) : (side - 1));
        this.copyFrom(this.interiorColor[side], color);
    }
    
    public void setScaledInteriorColor(final float[] color, final float scale) {
        for (int i = 0; i < 6; ++i) {
            this.copyFrom(this.interiorColor[i], color[0] * scale, color[1] * scale, color[2] * scale);
        }
    }
    
    public void setCutColor(final float[] color) {
        for (int i = 0; i < 6; ++i) {
            this.copyFrom(this.cutColor[i], color);
        }
    }
    
    public void setCutColor(final float[] color, final int side) {
        this.copyFrom(this.cutColor[side], color);
    }
    
    public void setScaledCutColor(final float[] color, final float scale) {
        for (int i = 0; i < 6; ++i) {
            this.copyFrom(this.cutColor[i], color[0] * scale, color[1] * scale, color[2] * scale);
        }
    }
    
    public void setIcon(final TextureAtlasSprite icon) {
        this.setExteriorIcon(icon);
        this.setInteriorIcon(icon);
        this.setCutIcon(icon);
    }
    
    public void setIcon(final TextureAtlasSprite icon, final int side) {
        this.setExteriorIcon(icon, side);
        this.setInteriorIcon(icon, side);
        this.setCutIcon(icon, side);
    }
    
    public void setExteriorIcon(final TextureAtlasSprite icon) {
        for (int i = 0; i < 6; ++i) {
            this.exteriorIcon[i] = icon;
        }
    }
    
    public void setExteriorIcon(final TextureAtlasSprite icon, final int side) {
        this.exteriorIcon[side] = icon;
    }
    
    public void setInteriorIcon(final TextureAtlasSprite icon) {
        for (int i = 0; i < 6; ++i) {
            this.interiorIcon[i] = icon;
        }
    }
    
    public void setInteriorIcon(final TextureAtlasSprite icon, int side) {
        side = ((side % 2 == 0) ? (side + 1) : (side - 1));
        this.interiorIcon[side] = icon;
    }
    
    public void setCutIcon(final TextureAtlasSprite icon) {
        for (int i = 0; i < 6; ++i) {
            this.cutIcon[i] = icon;
        }
    }
    
    public void setCutIcon(final TextureAtlasSprite icon, final int side) {
        this.cutIcon[side] = icon;
    }
    
    public void setUnit(final double unit) {
        this.unit = unit;
    }
    
    public void renderOctant(final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos, final double xOff, final double yOff, final double zOff, final int connectedFlags, final int cutFlags) {
        final double xPos = xOff + 0.5;
        final double yPos = yOff + 0.5;
        final double zPos = zOff + 0.5;
        this.renderExterior(blockAccess, state, pos, xOff, yOff, zOff, xPos, yPos, zPos, connectedFlags, cutFlags);
        this.renderInterior(blockAccess, state, pos, xOff, yOff, zOff, xPos, yPos, zPos, connectedFlags, cutFlags);
    }
    
    public void renderBox(final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos, final double xNeg, final double yNeg, final double zNeg, final double xPos, final double yPos, final double zPos, final int connectedFlags, final int cutFlags) {
        this.renderExterior(blockAccess, state, pos, xNeg, yNeg, zNeg, xPos, yPos, zPos, connectedFlags, cutFlags);
        this.renderInterior(blockAccess, state, pos, xNeg, yNeg, zNeg, xPos, yPos, zPos, connectedFlags, cutFlags);
    }
    
    public void renderSolidBox(final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos, final double xNeg, final double yNeg, final double zNeg, final double xPos, final double yPos, final double zPos) {
        this.renderExterior(blockAccess, state, pos, xNeg, yNeg, zNeg, xPos, yPos, zPos, 0, 0);
    }
    
    public void renderExterior(final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos, final double xNeg, final double yNeg, final double zNeg, final double xPos, final double yPos, final double zPos, int connectedFlags, final int cutFlags) {
        if ((cutFlags & 0x1) != 0x0) {
            connectedFlags |= 0x1;
        }
        if ((cutFlags & 0x2) != 0x0) {
            connectedFlags |= 0x2;
        }
        if ((cutFlags & 0x4) != 0x0) {
            connectedFlags |= 0x4;
        }
        if ((cutFlags & 0x8) != 0x0) {
            connectedFlags |= 0x8;
        }
        if ((cutFlags & 0x10) != 0x0) {
            connectedFlags |= 0x10;
        }
        if ((cutFlags & 0x20) != 0x0) {
            connectedFlags |= 0x20;
        }
        this.renderHelper.setRenderBounds(xNeg, yNeg, zNeg, xPos, yPos, zPos);
        if ((connectedFlags & 0x1) == 0x0) {
            this.renderExteriorFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
        }
        if ((connectedFlags & 0x2) == 0x0) {
            this.renderExteriorFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
        }
        if ((connectedFlags & 0x4) == 0x0) {
            this.renderExteriorFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
        }
        if ((connectedFlags & 0x8) == 0x0) {
            this.renderExteriorFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
        }
        if ((connectedFlags & 0x10) == 0x0) {
            this.renderExteriorFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
        }
        if ((connectedFlags & 0x20) == 0x0) {
            this.renderExteriorFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
        }
        if (this.unit == 0.0) {
            return;
        }
        if ((cutFlags & 0x5) != 0x0) {
            this.renderHelper.setRenderBounds(xNeg + this.unit, yNeg, zNeg, xPos - this.unit, yNeg + this.unit, zNeg + this.unit);
            if ((cutFlags & 0x1) != 0x0 && (connectedFlags & 0x4) == 0x0) {
                this.renderCutFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
            }
            if ((cutFlags & 0x4) != 0x0 && (connectedFlags & 0x1) == 0x0) {
                this.renderCutFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x9) != 0x0) {
            this.renderHelper.setRenderBounds(xNeg + this.unit, yNeg, zPos - this.unit, xPos - this.unit, yNeg + this.unit, zPos);
            if ((cutFlags & 0x1) != 0x0 && (connectedFlags & 0x8) == 0x0) {
                this.renderCutFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
            }
            if ((cutFlags & 0x8) != 0x0 && (connectedFlags & 0x1) == 0x0) {
                this.renderCutFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x11) != 0x0) {
            this.renderHelper.setRenderBounds(xNeg, yNeg, zNeg + this.unit, xNeg + this.unit, yNeg + this.unit, zPos - this.unit);
            if ((cutFlags & 0x1) != 0x0 && (connectedFlags & 0x10) == 0x0) {
                this.renderCutFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
            }
            if ((cutFlags & 0x10) != 0x0 && (connectedFlags & 0x1) == 0x0) {
                this.renderCutFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x21) != 0x0) {
            this.renderHelper.setRenderBounds(xPos - this.unit, yNeg, zNeg + this.unit, xPos, yNeg + this.unit, zPos - this.unit);
            if ((cutFlags & 0x1) != 0x0 && (connectedFlags & 0x20) == 0x0) {
                this.renderCutFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
            }
            if ((cutFlags & 0x20) != 0x0 && (connectedFlags & 0x1) == 0x0) {
                this.renderCutFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x6) != 0x0) {
            this.renderHelper.setRenderBounds(xNeg + this.unit, yPos - this.unit, zNeg, xPos - this.unit, yPos, zNeg + this.unit);
            if ((cutFlags & 0x2) != 0x0 && (connectedFlags & 0x4) == 0x0) {
                this.renderCutFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
            }
            if ((cutFlags & 0x4) != 0x0 && (connectedFlags & 0x2) == 0x0) {
                this.renderCutFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0xA) != 0x0) {
            this.renderHelper.setRenderBounds(xNeg + this.unit, yPos - this.unit, zPos - this.unit, xPos - this.unit, yPos, zPos);
            if ((cutFlags & 0x2) != 0x0 && (connectedFlags & 0x8) == 0x0) {
                this.renderCutFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
            }
            if ((cutFlags & 0x8) != 0x0 && (connectedFlags & 0x2) == 0x0) {
                this.renderCutFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x12) != 0x0) {
            this.renderHelper.setRenderBounds(xNeg, yPos - this.unit, zNeg + this.unit, xNeg + this.unit, yPos, zPos - this.unit);
            if ((cutFlags & 0x2) != 0x0 && (connectedFlags & 0x10) == 0x0) {
                this.renderCutFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
            }
            if ((cutFlags & 0x10) != 0x0 && (connectedFlags & 0x2) == 0x0) {
                this.renderCutFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x22) != 0x0) {
            this.renderHelper.setRenderBounds(xPos - this.unit, yPos - this.unit, zNeg + this.unit, xPos, yPos, zPos - this.unit);
            if ((cutFlags & 0x2) != 0x0 && (connectedFlags & 0x20) == 0x0) {
                this.renderCutFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
            }
            if ((cutFlags & 0x20) != 0x0 && (connectedFlags & 0x2) == 0x0) {
                this.renderCutFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x14) != 0x0) {
            this.renderHelper.setRenderBounds(xNeg, yNeg + this.unit, zNeg, xNeg + this.unit, yPos - this.unit, zNeg + this.unit);
            if ((cutFlags & 0x4) != 0x0 && (connectedFlags & 0x10) == 0x0) {
                this.renderCutFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
            }
            if ((cutFlags & 0x10) != 0x0 && (connectedFlags & 0x4) == 0x0) {
                this.renderCutFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x24) != 0x0) {
            this.renderHelper.setRenderBounds(xPos - this.unit, yNeg + this.unit, zNeg, xPos, yPos - this.unit, zNeg + this.unit);
            if ((cutFlags & 0x4) != 0x0 && (connectedFlags & 0x20) == 0x0) {
                this.renderCutFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
            }
            if ((cutFlags & 0x20) != 0x0 && (connectedFlags & 0x4) == 0x0) {
                this.renderCutFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x18) != 0x0) {
            this.renderHelper.setRenderBounds(xNeg, yNeg + this.unit, zPos - this.unit, xNeg + this.unit, yPos - this.unit, zPos);
            if ((cutFlags & 0x8) != 0x0 && (connectedFlags & 0x10) == 0x0) {
                this.renderCutFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
            }
            if ((cutFlags & 0x10) != 0x0 && (connectedFlags & 0x8) == 0x0) {
                this.renderCutFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x28) != 0x0) {
            this.renderHelper.setRenderBounds(xPos - this.unit, yNeg + this.unit, zPos - this.unit, xPos, yPos - this.unit, zPos);
            if ((cutFlags & 0x8) != 0x0 && (connectedFlags & 0x20) == 0x0) {
                this.renderCutFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
            }
            if ((cutFlags & 0x20) != 0x0 && (connectedFlags & 0x8) == 0x0) {
                this.renderCutFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x15) != 0x0) {
            this.renderHelper.setRenderBounds(xNeg, yNeg, zNeg, xNeg + this.unit, yNeg + this.unit, zNeg + this.unit);
            if ((cutFlags & 0x1) != 0x0 && (connectedFlags | 0x4 | 0x10 | 0x4000) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
            }
            if ((cutFlags & 0x4) != 0x0 && (connectedFlags | 0x1 | 0x10 | 0x100) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
            }
            if ((cutFlags & 0x10) != 0x0 && (connectedFlags | 0x1 | 0x4 | 0x40) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x25) != 0x0) {
            this.renderHelper.setRenderBounds(xPos - this.unit, yNeg, zNeg, xPos, yNeg + this.unit, zNeg + this.unit);
            if ((cutFlags & 0x1) != 0x0 && (connectedFlags | 0x4 | 0x20 | 0x8000) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
            }
            if ((cutFlags & 0x4) != 0x0 && (connectedFlags | 0x1 | 0x20 | 0x200) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
            }
            if ((cutFlags & 0x20) != 0x0 && (connectedFlags | 0x1 | 0x4 | 0x40) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x19) != 0x0) {
            this.renderHelper.setRenderBounds(xNeg, yNeg, zPos - this.unit, xNeg + this.unit, yNeg + this.unit, zPos);
            if ((cutFlags & 0x1) != 0x0 && (connectedFlags | 0x8 | 0x10 | 0x10000) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
            }
            if ((cutFlags & 0x8) != 0x0 && (connectedFlags | 0x1 | 0x10 | 0x100) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
            }
            if ((cutFlags & 0x10) != 0x0 && (connectedFlags | 0x1 | 0x8 | 0x80) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x29) != 0x0) {
            this.renderHelper.setRenderBounds(xPos - this.unit, yNeg, zPos - this.unit, xPos, yNeg + this.unit, zPos);
            if ((cutFlags & 0x1) != 0x0 && (connectedFlags | 0x8 | 0x20 | 0x20000) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
            }
            if ((cutFlags & 0x8) != 0x0 && (connectedFlags | 0x1 | 0x20 | 0x200) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
            }
            if ((cutFlags & 0x20) != 0x0 && (connectedFlags | 0x1 | 0x8 | 0x80) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x16) != 0x0) {
            this.renderHelper.setRenderBounds(xNeg, yPos - this.unit, zNeg, xNeg + this.unit, yPos, zNeg + this.unit);
            if ((cutFlags & 0x2) != 0x0 && (connectedFlags | 0x4 | 0x10 | 0x4000) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
            }
            if ((cutFlags & 0x4) != 0x0 && (connectedFlags | 0x2 | 0x10 | 0x1000) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
            }
            if ((cutFlags & 0x10) != 0x0 && (connectedFlags | 0x2 | 0x4 | 0x400) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x26) != 0x0) {
            this.renderHelper.setRenderBounds(xPos - this.unit, yPos - this.unit, zNeg, xPos, yPos, zNeg + this.unit);
            if ((cutFlags & 0x2) != 0x0 && (connectedFlags | 0x4 | 0x20 | 0x8000) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
            }
            if ((cutFlags & 0x4) != 0x0 && (connectedFlags | 0x2 | 0x20 | 0x2000) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
            }
            if ((cutFlags & 0x20) != 0x0 && (connectedFlags | 0x2 | 0x4 | 0x400) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x1A) != 0x0) {
            this.renderHelper.setRenderBounds(xNeg, yPos - this.unit, zPos - this.unit, xNeg + this.unit, yPos, zPos);
            if ((cutFlags & 0x2) != 0x0 && (connectedFlags | 0x8 | 0x10 | 0x10000) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
            }
            if ((cutFlags & 0x8) != 0x0 && (connectedFlags | 0x2 | 0x10 | 0x1000) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
            }
            if ((cutFlags & 0x10) != 0x0 && (connectedFlags | 0x2 | 0x8 | 0x800) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
            }
        }
        if ((cutFlags & 0x2A) != 0x0) {
            this.renderHelper.setRenderBounds(xPos - this.unit, yPos - this.unit, zPos - this.unit, xPos, yPos, zPos);
            if ((cutFlags & 0x2) != 0x0 && (connectedFlags | 0x8 | 0x20 | 0x20000) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
            }
            if ((cutFlags & 0x8) != 0x0 && (connectedFlags | 0x2 | 0x20 | 0x2000) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
            }
            if ((cutFlags & 0x20) != 0x0 && (connectedFlags | 0x2 | 0x8 | 0x800) != connectedFlags) {
                this.renderCutFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
            }
        }
    }
    
    public void renderInterior(final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos, final double xNeg, final double yNeg, final double zNeg, final double xPos, final double yPos, final double zPos, int connectedFlags, final int cutFlags) {
        if ((cutFlags & 0x1) != 0x0) {
            connectedFlags |= 0x3C1;
        }
        if ((cutFlags & 0x2) != 0x0) {
            connectedFlags |= 0x3C02;
        }
        if ((cutFlags & 0x4) != 0x0) {
            connectedFlags |= 0x4;
        }
        if ((cutFlags & 0x8) != 0x0) {
            connectedFlags |= 0x8;
        }
        if ((cutFlags & 0x10) != 0x0) {
            connectedFlags |= 0x10;
        }
        if ((cutFlags & 0x20) != 0x0) {
            connectedFlags |= 0x20;
        }
        this.renderHelper.setRenderBounds(xNeg + this.unit, yNeg + this.unit, zNeg + this.unit, xPos - this.unit, yPos - this.unit, zPos - this.unit);
        if ((connectedFlags & 0x1) == 0x0) {
            this.renderHelper.setRenderBounds(xNeg + this.unit, yNeg, zNeg + this.unit, xPos - this.unit, yNeg + this.unit, zPos - this.unit);
            this.renderInteriorFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
        }
        if ((connectedFlags & 0x2) == 0x0) {
            this.renderHelper.setRenderBounds(xNeg + this.unit, yPos - this.unit, zNeg + this.unit, xPos - this.unit, yPos, zPos - this.unit);
            this.renderInteriorFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
        }
        if ((connectedFlags & 0x4) == 0x0) {
            this.renderHelper.setRenderBounds(xNeg + this.unit, yNeg + this.unit, zNeg, xPos - this.unit, yPos - this.unit, zNeg + this.unit);
            this.renderInteriorFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
        }
        if ((connectedFlags & 0x8) == 0x0) {
            this.renderHelper.setRenderBounds(xNeg + this.unit, yNeg + this.unit, zPos - this.unit, xPos - this.unit, yPos - this.unit, zPos);
            this.renderInteriorFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
        }
        if ((connectedFlags & 0x10) == 0x0) {
            this.renderHelper.setRenderBounds(xNeg, yNeg + this.unit, zNeg + this.unit, xNeg + this.unit, yPos - this.unit, zPos - this.unit);
            this.renderInteriorFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
        }
        if ((connectedFlags & 0x20) == 0x0) {
            this.renderHelper.setRenderBounds(xPos - this.unit, yNeg + this.unit, zNeg + this.unit, xPos, yPos - this.unit, zPos - this.unit);
            this.renderInteriorFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
        }
        if (this.unit == 0.0) {
            return;
        }
        if ((connectedFlags & 0x5) != 0x0 && (connectedFlags | 0x1 | 0x4 | 0x40) != connectedFlags) {
            this.renderHelper.setRenderBounds(xNeg + this.unit, yNeg, zNeg, xPos - this.unit, yNeg + this.unit, zNeg + this.unit);
            if ((connectedFlags & 0x1) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
            }
            if ((connectedFlags & 0x4) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x9) != 0x0 && (connectedFlags | 0x1 | 0x8 | 0x80) != connectedFlags) {
            this.renderHelper.setRenderBounds(xNeg + this.unit, yNeg, zPos - this.unit, xPos - this.unit, yNeg + this.unit, zPos);
            if ((connectedFlags & 0x1) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
            }
            if ((connectedFlags & 0x8) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x11) != 0x0 && (connectedFlags | 0x1 | 0x10 | 0x100) != connectedFlags) {
            this.renderHelper.setRenderBounds(xNeg, yNeg, zNeg + this.unit, xNeg + this.unit, yNeg + this.unit, zPos - this.unit);
            if ((connectedFlags & 0x1) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
            }
            if ((connectedFlags & 0x10) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x21) != 0x0 && (connectedFlags | 0x1 | 0x20 | 0x200) != connectedFlags) {
            this.renderHelper.setRenderBounds(xPos - this.unit, yNeg, zNeg + this.unit, xPos, yNeg + this.unit, zPos - this.unit);
            if ((connectedFlags & 0x1) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
            }
            if ((connectedFlags & 0x20) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x6) != 0x0 && (connectedFlags | 0x2 | 0x4 | 0x400) != connectedFlags) {
            this.renderHelper.setRenderBounds(xNeg + this.unit, yPos - this.unit, zNeg, xPos - this.unit, yPos, zNeg + this.unit);
            if ((connectedFlags & 0x2) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
            }
            if ((connectedFlags & 0x4) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0xA) != 0x0 && (connectedFlags | 0x2 | 0x8 | 0x800) != connectedFlags) {
            this.renderHelper.setRenderBounds(xNeg + this.unit, yPos - this.unit, zPos - this.unit, xPos - this.unit, yPos, zPos);
            if ((connectedFlags & 0x2) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
            }
            if ((connectedFlags & 0x8) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x12) != 0x0 && (connectedFlags | 0x2 | 0x10 | 0x1000) != connectedFlags) {
            this.renderHelper.setRenderBounds(xNeg, yPos - this.unit, zNeg + this.unit, xNeg + this.unit, yPos, zPos - this.unit);
            if ((connectedFlags & 0x2) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
            }
            if ((connectedFlags & 0x10) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x22) != 0x0 && (connectedFlags | 0x2 | 0x20 | 0x2000) != connectedFlags) {
            this.renderHelper.setRenderBounds(xPos - this.unit, yPos - this.unit, zNeg + this.unit, xPos, yPos, zPos - this.unit);
            if ((connectedFlags & 0x2) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
            }
            if ((connectedFlags & 0x20) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x14) != 0x0 && (connectedFlags | 0x4 | 0x10 | 0x4000) != connectedFlags) {
            this.renderHelper.setRenderBounds(xNeg, yNeg + this.unit, zNeg, xNeg + this.unit, yPos - this.unit, zNeg + this.unit);
            if ((connectedFlags & 0x4) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
            }
            if ((connectedFlags & 0x10) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x24) != 0x0 && (connectedFlags | 0x4 | 0x20 | 0x8000) != connectedFlags) {
            this.renderHelper.setRenderBounds(xPos - this.unit, yNeg + this.unit, zNeg, xPos, yPos - this.unit, zNeg + this.unit);
            if ((connectedFlags & 0x4) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
            }
            if ((connectedFlags & 0x20) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x18) != 0x0 && (connectedFlags | 0x8 | 0x10 | 0x10000) != connectedFlags) {
            this.renderHelper.setRenderBounds(xNeg, yNeg + this.unit, zPos - this.unit, xNeg + this.unit, yPos - this.unit, zPos);
            if ((connectedFlags & 0x8) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
            }
            if ((connectedFlags & 0x10) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x28) != 0x0 && (connectedFlags | 0x8 | 0x20 | 0x20000) != connectedFlags) {
            this.renderHelper.setRenderBounds(xPos - this.unit, yNeg + this.unit, zPos - this.unit, xPos, yPos - this.unit, zPos);
            if ((connectedFlags & 0x8) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
            }
            if ((connectedFlags & 0x20) != 0x0) {
                this.renderInteriorFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x15) != 0x0 && (connectedFlags | 0x1 | 0x4 | 0x10 | 0x40 | 0x100 | 0x4000) != connectedFlags) {
            this.renderHelper.setRenderBounds(xNeg, yNeg, zNeg, xNeg + this.unit, yNeg + this.unit, zNeg + this.unit);
            if ((connectedFlags | 0x1 | 0x4) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
            }
            if ((connectedFlags | 0x1 | 0x10) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
            }
            if ((connectedFlags | 0x4 | 0x10) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x25) != 0x0 && (connectedFlags | 0x1 | 0x4 | 0x20 | 0x40 | 0x200 | 0x8000) != connectedFlags) {
            this.renderHelper.setRenderBounds(xPos - this.unit, yNeg, zNeg, xPos, yNeg + this.unit, zNeg + this.unit);
            if ((connectedFlags | 0x1 | 0x4) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
            }
            if ((connectedFlags | 0x1 | 0x20) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
            }
            if ((connectedFlags | 0x4 | 0x20) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x19) != 0x0 && (connectedFlags | 0x1 | 0x8 | 0x10 | 0x80 | 0x100 | 0x10000) != connectedFlags) {
            this.renderHelper.setRenderBounds(xNeg, yNeg, zPos - this.unit, xNeg + this.unit, yNeg + this.unit, zPos);
            if ((connectedFlags | 0x1 | 0x8) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
            }
            if ((connectedFlags | 0x1 | 0x10) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
            }
            if ((connectedFlags | 0x8 | 0x10) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x29) != 0x0 && (connectedFlags | 0x1 | 0x8 | 0x20 | 0x80 | 0x200 | 0x20000) != connectedFlags) {
            this.renderHelper.setRenderBounds(xPos - this.unit, yNeg, zPos - this.unit, xPos, yNeg + this.unit, zPos);
            if ((connectedFlags | 0x1 | 0x8) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
            }
            if ((connectedFlags | 0x1 | 0x20) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
            }
            if ((connectedFlags | 0x8 | 0x20) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_YPOS, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x16) != 0x0 && (connectedFlags | 0x2 | 0x4 | 0x10 | 0x400 | 0x1000 | 0x4000) != connectedFlags) {
            this.renderHelper.setRenderBounds(xNeg, yPos - this.unit, zNeg, xNeg + this.unit, yPos, zNeg + this.unit);
            if ((connectedFlags | 0x2 | 0x4) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
            }
            if ((connectedFlags | 0x2 | 0x10) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
            }
            if ((connectedFlags | 0x4 | 0x10) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x26) != 0x0 && (connectedFlags | 0x2 | 0x4 | 0x20 | 0x400 | 0x2000 | 0x8000) != connectedFlags) {
            this.renderHelper.setRenderBounds(xPos - this.unit, yPos - this.unit, zNeg, xPos, yPos, zNeg + this.unit);
            if ((connectedFlags | 0x2 | 0x4) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
            }
            if ((connectedFlags | 0x2 | 0x20) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_ZPOS, blockAccess, state, pos);
            }
            if ((connectedFlags | 0x4 | 0x20) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x1A) != 0x0 && (connectedFlags | 0x2 | 0x8 | 0x10 | 0x800 | 0x1000 | 0x10000) != connectedFlags) {
            this.renderHelper.setRenderBounds(xNeg, yPos - this.unit, zPos - this.unit, xNeg + this.unit, yPos, zPos);
            if ((connectedFlags | 0x2 | 0x8) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_XPOS, blockAccess, state, pos);
            }
            if ((connectedFlags | 0x2 | 0x10) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
            }
            if ((connectedFlags | 0x8 | 0x10) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
            }
        }
        if ((connectedFlags & 0x2A) != 0x0 && (connectedFlags | 0x2 | 0x8 | 0x20 | 0x800 | 0x2000 | 0x20000) != connectedFlags) {
            this.renderHelper.setRenderBounds(xPos - this.unit, yPos - this.unit, zPos - this.unit, xPos, yPos, zPos);
            if ((connectedFlags | 0x2 | 0x8) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_XNEG, blockAccess, state, pos);
            }
            if ((connectedFlags | 0x2 | 0x20) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_ZNEG, blockAccess, state, pos);
            }
            if ((connectedFlags | 0x8 | 0x20) == connectedFlags) {
                this.renderInteriorFace(ChamRender.FACE_YNEG, blockAccess, state, pos);
            }
        }
    }
    
    private void renderFace(final EnumFacing face, final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos, final TextureAtlasSprite icon, final float r, final float g, final float b) {
        switch (face.func_176745_a()) {
            case 0:
            case 1:
            case 3:
            case 4: {
                this.renderHelper.renderFace(face, blockAccess, state, pos, icon, r, g, b);
                break;
            }
            case 2:
            case 5: {
                this.renderHelper.state.flipTexture = this.flipOpposite;
                this.renderHelper.renderFace(face, blockAccess, state, pos, icon, r, g, b);
                this.renderHelper.state.flipTexture = false;
                break;
            }
        }
    }
    
    private void renderExteriorFace(final EnumFacing face, final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos) {
        final int index = face.func_176745_a();
        this.renderFace(face, blockAccess, state, pos, this.exteriorIcon[index], this.exteriorColor[index][0], this.exteriorColor[index][1], this.exteriorColor[index][2]);
    }
    
    private void renderInteriorFace(final EnumFacing face, final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos) {
        final int index = face.func_176745_a();
        final TextureAtlasSprite icon = this.interiorIcon[index];
        final float r = this.interiorColor[index][0];
        final float g = this.interiorColor[index][1];
        final float b = this.interiorColor[index][2];
        this.renderFace(face, blockAccess, state, pos, icon, r, g, b);
    }
    
    private void renderCutFace(final EnumFacing face, final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos) {
        final int index = face.func_176745_a();
        this.renderFace(face, blockAccess, state, pos, this.cutIcon[index], this.cutColor[index][0], this.cutColor[index][1], this.cutColor[index][2]);
    }
    
    static {
        COLOR_WHITE = new float[] { 1.0f, 1.0f, 1.0f };
        sideCut = new int[] { 1, 2, 4, 8, 16, 32 };
    }
}
