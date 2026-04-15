// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.rendering.animation;

public interface IAnimationRenderer
{
    void render();
    
    void setStretchImageToScreensize(final boolean p0);
    
    boolean isStretchedToStreensize();
    
    void setHideAfterLastFrame(final boolean p0);
    
    boolean isFinished();
    
    void setWidth(final int p0);
    
    int getWidth();
    
    void setHeight(final int p0);
    
    int getHeight();
    
    void setPosX(final int p0);
    
    int getPosX();
    
    void setPosY(final int p0);
    
    int getPosY();
    
    int currentFrame();
    
    int animationFrames();
    
    void resetAnimation();
    
    boolean isReady();
    
    void prepareAnimation();
    
    String getPath();
    
    void setFPS(final int p0);
    
    boolean isGettingLooped();
    
    void setLooped(final boolean p0);
    
    int getFPS();
    
    void setOpacity(final float p0);
}
