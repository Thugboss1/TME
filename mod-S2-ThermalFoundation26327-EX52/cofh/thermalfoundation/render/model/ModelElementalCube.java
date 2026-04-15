// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.render.model;

import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelElementalCube extends ModelBase
{
    public static final ModelElementalCube INSTANCE;
    final ModelRenderer[] segments;
    final ModelRenderer core;
    
    public ModelElementalCube() {
        this.segments = new ModelRenderer[8];
        for (int i = 0; i < this.segments.length; ++i) {
            int j = 0;
            int k;
            if ((k = i) == 2) {
                j = 24;
                k = 10;
            }
            else if (i == 3) {
                j = 24;
                k = 19;
            }
            (this.segments[i] = new ModelRenderer((ModelBase)this, j, k)).func_78789_a(-4.0f, (float)(16 + i), -4.0f, 8, 1, 8);
        }
        (this.core = new ModelRenderer((ModelBase)this, 0, 16)).func_78789_a(-2.0f, 18.0f, -2.0f, 4, 4, 4);
    }
    
    public void func_78088_a(final Entity entityIn, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entityIn);
        this.core.func_78785_a(scale);
        for (final ModelRenderer modelrenderer : this.segments) {
            modelrenderer.func_78785_a(scale);
        }
    }
    
    public void func_78086_a(final EntityLivingBase entitylivingbaseIn, final float p_78086_2_, final float p_78086_3_, final float partialTickTime) {
        final EntityMagmaCube entitymagmacube = (EntityMagmaCube)entitylivingbaseIn;
        float f = entitymagmacube.field_70812_c + (entitymagmacube.field_70811_b - entitymagmacube.field_70812_c) * partialTickTime;
        if (f < 0.0f) {
            f = 0.0f;
        }
        for (int i = 0; i < this.segments.length; ++i) {
            this.segments[i].field_78797_d = -(4 - i) * f * 1.7f;
        }
    }
    
    static {
        INSTANCE = new ModelElementalCube();
    }
}
