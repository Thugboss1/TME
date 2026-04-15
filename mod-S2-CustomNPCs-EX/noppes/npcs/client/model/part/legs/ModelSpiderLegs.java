// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model.part.legs;

import noppes.npcs.constants.EnumParts;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import noppes.npcs.ModelData;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;

public class ModelSpiderLegs extends ModelRenderer
{
    private ModelRenderer spiderLeg1;
    private ModelRenderer spiderLeg2;
    private ModelRenderer spiderLeg3;
    private ModelRenderer spiderLeg4;
    private ModelRenderer spiderLeg5;
    private ModelRenderer spiderLeg6;
    private ModelRenderer spiderLeg7;
    private ModelRenderer spiderLeg8;
    private ModelRenderer spiderBody;
    private ModelRenderer spiderNeck;
    private ModelBiped base;
    
    public ModelSpiderLegs(final ModelBiped base) {
        super((ModelBase)base);
        this.base = base;
        final float var1 = 0.0f;
        final byte var2 = 15;
        (this.spiderNeck = new ModelRenderer((ModelBase)base, 0, 0)).func_78790_a(-3.0f, -3.0f, -3.0f, 6, 6, 6, var1);
        this.spiderNeck.func_78793_a(0.0f, (float)var2, 2.0f);
        this.func_78792_a(this.spiderNeck);
        (this.spiderBody = new ModelRenderer((ModelBase)base, 0, 12)).func_78790_a(-5.0f, -4.0f, -6.0f, 10, 8, 12, var1);
        this.spiderBody.func_78793_a(0.0f, (float)var2, 11.0f);
        this.func_78792_a(this.spiderBody);
        (this.spiderLeg1 = new ModelRenderer((ModelBase)base, 18, 0)).func_78790_a(-15.0f, -1.0f, -1.0f, 16, 2, 2, var1);
        this.spiderLeg1.func_78793_a(-4.0f, (float)var2, 4.0f);
        this.func_78792_a(this.spiderLeg1);
        (this.spiderLeg2 = new ModelRenderer((ModelBase)base, 18, 0)).func_78790_a(-1.0f, -1.0f, -1.0f, 16, 2, 2, var1);
        this.spiderLeg2.func_78793_a(4.0f, (float)var2, 4.0f);
        this.func_78792_a(this.spiderLeg2);
        (this.spiderLeg3 = new ModelRenderer((ModelBase)base, 18, 0)).func_78790_a(-15.0f, -1.0f, -1.0f, 16, 2, 2, var1);
        this.spiderLeg3.func_78793_a(-4.0f, (float)var2, 3.0f);
        this.func_78792_a(this.spiderLeg3);
        (this.spiderLeg4 = new ModelRenderer((ModelBase)base, 18, 0)).func_78790_a(-1.0f, -1.0f, -1.0f, 16, 2, 2, var1);
        this.spiderLeg4.func_78793_a(4.0f, (float)var2, 3.0f);
        this.func_78792_a(this.spiderLeg4);
        (this.spiderLeg5 = new ModelRenderer((ModelBase)base, 18, 0)).func_78790_a(-15.0f, -1.0f, -1.0f, 16, 2, 2, var1);
        this.spiderLeg5.func_78793_a(-4.0f, (float)var2, 2.0f);
        this.func_78792_a(this.spiderLeg5);
        (this.spiderLeg6 = new ModelRenderer((ModelBase)base, 18, 0)).func_78790_a(-1.0f, -1.0f, -1.0f, 16, 2, 2, var1);
        this.spiderLeg6.func_78793_a(4.0f, (float)var2, 2.0f);
        this.func_78792_a(this.spiderLeg6);
        (this.spiderLeg7 = new ModelRenderer((ModelBase)base, 18, 0)).func_78790_a(-15.0f, -1.0f, -1.0f, 16, 2, 2, var1);
        this.spiderLeg7.func_78793_a(-4.0f, (float)var2, 1.0f);
        this.func_78792_a(this.spiderLeg7);
        (this.spiderLeg8 = new ModelRenderer((ModelBase)base, 18, 0)).func_78790_a(-1.0f, -1.0f, -1.0f, 16, 2, 2, var1);
        this.spiderLeg8.func_78793_a(4.0f, (float)var2, 1.0f);
        this.func_78792_a(this.spiderLeg8);
    }
    
    public void setRotationAngles(final ModelData data, final float par1, final float par2, final float par3, final float par4, final float par5, final float par6, final Entity entity) {
        this.field_78795_f = 0.0f;
        this.field_78797_d = 0.0f;
        this.field_78798_e = 0.0f;
        this.spiderBody.field_78797_d = 15.0f;
        this.spiderBody.field_78798_e = 11.0f;
        this.spiderNeck.field_78795_f = 0.0f;
        final float var8 = 0.7853982f;
        this.spiderLeg1.field_78808_h = -var8;
        this.spiderLeg2.field_78808_h = var8;
        this.spiderLeg3.field_78808_h = -var8 * 0.74f;
        this.spiderLeg4.field_78808_h = var8 * 0.74f;
        this.spiderLeg5.field_78808_h = -var8 * 0.74f;
        this.spiderLeg6.field_78808_h = var8 * 0.74f;
        this.spiderLeg7.field_78808_h = -var8;
        this.spiderLeg8.field_78808_h = var8;
        final float var9 = -0.0f;
        final float var10 = 0.3926991f;
        this.spiderLeg1.field_78796_g = var10 * 2.0f + var9;
        this.spiderLeg2.field_78796_g = -var10 * 2.0f - var9;
        this.spiderLeg3.field_78796_g = var10 * 1.0f + var9;
        this.spiderLeg4.field_78796_g = -var10 * 1.0f - var9;
        this.spiderLeg5.field_78796_g = -var10 * 1.0f + var9;
        this.spiderLeg6.field_78796_g = var10 * 1.0f - var9;
        this.spiderLeg7.field_78796_g = -var10 * 2.0f + var9;
        this.spiderLeg8.field_78796_g = var10 * 2.0f - var9;
        final float var11 = -(MathHelper.func_76134_b(par1 * 0.6662f * 2.0f + 0.0f) * 0.4f) * par2;
        final float var12 = -(MathHelper.func_76134_b(par1 * 0.6662f * 2.0f + 3.1415927f) * 0.4f) * par2;
        final float var13 = -(MathHelper.func_76134_b(par1 * 0.6662f * 2.0f + 1.5707964f) * 0.4f) * par2;
        final float var14 = -(MathHelper.func_76134_b(par1 * 0.6662f * 2.0f + 4.712389f) * 0.4f) * par2;
        final float var15 = Math.abs(MathHelper.func_76126_a(par1 * 0.6662f + 0.0f) * 0.4f) * par2;
        final float var16 = Math.abs(MathHelper.func_76126_a(par1 * 0.6662f + 3.1415927f) * 0.4f) * par2;
        final float var17 = Math.abs(MathHelper.func_76126_a(par1 * 0.6662f + 1.5707964f) * 0.4f) * par2;
        final float var18 = Math.abs(MathHelper.func_76126_a(par1 * 0.6662f + 4.712389f) * 0.4f) * par2;
        final ModelRenderer spiderLeg1 = this.spiderLeg1;
        spiderLeg1.field_78796_g += var11;
        final ModelRenderer spiderLeg2 = this.spiderLeg2;
        spiderLeg2.field_78796_g += -var11;
        final ModelRenderer spiderLeg3 = this.spiderLeg3;
        spiderLeg3.field_78796_g += var12;
        final ModelRenderer spiderLeg4 = this.spiderLeg4;
        spiderLeg4.field_78796_g += -var12;
        final ModelRenderer spiderLeg5 = this.spiderLeg5;
        spiderLeg5.field_78796_g += var13;
        final ModelRenderer spiderLeg6 = this.spiderLeg6;
        spiderLeg6.field_78796_g += -var13;
        final ModelRenderer spiderLeg7 = this.spiderLeg7;
        spiderLeg7.field_78796_g += var14;
        final ModelRenderer spiderLeg8 = this.spiderLeg8;
        spiderLeg8.field_78796_g += -var14;
        final ModelRenderer spiderLeg9 = this.spiderLeg1;
        spiderLeg9.field_78808_h += var15;
        final ModelRenderer spiderLeg10 = this.spiderLeg2;
        spiderLeg10.field_78808_h += -var15;
        final ModelRenderer spiderLeg11 = this.spiderLeg3;
        spiderLeg11.field_78808_h += var16;
        final ModelRenderer spiderLeg12 = this.spiderLeg4;
        spiderLeg12.field_78808_h += -var16;
        final ModelRenderer spiderLeg13 = this.spiderLeg5;
        spiderLeg13.field_78808_h += var17;
        final ModelRenderer spiderLeg14 = this.spiderLeg6;
        spiderLeg14.field_78808_h += -var17;
        final ModelRenderer spiderLeg15 = this.spiderLeg7;
        spiderLeg15.field_78808_h += var18;
        final ModelRenderer spiderLeg16 = this.spiderLeg8;
        spiderLeg16.field_78808_h += -var18;
        if (this.base.field_78117_n) {
            this.field_78798_e = 5.0f;
            this.field_78797_d = -1.0f;
            this.spiderBody.field_78797_d = 16.0f;
            this.spiderBody.field_78798_e = 10.0f;
            this.spiderNeck.field_78795_f = -0.3926991f;
        }
        if (((EntityNPCInterface)entity).func_70608_bn() || ((EntityNPCInterface)entity).currentAnimation == 7) {
            this.field_78797_d = 12.0f * data.getPartConfig(EnumParts.LEG_LEFT).scaleY;
            this.field_78798_e = 15.0f * data.getPartConfig(EnumParts.LEG_LEFT).scaleY;
            this.field_78795_f = -1.5707964f;
        }
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
