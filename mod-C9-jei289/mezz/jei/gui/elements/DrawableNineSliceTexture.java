// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.elements;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.Minecraft;
import mezz.jei.gui.textures.TextureInfo;

public class DrawableNineSliceTexture
{
    private final TextureInfo info;
    
    public DrawableNineSliceTexture(final TextureInfo info) {
        this.info = info;
    }
    
    public void draw(final Minecraft minecraft, final int xOffset, final int yOffset, final int width, final int height) {
        final ResourceLocation location = this.info.getLocation();
        final TextureAtlasSprite sprite = this.info.getSprite();
        final int leftWidth = this.info.getSliceLeft();
        final int rightWidth = this.info.getSliceRight();
        final int topHeight = this.info.getSliceTop();
        final int bottomHeight = this.info.getSliceBottom();
        final int textureWidth = this.info.getWidth();
        final int textureHeight = this.info.getHeight();
        final TextureManager textureManager = minecraft.func_110434_K();
        textureManager.func_110577_a(location);
        final float uMin = sprite.func_94209_e();
        final float uMax = sprite.func_94212_f();
        final float vMin = sprite.func_94206_g();
        final float vMax = sprite.func_94210_h();
        final float uSize = uMax - uMin;
        final float vSize = vMax - vMin;
        final float uLeft = uMin + uSize * (leftWidth / (float)textureWidth);
        final float uRight = uMax - uSize * (rightWidth / (float)textureWidth);
        final float vTop = vMin + vSize * (topHeight / (float)textureHeight);
        final float vBottom = vMax - vSize * (bottomHeight / (float)textureHeight);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferBuilder = tessellator.func_178180_c();
        bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        draw(bufferBuilder, uMin, vMin, uLeft, vTop, xOffset, yOffset, leftWidth, topHeight);
        draw(bufferBuilder, uMin, vBottom, uLeft, vMax, xOffset, yOffset + height - bottomHeight, leftWidth, bottomHeight);
        draw(bufferBuilder, uRight, vMin, uMax, vTop, xOffset + width - rightWidth, yOffset, rightWidth, topHeight);
        draw(bufferBuilder, uRight, vBottom, uMax, vMax, xOffset + width - rightWidth, yOffset + height - bottomHeight, rightWidth, bottomHeight);
        final int middleWidth = textureWidth - leftWidth - rightWidth;
        final int middleHeight = textureWidth - topHeight - bottomHeight;
        final int tiledMiddleWidth = width - leftWidth - rightWidth;
        final int tiledMiddleHeight = height - topHeight - bottomHeight;
        if (tiledMiddleWidth > 0) {
            this.drawTiled(bufferBuilder, uLeft, vMin, uRight, vTop, xOffset + leftWidth, yOffset, tiledMiddleWidth, topHeight, middleWidth, topHeight);
            this.drawTiled(bufferBuilder, uLeft, vBottom, uRight, vMax, xOffset + leftWidth, yOffset + height - bottomHeight, tiledMiddleWidth, bottomHeight, middleWidth, bottomHeight);
        }
        if (tiledMiddleHeight > 0) {
            this.drawTiled(bufferBuilder, uMin, vTop, uLeft, vBottom, xOffset, yOffset + topHeight, leftWidth, tiledMiddleHeight, leftWidth, middleHeight);
            this.drawTiled(bufferBuilder, uRight, vTop, uMax, vBottom, xOffset + width - rightWidth, yOffset + topHeight, rightWidth, tiledMiddleHeight, rightWidth, middleHeight);
        }
        if (tiledMiddleHeight > 0 && tiledMiddleWidth > 0) {
            this.drawTiled(bufferBuilder, uLeft, vTop, uRight, vBottom, xOffset + leftWidth, yOffset + topHeight, tiledMiddleWidth, tiledMiddleHeight, middleWidth, middleHeight);
        }
        tessellator.func_78381_a();
    }
    
    private void drawTiled(final BufferBuilder bufferBuilder, final float uMin, final float vMin, final float uMax, final float vMax, final int xOffset, final int yOffset, final int tiledWidth, final int tiledHeight, final int width, final int height) {
        final int xTileCount = tiledWidth / width;
        final int xRemainder = tiledWidth - xTileCount * width;
        final int yTileCount = tiledHeight / height;
        final int yRemainder = tiledHeight - yTileCount * height;
        final int yStart = yOffset + tiledHeight;
        final float uSize = uMax - uMin;
        final float vSize = vMax - vMin;
        for (int xTile = 0; xTile <= xTileCount; ++xTile) {
            for (int yTile = 0; yTile <= yTileCount; ++yTile) {
                final int tileWidth = (xTile == xTileCount) ? xRemainder : width;
                final int tileHeight = (yTile == yTileCount) ? yRemainder : height;
                final int x = xOffset + xTile * width;
                final int y = yStart - (yTile + 1) * height;
                if (tileWidth > 0 && tileHeight > 0) {
                    final int maskRight = width - tileWidth;
                    final int maskTop = height - tileHeight;
                    final float uOffset = maskRight / (float)width * uSize;
                    final float vOffset = maskTop / (float)height * vSize;
                    draw(bufferBuilder, uMin, vMin + vOffset, uMax - uOffset, vMax, x, y + maskTop, tileWidth, tileHeight);
                }
            }
        }
    }
    
    private static void draw(final BufferBuilder bufferBuilder, final float minU, final double minV, final float maxU, final float maxV, final int xOffset, final int yOffset, final int width, final int height) {
        bufferBuilder.func_181662_b((double)xOffset, (double)(yOffset + height), 0.0).func_187315_a((double)minU, (double)maxV).func_181675_d();
        bufferBuilder.func_181662_b((double)(xOffset + width), (double)(yOffset + height), 0.0).func_187315_a((double)maxU, (double)maxV).func_181675_d();
        bufferBuilder.func_181662_b((double)(xOffset + width), (double)yOffset, 0.0).func_187315_a((double)maxU, minV).func_181675_d();
        bufferBuilder.func_181662_b((double)xOffset, (double)yOffset, 0.0).func_187315_a((double)minU, minV).func_181675_d();
    }
}
