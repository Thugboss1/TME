// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client.model;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBox;

public final class Model3DTexture extends ModelBox
{
    private final int width;
    private final int height;
    private final float u1;
    private final float v1;
    private final float u2;
    private final float v2;
    
    private Model3DTexture(final ModelRenderer model, final float posX, final float posY, final float posZ, final int width, final int height, final float u1, final float v1, final float u2, final float v2) {
        super(model, 0, 0, posX, posY, posZ, 0, 0, 0, 0.0f);
        this.width = width;
        this.height = height;
        this.u1 = u1;
        this.v1 = v1;
        this.u2 = u2;
        this.v2 = v2;
    }
    
    public void func_178780_a(final BufferBuilder buf, final float scale) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final float x0 = this.field_78252_a * scale;
        final float x2 = (this.field_78252_a + this.width) * scale;
        final float y0 = this.field_78250_b * scale;
        final float y2 = (this.field_78250_b + this.height) * scale;
        final float z0 = this.field_78251_c * scale;
        final float z2 = (this.field_78251_c + 1.0f) * scale;
        buf.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        buf.func_181662_b((double)x2, (double)y0, (double)z0).func_187315_a((double)this.u2, (double)this.v1).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        buf.func_181662_b((double)x0, (double)y0, (double)z0).func_187315_a((double)this.u1, (double)this.v1).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        buf.func_181662_b((double)x0, (double)y2, (double)z0).func_187315_a((double)this.u1, (double)this.v2).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        buf.func_181662_b((double)x2, (double)y2, (double)z0).func_187315_a((double)this.u2, (double)this.v2).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        buf.func_181662_b((double)x2, (double)y2, (double)z2).func_187315_a((double)this.u2, (double)this.v2).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        buf.func_181662_b((double)x0, (double)y2, (double)z2).func_187315_a((double)this.u1, (double)this.v2).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        buf.func_181662_b((double)x0, (double)y0, (double)z2).func_187315_a((double)this.u1, (double)this.v1).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        buf.func_181662_b((double)x2, (double)y0, (double)z2).func_187315_a((double)this.u2, (double)this.v1).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        final float f5 = 0.5f * (this.u1 - this.u2) / this.width;
        final float f6 = 0.5f * (this.v1 - this.v2) / this.height;
        for (int k = 0; k < this.width; ++k) {
            final float f7 = x0 + k * scale;
            final float f8 = this.u1 + (this.u2 - this.u1) * (k / (float)this.width) - f5;
            buf.func_181662_b((double)f7, (double)y0, (double)z0).func_187315_a((double)f8, (double)this.v1).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
            buf.func_181662_b((double)f7, (double)y0, (double)z2).func_187315_a((double)f8, (double)this.v1).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
            buf.func_181662_b((double)f7, (double)y2, (double)z2).func_187315_a((double)f8, (double)this.v2).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
            buf.func_181662_b((double)f7, (double)y2, (double)z0).func_187315_a((double)f8, (double)this.v2).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
        }
        for (int k = 0; k < this.width; ++k) {
            final float f9 = this.u1 + (this.u2 - this.u1) * (k / (float)this.width) - f5;
            final float f10 = x0 + (k + 1) * scale;
            buf.func_181662_b((double)f10, (double)y2, (double)z0).func_187315_a((double)f9, (double)this.v2).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
            buf.func_181662_b((double)f10, (double)y2, (double)z2).func_187315_a((double)f9, (double)this.v2).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
            buf.func_181662_b((double)f10, (double)y0, (double)z2).func_187315_a((double)f9, (double)this.v1).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
            buf.func_181662_b((double)f10, (double)y0, (double)z0).func_187315_a((double)f9, (double)this.v1).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
        }
        for (int k = 0; k < this.height; ++k) {
            final float f9 = this.v1 + (this.v2 - this.v1) * (k / (float)this.height) - f6;
            final float f10 = y0 + (k + 1) * scale;
            buf.func_181662_b((double)x2, (double)f10, (double)z0).func_187315_a((double)this.u2, (double)f9).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            buf.func_181662_b((double)x0, (double)f10, (double)z0).func_187315_a((double)this.u1, (double)f9).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            buf.func_181662_b((double)x0, (double)f10, (double)z2).func_187315_a((double)this.u1, (double)f9).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            buf.func_181662_b((double)x2, (double)f10, (double)z2).func_187315_a((double)this.u2, (double)f9).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        }
        for (int k = 0; k < this.height; ++k) {
            final float f7 = y0 + k * scale;
            final float f8 = this.v1 + (this.v2 - this.v1) * (k / (float)this.height) - f6;
            buf.func_181662_b((double)x0, (double)f7, (double)z0).func_187315_a((double)this.u1, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
            buf.func_181662_b((double)x2, (double)f7, (double)z0).func_187315_a((double)this.u2, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
            buf.func_181662_b((double)x2, (double)f7, (double)z2).func_187315_a((double)this.u2, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
            buf.func_181662_b((double)x0, (double)f7, (double)z2).func_187315_a((double)this.u1, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    public static Model3DTexture create(final ModelRenderer model, final float posX, final float posY, final float posZ, final int width, final int height, final int u, final int v) {
        return new Model3DTexture(model, posX, posY, posZ, width, height, u / model.field_78801_a, v / model.field_78799_b, (u + width) / model.field_78801_a, (v + height) / model.field_78799_b);
    }
}
