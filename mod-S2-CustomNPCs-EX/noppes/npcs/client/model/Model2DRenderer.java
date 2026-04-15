// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class Model2DRenderer extends ModelRenderer
{
    private boolean isCompiled;
    private int displayList;
    private float x1;
    private float x2;
    private float y1;
    private float y2;
    private int width;
    private int height;
    private float rotationOffsetX;
    private float rotationOffsetY;
    private float rotationOffsetZ;
    private float scaleX;
    private float scaleY;
    private float thickness;
    
    public Model2DRenderer(final ModelBase modelBase, final float x, final float y, final int width, final int height, final int textureWidth, final int textureHeight) {
        super(modelBase);
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.thickness = 1.0f;
        this.width = width;
        this.height = height;
        this.field_78801_a = (float)textureWidth;
        this.field_78799_b = (float)textureHeight;
        this.x1 = x / textureWidth;
        this.y1 = y / textureHeight;
        this.x2 = (x + width) / textureWidth;
        this.y2 = (y + height) / textureHeight;
    }
    
    public Model2DRenderer(final ModelBase modelBase, final float x, final float y, final int width, final int height) {
        this(modelBase, x, y, width, height, modelBase.field_78090_t, modelBase.field_78089_u);
    }
    
    public void func_78785_a(final float scale) {
        if (!this.field_78806_j || this.field_78807_k) {
            return;
        }
        if (!this.isCompiled) {
            this.compile(scale);
        }
        GlStateManager.func_179094_E();
        this.func_78794_c(scale);
        GlStateManager.func_179148_o(this.displayList);
        GlStateManager.func_179121_F();
    }
    
    public void setRotationOffset(final float x, final float y, final float z) {
        this.rotationOffsetX = x;
        this.rotationOffsetY = y;
        this.rotationOffsetZ = z;
    }
    
    public void setScale(final float scale) {
        this.scaleX = scale;
        this.scaleY = scale;
    }
    
    public void setScale(final float x, final float y) {
        this.scaleX = x;
        this.scaleY = y;
    }
    
    public void setThickness(final float thickness) {
        this.thickness = thickness;
    }
    
    @SideOnly(Side.CLIENT)
    private void compile(final float scale) {
        GlStateManager.func_187423_f(this.displayList = GLAllocation.func_74526_a(1), 4864);
        GlStateManager.func_179109_b(this.rotationOffsetX * scale, this.rotationOffsetY * scale, this.rotationOffsetZ * scale);
        GlStateManager.func_179152_a(this.scaleX * this.width / this.height, this.scaleY, this.thickness);
        GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
        if (this.field_78809_i) {
            GlStateManager.func_179109_b(0.0f, 0.0f, -1.0f * scale);
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
        }
        renderItemIn2D(Tessellator.func_178181_a().func_178180_c(), this.x1, this.y1, this.x2, this.y2, this.width, this.height, scale);
        GL11.glEndList();
        this.isCompiled = true;
    }
    
    public static void renderItemIn2D(final BufferBuilder worldrenderer, final float p_78439_1_, final float p_78439_2_, final float p_78439_3_, final float p_78439_4_, final int p_78439_5_, final int p_78439_6_, final float p_78439_7_) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        worldrenderer.func_181662_b(0.0, 0.0, 0.0).func_187315_a((double)p_78439_1_, (double)p_78439_4_).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        worldrenderer.func_181662_b(1.0, 0.0, 0.0).func_187315_a((double)p_78439_3_, (double)p_78439_4_).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        worldrenderer.func_181662_b(1.0, 1.0, 0.0).func_187315_a((double)p_78439_3_, (double)p_78439_2_).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        worldrenderer.func_181662_b(0.0, 1.0, 0.0).func_187315_a((double)p_78439_1_, (double)p_78439_2_).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        worldrenderer.func_181662_b(0.0, 1.0, (double)(0.0f - p_78439_7_)).func_187315_a((double)p_78439_1_, (double)p_78439_2_).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        worldrenderer.func_181662_b(1.0, 1.0, (double)(0.0f - p_78439_7_)).func_187315_a((double)p_78439_3_, (double)p_78439_2_).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        worldrenderer.func_181662_b(1.0, 0.0, (double)(0.0f - p_78439_7_)).func_187315_a((double)p_78439_3_, (double)p_78439_4_).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        worldrenderer.func_181662_b(0.0, 0.0, (double)(0.0f - p_78439_7_)).func_187315_a((double)p_78439_1_, (double)p_78439_4_).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        final float f5 = 0.5f * (p_78439_1_ - p_78439_3_) / p_78439_5_;
        final float f6 = 0.5f * (p_78439_4_ - p_78439_2_) / p_78439_6_;
        for (int k = 0; k < p_78439_5_; ++k) {
            final float f7 = k / (float)p_78439_5_;
            final float f8 = p_78439_1_ + (p_78439_3_ - p_78439_1_) * f7 - f5;
            worldrenderer.func_181662_b((double)f7, 0.0, (double)(0.0f - p_78439_7_)).func_187315_a((double)f8, (double)p_78439_4_).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
            worldrenderer.func_181662_b((double)f7, 0.0, 0.0).func_187315_a((double)f8, (double)p_78439_4_).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
            worldrenderer.func_181662_b((double)f7, 1.0, 0.0).func_187315_a((double)f8, (double)p_78439_2_).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
            worldrenderer.func_181662_b((double)f7, 1.0, (double)(0.0f - p_78439_7_)).func_187315_a((double)f8, (double)p_78439_2_).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
        }
        for (int k = 0; k < p_78439_5_; ++k) {
            final float f7 = k / (float)p_78439_5_;
            final float f8 = p_78439_1_ + (p_78439_3_ - p_78439_1_) * f7 - f5;
            final float f9 = f7 + 1.0f / p_78439_5_;
            worldrenderer.func_181662_b((double)f9, 1.0, (double)(0.0f - p_78439_7_)).func_187315_a((double)f8, (double)p_78439_2_).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
            worldrenderer.func_181662_b((double)f9, 1.0, 0.0).func_187315_a((double)f8, (double)p_78439_2_).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
            worldrenderer.func_181662_b((double)f9, 0.0, 0.0).func_187315_a((double)f8, (double)p_78439_4_).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
            worldrenderer.func_181662_b((double)f9, 0.0, (double)(0.0f - p_78439_7_)).func_187315_a((double)f8, (double)p_78439_4_).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
        }
        for (int k = 0; k < p_78439_6_; ++k) {
            final float f7 = k / (float)p_78439_6_;
            final float f8 = p_78439_4_ + (p_78439_2_ - p_78439_4_) * f7 - f6;
            final float f9 = f7 + 1.0f / p_78439_6_;
            worldrenderer.func_181662_b(0.0, (double)f9, 0.0).func_187315_a((double)p_78439_1_, (double)f8).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            worldrenderer.func_181662_b(1.0, (double)f9, 0.0).func_187315_a((double)p_78439_3_, (double)f8).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            worldrenderer.func_181662_b(1.0, (double)f9, (double)(0.0f - p_78439_7_)).func_187315_a((double)p_78439_3_, (double)f8).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            worldrenderer.func_181662_b(0.0, (double)f9, (double)(0.0f - p_78439_7_)).func_187315_a((double)p_78439_1_, (double)f8).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        }
        for (int k = 0; k < p_78439_6_; ++k) {
            final float f7 = k / (float)p_78439_6_;
            final float f8 = p_78439_4_ + (p_78439_2_ - p_78439_4_) * f7 - f6;
            worldrenderer.func_181662_b(1.0, (double)f7, 0.0).func_187315_a((double)p_78439_3_, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
            worldrenderer.func_181662_b(0.0, (double)f7, 0.0).func_187315_a((double)p_78439_1_, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
            worldrenderer.func_181662_b(0.0, (double)f7, (double)(0.0f - p_78439_7_)).func_187315_a((double)p_78439_1_, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
            worldrenderer.func_181662_b(1.0, (double)f7, (double)(0.0f - p_78439_7_)).func_187315_a((double)p_78439_3_, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
        }
        tessellator.func_78381_a();
    }
}
