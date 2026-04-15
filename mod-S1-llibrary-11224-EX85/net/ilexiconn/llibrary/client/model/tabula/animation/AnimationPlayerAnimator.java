// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.tabula.animation;

import java.util.Map;
import net.minecraft.util.math.MathHelper;
import net.ilexiconn.llibrary.client.model.tools.AdvancedModelRenderer;
import java.util.Iterator;
import net.ilexiconn.llibrary.client.model.tabula.container.TabulaAnimationContainer;
import net.ilexiconn.llibrary.server.animation.Animation;
import net.ilexiconn.llibrary.client.model.tabula.container.TabulaAnimationComponentContainer;
import java.util.List;
import net.ilexiconn.llibrary.server.animation.NamedAnimation;
import net.ilexiconn.llibrary.LLibrary;
import net.ilexiconn.llibrary.client.model.tabula.TabulaModel;
import net.ilexiconn.llibrary.client.model.tabula.ITabulaModelAnimator;
import net.ilexiconn.llibrary.server.animation.IAnimatedEntity;
import net.minecraft.entity.Entity;

public class AnimationPlayerAnimator<T extends Entity & IAnimatedEntity> implements ITabulaModelAnimator<T>
{
    @Override
    public void setRotationAngles(final TabulaModel model, final T entity, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float rotationYaw, final float rotationPitch, final float scale) {
        final float partialTicks = LLibrary.PROXY.getPartialTicks();
        final Animation anim = entity.getAnimation();
        if (!(anim instanceof NamedAnimation)) {
            return;
        }
        final TabulaAnimationContainer animation = model.getAnimation(((NamedAnimation)anim).getName());
        if (animation == null) {
            return;
        }
        this.prepareAnimation(model, entity, limbSwing, limbSwingAmount, ageInTicks, rotationYaw, rotationPitch, partialTicks);
        animation.getComponents().entrySet().forEach(entry -> {
            entry.getValue().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final TabulaAnimationComponentContainer component = iterator.next();
                this.applyComponent(component, model.getCubeByIdentifier(entry.getKey()), entity, partialTicks);
            }
            return;
        });
        this.finishAnimation(model, entity, limbSwing, limbSwingAmount, ageInTicks, rotationYaw, rotationPitch, partialTicks);
    }
    
    protected void prepareAnimation(final TabulaModel model, final T entity, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float rotationYaw, final float rotationPitch, final float partialTicks) {
    }
    
    protected void finishAnimation(final TabulaModel model, final T entity, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float rotationYaw, final float rotationPitch, final float partialTicks) {
    }
    
    private void applyComponent(final TabulaAnimationComponentContainer component, final AdvancedModelRenderer cube, final T entity, final float partialTicks) {
        final float tick = entity.getAnimationTick() + partialTicks;
        double progress = (tick - component.getStartKey()) / (double)component.getLength();
        progress = MathHelper.func_151237_a(progress, 0.0, 1.0);
        if (tick >= component.getStartKey()) {
            cube.field_78795_f += (float)Math.toRadians(component.getRotationOffset()[0]);
            cube.field_78796_g += (float)Math.toRadians(component.getRotationOffset()[1]);
            cube.field_78808_h += (float)Math.toRadians(component.getRotationOffset()[2]);
            cube.field_78800_c += (float)component.getPositionOffset()[0];
            cube.field_78797_d += (float)component.getPositionOffset()[1];
            cube.field_78798_e += (float)component.getPositionOffset()[2];
            cube.scaleX += (float)component.getScaleOffset()[0];
            cube.scaleY += (float)component.getScaleOffset()[1];
            cube.scaleZ += (float)component.getScaleOffset()[2];
            cube.opacity += (float)component.getOpacityOffset();
        }
        cube.field_78795_f += (float)Math.toRadians(component.getRotationChange()[0] * progress);
        cube.field_78796_g += (float)Math.toRadians(component.getRotationChange()[1] * progress);
        cube.field_78808_h += (float)Math.toRadians(component.getRotationChange()[2] * progress);
        cube.field_78800_c += (float)(component.getPositionChange()[0] * progress);
        cube.field_78797_d += (float)(component.getPositionChange()[1] * progress);
        cube.field_78798_e += (float)(component.getPositionChange()[2] * progress);
        cube.scaleX += (float)(component.getScaleChange()[0] * progress);
        cube.scaleY += (float)(component.getScaleChange()[1] * progress);
        cube.scaleZ += (float)(component.getScaleChange()[2] * progress);
        cube.opacity += (float)(component.getOpacityChange() * progress);
    }
}
