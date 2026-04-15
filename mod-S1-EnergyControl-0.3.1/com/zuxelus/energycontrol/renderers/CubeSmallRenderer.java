// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.renderers;

import net.minecraft.client.model.PositionTextureVertex;
import net.minecraft.client.model.TexturedQuad;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.GlStateManager;

public class CubeSmallRenderer
{
    public static final CubeSmallRenderer MODEL;
    public static final CubeSmallRenderer DESTROY;
    private boolean compiled;
    private int displayList;
    private CubeSmallBox cube;
    
    public CubeSmallRenderer(final float x, final float y, final float z, final int dx, final int dy, final int dz, final float textureWidth, final float textureHeight) {
        this.cube = new CubeSmallBox(x, y, z, dx, dy, dz, textureWidth, textureHeight);
    }
    
    @SideOnly(Side.CLIENT)
    public void render(final float scale) {
        if (!this.compiled) {
            this.compileDisplayList(scale);
        }
        GlStateManager.func_179148_o(this.displayList);
    }
    
    @SideOnly(Side.CLIENT)
    private void compileDisplayList(final float scale) {
        GlStateManager.func_187423_f(this.displayList = GLAllocation.func_74526_a(1), 4864);
        final BufferBuilder bufferbuilder = Tessellator.func_178181_a().func_178180_c();
        this.cube.render(bufferbuilder, scale);
        GlStateManager.func_187415_K();
        this.compiled = true;
    }
    
    public static void rotateBlock(final EnumFacing facing, EnumFacing rotation) {
        if (rotation == null) {
            rotation = EnumFacing.NORTH;
        }
        GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
        switch (facing) {
            case UP: {
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                switch (rotation) {
                    case SOUTH: {
                        GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                        GlStateManager.func_179109_b(-1.0f, 0.0f, -1.0f);
                        break;
                    }
                    case WEST: {
                        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                        GlStateManager.func_179109_b(-1.0f, 0.0f, 0.0f);
                        break;
                    }
                    case EAST: {
                        GlStateManager.func_179114_b(90.0f, 0.0f, -1.0f, 0.0f);
                        GlStateManager.func_179109_b(0.0f, 0.0f, -1.0f);
                        break;
                    }
                }
                break;
            }
            case DOWN: {
                GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                switch (rotation) {
                    case NORTH: {
                        GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                        GlStateManager.func_179109_b(-1.0f, -1.0f, 0.0f);
                        break;
                    }
                    case SOUTH: {
                        GlStateManager.func_179109_b(0.0f, -1.0f, -1.0f);
                        break;
                    }
                    case WEST: {
                        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                        GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
                        break;
                    }
                    case EAST: {
                        GlStateManager.func_179114_b(90.0f, 0.0f, -1.0f, 0.0f);
                        GlStateManager.func_179109_b(-1.0f, -1.0f, -1.0f);
                        break;
                    }
                }
                break;
            }
            case NORTH: {
                GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
                break;
            }
            case SOUTH: {
                GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(-1.0f, 0.0f, 0.0f);
                break;
            }
            case WEST: {
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(-1.0f, -1.0f, 0.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, -1.0f);
                break;
            }
        }
    }
    
    static {
        MODEL = new CubeSmallRenderer(2.0f, 0.0f, 2.0f, 28, 14, 28, 128.0f, 128.0f);
        DESTROY = new CubeSmallRenderer(2.0f, 0.0f, 2.0f, 28, 14, 28, 32.0f, 32.0f);
    }
    
    private static class CubeSmallBox
    {
        private final TexturedQuad[] quadList;
        
        public CubeSmallBox(final float x, final float y, final float z, final int dx, final int dy, final int dz, final float textureWidth, final float textureHeight) {
            this.quadList = new TexturedQuad[6];
            final float f = x + dx;
            final float f2 = y + dy;
            final float f3 = z + dz;
            final PositionTextureVertex v7 = new PositionTextureVertex(x, y, z, 0.0f, 0.0f);
            final PositionTextureVertex v8 = new PositionTextureVertex(f, y, z, 0.0f, 8.0f);
            final PositionTextureVertex v9 = new PositionTextureVertex(f, f2, z, 8.0f, 8.0f);
            final PositionTextureVertex v10 = new PositionTextureVertex(x, f2, z, 8.0f, 0.0f);
            final PositionTextureVertex v11 = new PositionTextureVertex(x, y, f3, 0.0f, 0.0f);
            final PositionTextureVertex v12 = new PositionTextureVertex(f, y, f3, 0.0f, 8.0f);
            final PositionTextureVertex v13 = new PositionTextureVertex(f, f2, f3, 8.0f, 8.0f);
            final PositionTextureVertex v14 = new PositionTextureVertex(x, f2, f3, 8.0f, 0.0f);
            this.quadList[0] = new TexturedQuad(new PositionTextureVertex[] { v13, v12, v8, v9 }, 0, dy, dy, dy + dx, textureWidth, textureHeight);
            this.quadList[1] = new TexturedQuad(new PositionTextureVertex[] { v11, v14, v10, v7 }, dy + dx, dy, dy + dx + dy, dy + dx, textureWidth, textureHeight);
            this.quadList[2] = new TexturedQuad(new PositionTextureVertex[] { v12, v11, v7, v8 }, dy + dx + dy, dy, dy + dx + dy + dx, dy + dz, textureWidth, textureHeight);
            this.quadList[3] = new TexturedQuad(new PositionTextureVertex[] { v9, v10, v14, v13 }, dy, dy, dy + dx, dy + dz, textureWidth, textureHeight);
            this.quadList[4] = new TexturedQuad(new PositionTextureVertex[] { v10, v9, v8, v7 }, dy, dy + dx, dy + dx, dy + dx + dy, textureWidth, textureHeight);
            this.quadList[5] = new TexturedQuad(new PositionTextureVertex[] { v11, v12, v13, v14 }, dy, 0, dy + dx, dy, textureWidth, textureHeight);
        }
        
        @SideOnly(Side.CLIENT)
        public void render(final BufferBuilder renderer, final float scale) {
            for (final TexturedQuad quad : this.quadList) {
                quad.func_178765_a(renderer, scale);
            }
        }
    }
}
