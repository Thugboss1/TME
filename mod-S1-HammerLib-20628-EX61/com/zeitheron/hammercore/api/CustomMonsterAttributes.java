// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api;

import net.minecraft.entity.ai.attributes.RangedAttribute;
import net.minecraft.entity.ai.attributes.IAttribute;

public class CustomMonsterAttributes
{
    public static final IAttribute FLIGHT_SPEED;
    public static final IAttribute WALK_SPEED;
    
    static {
        FLIGHT_SPEED = (IAttribute)new RangedAttribute((IAttribute)null, "generic.flightSpeed", 0.0, 0.0, 128.0).func_111117_a("Flight Speed").func_111112_a(true);
        WALK_SPEED = (IAttribute)new RangedAttribute((IAttribute)null, "generic.walkSpeed", 0.0, 0.0, 128.0).func_111117_a("Walk Speed").func_111112_a(true);
    }
}
