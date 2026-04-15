// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.renderers;

import net.minecraft.util.math.Vec3d;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.model.PositionTextureVertex;
import net.minecraft.client.model.TexturedQuad;
import gnu.trove.map.hash.TLongObjectHashMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.GlStateManager;
import gnu.trove.map.TLongObjectMap;

public class CubeRenderer
{
    public static final CubeRenderer MODEL;
    public static final CubeRenderer DESTROY;
    public static final TLongObjectMap<CubeRenderer> LIBRARY;
    public static final TLongObjectMap<CubeRenderer> LIBRARY_FACE;
    private boolean compiled;
    private int displayList;
    private final CubeBox cube;
    
    public CubeRenderer(final float offX, final float offY, final float offZ, final int width, final int height, final int depth, final float textureWidth, final float textureHeight, final int faceOffsetX, final int faceOffsetY, final boolean faceOnly) {
        this(offX, offY, offZ, width, height, depth, textureWidth, textureHeight, faceOffsetX, faceOffsetY, new RotationOffset(), faceOnly);
    }
    
    public CubeRenderer(final int faceOffsetX, final int faceOffsetY, final RotationOffset offset, final boolean faceOnly) {
        this(0.0f, 0.0f, 0.0f, 32, 32, 32, 128.0f, 128.0f, faceOffsetX, faceOffsetY, offset, faceOnly);
    }
    
    public CubeRenderer(final float x, final float y, final float z, final int dx, final int dy, final int dz, final float textureWidth, final float textureHeight, final int faceTexU, final int faceTexV, final RotationOffset offset, final boolean faceOnly) {
        this.cube = new CubeBox(x, y, z, dx, dy, dz, textureWidth, textureHeight, faceTexU, faceTexV, offset.leftTop, offset.leftBottom, offset.rightTop, offset.rightBottom, faceOnly);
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
    
    @SideOnly(Side.CLIENT)
    public void render(final float scale, final long color) {
        if (!this.compiled) {
            this.compileDisplayList(scale, color);
        }
        GlStateManager.func_179148_o(this.displayList);
    }
    
    @SideOnly(Side.CLIENT)
    private void compileDisplayList(final float scale, final long color) {
        GlStateManager.func_187423_f(this.displayList = GLAllocation.func_74526_a(1), 4864);
        final BufferBuilder bufferbuilder = Tessellator.func_178181_a().func_178180_c();
        this.cube.render(bufferbuilder, scale, color);
        GlStateManager.func_187415_K();
        this.compiled = true;
    }
    
    public static void rotateBlock(final EnumFacing facing, EnumFacing rotation) {
        if (rotation == null) {
            rotation = EnumFacing.NORTH;
        }
        switch (facing) {
            case UP: {
                switch (rotation) {
                    case NORTH: {
                        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179109_b(0.0f, 0.0f, -1.0f);
                        break;
                    }
                    case SOUTH: {
                        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                        GlStateManager.func_179109_b(-1.0f, -1.0f, -1.0f);
                        break;
                    }
                    case WEST: {
                        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, -1.0f);
                        GlStateManager.func_179109_b(-1.0f, 0.0f, -1.0f);
                        break;
                    }
                    case EAST: {
                        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
                        GlStateManager.func_179109_b(0.0f, -1.0f, -1.0f);
                        break;
                    }
                }
                break;
            }
            case DOWN: {
                switch (rotation) {
                    case NORTH: {
                        GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                        GlStateManager.func_179109_b(-1.0f, 0.0f, 0.0f);
                        break;
                    }
                    case SOUTH: {
                        GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
                        break;
                    }
                    case WEST: {
                        GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, -1.0f);
                        GlStateManager.func_179109_b(0.0f, 0.0f, 0.0f);
                        break;
                    }
                    case EAST: {
                        GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
                        GlStateManager.func_179109_b(-1.0f, -1.0f, 0.0f);
                        break;
                    }
                }
            }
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
    }
    
    public static void rotateBlockText(final EnumFacing facing, EnumFacing rotation) {
        if (rotation == null) {
            rotation = EnumFacing.NORTH;
        }
        switch (facing) {
            case UP: {
                switch (rotation) {
                    case NORTH: {
                        GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
                        break;
                    }
                    case SOUTH: {
                        GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                        GlStateManager.func_179109_b(-1.0f, -1.0f, -1.0f);
                        break;
                    }
                    case WEST: {
                        GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(90.0f, 0.0f, -1.0f, 0.0f);
                        GlStateManager.func_179109_b(0.0f, -1.0f, -1.0f);
                        break;
                    }
                    case EAST: {
                        GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                        GlStateManager.func_179109_b(-1.0f, -1.0f, 0.0f);
                        break;
                    }
                }
                break;
            }
            case DOWN: {
                switch (rotation) {
                    case NORTH: {
                        GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
                        break;
                    }
                    case SOUTH: {
                        GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                        GlStateManager.func_179109_b(-1.0f, -1.0f, -1.0f);
                        break;
                    }
                    case WEST: {
                        GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(90.0f, 0.0f, -1.0f, 0.0f);
                        GlStateManager.func_179109_b(0.0f, -1.0f, -1.0f);
                        break;
                    }
                    case EAST: {
                        GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                        GlStateManager.func_179109_b(-1.0f, -1.0f, 0.0f);
                        break;
                    }
                }
                break;
            }
            case NORTH: {
                GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
                break;
            }
            case SOUTH: {
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(-1.0f, -1.0f, -1.0f);
                break;
            }
            case WEST: {
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                GlStateManager.func_179109_b(0.0f, -1.0f, -1.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, -1.0f);
                GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                GlStateManager.func_179109_b(-1.0f, -1.0f, 0.0f);
                break;
            }
        }
    }
    
    public static CubeRenderer getModel(final RotationOffset offset) {
        final long hash = (long)(offset.leftTop * 1000000.0f + offset.leftBottom * 10000.0f + offset.rightTop * 100.0f + offset.rightBottom);
        CubeRenderer renderer = (CubeRenderer)CubeRenderer.LIBRARY.get(hash);
        if (renderer == null) {
            CubeRenderer.LIBRARY.put(hash, (Object)(renderer = new CubeRenderer(0, 0, offset, false)));
        }
        return renderer;
    }
    
    public static CubeRenderer getFaceModel(final RotationOffset offset, final int textureId) {
        final long hash = (long)(textureId * 100000000L + offset.leftTop * 1000000.0f + offset.leftBottom * 10000.0f + offset.rightTop * 100.0f + offset.rightBottom);
        CubeRenderer renderer = (CubeRenderer)CubeRenderer.LIBRARY_FACE.get(hash);
        if (renderer == null) {
            CubeRenderer.LIBRARY_FACE.put(hash, (Object)(renderer = new CubeRenderer(textureId / 4 * 32, textureId % 4 * 32, offset, true)));
        }
        return renderer;
    }
    
    static {
        MODEL = new CubeRenderer(0.0f, 0.0f, 0.0f, 32, 32, 32, 128.0f, 128.0f, 0, 0, false);
        DESTROY = new CubeRenderer(0.0f, 0.0f, 0.0f, 32, 32, 32, 32.0f, 32.0f, 0, 0, false);
        LIBRARY = (TLongObjectMap)new TLongObjectHashMap();
        LIBRARY_FACE = (TLongObjectMap)new TLongObjectHashMap();
    }
    
    private static class CubeBox
    {
        private final TexturedQuad[] quadList;
        
        public CubeBox(final float x, final float y, final float z, final int dx, final int dy, final int dz, final float textureWidth, final float textureHeight, final int faceTexU, final int faceTexV, final float leftTop, final float leftBottom, final float rightTop, final float rightBottom, final boolean faceOnly) {
            this.quadList = (faceOnly ? new TexturedQuad[1] : new TexturedQuad[6]);
            final float f = x + dx;
            final float f2 = y + dy;
            final float f3 = z + dz;
            final PositionTextureVertex v7 = new PositionTextureVertex(x, y, z + rightBottom, 0.0f, 0.0f);
            final PositionTextureVertex v8 = new PositionTextureVertex(f, y, z + leftBottom, 0.0f, 8.0f);
            final PositionTextureVertex v9 = new PositionTextureVertex(f, f2, z + leftTop, 8.0f, 8.0f);
            final PositionTextureVertex v10 = new PositionTextureVertex(x, f2, z + rightTop, 8.0f, 0.0f);
            final PositionTextureVertex v11 = new PositionTextureVertex(x, y, f3, 0.0f, 0.0f);
            final PositionTextureVertex v12 = new PositionTextureVertex(f, y, f3, 0.0f, 8.0f);
            final PositionTextureVertex v13 = new PositionTextureVertex(f, f2, f3, 8.0f, 8.0f);
            final PositionTextureVertex v14 = new PositionTextureVertex(x, f2, f3, 8.0f, 0.0f);
            if (faceOnly) {
                this.quadList[0] = new TexturedQuad(new PositionTextureVertex[] { v10, v9, v8, v7 }, faceTexU, faceTexV, faceTexU + dx, faceTexV + dx, textureWidth, textureHeight);
                return;
            }
            this.quadList[0] = new TexturedQuad(new PositionTextureVertex[] { v9, v13, v12, v8 }, 0, dz, dz, dz + dy, textureWidth, textureHeight);
            this.quadList[1] = new TexturedQuad(new PositionTextureVertex[] { v14, v10, v7, v11 }, dz + dx, dz, dz + dx + dz, dz + dy, textureWidth, textureHeight);
            this.quadList[2] = new TexturedQuad(new PositionTextureVertex[] { v7, v8, v12, v11 }, dz, dz + dz, dz + dx, dz + dz + dz, textureWidth, textureHeight);
            this.quadList[3] = new TexturedQuad(new PositionTextureVertex[] { v14, v13, v9, v10 }, dz, 0, dz + dx, dz, textureWidth, textureHeight);
            this.quadList[4] = new TexturedQuad(new PositionTextureVertex[] { v10, v9, v8, v7 }, dz, dz, dz + dx, dz + dy, textureWidth, textureHeight);
            this.quadList[5] = new TexturedQuad(new PositionTextureVertex[] { v13, v14, v11, v12 }, dz + dx + dz, dz, dz + dx + dz + dx, dz + dy, textureWidth, textureHeight);
        }
        
        @SideOnly(Side.CLIENT)
        public void render(final BufferBuilder renderer, final float scale) {
            for (final TexturedQuad quad : this.quadList) {
                quad.func_178765_a(renderer, scale);
            }
        }
        
        @SideOnly(Side.CLIENT)
        public void render(final BufferBuilder renderer, final float scale, final long color) {
            final float c = (color >> 24 & 0xFFL) / 255.0f;
            final float c2 = (color >> 16 & 0xFFL) / 255.0f;
            final float c3 = (color >> 8 & 0xFFL) / 255.0f;
            final float c4 = (color & 0xFFL) / 255.0f;
            for (final TexturedQuad quad : this.quadList) {
                final Vec3d vec3d = quad.field_78239_a[1].field_78243_a.func_72444_a(quad.field_78239_a[0].field_78243_a);
                final Vec3d vec3d2 = quad.field_78239_a[1].field_78243_a.func_72444_a(quad.field_78239_a[2].field_78243_a);
                final Vec3d vec3d3 = vec3d2.func_72431_c(vec3d).func_72432_b();
                final float f = (float)vec3d3.field_72450_a;
                final float f2 = (float)vec3d3.field_72448_b;
                final float f3 = (float)vec3d3.field_72449_c;
                renderer.func_181668_a(7, DefaultVertexFormats.field_181712_l);
                for (int i = 0; i < 4; ++i) {
                    final PositionTextureVertex v = quad.field_78239_a[i];
                    renderer.func_181662_b(v.field_78243_a.field_72450_a * scale, v.field_78243_a.field_72448_b * scale, v.field_78243_a.field_72449_c * scale).func_187315_a((double)v.field_78241_b, (double)v.field_78242_c).func_181666_a(c2, c3, c4, c).func_181663_c(f, f2, f3).func_181675_d();
                }
                Tessellator.func_178181_a().func_78381_a();
            }
        }
    }
}
