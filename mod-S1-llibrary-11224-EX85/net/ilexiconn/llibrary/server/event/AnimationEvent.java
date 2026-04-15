// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.event;

import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.ilexiconn.llibrary.server.animation.Animation;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.ilexiconn.llibrary.server.animation.IAnimatedEntity;
import net.minecraft.entity.Entity;

public class AnimationEvent<T extends Entity & IAnimatedEntity> extends Event
{
    protected Animation animation;
    private T entity;
    
    AnimationEvent(final T entity, final Animation animation) {
        this.entity = entity;
        this.animation = animation;
    }
    
    public T getEntity() {
        return this.entity;
    }
    
    public Animation getAnimation() {
        return this.animation;
    }
    
    @Cancelable
    public static class Start<T extends Entity & IAnimatedEntity> extends AnimationEvent<T>
    {
        public Start(final T entity, final Animation animation) {
            super(entity, animation);
        }
        
        public void setAnimation(final Animation animation) {
            this.animation = animation;
        }
    }
    
    public static class Tick<T extends Entity & IAnimatedEntity> extends AnimationEvent<T>
    {
        protected int tick;
        
        public Tick(final T entity, final Animation animation, final int tick) {
            super(entity, animation);
            this.tick = tick;
        }
        
        public int getTick() {
            return this.tick;
        }
    }
}
