// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.model;

import org.lwjgl.opengl.GL11;

public class ModelSprite
{
    private brs modelRenderer;
    private int textureOffsetX;
    private int textureOffsetY;
    private float posX;
    private float posY;
    private float posZ;
    private int sizeX;
    private int sizeY;
    private int sizeZ;
    private float sizeAdd;
    private float minU;
    private float minV;
    private float maxU;
    private float maxV;
    
    public ModelSprite(final brs modelRenderer, final int textureOffsetX, final int textureOffsetY, final float posX, final float posY, final float posZ, final int sizeX, final int sizeY, final int sizeZ, final float sizeAdd) {
        this.modelRenderer = null;
        this.textureOffsetX = 0;
        this.textureOffsetY = 0;
        this.posX = 0.0f;
        this.posY = 0.0f;
        this.posZ = 0.0f;
        this.sizeX = 0;
        this.sizeY = 0;
        this.sizeZ = 0;
        this.sizeAdd = 0.0f;
        this.minU = 0.0f;
        this.minV = 0.0f;
        this.maxU = 0.0f;
        this.maxV = 0.0f;
        this.modelRenderer = modelRenderer;
        this.textureOffsetX = textureOffsetX;
        this.textureOffsetY = textureOffsetY;
        this.posX = posX;
        this.posY = posY;
        this.posZ = posZ;
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        this.sizeZ = sizeZ;
        this.sizeAdd = sizeAdd;
        this.minU = textureOffsetX / modelRenderer.a;
        this.minV = textureOffsetY / modelRenderer.b;
        this.maxU = (textureOffsetX + sizeX) / modelRenderer.a;
        this.maxV = (textureOffsetY + sizeY) / modelRenderer.b;
    }
    
    public void render(final bve tessellator, final float scale) {
        bus.c(this.posX * scale, this.posY * scale, this.posZ * scale);
        float rMinU = this.minU;
        float rMaxU = this.maxU;
        float rMinV = this.minV;
        float rMaxV = this.maxV;
        if (this.modelRenderer.i) {
            rMinU = this.maxU;
            rMaxU = this.minU;
        }
        if (this.modelRenderer.mirrorV) {
            rMinV = this.maxV;
            rMaxV = this.minV;
        }
        renderItemIn2D(tessellator, rMinU, rMinV, rMaxU, rMaxV, this.sizeX, this.sizeY, scale * this.sizeZ, this.modelRenderer.a, this.modelRenderer.b);
        bus.c(-this.posX * scale, -this.posY * scale, -this.posZ * scale);
    }
    
    public static void renderItemIn2D(final bve tess, final float minU, final float minV, final float maxU, final float maxV, final int sizeX, final int sizeY, float width, final float texWidth, final float texHeight) {
        if (width < 6.25E-4f) {
            width = 6.25E-4f;
        }
        final float dU = maxU - minU;
        final float dV = maxV - minV;
        final double dimX = rk.e(dU) * (texWidth / 16.0f);
        final double dimY = rk.e(dV) * (texHeight / 16.0f);
        final buk tessellator = tess.c();
        GL11.glNormal3f(0.0f, 0.0f, -1.0f);
        tessellator.a(7, cdy.g);
        tessellator.b(0.0, dimY, 0.0).a((double)minU, (double)maxV).d();
        tessellator.b(dimX, dimY, 0.0).a((double)maxU, (double)maxV).d();
        tessellator.b(dimX, 0.0, 0.0).a((double)maxU, (double)minV).d();
        tessellator.b(0.0, 0.0, 0.0).a((double)minU, (double)minV).d();
        tess.b();
        GL11.glNormal3f(0.0f, 0.0f, 1.0f);
        tessellator.a(7, cdy.g);
        tessellator.b(0.0, 0.0, (double)width).a((double)minU, (double)minV).d();
        tessellator.b(dimX, 0.0, (double)width).a((double)maxU, (double)minV).d();
        tessellator.b(dimX, dimY, (double)width).a((double)maxU, (double)maxV).d();
        tessellator.b(0.0, dimY, (double)width).a((double)minU, (double)maxV).d();
        tess.b();
        final float var8 = 0.5f * dU / sizeX;
        final float var9 = 0.5f * dV / sizeY;
        GL11.glNormal3f(-1.0f, 0.0f, 0.0f);
        tessellator.a(7, cdy.g);
        for (int var10 = 0; var10 < sizeX; ++var10) {
            final float var11 = var10 / (float)sizeX;
            final float var12 = minU + dU * var11 + var8;
            tessellator.b(var11 * dimX, dimY, (double)width).a((double)var12, (double)maxV).d();
            tessellator.b(var11 * dimX, dimY, 0.0).a((double)var12, (double)maxV).d();
            tessellator.b(var11 * dimX, 0.0, 0.0).a((double)var12, (double)minV).d();
            tessellator.b(var11 * dimX, 0.0, (double)width).a((double)var12, (double)minV).d();
        }
        tess.b();
        GL11.glNormal3f(1.0f, 0.0f, 0.0f);
        tessellator.a(7, cdy.g);
        for (int var10 = 0; var10 < sizeX; ++var10) {
            final float var11 = var10 / (float)sizeX;
            final float var12 = minU + dU * var11 + var8;
            final float var13 = var11 + 1.0f / sizeX;
            tessellator.b(var13 * dimX, 0.0, (double)width).a((double)var12, (double)minV).d();
            tessellator.b(var13 * dimX, 0.0, 0.0).a((double)var12, (double)minV).d();
            tessellator.b(var13 * dimX, dimY, 0.0).a((double)var12, (double)maxV).d();
            tessellator.b(var13 * dimX, dimY, (double)width).a((double)var12, (double)maxV).d();
        }
        tess.b();
        GL11.glNormal3f(0.0f, 1.0f, 0.0f);
        tessellator.a(7, cdy.g);
        for (int var10 = 0; var10 < sizeY; ++var10) {
            final float var11 = var10 / (float)sizeY;
            final float var12 = minV + dV * var11 + var9;
            final float var13 = var11 + 1.0f / sizeY;
            tessellator.b(0.0, var13 * dimY, (double)width).a((double)minU, (double)var12).d();
            tessellator.b(dimX, var13 * dimY, (double)width).a((double)maxU, (double)var12).d();
            tessellator.b(dimX, var13 * dimY, 0.0).a((double)maxU, (double)var12).d();
            tessellator.b(0.0, var13 * dimY, 0.0).a((double)minU, (double)var12).d();
        }
        tess.b();
        GL11.glNormal3f(0.0f, -1.0f, 0.0f);
        tessellator.a(7, cdy.g);
        for (int var10 = 0; var10 < sizeY; ++var10) {
            final float var11 = var10 / (float)sizeY;
            final float var12 = minV + dV * var11 + var9;
            tessellator.b(dimX, var11 * dimY, (double)width).a((double)maxU, (double)var12).d();
            tessellator.b(0.0, var11 * dimY, (double)width).a((double)minU, (double)var12).d();
            tessellator.b(0.0, var11 * dimY, 0.0).a((double)minU, (double)var12).d();
            tessellator.b(dimX, var11 * dimY, 0.0).a((double)maxU, (double)var12).d();
        }
        tess.b();
    }
}
