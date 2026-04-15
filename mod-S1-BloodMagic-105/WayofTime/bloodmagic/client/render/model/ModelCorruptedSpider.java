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
public class ModelCorruptedSpider extends ModelBase
{
    public ModelRenderer spiderHead;
    public ModelRenderer spiderNeck;
    public ModelRenderer spiderBody;
    public ModelRenderer spiderLeg1;
    public ModelRenderer spiderLeg2;
    public ModelRenderer spiderLeg3;
    public ModelRenderer spiderLeg4;
    public ModelRenderer spiderLeg5;
    public ModelRenderer spiderLeg6;
    public ModelRenderer spiderLeg7;
    public ModelRenderer spiderLeg8;
    
    public ModelCorruptedSpider(final float scale) {
        final float f = 0.0f;
        final int i = 15;
        (this.spiderHead = new ModelRenderer((ModelBase)this, 32, 4)).func_78790_a(-4.0f, -4.0f, -8.0f, 8, 8, 8, scale);
        this.spiderHead.func_78793_a(0.0f, 15.0f, -3.0f);
        (this.spiderNeck = new ModelRenderer((ModelBase)this, 0, 0)).func_78790_a(-3.0f, -3.0f, -3.0f, 6, 6, 6, scale);
        this.spiderNeck.func_78793_a(0.0f, 15.0f, 0.0f);
        (this.spiderBody = new ModelRenderer((ModelBase)this, 0, 12)).func_78790_a(-5.0f, -4.0f, -6.0f, 10, 8, 12, scale);
        this.spiderBody.func_78793_a(0.0f, 15.0f, 9.0f);
        (this.spiderLeg1 = new ModelRenderer((ModelBase)this, 18, 0)).func_78790_a(-15.0f, -1.0f, -1.0f, 16, 2, 2, scale);
        this.spiderLeg1.func_78793_a(-4.0f, 15.0f, 2.0f);
        (this.spiderLeg2 = new ModelRenderer((ModelBase)this, 18, 0)).func_78790_a(-1.0f, -1.0f, -1.0f, 16, 2, 2, scale);
        this.spiderLeg2.func_78793_a(4.0f, 15.0f, 2.0f);
        (this.spiderLeg3 = new ModelRenderer((ModelBase)this, 18, 0)).func_78790_a(-15.0f, -1.0f, -1.0f, 16, 2, 2, scale);
        this.spiderLeg3.func_78793_a(-4.0f, 15.0f, 1.0f);
        (this.spiderLeg4 = new ModelRenderer((ModelBase)this, 18, 0)).func_78790_a(-1.0f, -1.0f, -1.0f, 16, 2, 2, scale);
        this.spiderLeg4.func_78793_a(4.0f, 15.0f, 1.0f);
        (this.spiderLeg5 = new ModelRenderer((ModelBase)this, 18, 0)).func_78790_a(-15.0f, -1.0f, -1.0f, 16, 2, 2, scale);
        this.spiderLeg5.func_78793_a(-4.0f, 15.0f, 0.0f);
        (this.spiderLeg6 = new ModelRenderer((ModelBase)this, 18, 0)).func_78790_a(-1.0f, -1.0f, -1.0f, 16, 2, 2, scale);
        this.spiderLeg6.func_78793_a(4.0f, 15.0f, 0.0f);
        (this.spiderLeg7 = new ModelRenderer((ModelBase)this, 18, 0)).func_78790_a(-15.0f, -1.0f, -1.0f, 16, 2, 2, scale);
        this.spiderLeg7.func_78793_a(-4.0f, 15.0f, -1.0f);
        (this.spiderLeg8 = new ModelRenderer((ModelBase)this, 18, 0)).func_78790_a(-1.0f, -1.0f, -1.0f, 16, 2, 2, scale);
        this.spiderLeg8.func_78793_a(4.0f, 15.0f, -1.0f);
    }
    
    public void func_78088_a(final Entity entityIn, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entityIn);
        this.spiderHead.func_78785_a(scale);
        this.spiderNeck.func_78785_a(scale);
        this.spiderBody.func_78785_a(scale);
        this.spiderLeg1.func_78785_a(scale);
        this.spiderLeg2.func_78785_a(scale);
        this.spiderLeg3.func_78785_a(scale);
        this.spiderLeg4.func_78785_a(scale);
        this.spiderLeg5.func_78785_a(scale);
        this.spiderLeg6.func_78785_a(scale);
        this.spiderLeg7.func_78785_a(scale);
        this.spiderLeg8.func_78785_a(scale);
    }
    
    public void func_78087_a(final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scaleFactor, final Entity entityIn) {
        this.spiderHead.field_78796_g = netHeadYaw * 0.017453292f;
        this.spiderHead.field_78795_f = headPitch * 0.017453292f;
        final float f = 0.7853982f;
        this.spiderLeg1.field_78808_h = -0.7853982f;
        this.spiderLeg2.field_78808_h = 0.7853982f;
        this.spiderLeg3.field_78808_h = -0.58119464f;
        this.spiderLeg4.field_78808_h = 0.58119464f;
        this.spiderLeg5.field_78808_h = -0.58119464f;
        this.spiderLeg6.field_78808_h = 0.58119464f;
        this.spiderLeg7.field_78808_h = -0.7853982f;
        this.spiderLeg8.field_78808_h = 0.7853982f;
        final float f2 = -0.0f;
        final float f3 = 0.3926991f;
        this.spiderLeg1.field_78796_g = 0.7853982f;
        this.spiderLeg2.field_78796_g = -0.7853982f;
        this.spiderLeg3.field_78796_g = 0.3926991f;
        this.spiderLeg4.field_78796_g = -0.3926991f;
        this.spiderLeg5.field_78796_g = -0.3926991f;
        this.spiderLeg6.field_78796_g = 0.3926991f;
        this.spiderLeg7.field_78796_g = -0.7853982f;
        this.spiderLeg8.field_78796_g = 0.7853982f;
        final float f4 = -(MathHelper.func_76134_b(limbSwing * 0.6662f * 2.0f + 0.0f) * 0.4f) * limbSwingAmount;
        final float f5 = -(MathHelper.func_76134_b(limbSwing * 0.6662f * 2.0f + 3.1415927f) * 0.4f) * limbSwingAmount;
        final float f6 = -(MathHelper.func_76134_b(limbSwing * 0.6662f * 2.0f + 1.5707964f) * 0.4f) * limbSwingAmount;
        final float f7 = -(MathHelper.func_76134_b(limbSwing * 0.6662f * 2.0f + 4.712389f) * 0.4f) * limbSwingAmount;
        final float f8 = Math.abs(MathHelper.func_76126_a(limbSwing * 0.6662f + 0.0f) * 0.4f) * limbSwingAmount;
        final float f9 = Math.abs(MathHelper.func_76126_a(limbSwing * 0.6662f + 3.1415927f) * 0.4f) * limbSwingAmount;
        final float f10 = Math.abs(MathHelper.func_76126_a(limbSwing * 0.6662f + 1.5707964f) * 0.4f) * limbSwingAmount;
        final float f11 = Math.abs(MathHelper.func_76126_a(limbSwing * 0.6662f + 4.712389f) * 0.4f) * limbSwingAmount;
        final ModelRenderer spiderLeg1 = this.spiderLeg1;
        spiderLeg1.field_78796_g += f4;
        final ModelRenderer spiderLeg2 = this.spiderLeg2;
        spiderLeg2.field_78796_g += -f4;
        final ModelRenderer spiderLeg3 = this.spiderLeg3;
        spiderLeg3.field_78796_g += f5;
        final ModelRenderer spiderLeg4 = this.spiderLeg4;
        spiderLeg4.field_78796_g += -f5;
        final ModelRenderer spiderLeg5 = this.spiderLeg5;
        spiderLeg5.field_78796_g += f6;
        final ModelRenderer spiderLeg6 = this.spiderLeg6;
        spiderLeg6.field_78796_g += -f6;
        final ModelRenderer spiderLeg7 = this.spiderLeg7;
        spiderLeg7.field_78796_g += f7;
        final ModelRenderer spiderLeg8 = this.spiderLeg8;
        spiderLeg8.field_78796_g += -f7;
        final ModelRenderer spiderLeg9 = this.spiderLeg1;
        spiderLeg9.field_78808_h += f8;
        final ModelRenderer spiderLeg10 = this.spiderLeg2;
        spiderLeg10.field_78808_h += -f8;
        final ModelRenderer spiderLeg11 = this.spiderLeg3;
        spiderLeg11.field_78808_h += f9;
        final ModelRenderer spiderLeg12 = this.spiderLeg4;
        spiderLeg12.field_78808_h += -f9;
        final ModelRenderer spiderLeg13 = this.spiderLeg5;
        spiderLeg13.field_78808_h += f10;
        final ModelRenderer spiderLeg14 = this.spiderLeg6;
        spiderLeg14.field_78808_h += -f10;
        final ModelRenderer spiderLeg15 = this.spiderLeg7;
        spiderLeg15.field_78808_h += f11;
        final ModelRenderer spiderLeg16 = this.spiderLeg8;
        spiderLeg16.field_78808_h += -f11;
    }
}
