// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.animation;

public class NamedAnimation extends Animation
{
    private final String name;
    
    private NamedAnimation(final String animationName, final int duration) {
        super(duration);
        this.name = animationName;
    }
    
    public String getName() {
        return this.name;
    }
    
    public static NamedAnimation create(final String name, final int duration) {
        return new NamedAnimation(name, duration);
    }
}
