// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.renderers;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.tileentities.Screen;

public class RotationOffset
{
    public float leftTop;
    public float leftBottom;
    public float rightTop;
    public float rightBottom;
    public int thickness;
    public int rotateHor;
    public int rotateVert;
    
    public RotationOffset() {
        this.leftTop = 0.0f;
        this.leftBottom = 0.0f;
        this.rightTop = 0.0f;
        this.rightBottom = 0.0f;
    }
    
    public RotationOffset(final int thickness, final int rotateHor, final int rotateVert) {
        this.thickness = thickness;
        this.rotateHor = rotateHor;
        this.rotateVert = rotateVert;
        if (rotateVert == 0) {
            if (rotateHor < 0) {
                this.leftTop -= rotateHor / 4.0f * 16.0f;
                this.leftBottom -= rotateHor / 4.0f * 16.0f;
            }
            else {
                this.rightTop += rotateHor / 4.0f * 16.0f;
                this.rightBottom += rotateHor / 4.0f * 16.0f;
            }
        }
        else if (rotateHor < 0) {
            this.leftTop -= rotateHor / 4.0f * 16.0f / 2.0f;
            this.leftBottom -= rotateHor / 4.0f * 16.0f / 2.0f;
        }
        else {
            this.rightTop += rotateHor / 4.0f * 16.0f / 2.0f;
            this.rightBottom += rotateHor / 4.0f * 16.0f / 2.0f;
        }
        if (rotateHor == 0) {
            if (rotateVert < 0) {
                this.leftTop -= rotateVert / 4.0f * 16.0f;
                this.rightTop -= rotateVert / 4.0f * 16.0f;
            }
            else {
                this.leftBottom += rotateVert / 4.0f * 16.0f;
                this.rightBottom += rotateVert / 4.0f * 16.0f;
            }
        }
        else if (rotateVert < 0) {
            this.leftTop -= rotateVert / 4.0f * 16.0f / 2.0f;
            this.rightTop -= rotateVert / 4.0f * 16.0f / 2.0f;
        }
        else {
            this.leftBottom += rotateVert / 4.0f * 16.0f / 2.0f;
            this.rightBottom += rotateVert / 4.0f * 16.0f / 2.0f;
        }
        this.leftTop = 32.0f - (32.0f - this.leftTop) / 32.0f * thickness;
        this.leftBottom = 32.0f - (32.0f - this.leftBottom) / 32.0f * thickness;
        this.rightTop = 32.0f - (32.0f - this.rightTop) / 32.0f * thickness;
        this.rightBottom = 32.0f - (32.0f - this.rightBottom) / 32.0f * thickness;
    }
    
    private void updateOffset(final RotationOffset offset, final float length, final int pos, final int state) {
        offset.leftTop += length * (pos + (state >> 3 & 0x1));
        offset.rightTop += length * (pos + (state >> 2 & 0x1));
        offset.leftBottom += length * (pos + (state >> 1 & 0x1));
        offset.rightBottom += length * (pos + (state & 0x1));
    }
    
    public RotationOffset addOffset(final Screen screen, final BlockPos pos, final EnumFacing facing, final EnumFacing rotation) {
        if (this.rotateHor == 0 && this.rotateVert == 0) {
            return this;
        }
        final RotationOffset offset = new RotationOffset();
        final float lengthX = (this.leftTop - this.rightTop) / (screen.maxX - screen.minX + 1);
        final float lengthYX = (this.leftTop - this.leftBottom) / (screen.maxX - screen.minX + 1);
        final float lengthY = (this.leftTop - this.leftBottom) / (screen.maxY - screen.minY + 1);
        final float lengthZ = (this.leftTop - this.rightTop) / (screen.maxZ - screen.minZ + 1);
        final float lengthYZ = (this.leftTop - this.leftBottom) / (screen.maxZ - screen.minZ + 1);
        switch (facing) {
            case NORTH: {
                if (this.rotateVert > 0) {
                    this.updateOffset(offset, -lengthY, screen.maxY - pos.func_177956_o(), 3);
                }
                if (this.rotateVert < 0) {
                    this.updateOffset(offset, lengthY, pos.func_177956_o() - screen.minY, 12);
                }
                if (this.rotateHor > 0) {
                    this.updateOffset(offset, -lengthX, screen.maxX - pos.func_177958_n(), 5);
                }
                if (this.rotateHor < 0) {
                    this.updateOffset(offset, lengthX, pos.func_177958_n() - screen.minX, 10);
                    break;
                }
                break;
            }
            case SOUTH: {
                if (this.rotateVert > 0) {
                    this.updateOffset(offset, -lengthY, screen.maxY - pos.func_177956_o(), 3);
                }
                if (this.rotateVert < 0) {
                    this.updateOffset(offset, lengthY, pos.func_177956_o() - screen.minY, 12);
                }
                if (this.rotateHor > 0) {
                    this.updateOffset(offset, -lengthX, pos.func_177958_n() - screen.minX, 5);
                }
                if (this.rotateHor < 0) {
                    this.updateOffset(offset, lengthX, screen.maxX - pos.func_177958_n(), 10);
                    break;
                }
                break;
            }
            case EAST: {
                if (this.rotateVert > 0) {
                    this.updateOffset(offset, -lengthY, screen.maxY - pos.func_177956_o(), 3);
                }
                if (this.rotateVert < 0) {
                    this.updateOffset(offset, lengthY, pos.func_177956_o() - screen.minY, 12);
                }
                if (this.rotateHor > 0) {
                    this.updateOffset(offset, -lengthZ, screen.maxZ - pos.func_177952_p(), 5);
                }
                if (this.rotateHor < 0) {
                    this.updateOffset(offset, lengthZ, pos.func_177952_p() - screen.minZ, 10);
                    break;
                }
                break;
            }
            case WEST: {
                if (this.rotateVert > 0) {
                    this.updateOffset(offset, -lengthY, screen.maxY - pos.func_177956_o(), 3);
                }
                if (this.rotateVert < 0) {
                    this.updateOffset(offset, lengthY, pos.func_177956_o() - screen.minY, 12);
                }
                if (this.rotateHor > 0) {
                    this.updateOffset(offset, -lengthZ, pos.func_177952_p() - screen.minZ, 5);
                }
                if (this.rotateHor < 0) {
                    this.updateOffset(offset, lengthZ, screen.maxZ - pos.func_177952_p(), 10);
                    break;
                }
                break;
            }
            case UP: {
                switch (rotation) {
                    case NORTH: {
                        if (this.rotateVert > 0) {
                            this.updateOffset(offset, -lengthYZ, screen.maxZ - pos.func_177952_p(), 3);
                        }
                        if (this.rotateVert < 0) {
                            this.updateOffset(offset, lengthYZ, pos.func_177952_p() - screen.minZ, 12);
                        }
                        if (this.rotateHor < 0) {
                            this.updateOffset(offset, lengthX, pos.func_177958_n() - screen.minX, 10);
                        }
                        if (this.rotateHor > 0) {
                            this.updateOffset(offset, -lengthX, screen.maxX - pos.func_177958_n(), 5);
                            break;
                        }
                        break;
                    }
                    case SOUTH: {
                        if (this.rotateVert > 0) {
                            this.updateOffset(offset, -lengthYZ, pos.func_177952_p() - screen.minZ, 3);
                        }
                        if (this.rotateVert < 0) {
                            this.updateOffset(offset, lengthYZ, screen.maxZ - pos.func_177952_p(), 12);
                        }
                        if (this.rotateHor > 0) {
                            this.updateOffset(offset, -lengthX, pos.func_177958_n() - screen.minX, 5);
                        }
                        if (this.rotateHor < 0) {
                            this.updateOffset(offset, lengthX, screen.maxX - pos.func_177958_n(), 10);
                            break;
                        }
                        break;
                    }
                    case EAST: {
                        if (this.rotateVert > 0) {
                            this.updateOffset(offset, -lengthYX, pos.func_177958_n() - screen.minX, 3);
                        }
                        if (this.rotateVert < 0) {
                            this.updateOffset(offset, lengthYX, screen.maxX - pos.func_177958_n(), 12);
                        }
                        if (this.rotateHor > 0) {
                            this.updateOffset(offset, -lengthZ, screen.maxZ - pos.func_177952_p(), 5);
                        }
                        if (this.rotateHor < 0) {
                            this.updateOffset(offset, lengthZ, pos.func_177952_p() - screen.minZ, 10);
                            break;
                        }
                        break;
                    }
                    case WEST: {
                        if (this.rotateVert > 0) {
                            this.updateOffset(offset, -lengthYX, screen.maxX - pos.func_177958_n(), 3);
                        }
                        if (this.rotateVert < 0) {
                            this.updateOffset(offset, lengthYX, pos.func_177958_n() - screen.minX, 12);
                        }
                        if (this.rotateHor > 0) {
                            this.updateOffset(offset, -lengthZ, pos.func_177952_p() - screen.minZ, 5);
                        }
                        if (this.rotateHor < 0) {
                            this.updateOffset(offset, lengthZ, screen.maxZ - pos.func_177952_p(), 10);
                            break;
                        }
                        break;
                    }
                }
                break;
            }
            case DOWN: {
                switch (rotation) {
                    case SOUTH: {
                        if (this.rotateVert < 0) {
                            this.updateOffset(offset, lengthYZ, screen.maxZ - pos.func_177952_p(), 12);
                        }
                        if (this.rotateVert > 0) {
                            this.updateOffset(offset, -lengthYZ, pos.func_177952_p() - screen.minZ, 3);
                        }
                        if (this.rotateHor < 0) {
                            this.updateOffset(offset, lengthX, pos.func_177958_n() - screen.minX, 10);
                        }
                        if (this.rotateHor > 0) {
                            this.updateOffset(offset, -lengthX, screen.maxX - pos.func_177958_n(), 5);
                            break;
                        }
                        break;
                    }
                    case NORTH: {
                        if (this.rotateVert < 0) {
                            this.updateOffset(offset, lengthYZ, pos.func_177952_p() - screen.minZ, 12);
                        }
                        if (this.rotateVert > 0) {
                            this.updateOffset(offset, -lengthYZ, screen.maxZ - pos.func_177952_p(), 3);
                        }
                        if (this.rotateHor < 0) {
                            this.updateOffset(offset, lengthX, screen.maxX - pos.func_177958_n(), 10);
                        }
                        if (this.rotateHor > 0) {
                            this.updateOffset(offset, -lengthX, pos.func_177958_n() - screen.minX, 5);
                            break;
                        }
                        break;
                    }
                    case WEST: {
                        if (this.rotateVert > 0) {
                            this.updateOffset(offset, -lengthYX, screen.maxX - pos.func_177958_n(), 3);
                        }
                        if (this.rotateVert < 0) {
                            this.updateOffset(offset, lengthYX, pos.func_177958_n() - screen.minX, 12);
                        }
                        if (this.rotateHor > 0) {
                            this.updateOffset(offset, -lengthZ, screen.maxZ - pos.func_177952_p(), 5);
                        }
                        if (this.rotateHor < 0) {
                            this.updateOffset(offset, lengthZ, pos.func_177952_p() - screen.minZ, 10);
                            break;
                        }
                        break;
                    }
                    case EAST: {
                        if (this.rotateVert < 0) {
                            this.updateOffset(offset, lengthYX, screen.maxX - pos.func_177958_n(), 12);
                        }
                        if (this.rotateVert > 0) {
                            this.updateOffset(offset, -lengthYX, pos.func_177958_n() - screen.minX, 3);
                        }
                        if (this.rotateHor > 0) {
                            this.updateOffset(offset, -lengthZ, pos.func_177952_p() - screen.minZ, 5);
                        }
                        if (this.rotateHor < 0) {
                            this.updateOffset(offset, lengthZ, screen.maxZ - pos.func_177952_p(), 10);
                            break;
                        }
                        break;
                    }
                }
                break;
            }
        }
        final RotationOffset rotationOffset = offset;
        rotationOffset.leftTop += 32 - this.thickness;
        final RotationOffset rotationOffset2 = offset;
        rotationOffset2.rightTop += 32 - this.thickness;
        final RotationOffset rotationOffset3 = offset;
        rotationOffset3.leftBottom += 32 - this.thickness;
        final RotationOffset rotationOffset4 = offset;
        rotationOffset4.rightBottom += 32 - this.thickness;
        return offset;
    }
}
