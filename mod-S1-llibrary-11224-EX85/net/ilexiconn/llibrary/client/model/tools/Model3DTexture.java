// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.tools;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBox;

@SideOnly(Side.CLIENT)
public class Model3DTexture extends ModelBox
{
    private int width;
    private int height;
    private float u1;
    private float v1;
    private float u2;
    private float v2;
    
    public Model3DTexture(final ModelRenderer model, final int textureOffsetX, final int textureOffsetY, final float posX, final float posY, final float posZ, final int width, final int height) {
        super(model, 0, 0, posX, posY, posZ, 0, 0, 0, 0.0f);
        this.width = width;
        this.height = height;
        this.u1 = textureOffsetX / model.field_78801_a;
        this.v1 = textureOffsetY / model.field_78799_b;
        this.u2 = (textureOffsetX + width) / model.field_78801_a;
        this.v2 = (textureOffsetY + height) / model.field_78799_b;
    }
    
    public Model3DTexture(final ModelRenderer model, final int textureOffsetX, final int textureOffsetY, final int width, final int height) {
        this(model, textureOffsetX, textureOffsetY, 0.0f, 0.0f, 0.0f, width, height);
    }
    
    public void func_178780_a(final BufferBuilder BufferBuilder, final float scale) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179109_b(this.field_78252_a * scale, this.field_78250_b * scale, this.field_78251_c * scale);
        GlStateManager.func_179152_a(this.width / 16.0f, this.height / 16.0f, 1.0f);
        final float depth = 0.0625f;
        BufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        BufferBuilder.func_181662_b(0.0, 0.0, 0.0).func_187315_a((double)this.u1, (double)this.v2).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        BufferBuilder.func_181662_b(1.0, 0.0, 0.0).func_187315_a((double)this.u2, (double)this.v2).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        BufferBuilder.func_181662_b(1.0, 1.0, 0.0).func_187315_a((double)this.u2, (double)this.v1).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        BufferBuilder.func_181662_b(0.0, 1.0, 0.0).func_187315_a((double)this.u1, (double)this.v1).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        tessellator.func_78381_a();
        BufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        BufferBuilder.func_181662_b(0.0, 1.0, (double)(0.0f - depth)).func_187315_a((double)this.u1, (double)this.v1).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        BufferBuilder.func_181662_b(1.0, 1.0, (double)(0.0f - depth)).func_187315_a((double)this.u2, (double)this.v1).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        BufferBuilder.func_181662_b(1.0, 0.0, (double)(0.0f - depth)).func_187315_a((double)this.u2, (double)this.v2).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        BufferBuilder.func_181662_b(0.0, 0.0, (double)(0.0f - depth)).func_187315_a((double)this.u1, (double)this.v2).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        tessellator.func_78381_a();
        final float f5 = 0.5f * (this.u1 - this.u2) / this.width;
        final float f6 = 0.5f * (this.v2 - this.v1) / this.height;
        BufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        for (int k = 0; k < this.width; ++k) {
            final float f7 = k / (float)this.width;
            final float f8 = this.u1 + (this.u2 - this.u1) * f7 - f5;
            BufferBuilder.func_181662_b((double)f7, 0.0, (double)(0.0f - depth)).func_187315_a((double)f8, (double)this.v2).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
            BufferBuilder.func_181662_b((double)f7, 0.0, 0.0).func_187315_a((double)f8, (double)this.v2).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
            BufferBuilder.func_181662_b((double)f7, 1.0, 0.0).func_187315_a((double)f8, (double)this.v1).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
            BufferBuilder.func_181662_b((double)f7, 1.0, (double)(0.0f - depth)).func_187315_a((double)f8, (double)this.v1).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
        }
        tessellator.func_78381_a();
        BufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        for (int k = 0; k < this.width; ++k) {
            final float f7 = k / (float)this.width;
            final float f8 = this.u1 + (this.u2 - this.u1) * f7 - f5;
            final float f9 = f7 + 1.0f / this.width;
            BufferBuilder.func_181662_b((double)f9, 1.0, (double)(0.0f - depth)).func_187315_a((double)f8, (double)this.v1).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
            BufferBuilder.func_181662_b((double)f9, 1.0, 0.0).func_187315_a((double)f8, (double)this.v1).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
            BufferBuilder.func_181662_b((double)f9, 0.0, 0.0).func_187315_a((double)f8, (double)this.v2).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
            BufferBuilder.func_181662_b((double)f9, 0.0, (double)(0.0f - depth)).func_187315_a((double)f8, (double)this.v2).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
        }
        tessellator.func_78381_a();
        BufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        for (int k = 0; k < this.height; ++k) {
            final float f7 = k / (float)this.height;
            final float f8 = this.v2 + (this.v1 - this.v2) * f7 - f6;
            final float f9 = f7 + 1.0f / this.height;
            BufferBuilder.func_181662_b(0.0, (double)f9, 0.0).func_187315_a((double)this.u1, (double)f8).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            BufferBuilder.func_181662_b(1.0, (double)f9, 0.0).func_187315_a((double)this.u2, (double)f8).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            BufferBuilder.func_181662_b(1.0, (double)f9, (double)(0.0f - depth)).func_187315_a((double)this.u2, (double)f8).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            BufferBuilder.func_181662_b(0.0, (double)f9, (double)(0.0f - depth)).func_187315_a((double)this.u1, (double)f8).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        }
        tessellator.func_78381_a();
        BufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        for (int k = 0; k < this.height; ++k) {
            final float f7 = k / (float)this.height;
            final float f8 = this.v2 + (this.v1 - this.v2) * f7 - f6;
            BufferBuilder.func_181662_b(1.0, (double)f7, 0.0).func_187315_a((double)this.u2, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
            BufferBuilder.func_181662_b(0.0, (double)f7, 0.0).func_187315_a((double)this.u1, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
            BufferBuilder.func_181662_b(0.0, (double)f7, (double)(0.0f - depth)).func_187315_a((double)this.u1, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
            BufferBuilder.func_181662_b(1.0, (double)f7, (double)(0.0f - depth)).func_187315_a((double)this.u2, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
        }
        tessellator.func_78381_a();
        GlStateManager.func_179121_F();
    }
}
