// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.model;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumHandSide;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelVillager;

@SideOnly(Side.CLIENT)
public class ModelVillagerWithArms extends ModelVillager
{
    private ModelRenderer leftArm;
    private ModelRenderer rightArm;
    
    public ModelVillagerWithArms(final float scale) {
        this(scale, 0.0f, 64, 64);
    }
    
    public ModelVillagerWithArms(final float scale, final float p_i1164_2_, final int width, final int height) {
        super(scale, p_i1164_2_, width, height);
        this.field_78190_c.field_78807_k = true;
        this.rightArm = new ModelRenderer((ModelBase)this).func_78787_b(width, height);
        this.rightArm.func_78784_a(44, 22).func_78790_a(-4.0f, -2.0f, -2.0f, 4, 8, 4, scale);
        this.rightArm.func_78793_a(0.0f, 2.0f + p_i1164_2_, 0.0f);
        this.rightArm.func_78789_a(-4.0f, 6.0f, -2.0f, 4, 3, 4);
        this.leftArm = new ModelRenderer((ModelBase)this).func_78787_b(width, height);
        this.leftArm.func_78784_a(44, 22).func_78790_a(0.0f, -2.0f, -2.0f, 4, 8, 4, scale);
        this.leftArm.func_78790_a(0.0f, 6.0f, -2.0f, 4, 3, 4, scale);
        this.leftArm.func_78793_a(-5.0f, 2.0f + p_i1164_2_, 0.0f);
        this.leftArm.field_78809_i = true;
    }
    
    public void postRenderArm(final float scale, final EnumHandSide side) {
        this.getArmForSide(side).func_78794_c(scale);
    }
    
    public void func_78088_a(final Entity entityIn, final float p_78088_2_, final float limbSwing, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        super.func_78088_a(entityIn, p_78088_2_, limbSwing, ageInTicks, netHeadYaw, headPitch, scale);
        this.leftArm.func_78785_a(scale);
        this.rightArm.func_78785_a(scale);
    }
    
    public void func_78087_a(final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scaleFactor, final Entity entityIn) {
        super.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor, entityIn);
        this.leftArm.func_78793_a(4.0f, 3.0f, -1.0f);
        this.rightArm.func_78793_a(-4.0f, 3.0f, -1.0f);
        this.leftArm.field_78795_f = -0.75f;
        this.rightArm.field_78795_f = -0.75f;
        if (this.field_78095_p > 0.0f) {
            final EnumHandSide enumhandside = this.getMainHand(entityIn);
            final ModelRenderer modelrenderer = this.getArmForSide(enumhandside);
            this.getArmForSide(enumhandside.func_188468_a());
            float f1 = 1.0f - this.field_78095_p;
            f1 *= f1;
            f1 *= f1;
            f1 = 1.0f - f1;
            final float f2 = MathHelper.func_76126_a(f1 * 3.1415927f);
            final float f3 = MathHelper.func_76126_a(this.field_78095_p * 3.1415927f) * -(this.field_78191_a.field_78795_f - 0.7f) * 0.75f;
            modelrenderer.field_78795_f -= (float)(f2 * 1.2 + f3);
        }
    }
    
    protected ModelRenderer getArmForSide(final EnumHandSide side) {
        return (side == EnumHandSide.LEFT) ? this.leftArm : this.rightArm;
    }
    
    protected EnumHandSide getMainHand(final Entity entityIn) {
        return (entityIn instanceof EntityLivingBase) ? ((EntityLivingBase)entityIn).func_184591_cq() : EnumHandSide.RIGHT;
    }
}
