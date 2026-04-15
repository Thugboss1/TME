// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model;

import java.util.Iterator;
import java.util.Map;
import net.minecraft.util.math.MathHelper;
import net.ilexiconn.llibrary.LLibrary;
import net.ilexiconn.llibrary.server.animation.Animation;
import net.minecraft.client.model.ModelRenderer;
import java.util.HashMap;
import net.ilexiconn.llibrary.server.animation.IAnimatedEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ModelAnimator
{
    private int tempTick;
    private int prevTempTick;
    private boolean correctAnimation;
    private IAnimatedEntity entity;
    private HashMap<ModelRenderer, Transform> transformMap;
    private HashMap<ModelRenderer, Transform> prevTransformMap;
    
    private ModelAnimator() {
        this.tempTick = 0;
        this.correctAnimation = false;
        this.transformMap = new HashMap<ModelRenderer, Transform>();
        this.prevTransformMap = new HashMap<ModelRenderer, Transform>();
    }
    
    public static ModelAnimator create() {
        return new ModelAnimator();
    }
    
    public IAnimatedEntity getEntity() {
        return this.entity;
    }
    
    public void update(final IAnimatedEntity entity) {
        final int n = 0;
        this.prevTempTick = n;
        this.tempTick = n;
        this.correctAnimation = false;
        this.entity = entity;
        this.transformMap.clear();
        this.prevTransformMap.clear();
    }
    
    public boolean setAnimation(final Animation animation) {
        final int n = 0;
        this.prevTempTick = n;
        this.tempTick = n;
        return this.correctAnimation = (this.entity.getAnimation() == animation);
    }
    
    public void startKeyframe(final int duration) {
        if (!this.correctAnimation) {
            return;
        }
        this.prevTempTick = this.tempTick;
        this.tempTick += duration;
    }
    
    public void setStaticKeyframe(final int duration) {
        this.startKeyframe(duration);
        this.endKeyframe(true);
    }
    
    public void resetKeyframe(final int duration) {
        this.startKeyframe(duration);
        this.endKeyframe();
    }
    
    public void rotate(final ModelRenderer box, final float x, final float y, final float z) {
        if (!this.correctAnimation) {
            return;
        }
        this.getTransform(box).addRotation(x, y, z);
    }
    
    public void move(final ModelRenderer box, final float x, final float y, final float z) {
        if (!this.correctAnimation) {
            return;
        }
        this.getTransform(box).addOffset(x, y, z);
    }
    
    private Transform getTransform(final ModelRenderer box) {
        return this.transformMap.computeIfAbsent(box, b -> new Transform());
    }
    
    public void endKeyframe() {
        this.endKeyframe(false);
    }
    
    private void endKeyframe(final boolean stationary) {
        if (!this.correctAnimation) {
            return;
        }
        final int animationTick = this.entity.getAnimationTick();
        if (animationTick >= this.prevTempTick && animationTick < this.tempTick) {
            if (stationary) {
                for (final ModelRenderer box : this.prevTransformMap.keySet()) {
                    final Transform transform = this.prevTransformMap.get(box);
                    final ModelRenderer modelRenderer = box;
                    modelRenderer.field_78795_f += transform.getRotationX();
                    final ModelRenderer modelRenderer2 = box;
                    modelRenderer2.field_78796_g += transform.getRotationY();
                    final ModelRenderer modelRenderer3 = box;
                    modelRenderer3.field_78808_h += transform.getRotationZ();
                    final ModelRenderer modelRenderer4 = box;
                    modelRenderer4.field_78800_c += transform.getOffsetX();
                    final ModelRenderer modelRenderer5 = box;
                    modelRenderer5.field_78797_d += transform.getOffsetY();
                    final ModelRenderer modelRenderer6 = box;
                    modelRenderer6.field_78798_e += transform.getOffsetZ();
                }
            }
            else {
                final float tick = (animationTick - this.prevTempTick + LLibrary.PROXY.getPartialTicks()) / (this.tempTick - this.prevTempTick);
                final float inc = MathHelper.func_76126_a((float)(tick * 3.141592653589793 / 2.0));
                final float dec = 1.0f - inc;
                for (final ModelRenderer box2 : this.prevTransformMap.keySet()) {
                    final Transform transform2 = this.prevTransformMap.get(box2);
                    final ModelRenderer modelRenderer7 = box2;
                    modelRenderer7.field_78795_f += dec * transform2.getRotationX();
                    final ModelRenderer modelRenderer8 = box2;
                    modelRenderer8.field_78796_g += dec * transform2.getRotationY();
                    final ModelRenderer modelRenderer9 = box2;
                    modelRenderer9.field_78808_h += dec * transform2.getRotationZ();
                    final ModelRenderer modelRenderer10 = box2;
                    modelRenderer10.field_78800_c += dec * transform2.getOffsetX();
                    final ModelRenderer modelRenderer11 = box2;
                    modelRenderer11.field_78797_d += dec * transform2.getOffsetY();
                    final ModelRenderer modelRenderer12 = box2;
                    modelRenderer12.field_78798_e += dec * transform2.getOffsetZ();
                }
                for (final ModelRenderer box2 : this.transformMap.keySet()) {
                    final Transform transform2 = this.transformMap.get(box2);
                    final ModelRenderer modelRenderer13 = box2;
                    modelRenderer13.field_78795_f += inc * transform2.getRotationX();
                    final ModelRenderer modelRenderer14 = box2;
                    modelRenderer14.field_78796_g += inc * transform2.getRotationY();
                    final ModelRenderer modelRenderer15 = box2;
                    modelRenderer15.field_78808_h += inc * transform2.getRotationZ();
                    final ModelRenderer modelRenderer16 = box2;
                    modelRenderer16.field_78800_c += inc * transform2.getOffsetX();
                    final ModelRenderer modelRenderer17 = box2;
                    modelRenderer17.field_78797_d += inc * transform2.getOffsetY();
                    final ModelRenderer modelRenderer18 = box2;
                    modelRenderer18.field_78798_e += inc * transform2.getOffsetZ();
                }
            }
        }
        if (!stationary) {
            this.prevTransformMap.clear();
            this.prevTransformMap.putAll(this.transformMap);
            this.transformMap.clear();
        }
    }
}
