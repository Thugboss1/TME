// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.client.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import flaxbeard.immersivepetroleum.common.entity.EntitySpeedboat;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.IMultipassModel;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelSpeedboat extends ModelBase implements IMultipassModel
{
    public ModelRenderer[] boatSides;
    public ModelRenderer noWater;
    private final int patchList;
    public ModelRenderer motor;
    public ModelRenderer propeller;
    public ModelRenderer propellerAssembly;
    public ModelRenderer icebreak;
    public ModelRenderer coreSampleBoat;
    public ModelRenderer coreSampleBoatDrill;
    public ModelRenderer tank;
    public ModelRenderer rudder1;
    public ModelRenderer rudder2;
    public ModelRenderer ruddersBase;
    public ModelRenderer[] paddles;
    
    public ModelSpeedboat() {
        this.boatSides = new ModelRenderer[5];
        this.patchList = GLAllocation.func_74526_a(1);
        this.paddles = new ModelRenderer[2];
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
        (this.noWater = new ModelRenderer((ModelBase)this, 0, 0).func_78787_b(128, 64)).func_78790_a(-14.0f, -9.0f, -3.0f, 28, 16, 3, 0.0f);
        this.noWater.func_78793_a(0.0f, -3.0f, 1.0f);
        this.noWater.field_78795_f = 1.5707964f;
        this.refresh();
        (this.paddles[0] = this.makePaddle(true)).func_78793_a(3.0f, -5.0f, 9.0f);
        (this.paddles[1] = this.makePaddle(false)).func_78793_a(3.0f, -5.0f, -9.0f);
        this.paddles[1].field_78796_g = 3.1415927f;
        this.paddles[0].field_78808_h = 0.19634955f;
        this.paddles[1].field_78808_h = 0.19634955f;
    }
    
    public void refresh() {
        (this.motor = new ModelRenderer((ModelBase)this, 104, 0).func_78787_b(128, 64)).func_78790_a(-19.0f, -8.0f, -3.0f, 6, 5, 6, 0.0f);
        (this.propellerAssembly = new ModelRenderer((ModelBase)this, 96, 0).func_78787_b(128, 64)).func_78793_a(-17.0f, 5.0f, 0.0f);
        this.propellerAssembly.func_78790_a(-1.0f, -8.1f, -1.0f, 2, 10, 2, 0.0f);
        final ModelRenderer handle = new ModelRenderer((ModelBase)this, 72, 0).func_78787_b(128, 64);
        handle.func_78789_a(4.0f, -9.7f, -0.5f, 6, 1, 1);
        handle.field_78795_f = 0.0f;
        handle.field_78808_h = (float)Math.toRadians(-5.0);
        this.propellerAssembly.func_78792_a(handle);
        (this.propeller = new ModelRenderer((ModelBase)this, 86, 0).func_78787_b(128, 64)).func_78790_a(-1.0f, -1.0f, -1.0f, 3, 2, 2, 0.0f);
        this.propeller.func_78793_a(-3.0f, 0.0f, 0.0f);
        this.propellerAssembly.func_78792_a(this.propeller);
        final ModelRenderer propeller1 = new ModelRenderer((ModelBase)this, 90, 4).func_78787_b(128, 64);
        propeller1.func_78790_a(0.0f, 0.0f, -1.0f, 1, 4, 2, 0.0f);
        propeller1.field_78796_g = (float)Math.toRadians(15.0);
        this.propeller.func_78792_a(propeller1);
        final ModelRenderer propeller2B = new ModelRenderer((ModelBase)this, 90, 4).func_78787_b(128, 64);
        this.propeller.func_78792_a(propeller2B);
        propeller2B.field_78795_f = (float)Math.toRadians(120.0);
        final ModelRenderer propeller2 = new ModelRenderer((ModelBase)this, 90, 4).func_78787_b(128, 64);
        propeller2.func_78790_a(0.0f, 0.0f, -1.0f, 1, 4, 2, 0.0f);
        propeller2.field_78796_g = (float)Math.toRadians(15.0);
        propeller2B.func_78792_a(propeller2);
        final ModelRenderer propeller3B = new ModelRenderer((ModelBase)this, 90, 4).func_78787_b(128, 64);
        this.propeller.func_78792_a(propeller3B);
        propeller3B.field_78795_f = (float)Math.toRadians(240.0);
        final ModelRenderer propeller3 = new ModelRenderer((ModelBase)this, 90, 4).func_78787_b(128, 64);
        propeller3.func_78790_a(0.0f, 0.0f, -1.0f, 1, 4, 2, 0.0f);
        propeller3.field_78796_g = (float)Math.toRadians(15.0);
        propeller3B.func_78792_a(propeller3);
        (this.icebreak = new ModelRenderer((ModelBase)this, 34, 56).func_78787_b(128, 64)).func_78790_a(16.0f, -2.0f, -2.0f, 7, 4, 4, 0.0f);
        (this.tank = new ModelRenderer((ModelBase)this, 86, 24).func_78787_b(128, 64)).func_78790_a(-14.0f, -2.0f, -8.0f, 5, 5, 16, 0.0f);
        (this.ruddersBase = new ModelRenderer((ModelBase)this, 92, 29).func_78787_b(128, 64)).func_78790_a(-18.0f, -3.0f, -8.0f, 2, 6, 3, 0.0f);
        final ModelRenderer ruddersBase2 = new ModelRenderer((ModelBase)this, 92, 29).func_78787_b(128, 64);
        ruddersBase2.func_78790_a(-18.0f, -3.0f, 6.0f, 2, 6, 3, 0.0f);
        this.ruddersBase.func_78792_a(ruddersBase2);
        (this.rudder1 = new ModelRenderer((ModelBase)this, 112, 23).func_78787_b(128, 64)).func_78793_a(-15.0f, 3.0f, -6.5f);
        this.rudder1.func_78790_a(-4.0f, 0.0f, -0.5f, 4, 6, 1, 0.0f);
        (this.rudder2 = new ModelRenderer((ModelBase)this, 112, 23).func_78787_b(128, 64)).func_78793_a(-15.0f, 3.0f, 7.5f);
        this.rudder2.func_78790_a(-4.0f, 0.0f, -0.5f, 4, 6, 1, 0.0f);
        final ModelRenderer pipe1 = new ModelRenderer((ModelBase)this, 112, 38).func_78787_b(128, 64);
        pipe1.func_78790_a(-13.0f, -3.0f, 4.0f, 1, 1, 1, 0.0f);
        this.tank.func_78792_a(pipe1);
        final ModelRenderer pipe2 = new ModelRenderer((ModelBase)this, 116, 38).func_78787_b(128, 64);
        pipe2.func_78790_a(-15.0f, -4.0f, 4.0f, 3, 1, 1, 0.0f);
        this.tank.func_78792_a(pipe2);
        final ModelRenderer pip3 = new ModelRenderer((ModelBase)this, 112, 38).func_78787_b(128, 64);
        pip3.func_78790_a(-15.0f, -4.0f, 3.0f, 1, 1, 1, 0.0f);
        this.tank.func_78792_a(pip3);
        (this.coreSampleBoat = new ModelRenderer((ModelBase)this, 10, 0).func_78787_b(128, 64)).func_78790_a(-10.0f, -1.0f, -13.0f, 4, 2, 2, 0.0f);
        final ModelRenderer core2 = new ModelRenderer((ModelBase)this, 10, 0).func_78787_b(128, 64);
        core2.func_78790_a(-11.0f, -2.0f, -14.0f, 1, 4, 4, 0.0f);
        this.coreSampleBoat.func_78792_a(core2);
        final ModelRenderer core3 = new ModelRenderer((ModelBase)this, 10, 0).func_78787_b(128, 64);
        core3.func_78790_a(-6.0f, -2.0f, -14.0f, 1, 4, 4, 0.0f);
        this.coreSampleBoat.func_78792_a(core3);
        (this.coreSampleBoatDrill = new ModelRenderer((ModelBase)this, 10, 0).func_78787_b(128, 64)).func_78790_a(-3.0f, -8.0f, -16.0f, 6, 18, 6, 0.0f);
        final ModelRenderer iS1 = new ModelRenderer((ModelBase)this, 56, 52).func_78787_b(128, 64);
        iS1.func_78790_a(0.01f, -7.01f, -0.01f, 16, 10, 2, 0.0f);
        iS1.func_78793_a(26.0f, 3.0f, 0.0f);
        iS1.field_78796_g = (float)Math.toRadians(225.0);
        this.icebreak.func_78792_a(iS1);
        final ModelRenderer iS1T = new ModelRenderer((ModelBase)this, 100, 45).func_78787_b(128, 64);
        iS1T.func_78790_a(4.0f, 0.0f, -2.0f, 12, 5, 2, 0.0f);
        iS1T.func_78793_a(0.0f, -7.0f, 0.0f);
        iS1T.field_78795_f = (float)Math.toRadians(157.0);
        iS1.func_78792_a(iS1T);
        final ModelRenderer iS2 = new ModelRenderer((ModelBase)this, 56, 52).func_78787_b(128, 64);
        iS2.func_78790_a(0.0f, -7.0f, -2.0f, 16, 10, 2, 0.0f);
        iS2.func_78793_a(26.0f, 3.0f, 0.0f);
        iS2.field_78796_g = (float)Math.toRadians(135.0);
        this.icebreak.func_78792_a(iS2);
        final ModelRenderer iS2T = new ModelRenderer((ModelBase)this, 100, 45).func_78787_b(128, 64);
        iS2T.func_78790_a(4.0f, 0.0f, 0.0f, 12, 5, 2, 0.0f);
        iS2T.func_78793_a(0.0f, -7.0f, 0.0f);
        iS2T.field_78795_f = (float)Math.toRadians(203.0);
        iS2.func_78792_a(iS2T);
    }
    
    public void renderPaddle(final EntityBoat boat, final int paddle, final float scale, final float limbSwing, final boolean rowing) {
        if (rowing) {
            final float f = 40.0f;
            final float f2 = boat.func_184448_a(paddle, limbSwing) * 40.0f;
            final ModelRenderer modelrenderer = this.paddles[paddle];
            modelrenderer.field_78795_f = (float)MathHelper.func_151238_b(-1.0471975803375244, -0.2617993950843811, (double)((MathHelper.func_76126_a(-f2) + 1.0f) / 2.0f));
            modelrenderer.field_78796_g = (float)MathHelper.func_151238_b(-0.7853981633974483, 0.7853981633974483, (double)((MathHelper.func_76126_a(-f2 + 1.0f) + 1.0f) / 2.0f));
            modelrenderer.func_78793_a(3.0f, -5.0f, 9.0f);
            if (paddle == 1) {
                modelrenderer.func_78793_a(3.0f, -5.0f, -9.0f);
                modelrenderer.field_78796_g = 3.1415927f - modelrenderer.field_78796_g;
            }
            modelrenderer.func_78785_a(scale);
        }
        else {
            final ModelRenderer modelrenderer2 = this.paddles[paddle];
            modelrenderer2.field_78795_f = (float)Math.toRadians(-25.0);
            modelrenderer2.field_78796_g = (float)Math.toRadians(-90.0);
            modelrenderer2.func_78793_a(3.0f, -2.0f, 11.0f);
            if (paddle == 1) {
                modelrenderer2.func_78793_a(3.0f, -2.0f, -11.0f);
                modelrenderer2.field_78796_g = 3.1415927f - modelrenderer2.field_78796_g;
            }
            modelrenderer2.func_78785_a(scale);
        }
    }
    
    public void renderPaddles(final Entity entityIn, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        final EntitySpeedboat entityboat = (EntitySpeedboat)entityIn;
        this.renderPaddle(entityboat, 0, scale, limbSwing, entityboat.isEmergency());
        this.renderPaddle(entityboat, 1, scale, limbSwing, entityboat.isEmergency());
    }
    
    ModelRenderer makePaddle(final boolean p_187056_1_) {
        final ModelRenderer modelrenderer = new ModelRenderer((ModelBase)this, 62, p_187056_1_ ? 2 : 22).func_78787_b(128, 64);
        final int i = 20;
        final int j = 7;
        final int k = 6;
        final float f = -5.0f;
        modelrenderer.func_78789_a(-1.0f, 0.0f, -5.0f, 2, 2, 18);
        modelrenderer.func_78789_a(p_187056_1_ ? -1.001f : 0.001f, -3.0f, 8.0f, 1, 6, 7);
        return modelrenderer;
    }
    
    public void func_78088_a(final Entity entityIn, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        final EntitySpeedboat entityboat = (EntitySpeedboat)entityIn;
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entityIn);
        for (int i = 0; i < 5; ++i) {
            this.boatSides[i].func_78785_a(scale);
        }
        final float f1 = ((EntitySpeedboat)entityIn).func_184448_a(0, limbSwing) * 100.0f;
        this.propeller.field_78795_f = (entityboat.isEmergency() ? 0.0f : f1);
        float pr = entityboat.isEmergency() ? 0.0f : entityboat.propellerRotation;
        if (entityboat.field_184480_az && pr > -1.0f) {
            pr -= 0.1f * Minecraft.func_71410_x().func_184121_ak();
        }
        if (entityboat.field_184459_aA && pr < 1.0f) {
            pr += 0.1f * Minecraft.func_71410_x().func_184121_ak();
        }
        if (!entityboat.field_184480_az && !entityboat.field_184459_aA) {
            pr *= (float)Math.pow(0.7, Minecraft.func_71410_x().func_184121_ak());
        }
        this.propellerAssembly.field_78796_g = (float)Math.toRadians(pr * 15.0f);
        this.propellerAssembly.func_78785_a(scale);
        GlStateManager.func_179094_E();
        if (entityboat.func_184207_aI() && !entityboat.isEmergency()) {
            GlStateManager.func_179109_b((entityIn.field_70170_p.field_73012_v.nextFloat() - 0.5f) * 0.01f, (entityIn.field_70170_p.field_73012_v.nextFloat() - 0.5f) * 0.01f, (entityIn.field_70170_p.field_73012_v.nextFloat() - 0.5f) * 0.01f);
        }
        this.motor.func_78785_a(scale);
        GlStateManager.func_179121_F();
    }
    
    public void renderIcebreaker(final Entity p_187054_1_, final float p_187054_2_, final float p_187054_3_, final float p_187054_4_, final float p_187054_5_, final float p_187054_6_, final float scale) {
        this.icebreak.func_78785_a(scale);
    }
    
    public void renderTank(final Entity p_187054_1_, final float p_187054_2_, final float p_187054_3_, final float p_187054_4_, final float p_187054_5_, final float p_187054_6_, final float scale) {
        this.tank.func_78785_a(scale);
    }
    
    public void renderRudders(final Entity entityIn, final float p_187054_2_, final float p_187054_3_, final float p_187054_4_, final float p_187054_5_, final float p_187054_6_, final float scale) {
        this.ruddersBase.func_78785_a(scale);
        final EntitySpeedboat entityboat = (EntitySpeedboat)entityIn;
        float pr = entityboat.propellerRotation;
        if (entityboat.field_184480_az && pr > -1.0f) {
            pr -= 0.1f * Minecraft.func_71410_x().func_184121_ak();
        }
        if (entityboat.field_184459_aA && pr < 1.0f) {
            pr += 0.1f * Minecraft.func_71410_x().func_184121_ak();
        }
        if (!entityboat.field_184480_az && !entityboat.field_184459_aA) {
            pr *= (float)Math.pow(0.7, Minecraft.func_71410_x().func_184121_ak());
        }
        this.rudder2.field_78796_g = (float)Math.toRadians(pr * 20.0f);
        this.rudder1.field_78796_g = (float)Math.toRadians(pr * 20.0f);
        this.rudder1.func_78785_a(scale);
        this.rudder2.func_78785_a(scale);
    }
    
    public void renderBoatDrill(final Entity p_187054_1_, final float p_187054_2_, final float p_187054_3_, final float p_187054_4_, final float p_187054_5_, final float p_187054_6_, final float scale) {
        this.coreSampleBoatDrill.func_78785_a(scale);
    }
    
    public void func_187054_b(final Entity p_187054_1_, final float p_187054_2_, final float p_187054_3_, final float p_187054_4_, final float p_187054_5_, final float p_187054_6_, final float scale) {
        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179135_a(false, false, false, false);
        this.noWater.func_78785_a(scale);
        GlStateManager.func_179135_a(true, true, true, true);
    }
    
    public void func_78087_a(final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scaleFactor, final Entity entityIn) {
    }
}
