// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api;

import net.minecraft.entity.ai.attributes.RangedAttribute;
import net.minecraft.entity.ai.attributes.IAttribute;

public class AttributesTAR
{
    public static final IAttribute SOUND_SENSIVITY;
    
    static {
        SOUND_SENSIVITY = (IAttribute)new RangedAttribute((IAttribute)null, "generic.soundSensivity", 1.0, 0.0, 10.0).func_111117_a("Sound Sensivity").func_111112_a(true);
    }
}
