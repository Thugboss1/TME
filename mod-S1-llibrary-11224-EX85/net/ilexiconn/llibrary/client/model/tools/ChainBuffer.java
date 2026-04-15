// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.tools;

import net.ilexiconn.llibrary.client.util.ClientUtils;
import net.ilexiconn.llibrary.LLibrary;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ChainBuffer
{
    private int yawTimer;
    private float yawVariation;
    private int pitchTimer;
    private float pitchVariation;
    private float prevYawVariation;
    private float prevPitchVariation;
    
    public void resetRotations() {
        this.yawVariation = 0.0f;
        this.pitchVariation = 0.0f;
        this.prevYawVariation = 0.0f;
        this.prevPitchVariation = 0.0f;
    }
    
    public void calculateChainSwingBuffer(final float maxAngle, final int bufferTime, final float angleDecrement, final float divisor, final EntityLivingBase entity) {
        this.prevYawVariation = this.yawVariation;
        if (entity.field_70761_aq != entity.field_70760_ar && MathHelper.func_76135_e(this.yawVariation) < maxAngle) {
            this.yawVariation += (entity.field_70760_ar - entity.field_70761_aq) / divisor;
        }
        if (this.yawVariation > 0.7f * angleDecrement) {
            if (this.yawTimer > bufferTime) {
                this.yawVariation -= angleDecrement;
                if (MathHelper.func_76135_e(this.yawVariation) < angleDecrement) {
                    this.yawVariation = 0.0f;
                    this.yawTimer = 0;
                }
            }
            else {
                ++this.yawTimer;
            }
        }
        else if (this.yawVariation < -0.7f * angleDecrement) {
            if (this.yawTimer > bufferTime) {
                this.yawVariation += angleDecrement;
                if (MathHelper.func_76135_e(this.yawVariation) < angleDecrement) {
                    this.yawVariation = 0.0f;
                    this.yawTimer = 0;
                }
            }
            else {
                ++this.yawTimer;
            }
        }
    }
    
    public void calculateChainWaveBuffer(final float maxAngle, final int bufferTime, final float angleDecrement, final float divisor, final EntityLivingBase entity) {
        this.prevPitchVariation = this.pitchVariation;
        if (entity.field_70125_A != entity.field_70127_C && MathHelper.func_76135_e(this.pitchVariation) < maxAngle) {
            this.pitchVariation += (entity.field_70127_C - entity.field_70125_A) / divisor;
        }
        if (this.pitchVariation > 0.7f * angleDecrement) {
            if (this.pitchTimer > bufferTime) {
                this.pitchVariation -= angleDecrement;
                if (MathHelper.func_76135_e(this.pitchVariation) < angleDecrement) {
                    this.pitchVariation = 0.0f;
                    this.pitchTimer = 0;
                }
            }
            else {
                ++this.pitchTimer;
            }
        }
        else if (this.pitchVariation < -0.7f * angleDecrement) {
            if (this.pitchTimer > bufferTime) {
                this.pitchVariation += angleDecrement;
                if (MathHelper.func_76135_e(this.pitchVariation) < angleDecrement) {
                    this.pitchVariation = 0.0f;
                    this.pitchTimer = 0;
                }
            }
            else {
                ++this.pitchTimer;
            }
        }
    }
    
    public void calculateChainSwingBuffer(final float maxAngle, final int bufferTime, final float angleDecrement, final EntityLivingBase entity) {
        this.calculateChainSwingBuffer(maxAngle, bufferTime, angleDecrement, 1.0f, entity);
    }
    
    public void calculateChainWaveBuffer(final float maxAngle, final int bufferTime, final float angleDecrement, final EntityLivingBase entity) {
        this.calculateChainWaveBuffer(maxAngle, bufferTime, angleDecrement, 1.0f, entity);
    }
    
    public void applyChainSwingBuffer(final ModelRenderer... boxes) {
        final float rotateAmount = 0.017453292f * ClientUtils.interpolate(this.prevYawVariation, this.yawVariation, LLibrary.PROXY.getPartialTicks()) / boxes.length;
        for (final ModelRenderer modelRenderer : boxes) {
            final ModelRenderer box = modelRenderer;
            modelRenderer.field_78796_g += rotateAmount;
        }
    }
    
    public void applyChainWaveBuffer(final ModelRenderer... boxes) {
        final float rotateAmount = 0.017453292f * ClientUtils.interpolate(this.prevPitchVariation, this.pitchVariation, LLibrary.PROXY.getPartialTicks()) / boxes.length;
        for (final ModelRenderer modelRenderer : boxes) {
            final ModelRenderer box = modelRenderer;
            modelRenderer.field_78795_f += rotateAmount;
        }
    }
}
