// 
// Decompiled by Procyon v0.6.0
// 

package com.artemis.artemislib.util.attributes;

import net.minecraft.entity.ai.attributes.RangedAttribute;
import net.minecraft.entity.ai.attributes.IAttribute;

public class ArtemisLibAttributes
{
    public static final IAttribute ENTITY_HEIGHT;
    public static final IAttribute ENTITY_WIDTH;
    
    static {
        ENTITY_HEIGHT = (IAttribute)new RangedAttribute((IAttribute)null, "artemislib.entityHeight", 1.0, 1.401298464324817E-45, 3.4028234663852886E38).func_111117_a("Entity Height").func_111112_a(true);
        ENTITY_WIDTH = (IAttribute)new RangedAttribute((IAttribute)null, "artemislib.entityWidth", 1.0, 1.401298464324817E-45, 3.4028234663852886E38).func_111117_a("Entity Width").func_111112_a(true);
    }
}
