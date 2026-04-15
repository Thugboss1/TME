// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.animation;

public interface IAnimatedEntity
{
    public static final Animation NO_ANIMATION = Animation.create(0);
    
    int getAnimationTick();
    
    void setAnimationTick(final int p0);
    
    Animation getAnimation();
    
    void setAnimation(final Animation p0);
    
    Animation[] getAnimations();
}
