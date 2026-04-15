// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.animation;

public class Animation
{
    @Deprecated
    private int id;
    private int duration;
    private boolean looping;
    
    protected Animation(final int duration) {
        this.duration = duration;
    }
    
    @Deprecated
    public static Animation create(final int id, final int duration) {
        final Animation animation = create(duration);
        animation.id = id;
        return animation;
    }
    
    public static Animation create(final int duration) {
        return new Animation(duration);
    }
    
    @Deprecated
    public int getID() {
        return this.id;
    }
    
    public int getDuration() {
        return this.duration;
    }
    
    public Animation setLooping(final boolean loops) {
        this.looping = loops;
        return this;
    }
    
    public boolean doesLoop() {
        return this.looping;
    }
}
