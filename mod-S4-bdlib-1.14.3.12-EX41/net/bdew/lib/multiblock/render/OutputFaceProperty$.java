// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.render;

import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;
import net.bdew.lib.property.SimpleUnlistedProperty;

public final class OutputFaceProperty$ extends SimpleUnlistedProperty<Map<EnumFacing, Object>>
{
    public static final OutputFaceProperty$ MODULE$;
    
    static {
        new OutputFaceProperty$();
    }
    
    private OutputFaceProperty$() {
        super("output_faces", Map.class);
        MODULE$ = this;
    }
}
