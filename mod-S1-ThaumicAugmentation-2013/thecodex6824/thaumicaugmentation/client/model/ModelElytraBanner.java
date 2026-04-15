// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.model;

import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.PositionTextureVertex;
import net.minecraft.client.model.TexturedQuad;
import java.util.Iterator;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelElytraBanner extends ModelBase
{
    protected ModelRenderer rightWing;
    protected ModelRenderer leftWing;
    
    public ModelElytraBanner(final float texScale, final int texWidth, final int texHeight) {
        this.field_78090_t = texWidth;
        this.field_78089_u = texHeight;
        (this.leftWing = new ModelRenderer((ModelBase)this, 0, 0)).func_78790_a(-10.0f, 0.0f, 0.0f, 10, 20, 2, 1.0f);
        this.rightWing = new ModelRenderer((ModelBase)this, 0, 0);
        this.rightWing.field_78809_i = true;
        this.rightWing.func_78790_a(0.0f, 0.0f, 0.0f, 10, 20, 2, 1.0f);
        for (final ModelBox box : this.leftWing.field_78804_l) {
            for (final TexturedQuad q : box.field_78254_i) {
                for (int i = 0; i < q.field_78239_a.length; ++i) {
                    final PositionTextureVertex positionTextureVertex = q.field_78239_a[i];
                    positionTextureVertex.field_78241_b *= texScale;
                    final PositionTextureVertex positionTextureVertex2 = q.field_78239_a[i];
                    positionTextureVertex2.field_78242_c *= texScale;
                }
            }
        }
        for (final ModelBox box : this.rightWing.field_78804_l) {
            for (final TexturedQuad q : box.field_78254_i) {
                for (int i = 0; i < q.field_78239_a.length; ++i) {
                    final PositionTextureVertex positionTextureVertex3 = q.field_78239_a[i];
                    positionTextureVertex3.field_78241_b *= texScale;
                    final PositionTextureVertex positionTextureVertex4 = q.field_78239_a[i];
                    positionTextureVertex4.field_78242_c *= texScale;
                }
            }
        }
    }
    
    public void func_78088_a(final Entity entity, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        GlStateManager.func_179101_C();
        GlStateManager.func_179129_p();
        if (entity instanceof EntityLivingBase && ((EntityLivingBase)entity).func_70631_g_()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            GlStateManager.func_179109_b(0.0f, 1.5f, -0.1f);
            this.leftWing.func_78785_a(scale);
            this.rightWing.func_78785_a(scale);
            GlStateManager.func_179121_F();
        }
        else {
            this.leftWing.func_78785_a(scale);
            this.rightWing.func_78785_a(scale);
        }
    }
    
    public void func_78087_a(final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scaleFactor, final Entity entity) {
        super.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor, entity);
        float f = 0.2617994f;
        float f2 = -0.2617994f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        if (entity instanceof EntityLivingBase && ((EntityLivingBase)entity).func_184613_cA()) {
            float f5 = 1.0f;
            if (entity.field_70181_x < 0.0) {
                final Vec3d vec3d = new Vec3d(entity.field_70159_w, entity.field_70181_x, entity.field_70179_y).func_72432_b();
                f5 = 1.0f - (float)Math.pow(-vec3d.field_72448_b, 1.5);
            }
            f = f5 * 0.34906584f + (1.0f - f5) * f;
            f2 = f5 * -1.5707964f + (1.0f - f5) * f2;
        }
        else if (entity.func_70093_af()) {
            f = 0.69813174f;
            f2 = -0.7853982f;
            f3 = 3.0f;
            f4 = 0.08726646f;
        }
        this.leftWing.field_78800_c = 5.0f;
        this.leftWing.field_78797_d = f3;
        if (entity instanceof AbstractClientPlayer) {
            final AbstractClientPlayer abs = (AbstractClientPlayer)entity;
            abs.field_184835_a += (float)((f - abs.field_184835_a) * 0.1);
            abs.field_184836_b += (float)((f4 - abs.field_184836_b) * 0.1);
            abs.field_184837_c += (float)((f2 - abs.field_184837_c) * 0.1);
            this.leftWing.field_78795_f = abs.field_184835_a;
            this.leftWing.field_78796_g = abs.field_184836_b;
            this.leftWing.field_78808_h = abs.field_184837_c;
        }
        else {
            this.leftWing.field_78795_f = f;
            this.leftWing.field_78808_h = f2;
            this.leftWing.field_78796_g = f4;
        }
        this.rightWing.field_78800_c = -this.leftWing.field_78800_c;
        this.rightWing.field_78796_g = -this.leftWing.field_78796_g;
        this.rightWing.field_78797_d = this.leftWing.field_78797_d;
        this.rightWing.field_78795_f = this.leftWing.field_78795_f;
        this.rightWing.field_78808_h = -this.leftWing.field_78808_h;
    }
}
