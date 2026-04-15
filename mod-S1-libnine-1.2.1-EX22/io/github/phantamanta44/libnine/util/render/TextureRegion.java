// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.render;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;

public class TextureRegion
{
    private final TextureResource texture;
    private final int x;
    private final int y;
    private final int width;
    private final int height;
    private final float u1;
    private final float v1;
    private final float u2;
    private final float v2;
    private final float du;
    private final float dv;
    
    public TextureRegion(final TextureResource texture, final int x, final int y, final int width, final int height) {
        this.texture = texture;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.u1 = x / (float)texture.getWidth();
        this.v1 = y / (float)texture.getHeight();
        this.u2 = this.u1 + width / (float)texture.getWidth();
        this.v2 = this.v1 + height / (float)texture.getHeight();
        this.du = this.u2 - this.u1;
        this.dv = this.v2 - this.v1;
    }
    
    public TextureRegion(final TextureResource texture) {
        this(texture, 0, 0, texture.getWidth(), texture.getHeight());
    }
    
    public TextureResource getTexture() {
        return this.texture;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public float getU1() {
        return this.u1;
    }
    
    public float getV1() {
        return this.v1;
    }
    
    public float getU2() {
        return this.u2;
    }
    
    public float getV2() {
        return this.v2;
    }
    
    public float getUDifferential() {
        return this.du;
    }
    
    public float getVDifferential() {
        return this.dv;
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final double x, final double y, final double zIndex, final double width, final double height) {
        this.texture.bind();
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder buf = tess.func_178180_c();
        buf.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buf.func_181662_b(x, y + height, zIndex).func_187315_a((double)this.u1, (double)this.v2).func_181675_d();
        buf.func_181662_b(x + width, y + height, zIndex).func_187315_a((double)this.u2, (double)this.v2).func_181675_d();
        buf.func_181662_b(x + width, y, zIndex).func_187315_a((double)this.u2, (double)this.v1).func_181675_d();
        buf.func_181662_b(x, y, zIndex).func_187315_a((double)this.u1, (double)this.v1).func_181675_d();
        tess.func_78381_a();
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final int x, final int y, final double zIndex, final int width, final int height) {
        this.draw(x, y, zIndex, width, (double)height);
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final double x, final double y, final double width, final double height) {
        this.draw(x, y, 0.0, width, height);
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final int x, final int y, final int width, final int height) {
        this.draw(x, y, 0.0, width, height);
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final double x, final double y, final double zIndex) {
        this.draw(x, y, zIndex, this.width, this.height);
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final int x, final int y, final double zIndex) {
        this.draw(x, y, zIndex, this.width, this.height);
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final double x, final double y) {
        this.draw(x, y, 0.0);
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final int x, final int y) {
        this.draw(x, y, 0.0);
    }
    
    @SideOnly(Side.CLIENT)
    public void drawPartial(final double x, final double y, final double zIndex, final double width, final double height, final float x1, final float y1, final float x2, final float y2) {
        final double xStart = x + width * x1;
        final double xEnd = x + width * x2;
        final double yStart = y + height * y1;
        final double yEnd = y + height * y2;
        final float uStart = this.u1 + this.du * x1;
        final float uEnd = this.u1 + this.du * x2;
        final float vStart = this.v1 + this.dv * y1;
        final float vEnd = this.v1 + this.dv * y2;
        this.texture.bind();
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder buf = tess.func_178180_c();
        buf.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buf.func_181662_b(xStart, yEnd, zIndex).func_187315_a((double)uStart, (double)vEnd).func_181675_d();
        buf.func_181662_b(xEnd, yEnd, zIndex).func_187315_a((double)uEnd, (double)vEnd).func_181675_d();
        buf.func_181662_b(xEnd, yStart, zIndex).func_187315_a((double)uEnd, (double)vStart).func_181675_d();
        buf.func_181662_b(xStart, yStart, zIndex).func_187315_a((double)uStart, (double)vStart).func_181675_d();
        tess.func_78381_a();
    }
    
    @SideOnly(Side.CLIENT)
    public void drawPartial(final int x, final int y, final double zIndex, final int width, final int height, final float x1, final float y1, final float x2, final float y2) {
        this.drawPartial(x, y, zIndex, width, (double)height, x1, y1, x2, y2);
    }
    
    @SideOnly(Side.CLIENT)
    public void drawPartial(final double x, final double y, final double width, final double height, final float x1, final float y1, final float x2, final float y2) {
        this.drawPartial(x, y, 0.0, width, height, x1, y1, x2, y2);
    }
    
    @SideOnly(Side.CLIENT)
    public void drawPartial(final int x, final int y, final int width, final int height, final float x1, final float y1, final float x2, final float y2) {
        this.drawPartial(x, y, 0.0, width, height, x1, y1, x2, y2);
    }
    
    @SideOnly(Side.CLIENT)
    public void drawPartial(final double x, final double y, final double zIndex, final float x1, final float y1, final float x2, final float y2) {
        this.drawPartial(x, y, zIndex, this.width, this.height, x1, y1, x2, y2);
    }
    
    @SideOnly(Side.CLIENT)
    public void drawPartial(final int x, final int y, final double zIndex, final float x1, final float y1, final float x2, final float y2) {
        this.drawPartial(x, y, zIndex, this.width, this.height, x1, y1, x2, y2);
    }
    
    @SideOnly(Side.CLIENT)
    public void drawPartial(final double x, final double y, final float x1, final float y1, final float x2, final float y2) {
        this.drawPartial(x, y, 0.0, x1, y1, x2, y2);
    }
    
    @SideOnly(Side.CLIENT)
    public void drawPartial(final int x, final int y, final float x1, final float y1, final float x2, final float y2) {
        this.drawPartial(x, y, 0.0, x1, y1, x2, y2);
    }
}
