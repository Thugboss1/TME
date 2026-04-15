// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.model;

import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelMimic extends ModelBase
{
    public ModelRenderer mimicLeg1;
    public ModelRenderer mimicLeg2;
    public ModelRenderer mimicLeg3;
    public ModelRenderer mimicLeg4;
    public ModelRenderer mimicLeg5;
    public ModelRenderer mimicLeg6;
    public ModelRenderer mimicLeg7;
    public ModelRenderer mimicLeg8;
    
    public ModelMimic() {
        (this.mimicLeg1 = new ModelRenderer((ModelBase)this, 18, 0)).func_78790_a(-15.0f, -1.0f, -1.0f, 16, 2, 2, 0.0f);
        this.mimicLeg1.func_78793_a(-4.0f, 15.0f, 2.0f);
        (this.mimicLeg2 = new ModelRenderer((ModelBase)this, 18, 0)).func_78790_a(-1.0f, -1.0f, -1.0f, 16, 2, 2, 0.0f);
        this.mimicLeg2.func_78793_a(4.0f, 15.0f, 2.0f);
        (this.mimicLeg3 = new ModelRenderer((ModelBase)this, 18, 0)).func_78790_a(-15.0f, -1.0f, -1.0f, 16, 2, 2, 0.0f);
        this.mimicLeg3.func_78793_a(-4.0f, 15.0f, 1.0f);
        (this.mimicLeg4 = new ModelRenderer((ModelBase)this, 18, 0)).func_78790_a(-1.0f, -1.0f, -1.0f, 16, 2, 2, 0.0f);
        this.mimicLeg4.func_78793_a(4.0f, 15.0f, 1.0f);
        (this.mimicLeg5 = new ModelRenderer((ModelBase)this, 18, 0)).func_78790_a(-15.0f, -1.0f, -1.0f, 16, 2, 2, 0.0f);
        this.mimicLeg5.func_78793_a(-4.0f, 15.0f, 0.0f);
        (this.mimicLeg6 = new ModelRenderer((ModelBase)this, 18, 0)).func_78790_a(-1.0f, -1.0f, -1.0f, 16, 2, 2, 0.0f);
        this.mimicLeg6.func_78793_a(4.0f, 15.0f, 0.0f);
        (this.mimicLeg7 = new ModelRenderer((ModelBase)this, 18, 0)).func_78790_a(-15.0f, -1.0f, -1.0f, 16, 2, 2, 0.0f);
        this.mimicLeg7.func_78793_a(-4.0f, 15.0f, -1.0f);
        (this.mimicLeg8 = new ModelRenderer((ModelBase)this, 18, 0)).func_78790_a(-1.0f, -1.0f, -1.0f, 16, 2, 2, 0.0f);
        this.mimicLeg8.func_78793_a(4.0f, 15.0f, -1.0f);
    }
    
    public void func_78088_a(final Entity entityIn, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entityIn);
        this.mimicLeg1.func_78785_a(scale);
        this.mimicLeg2.func_78785_a(scale);
        this.mimicLeg3.func_78785_a(scale);
        this.mimicLeg4.func_78785_a(scale);
        this.mimicLeg5.func_78785_a(scale);
        this.mimicLeg6.func_78785_a(scale);
        this.mimicLeg7.func_78785_a(scale);
        this.mimicLeg8.func_78785_a(scale);
    }
    
    public void func_78087_a(final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scaleFactor, final Entity entityIn) {
        this.mimicLeg1.field_78808_h = -0.7853982f;
        this.mimicLeg2.field_78808_h = 0.7853982f;
        this.mimicLeg3.field_78808_h = -0.58119464f;
        this.mimicLeg4.field_78808_h = 0.58119464f;
        this.mimicLeg5.field_78808_h = -0.58119464f;
        this.mimicLeg6.field_78808_h = 0.58119464f;
        this.mimicLeg7.field_78808_h = -0.7853982f;
        this.mimicLeg8.field_78808_h = 0.7853982f;
        this.mimicLeg1.field_78796_g = 0.7853982f;
        this.mimicLeg2.field_78796_g = -0.7853982f;
        this.mimicLeg3.field_78796_g = 0.3926991f;
        this.mimicLeg4.field_78796_g = -0.3926991f;
        this.mimicLeg5.field_78796_g = -0.3926991f;
        this.mimicLeg6.field_78796_g = 0.3926991f;
        this.mimicLeg7.field_78796_g = -0.7853982f;
        this.mimicLeg8.field_78796_g = 0.7853982f;
        final float f3 = -(MathHelper.func_76134_b(limbSwing * 0.6662f * 2.0f + 0.0f) * 0.4f) * limbSwingAmount;
        final float f4 = -(MathHelper.func_76134_b(limbSwing * 0.6662f * 2.0f + 3.1415927f) * 0.4f) * limbSwingAmount;
        final float f5 = -(MathHelper.func_76134_b(limbSwing * 0.6662f * 2.0f + 1.5707964f) * 0.4f) * limbSwingAmount;
        final float f6 = -(MathHelper.func_76134_b(limbSwing * 0.6662f * 2.0f + 4.712389f) * 0.4f) * limbSwingAmount;
        final float f7 = Math.abs(MathHelper.func_76126_a(limbSwing * 0.6662f + 0.0f) * 0.4f) * limbSwingAmount;
        final float f8 = Math.abs(MathHelper.func_76126_a(limbSwing * 0.6662f + 3.1415927f) * 0.4f) * limbSwingAmount;
        final float f9 = Math.abs(MathHelper.func_76126_a(limbSwing * 0.6662f + 1.5707964f) * 0.4f) * limbSwingAmount;
        final float f10 = Math.abs(MathHelper.func_76126_a(limbSwing * 0.6662f + 4.712389f) * 0.4f) * limbSwingAmount;
        final ModelRenderer mimicLeg1 = this.mimicLeg1;
        mimicLeg1.field_78796_g += f3;
        final ModelRenderer mimicLeg2 = this.mimicLeg2;
        mimicLeg2.field_78796_g += -f3;
        final ModelRenderer mimicLeg3 = this.mimicLeg3;
        mimicLeg3.field_78796_g += f4;
        final ModelRenderer mimicLeg4 = this.mimicLeg4;
        mimicLeg4.field_78796_g += -f4;
        final ModelRenderer mimicLeg5 = this.mimicLeg5;
        mimicLeg5.field_78796_g += f5;
        final ModelRenderer mimicLeg6 = this.mimicLeg6;
        mimicLeg6.field_78796_g += -f5;
        final ModelRenderer mimicLeg7 = this.mimicLeg7;
        mimicLeg7.field_78796_g += f6;
        final ModelRenderer mimicLeg8 = this.mimicLeg8;
        mimicLeg8.field_78796_g += -f6;
        final ModelRenderer mimicLeg9 = this.mimicLeg1;
        mimicLeg9.field_78808_h += f7;
        final ModelRenderer mimicLeg10 = this.mimicLeg2;
        mimicLeg10.field_78808_h += -f7;
        final ModelRenderer mimicLeg11 = this.mimicLeg3;
        mimicLeg11.field_78808_h += f8;
        final ModelRenderer mimicLeg12 = this.mimicLeg4;
        mimicLeg12.field_78808_h += -f8;
        final ModelRenderer mimicLeg13 = this.mimicLeg5;
        mimicLeg13.field_78808_h += f9;
        final ModelRenderer mimicLeg14 = this.mimicLeg6;
        mimicLeg14.field_78808_h += -f9;
        final ModelRenderer mimicLeg15 = this.mimicLeg7;
        mimicLeg15.field_78808_h += f10;
        final ModelRenderer mimicLeg16 = this.mimicLeg8;
        mimicLeg16.field_78808_h += -f10;
    }
}
