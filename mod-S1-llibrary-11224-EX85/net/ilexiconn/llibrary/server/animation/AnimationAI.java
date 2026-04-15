// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.animation;

import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.Entity;

public abstract class AnimationAI<T extends Entity & IAnimatedEntity> extends EntityAIBase
{
    protected T entity;
    
    public AnimationAI(final T entity) {
        this.entity = entity;
        this.func_75248_a(7);
    }
    
    public abstract Animation getAnimation();
    
    public boolean isAutomatic() {
        return false;
    }
    
    public boolean shouldAnimate() {
        return false;
    }
    
    public boolean func_75250_a() {
        if (this.isAutomatic()) {
            return this.entity.getAnimation() == this.getAnimation();
        }
        return this.shouldAnimate();
    }
    
    public void func_75249_e() {
        if (!this.isAutomatic()) {
            AnimationHandler.INSTANCE.sendAnimationMessage(this.entity, this.getAnimation());
        }
        this.entity.setAnimationTick(0);
    }
    
    public boolean func_75253_b() {
        return this.entity.getAnimationTick() < this.getAnimation().getDuration();
    }
    
    public void func_75251_c() {
        AnimationHandler.INSTANCE.sendAnimationMessage(this.entity, IAnimatedEntity.NO_ANIMATION);
    }
}
