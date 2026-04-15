// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.model;

import com.brandon3055.draconicevolution.entity.EntityChaosGuardian;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelChaosGuardian extends ModelBase
{
    private ModelRenderer head;
    private ModelRenderer spine;
    private ModelRenderer jaw;
    private ModelRenderer body;
    private ModelRenderer rearLeg;
    private ModelRenderer frontLeg;
    private ModelRenderer rearLegTip;
    private ModelRenderer frontLegTip;
    private ModelRenderer rearFoot;
    private ModelRenderer frontFoot;
    private ModelRenderer wing;
    private ModelRenderer wingTip;
    private float partialTicks;
    private static final String __OBFID = "CL_00000870";
    
    public ModelChaosGuardian(final float p_i1169_1_) {
        this.field_78090_t = 256;
        this.field_78089_u = 256;
        this.func_78085_a("body.body", 0, 0);
        this.func_78085_a("wing.skin", -56, 88);
        this.func_78085_a("wingtip.skin", -56, 144);
        this.func_78085_a("rearleg.main", 0, 0);
        this.func_78085_a("rearfoot.main", 112, 0);
        this.func_78085_a("rearlegtip.main", 196, 0);
        this.func_78085_a("head.upperhead", 112, 30);
        this.func_78085_a("wing.bone", 112, 88);
        this.func_78085_a("head.upperlip", 176, 44);
        this.func_78085_a("jaw.jaw", 176, 65);
        this.func_78085_a("frontleg.main", 112, 104);
        this.func_78085_a("wingtip.bone", 112, 136);
        this.func_78085_a("frontfoot.main", 144, 104);
        this.func_78085_a("neck.box", 192, 104);
        this.func_78085_a("frontlegtip.main", 226, 138);
        this.func_78085_a("body.scale", 220, 53);
        this.func_78085_a("head.scale", 0, 0);
        this.func_78085_a("neck.scale", 48, 0);
        this.func_78085_a("head.nostril", 112, 0);
        final float f1 = -16.0f;
        (this.head = new ModelRenderer((ModelBase)this, "head")).func_78786_a("upperlip", -6.0f, -1.0f, -8.0f + f1, 12, 5, 16);
        this.head.func_78786_a("upperhead", -8.0f, -8.0f, 6.0f + f1, 16, 16, 16);
        this.head.field_78809_i = true;
        this.head.func_78786_a("scale", -5.0f, -12.0f, 12.0f + f1, 2, 4, 6);
        this.head.func_78786_a("nostril", -5.0f, -3.0f, -6.0f + f1, 2, 2, 4);
        this.head.field_78809_i = false;
        this.head.func_78786_a("scale", 3.0f, -12.0f, 12.0f + f1, 2, 4, 6);
        this.head.func_78786_a("nostril", 3.0f, -3.0f, -6.0f + f1, 2, 2, 4);
        (this.jaw = new ModelRenderer((ModelBase)this, "jaw")).func_78793_a(0.0f, 4.0f, 8.0f + f1);
        this.jaw.func_78786_a("jaw", -6.0f, 0.0f, -16.0f, 12, 4, 16);
        this.head.func_78792_a(this.jaw);
        (this.spine = new ModelRenderer((ModelBase)this, "neck")).func_78786_a("box", -5.0f, -5.0f, -5.0f, 10, 10, 10);
        this.spine.func_78786_a("scale", -1.0f, -9.0f, -3.0f, 2, 4, 6);
        (this.body = new ModelRenderer((ModelBase)this, "body")).func_78793_a(0.0f, 4.0f, 8.0f);
        this.body.func_78786_a("body", -12.0f, 0.0f, -16.0f, 24, 24, 64);
        this.body.func_78786_a("scale", -1.0f, -6.0f, -10.0f, 2, 6, 12);
        this.body.func_78786_a("scale", -1.0f, -6.0f, 10.0f, 2, 6, 12);
        this.body.func_78786_a("scale", -1.0f, -6.0f, 30.0f, 2, 6, 12);
        (this.wing = new ModelRenderer((ModelBase)this, "wing")).func_78793_a(-12.0f, 5.0f, 2.0f);
        this.wing.func_78786_a("bone", -56.0f, -4.0f, -4.0f, 56, 8, 8);
        this.wing.func_78786_a("skin", -56.0f, 0.0f, 2.0f, 56, 0, 56);
        (this.wingTip = new ModelRenderer((ModelBase)this, "wingtip")).func_78793_a(-56.0f, 0.0f, 0.0f);
        this.wingTip.func_78786_a("bone", -56.0f, -2.0f, -2.0f, 56, 4, 4);
        this.wingTip.func_78786_a("skin", -56.0f, 0.0f, 2.0f, 56, 0, 56);
        this.wing.func_78792_a(this.wingTip);
        (this.frontLeg = new ModelRenderer((ModelBase)this, "frontleg")).func_78793_a(-12.0f, 20.0f, 2.0f);
        this.frontLeg.func_78786_a("main", -4.0f, -4.0f, -4.0f, 8, 24, 8);
        (this.frontLegTip = new ModelRenderer((ModelBase)this, "frontlegtip")).func_78793_a(0.0f, 20.0f, -1.0f);
        this.frontLegTip.func_78786_a("main", -3.0f, -1.0f, -3.0f, 6, 24, 6);
        this.frontLeg.func_78792_a(this.frontLegTip);
        (this.frontFoot = new ModelRenderer((ModelBase)this, "frontfoot")).func_78793_a(0.0f, 23.0f, 0.0f);
        this.frontFoot.func_78786_a("main", -4.0f, 0.0f, -12.0f, 8, 4, 16);
        this.frontLegTip.func_78792_a(this.frontFoot);
        (this.rearLeg = new ModelRenderer((ModelBase)this, "rearleg")).func_78793_a(-16.0f, 16.0f, 42.0f);
        this.rearLeg.func_78786_a("main", -8.0f, -4.0f, -8.0f, 16, 32, 16);
        (this.rearLegTip = new ModelRenderer((ModelBase)this, "rearlegtip")).func_78793_a(0.0f, 32.0f, -4.0f);
        this.rearLegTip.func_78786_a("main", -6.0f, -2.0f, 0.0f, 12, 32, 12);
        this.rearLeg.func_78792_a(this.rearLegTip);
        (this.rearFoot = new ModelRenderer((ModelBase)this, "rearfoot")).func_78793_a(0.0f, 31.0f, 4.0f);
        this.rearFoot.func_78786_a("main", -9.0f, 0.0f, -20.0f, 18, 6, 24);
        this.rearLegTip.func_78792_a(this.rearFoot);
    }
    
    public void func_78086_a(final EntityLivingBase p_78086_1_, final float p_78086_2_, final float p_78086_3_, final float p_78086_4_) {
        this.partialTicks = p_78086_4_;
    }
    
    public void func_78088_a(final Entity p_78088_1_, final float p_78088_2_, final float p_78088_3_, final float p_78088_4_, final float p_78088_5_, final float p_78088_6_, final float p_78088_7_) {
        GL11.glPushMatrix();
        final EntityChaosGuardian entitydragon = (EntityChaosGuardian)p_78088_1_;
        final float f6 = entitydragon.prevAnimTime + (entitydragon.animTime - entitydragon.prevAnimTime) * this.partialTicks;
        this.jaw.field_78795_f = (float)(Math.sin(f6 * 3.1415927f * 2.0f) + 1.0) * 0.2f;
        float f7 = (float)(Math.sin(f6 * 3.1415927f * 2.0f - 1.0f) + 1.0);
        f7 = (f7 * f7 * 1.0f + f7 * 2.0f) * 0.05f;
        GL11.glTranslatef(0.0f, f7 - 2.0f, -3.0f);
        GL11.glRotatef(f7 * 2.0f, 1.0f, 0.0f, 0.0f);
        float f8 = -30.0f;
        float f9 = 0.0f;
        final float f10 = 1.5f;
        double[] adouble = entitydragon.getMovementOffsets(6, this.partialTicks);
        final float f11 = this.updateRotations(entitydragon.getMovementOffsets(5, this.partialTicks)[0] - entitydragon.getMovementOffsets(10, this.partialTicks)[0]);
        final float f12 = this.updateRotations(entitydragon.getMovementOffsets(5, this.partialTicks)[0] + f11 / 2.0f);
        f8 += 2.0f;
        float f13 = f6 * 3.1415927f * 2.0f;
        f8 = 20.0f;
        float f14 = -12.0f;
        for (int i = 0; i < 5; ++i) {
            final double[] adouble2 = entitydragon.getMovementOffsets(5 - i, this.partialTicks);
            final float f15 = (float)Math.cos(i * 0.45f + f13) * 0.15f;
            this.spine.field_78796_g = this.updateRotations(adouble2[0] - adouble[0]) * 3.1415927f / 180.0f * f10;
            this.spine.field_78795_f = f15 + (float)(adouble2[1] - adouble[1]) * 3.1415927f / 180.0f * f10 * 5.0f;
            this.spine.field_78808_h = -this.updateRotations(adouble2[0] - f12) * 3.1415927f / 180.0f * f10;
            this.spine.field_78797_d = f8;
            this.spine.field_78798_e = f14;
            this.spine.field_78800_c = f9;
            f8 += (float)(Math.sin(this.spine.field_78795_f) * 10.0);
            f14 -= (float)(Math.cos(this.spine.field_78796_g) * Math.cos(this.spine.field_78795_f) * 10.0);
            f9 -= (float)(Math.sin(this.spine.field_78796_g) * Math.cos(this.spine.field_78795_f) * 10.0);
            this.spine.func_78785_a(p_78088_7_);
        }
        this.head.field_78797_d = f8;
        this.head.field_78798_e = f14;
        this.head.field_78800_c = f9;
        double[] adouble3 = entitydragon.getMovementOffsets(0, this.partialTicks);
        this.head.field_78796_g = this.updateRotations(adouble3[0] - adouble[0]) * 3.1415927f / 180.0f * 1.0f;
        this.head.field_78808_h = -this.updateRotations(adouble3[0] - f12) * 3.1415927f / 180.0f * 1.0f;
        this.head.func_78785_a(p_78088_7_);
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0f, 1.0f, 0.0f);
        GL11.glRotatef(-f11 * f10 * 1.0f, 0.0f, 0.0f, 1.0f);
        GL11.glTranslatef(0.0f, -1.0f, 0.0f);
        this.body.field_78808_h = 0.0f;
        this.body.func_78785_a(p_78088_7_);
        for (int j = 0; j < 2; ++j) {
            GL11.glEnable(2884);
            final float f15 = f6 * 3.1415927f * 2.0f;
            this.wing.field_78795_f = 0.125f - (float)Math.cos(f15) * 0.2f;
            this.wing.field_78796_g = 0.25f;
            this.wing.field_78808_h = (float)(Math.sin(f15) + 0.125) * 0.8f;
            this.wingTip.field_78808_h = -(float)(Math.sin(f15 + 2.0f) + 0.5) * 0.75f;
            this.rearLeg.field_78795_f = 1.0f + f7 * 0.1f;
            this.rearLegTip.field_78795_f = 0.5f + f7 * 0.1f;
            this.rearFoot.field_78795_f = 0.75f + f7 * 0.1f;
            this.frontLeg.field_78795_f = 1.3f + f7 * 0.1f;
            this.frontLegTip.field_78795_f = -0.5f - f7 * 0.1f;
            this.frontFoot.field_78795_f = 0.75f + f7 * 0.1f;
            this.wing.func_78785_a(p_78088_7_);
            this.frontLeg.func_78785_a(p_78088_7_);
            this.rearLeg.func_78785_a(p_78088_7_);
            GL11.glScalef(-1.0f, 1.0f, 1.0f);
            if (j == 0) {
                GL11.glCullFace(1028);
            }
        }
        GL11.glPopMatrix();
        GL11.glCullFace(1029);
        GL11.glDisable(2884);
        float f16 = -(float)Math.sin(f6 * 3.1415927f * 2.0f) * 0.0f;
        f13 = f6 * 3.1415927f * 2.0f;
        f8 = 10.0f;
        f14 = 60.0f;
        f9 = 0.0f;
        adouble = entitydragon.getMovementOffsets(11, this.partialTicks);
        for (int k = 0; k < 12; ++k) {
            adouble3 = entitydragon.getMovementOffsets(12 + k, this.partialTicks);
            f16 += (float)(Math.sin(k * 0.45f + f13) * 0.05000000074505806);
            this.spine.field_78796_g = (this.updateRotations(adouble3[0] - adouble[0]) * f10 + 180.0f) * 3.1415927f / 180.0f;
            this.spine.field_78795_f = f16 + (float)(adouble3[1] - adouble[1]) * 3.1415927f / 180.0f * f10 * 5.0f;
            this.spine.field_78808_h = this.updateRotations(adouble3[0] - f12) * 3.1415927f / 180.0f * f10;
            this.spine.field_78797_d = f8;
            this.spine.field_78798_e = f14;
            this.spine.field_78800_c = f9;
            f8 += (float)(Math.sin(this.spine.field_78795_f) * 10.0);
            f14 -= (float)(Math.cos(this.spine.field_78796_g) * Math.cos(this.spine.field_78795_f) * 10.0);
            f9 -= (float)(Math.sin(this.spine.field_78796_g) * Math.cos(this.spine.field_78795_f) * 10.0);
            this.spine.func_78785_a(p_78088_7_);
        }
        GL11.glPopMatrix();
    }
    
    private float updateRotations(double p_78214_1_) {
        while (p_78214_1_ >= 180.0) {
            p_78214_1_ -= 360.0;
        }
        while (p_78214_1_ < -180.0) {
            p_78214_1_ += 360.0;
        }
        return (float)p_78214_1_;
    }
}
