// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.animation;

import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;

public class AnimationData
{
    public final String name;
    public final Type type;
    public final IAnimationRenderer animation;
    
    public AnimationData(final IAnimationRenderer animation, final String name, final Type type) {
        this.name = name;
        this.type = type;
        this.animation = animation;
    }
    
    public enum Type
    {
        INTERNAL, 
        EXTERNAL;
    }
}
