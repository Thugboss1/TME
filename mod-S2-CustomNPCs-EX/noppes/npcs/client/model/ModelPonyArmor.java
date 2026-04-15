// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model;

import net.minecraft.util.math.MathHelper;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelPonyArmor extends ModelBase
{
    private boolean rainboom;
    public ModelRenderer head;
    public ModelRenderer Body;
    public ModelRenderer BodyBack;
    public ModelRenderer rightarm;
    public ModelRenderer LeftArm;
    public ModelRenderer RightLeg;
    public ModelRenderer LeftLeg;
    public ModelRenderer rightarm2;
    public ModelRenderer LeftArm2;
    public ModelRenderer RightLeg2;
    public ModelRenderer LeftLeg2;
    public boolean isPegasus;
    public boolean isUnicorn;
    public boolean isSleeping;
    public boolean isFlying;
    public boolean isGlow;
    public boolean isSneak;
    public boolean aimedBow;
    public int heldItemRight;
    
    public ModelPonyArmor(final float f) {
        this.isPegasus = false;
        this.isUnicorn = false;
        this.isSleeping = false;
        this.isFlying = false;
        this.isGlow = false;
        this.isSneak = false;
        this.init(f, 0.0f);
    }
    
    public void init(final float strech, final float f) {
        final float f2 = 0.0f;
        final float f3 = 0.0f;
        final float f4 = 0.0f;
        (this.head = new ModelRenderer((ModelBase)this, 0, 0)).func_78790_a(-4.0f, -4.0f, -6.0f, 8, 8, 8, strech);
        this.head.func_78793_a(f2, f3, f4);
        final float f5 = 0.0f;
        final float f6 = 0.0f;
        final float f7 = 0.0f;
        (this.Body = new ModelRenderer((ModelBase)this, 16, 16)).func_78790_a(-4.0f, 4.0f, -2.0f, 8, 8, 4, strech);
        this.Body.func_78793_a(f5, f6 + f, f7);
        (this.BodyBack = new ModelRenderer((ModelBase)this, 0, 0)).func_78790_a(-4.0f, 4.0f, 6.0f, 8, 8, 8, strech);
        this.BodyBack.func_78793_a(f5, f6 + f, f7);
        (this.rightarm = new ModelRenderer((ModelBase)this, 0, 16)).func_78790_a(-2.0f, 4.0f, -2.0f, 4, 12, 4, strech);
        this.rightarm.func_78793_a(-3.0f, 8.0f + f, 0.0f);
        this.LeftArm = new ModelRenderer((ModelBase)this, 0, 16);
        this.LeftArm.field_78809_i = true;
        this.LeftArm.func_78790_a(-2.0f, 4.0f, -2.0f, 4, 12, 4, strech);
        this.LeftArm.func_78793_a(3.0f, 8.0f + f, 0.0f);
        (this.RightLeg = new ModelRenderer((ModelBase)this, 0, 16)).func_78790_a(-2.0f, 4.0f, -2.0f, 4, 12, 4, strech);
        this.RightLeg.func_78793_a(-3.0f, 0.0f + f, 0.0f);
        this.LeftLeg = new ModelRenderer((ModelBase)this, 0, 16);
        this.LeftLeg.field_78809_i = true;
        this.LeftLeg.func_78790_a(-2.0f, 4.0f, -2.0f, 4, 12, 4, strech);
        this.LeftLeg.func_78793_a(3.0f, 0.0f + f, 0.0f);
        (this.rightarm2 = new ModelRenderer((ModelBase)this, 0, 16)).func_78790_a(-2.0f, 4.0f, -2.0f, 4, 12, 4, strech * 0.5f);
        this.rightarm2.func_78793_a(-3.0f, 8.0f + f, 0.0f);
        this.LeftArm2 = new ModelRenderer((ModelBase)this, 0, 16);
        this.LeftArm2.field_78809_i = true;
        this.LeftArm2.func_78790_a(-2.0f, 4.0f, -2.0f, 4, 12, 4, strech * 0.5f);
        this.LeftArm2.func_78793_a(3.0f, 8.0f + f, 0.0f);
        (this.RightLeg2 = new ModelRenderer((ModelBase)this, 0, 16)).func_78790_a(-2.0f, 4.0f, -2.0f, 4, 12, 4, strech * 0.5f);
        this.RightLeg2.func_78793_a(-3.0f, 0.0f + f, 0.0f);
        this.LeftLeg2 = new ModelRenderer((ModelBase)this, 0, 16);
        this.LeftLeg2.field_78809_i = true;
        this.LeftLeg2.func_78790_a(-2.0f, 4.0f, -2.0f, 4, 12, 4, strech * 0.5f);
        this.LeftLeg2.func_78793_a(3.0f, 0.0f + f, 0.0f);
    }
    
    public void func_78087_a(final float f, final float f1, final float f2, final float f3, final float f4, final float f5, final Entity entity) {
        final EntityNPCInterface npc = (EntityNPCInterface)entity;
        if (!this.field_78093_q) {
            this.field_78093_q = (npc.currentAnimation == 1);
        }
        if (this.isSneak && (npc.currentAnimation == 7 || npc.currentAnimation == 2)) {
            this.isSneak = false;
        }
        this.rainboom = false;
        float f6;
        float f7;
        if (this.isSleeping) {
            f6 = 1.4f;
            f7 = 0.1f;
        }
        else {
            f6 = f3 / 57.29578f;
            f7 = f4 / 57.29578f;
        }
        this.head.field_78796_g = f6;
        this.head.field_78795_f = f7;
        float f8;
        float f9;
        float f10;
        float f11;
        if (!this.isFlying || !this.isPegasus) {
            f8 = MathHelper.func_76134_b(f * 0.6662f + 3.141593f) * 0.6f * f1;
            f9 = MathHelper.func_76134_b(f * 0.6662f) * 0.6f * f1;
            f10 = MathHelper.func_76134_b(f * 0.6662f) * 0.3f * f1;
            f11 = MathHelper.func_76134_b(f * 0.6662f + 3.141593f) * 0.3f * f1;
            this.rightarm.field_78796_g = 0.0f;
            this.LeftArm.field_78796_g = 0.0f;
            this.RightLeg.field_78796_g = 0.0f;
            this.LeftLeg.field_78796_g = 0.0f;
            this.rightarm2.field_78796_g = 0.0f;
            this.LeftArm2.field_78796_g = 0.0f;
            this.RightLeg2.field_78796_g = 0.0f;
            this.LeftLeg2.field_78796_g = 0.0f;
        }
        else {
            if (f1 < 0.9999f) {
                this.rainboom = false;
                f8 = MathHelper.func_76126_a(0.0f - f1 * 0.5f);
                f9 = MathHelper.func_76126_a(0.0f - f1 * 0.5f);
                f10 = MathHelper.func_76126_a(f1 * 0.5f);
                f11 = MathHelper.func_76126_a(f1 * 0.5f);
            }
            else {
                this.rainboom = true;
                f8 = 4.712f;
                f9 = 4.712f;
                f10 = 1.571f;
                f11 = 1.571f;
            }
            this.rightarm.field_78796_g = 0.2f;
            this.LeftArm.field_78796_g = -0.2f;
            this.RightLeg.field_78796_g = -0.2f;
            this.LeftLeg.field_78796_g = 0.2f;
            this.rightarm2.field_78796_g = 0.2f;
            this.LeftArm2.field_78796_g = -0.2f;
            this.RightLeg2.field_78796_g = -0.2f;
            this.LeftLeg2.field_78796_g = 0.2f;
        }
        if (this.isSleeping) {
            f8 = 4.712f;
            f9 = 4.712f;
            f10 = 1.571f;
            f11 = 1.571f;
        }
        this.rightarm.field_78795_f = f8;
        this.LeftArm.field_78795_f = f9;
        this.RightLeg.field_78795_f = f10;
        this.LeftLeg.field_78795_f = f11;
        this.rightarm.field_78808_h = 0.0f;
        this.LeftArm.field_78808_h = 0.0f;
        this.rightarm2.field_78795_f = f8;
        this.LeftArm2.field_78795_f = f9;
        this.RightLeg2.field_78795_f = f10;
        this.LeftLeg2.field_78795_f = f11;
        this.rightarm2.field_78808_h = 0.0f;
        this.LeftArm2.field_78808_h = 0.0f;
        if (this.heldItemRight != 0 && !this.rainboom && !this.isUnicorn) {
            this.rightarm.field_78795_f = this.rightarm.field_78795_f * 0.5f - 0.3141593f;
            this.rightarm2.field_78795_f = this.rightarm2.field_78795_f * 0.5f - 0.3141593f;
        }
        float f12 = 0.0f;
        if (f5 > -9990.0f && !this.isUnicorn) {
            f12 = MathHelper.func_76126_a(MathHelper.func_76129_c(f5) * 3.141593f * 2.0f) * 0.2f;
        }
        this.Body.field_78796_g = (float)(f12 * 0.2);
        this.BodyBack.field_78796_g = (float)(f12 * 0.2);
        final float f13 = MathHelper.func_76126_a(this.Body.field_78796_g) * 5.0f;
        final float f14 = MathHelper.func_76134_b(this.Body.field_78796_g) * 5.0f;
        float f15 = 4.0f;
        if (this.isSneak && !this.isFlying) {
            f15 = 0.0f;
        }
        if (this.isSleeping) {
            f15 = 2.6f;
        }
        if (this.rainboom) {
            this.rightarm.field_78798_e = f13 + 2.0f;
            this.rightarm2.field_78798_e = f13 + 2.0f;
            this.LeftArm.field_78798_e = 0.0f - f13 + 2.0f;
            this.LeftArm2.field_78798_e = 0.0f - f13 + 2.0f;
        }
        else {
            this.rightarm.field_78798_e = f13 + 1.0f;
            this.rightarm2.field_78798_e = f13 + 1.0f;
            this.LeftArm.field_78798_e = 0.0f - f13 + 1.0f;
            this.LeftArm2.field_78798_e = 0.0f - f13 + 1.0f;
        }
        this.rightarm.field_78800_c = 0.0f - f14 - 1.0f + f15;
        this.rightarm2.field_78800_c = 0.0f - f14 - 1.0f + f15;
        this.LeftArm.field_78800_c = f14 + 1.0f - f15;
        this.LeftArm2.field_78800_c = f14 + 1.0f - f15;
        this.RightLeg.field_78800_c = 0.0f - f14 - 1.0f + f15;
        this.RightLeg2.field_78800_c = 0.0f - f14 - 1.0f + f15;
        this.LeftLeg.field_78800_c = f14 + 1.0f - f15;
        this.LeftLeg2.field_78800_c = f14 + 1.0f - f15;
        final ModelRenderer rightarm = this.rightarm;
        rightarm.field_78796_g += this.Body.field_78796_g;
        final ModelRenderer rightarm2 = this.rightarm2;
        rightarm2.field_78796_g += this.Body.field_78796_g;
        final ModelRenderer leftArm = this.LeftArm;
        leftArm.field_78796_g += this.Body.field_78796_g;
        final ModelRenderer leftArm2 = this.LeftArm2;
        leftArm2.field_78796_g += this.Body.field_78796_g;
        final ModelRenderer leftArm3 = this.LeftArm;
        leftArm3.field_78795_f += this.Body.field_78796_g;
        final ModelRenderer leftArm4 = this.LeftArm2;
        leftArm4.field_78795_f += this.Body.field_78796_g;
        this.rightarm.field_78797_d = 8.0f;
        this.LeftArm.field_78797_d = 8.0f;
        this.RightLeg.field_78797_d = 4.0f;
        this.LeftLeg.field_78797_d = 4.0f;
        this.rightarm2.field_78797_d = 8.0f;
        this.LeftArm2.field_78797_d = 8.0f;
        this.RightLeg2.field_78797_d = 4.0f;
        this.LeftLeg2.field_78797_d = 4.0f;
        if (f5 > -9990.0f && !this.isUnicorn) {
            float f16 = f5;
            f16 = 1.0f - f5;
            f16 *= f16 * f16;
            f16 = 1.0f - f16;
            final float f17 = MathHelper.func_76126_a(f16 * 3.141593f);
            final float f18 = MathHelper.func_76126_a(f5 * 3.141593f);
            final float n = f18 * -(this.head.field_78795_f - 0.7f) * 0.75f;
        }
        if (this.isSneak && !this.isFlying) {
            final float f19 = 0.4f;
            final float f20 = 7.0f;
            final float f21 = -4.0f;
            this.Body.field_78795_f = f19;
            this.Body.field_78797_d = f20;
            this.Body.field_78798_e = f21;
            this.BodyBack.field_78795_f = f19;
            this.BodyBack.field_78797_d = f20;
            this.BodyBack.field_78798_e = f21;
            final ModelRenderer rightLeg = this.RightLeg;
            rightLeg.field_78795_f -= 0.0f;
            final ModelRenderer leftLeg = this.LeftLeg;
            leftLeg.field_78795_f -= 0.0f;
            final ModelRenderer rightarm3 = this.rightarm;
            rightarm3.field_78795_f -= 0.4f;
            final ModelRenderer leftArm5 = this.LeftArm;
            leftArm5.field_78795_f -= 0.4f;
            this.RightLeg.field_78798_e = 10.0f;
            this.LeftLeg.field_78798_e = 10.0f;
            this.RightLeg.field_78797_d = 7.0f;
            this.LeftLeg.field_78797_d = 7.0f;
            final ModelRenderer rightLeg2 = this.RightLeg2;
            rightLeg2.field_78795_f -= 0.0f;
            final ModelRenderer leftLeg2 = this.LeftLeg2;
            leftLeg2.field_78795_f -= 0.0f;
            final ModelRenderer rightarm4 = this.rightarm2;
            rightarm4.field_78795_f -= 0.4f;
            final ModelRenderer leftArm6 = this.LeftArm2;
            leftArm6.field_78795_f -= 0.4f;
            this.RightLeg2.field_78798_e = 10.0f;
            this.LeftLeg2.field_78798_e = 10.0f;
            this.RightLeg2.field_78797_d = 7.0f;
            this.LeftLeg2.field_78797_d = 7.0f;
            float f22;
            float f23;
            float f24;
            if (this.isSleeping) {
                f22 = 2.0f;
                f23 = -1.0f;
                f24 = 1.0f;
            }
            else {
                f22 = 6.0f;
                f23 = -2.0f;
                f24 = 0.0f;
            }
            this.head.field_78797_d = f22;
            this.head.field_78798_e = f23;
            this.head.field_78800_c = f24;
        }
        else {
            final float f25 = 0.0f;
            final float f26 = 0.0f;
            final float f27 = 0.0f;
            this.Body.field_78795_f = f25;
            this.Body.field_78797_d = f26;
            this.Body.field_78798_e = f27;
            this.BodyBack.field_78795_f = f25;
            this.BodyBack.field_78797_d = f26;
            this.BodyBack.field_78798_e = f27;
            this.RightLeg.field_78798_e = 10.0f;
            this.LeftLeg.field_78798_e = 10.0f;
            this.RightLeg.field_78797_d = 8.0f;
            this.LeftLeg.field_78797_d = 8.0f;
            this.RightLeg2.field_78798_e = 10.0f;
            this.LeftLeg2.field_78798_e = 10.0f;
            this.RightLeg2.field_78797_d = 8.0f;
            this.LeftLeg2.field_78797_d = 8.0f;
            final float f28 = MathHelper.func_76134_b(f2 * 0.09f) * 0.05f + 0.05f;
            final float f29 = MathHelper.func_76126_a(f2 * 0.067f) * 0.05f;
            final float f30 = 0.0f;
            final float f31 = 0.0f;
            this.head.field_78797_d = f30;
            this.head.field_78798_e = f31;
        }
        if (this.isSleeping) {
            this.rightarm.field_78798_e += 6.0f;
            this.LeftArm.field_78798_e += 6.0f;
            this.RightLeg.field_78798_e -= 8.0f;
            this.LeftLeg.field_78798_e -= 8.0f;
            this.rightarm.field_78797_d += 2.0f;
            this.LeftArm.field_78797_d += 2.0f;
            this.RightLeg.field_78797_d += 2.0f;
            this.LeftLeg.field_78797_d += 2.0f;
            this.rightarm2.field_78798_e += 6.0f;
            this.LeftArm2.field_78798_e += 6.0f;
            this.RightLeg2.field_78798_e -= 8.0f;
            this.LeftLeg2.field_78798_e -= 8.0f;
            this.rightarm2.field_78797_d += 2.0f;
            this.LeftArm2.field_78797_d += 2.0f;
            this.RightLeg2.field_78797_d += 2.0f;
            this.LeftLeg2.field_78797_d += 2.0f;
        }
        if (this.aimedBow && !this.isUnicorn) {
            final float f32 = 0.0f;
            final float f33 = 0.0f;
            this.rightarm.field_78808_h = 0.0f;
            this.rightarm.field_78796_g = -(0.1f - f32 * 0.6f) + this.head.field_78796_g;
            this.rightarm.field_78795_f = 4.712f + this.head.field_78795_f;
            final ModelRenderer rightarm5 = this.rightarm;
            rightarm5.field_78795_f -= f32 * 1.2f - f33 * 0.4f;
            final float f34 = f2;
            final ModelRenderer rightarm6 = this.rightarm;
            rightarm6.field_78808_h += MathHelper.func_76134_b(f34 * 0.09f) * 0.05f + 0.05f;
            final ModelRenderer rightarm7 = this.rightarm;
            rightarm7.field_78795_f += MathHelper.func_76126_a(f34 * 0.067f) * 0.05f;
            this.rightarm2.field_78808_h = 0.0f;
            this.rightarm2.field_78796_g = -(0.1f - f32 * 0.6f) + this.head.field_78796_g;
            this.rightarm2.field_78795_f = 4.712f + this.head.field_78795_f;
            final ModelRenderer rightarm8 = this.rightarm2;
            rightarm8.field_78795_f -= f32 * 1.2f - f33 * 0.4f;
            final ModelRenderer rightarm9 = this.rightarm2;
            rightarm9.field_78808_h += MathHelper.func_76134_b(f34 * 0.09f) * 0.05f + 0.05f;
            final ModelRenderer rightarm10 = this.rightarm2;
            rightarm10.field_78795_f += MathHelper.func_76126_a(f34 * 0.067f) * 0.05f;
            ++this.rightarm.field_78798_e;
            ++this.rightarm2.field_78798_e;
        }
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        final float scale = f5;
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        this.head.func_78785_a(scale);
        this.Body.func_78785_a(scale);
        this.BodyBack.func_78785_a(scale);
        this.LeftArm.func_78785_a(scale);
        this.rightarm.func_78785_a(scale);
        this.LeftLeg.func_78785_a(scale);
        this.RightLeg.func_78785_a(scale);
        this.LeftArm2.func_78785_a(scale);
        this.rightarm2.func_78785_a(scale);
        this.LeftLeg2.func_78785_a(scale);
        this.RightLeg2.func_78785_a(scale);
    }
}
