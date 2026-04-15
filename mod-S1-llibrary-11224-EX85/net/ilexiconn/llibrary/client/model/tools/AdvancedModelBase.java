// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.tools;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class AdvancedModelBase extends ModelBase
{
    private float movementScale;
    
    public AdvancedModelBase() {
        this.movementScale = 1.0f;
    }
    
    public void updateDefaultPose() {
        this.field_78092_r.stream().filter(modelRenderer -> modelRenderer instanceof AdvancedModelRenderer).forEach(modelRenderer -> {
            final AdvancedModelRenderer advancedModelRenderer = (AdvancedModelRenderer)modelRenderer;
            advancedModelRenderer.updateDefaultPose();
        });
    }
    
    public void resetToDefaultPose() {
        this.field_78092_r.stream().filter(modelRenderer -> modelRenderer instanceof AdvancedModelRenderer).forEach(modelRenderer -> {
            final AdvancedModelRenderer advancedModelRenderer = (AdvancedModelRenderer)modelRenderer;
            advancedModelRenderer.resetToDefaultPose();
        });
    }
    
    public void faceTarget(final float yaw, final float pitch, final float rotationDivisor, final AdvancedModelRenderer... boxes) {
        final float actualRotationDivisor = rotationDivisor * boxes.length;
        final float yawAmount = yaw / 57.295776f / actualRotationDivisor;
        final float pitchAmount = pitch / 57.295776f / actualRotationDivisor;
        for (final AdvancedModelRenderer advancedModelRenderer : boxes) {
            final AdvancedModelRenderer box = advancedModelRenderer;
            advancedModelRenderer.field_78796_g += yawAmount;
            final AdvancedModelRenderer advancedModelRenderer2 = box;
            advancedModelRenderer2.field_78795_f += pitchAmount;
        }
    }
    
    public void chainSwing(final AdvancedModelRenderer[] boxes, final float speed, final float degree, final double rootOffset, final float swing, final float swingAmount) {
        final float offset = this.calculateChainOffset(rootOffset, boxes);
        for (int index = 0; index < boxes.length; ++index) {
            final AdvancedModelRenderer advancedModelRenderer = boxes[index];
            advancedModelRenderer.field_78796_g += this.calculateChainRotation(speed, degree, swing, swingAmount, offset, index);
        }
    }
    
    public void chainWave(final AdvancedModelRenderer[] boxes, final float speed, final float degree, final double rootOffset, final float swing, final float swingAmount) {
        final float offset = this.calculateChainOffset(rootOffset, boxes);
        for (int index = 0; index < boxes.length; ++index) {
            final AdvancedModelRenderer advancedModelRenderer = boxes[index];
            advancedModelRenderer.field_78795_f += this.calculateChainRotation(speed, degree, swing, swingAmount, offset, index);
        }
    }
    
    public void chainFlap(final AdvancedModelRenderer[] boxes, final float speed, final float degree, final double rootOffset, final float swing, final float swingAmount) {
        final float offset = this.calculateChainOffset(rootOffset, boxes);
        for (int index = 0; index < boxes.length; ++index) {
            final AdvancedModelRenderer advancedModelRenderer = boxes[index];
            advancedModelRenderer.field_78808_h += this.calculateChainRotation(speed, degree, swing, swingAmount, offset, index);
        }
    }
    
    private float calculateChainRotation(final float speed, final float degree, final float swing, final float swingAmount, final float offset, final int boxIndex) {
        return MathHelper.func_76134_b(swing * (speed * this.movementScale) + offset * boxIndex) * swingAmount * (degree * this.movementScale);
    }
    
    private float calculateChainOffset(final double rootOffset, final AdvancedModelRenderer... boxes) {
        return (float)(rootOffset * 3.141592653589793 / (2 * boxes.length));
    }
    
    public float getMovementScale() {
        return this.movementScale;
    }
    
    public void setMovementScale(final float movementScale) {
        this.movementScale = movementScale;
    }
    
    public void walk(final AdvancedModelRenderer box, final float speed, final float degree, final boolean invert, final float offset, final float weight, final float walk, final float walkAmount) {
        box.walk(speed, degree, invert, offset, weight, walk, walkAmount);
    }
    
    public void flap(final AdvancedModelRenderer box, final float speed, final float degree, final boolean invert, final float offset, final float weight, final float flap, final float flapAmount) {
        box.flap(speed, degree, invert, offset, weight, flap, flapAmount);
    }
    
    public void swing(final AdvancedModelRenderer box, final float speed, final float degree, final boolean invert, final float offset, final float weight, final float swing, final float swingAmount) {
        box.swing(speed, degree, invert, offset, weight, swing, swingAmount);
    }
    
    public void bob(final AdvancedModelRenderer box, final float speed, final float degree, final boolean bounce, final float f, final float f1) {
        box.bob(speed, degree, bounce, f, f1);
    }
    
    public float moveBox(final float speed, final float degree, final boolean bounce, final float f, final float f1) {
        if (bounce) {
            return -MathHelper.func_76135_e(MathHelper.func_76126_a(f * speed) * f1 * degree);
        }
        return MathHelper.func_76126_a(f * speed) * f1 * degree - f1 * degree;
    }
}
