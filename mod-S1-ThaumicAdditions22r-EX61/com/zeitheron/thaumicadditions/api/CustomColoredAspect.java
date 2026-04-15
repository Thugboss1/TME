// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api;

import com.zeitheron.hammercore.utils.color.Rainbow;
import net.minecraft.util.ResourceLocation;
import java.util.function.Function;
import thaumcraft.api.aspects.Aspect;

public class CustomColoredAspect extends Aspect
{
    public static final Function<CustomColoredAspect, Integer> RAINBOW;
    public final Function<CustomColoredAspect, Integer> getColor;
    
    public CustomColoredAspect(final String tag, final int color, final Aspect[] components, final ResourceLocation image, final int blend, final Function<CustomColoredAspect, Integer> getcolor) {
        super(tag, color, components, image, blend);
        this.getColor = getcolor;
    }
    
    public int getColor() {
        return this.getColor.apply(this);
    }
    
    static {
        RAINBOW = (a -> Rainbow.doIt((long)(a.hashCode() * a.hashCode()), 20000L));
    }
}
