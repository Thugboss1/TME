// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.model;

import net.minecraft.util.math.MathHelper;
import com.meteor.extrabotany.common.entity.EntityFlyingBoat;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.IMultipassModel;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelBoatCopy extends ModelBase implements IMultipassModel
{
    public ModelRenderer[] boatSides;
    public ModelRenderer[] paddles;
    public ModelRenderer noWater;
    private final int patchList;
    
    public ModelBoatCopy() {
        this.boatSides = new ModelRenderer[5];
        this.paddles = new ModelRenderer[2];
        this.patchList = GLAllocation.func_74526_a(1);
        this.boatSides[0] = new ModelRenderer((ModelBase)this, 0, 0).func_78787_b(128, 64);
        this.boatSides[1] = new ModelRenderer((ModelBase)this, 0, 19).func_78787_b(128, 64);
        this.boatSides[2] = new ModelRenderer((ModelBase)this, 0, 27).func_78787_b(128, 64);
        this.boatSides[3] = new ModelRenderer((ModelBase)this, 0, 35).func_78787_b(128, 64);
        this.boatSides[4] = new ModelRenderer((ModelBase)this, 0, 43).func_78787_b(128, 64);
        final int i = 32;
        final int j = 6;
        final int k = 20;
        final int l = 4;
        final int i2 = 28;
        this.boatSides[0].func_78790_a(-14.0f, -9.0f, -3.0f, 28, 16, 3, 0.0f);
        this.boatSides[0].func_78793_a(0.0f, 3.0f, 1.0f);
        this.boatSides[1].func_78790_a(-13.0f, -7.0f, -1.0f, 18, 6, 2, 0.0f);
        this.boatSides[1].func_78793_a(-15.0f, 4.0f, 4.0f);
        this.boatSides[2].func_78790_a(-8.0f, -7.0f, -1.0f, 16, 6, 2, 0.0f);
        this.boatSides[2].func_78793_a(15.0f, 4.0f, 0.0f);
        this.boatSides[3].func_78790_a(-14.0f, -7.0f, -1.0f, 28, 6, 2, 0.0f);
        this.boatSides[3].func_78793_a(0.0f, 4.0f, -9.0f);
        this.boatSides[4].func_78790_a(-14.0f, -7.0f, -1.0f, 28, 6, 2, 0.0f);
        this.boatSides[4].func_78793_a(0.0f, 4.0f, 9.0f);
        this.boatSides[0].field_78795_f = 1.5707964f;
        this.boatSides[1].field_78796_g = 4.712389f;
        this.boatSides[2].field_78796_g = 1.5707964f;
        this.boatSides[3].field_78796_g = 3.1415927f;
        (this.paddles[0] = this.makePaddle(true)).func_78793_a(3.0f, -5.0f, 9.0f);
        (this.paddles[1] = this.makePaddle(false)).func_78793_a(3.0f, -5.0f, -9.0f);
        this.paddles[1].field_78796_g = 3.1415927f;
        this.paddles[0].field_78808_h = 0.19634955f;
        this.paddles[1].field_78808_h = 0.19634955f;
        (this.noWater = new ModelRenderer((ModelBase)this, 0, 0).func_78787_b(128, 64)).func_78790_a(-14.0f, -9.0f, -3.0f, 28, 16, 3, 0.0f);
        this.noWater.func_78793_a(0.0f, -3.0f, 1.0f);
        this.noWater.field_78795_f = 1.5707964f;
    }
    
    public void func_78088_a(final Entity entityIn, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        final EntityFlyingBoat EntityFlyingBoat = (EntityFlyingBoat)entityIn;
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entityIn);
        for (int i = 0; i < 5; ++i) {
            this.boatSides[i].func_78785_a(scale);
        }
        this.renderPaddle(EntityFlyingBoat, 0, scale, limbSwing);
        this.renderPaddle(EntityFlyingBoat, 1, scale, limbSwing);
    }
    
    public void func_187054_b(final Entity p_187054_1_, final float p_187054_2_, final float p_187054_3_, final float p_187054_4_, final float p_187054_5_, final float p_187054_6_, final float scale) {
        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179135_a(false, false, false, false);
        this.noWater.func_78785_a(scale);
        GlStateManager.func_179135_a(true, true, true, true);
    }
    
    protected ModelRenderer makePaddle(final boolean p_187056_1_) {
        final ModelRenderer modelrenderer = new ModelRenderer((ModelBase)this, 62, p_187056_1_ ? 0 : 20).func_78787_b(128, 64);
        final int i = 20;
        final int j = 7;
        final int k = 6;
        final float f = -5.0f;
        modelrenderer.func_78789_a(-1.0f, 0.0f, -5.0f, 2, 2, 18);
        modelrenderer.func_78789_a(p_187056_1_ ? -1.001f : 0.001f, -3.0f, 8.0f, 1, 6, 7);
        return modelrenderer;
    }
    
    protected void renderPaddle(final EntityFlyingBoat boat, final int paddle, final float scale, final float limbSwing) {
        final float f = boat.getRowingTime(paddle, limbSwing);
        final ModelRenderer modelrenderer = this.paddles[paddle];
        modelrenderer.field_78795_f = (float)MathHelper.func_151238_b(-1.0471975803375244, -0.2617993950843811, (double)((MathHelper.func_76126_a(-f) + 1.0f) / 2.0f));
        modelrenderer.field_78796_g = (float)MathHelper.func_151238_b(-0.7853981633974483, 0.7853981633974483, (double)((MathHelper.func_76126_a(-f + 1.0f) + 1.0f) / 2.0f));
        if (paddle == 1) {
            modelrenderer.field_78796_g = 3.1415927f - modelrenderer.field_78796_g;
        }
        modelrenderer.func_78785_a(scale);
    }
}
