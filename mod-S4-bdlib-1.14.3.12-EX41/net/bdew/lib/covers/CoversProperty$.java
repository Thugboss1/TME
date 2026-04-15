// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.covers;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;
import net.bdew.lib.property.SimpleUnlistedProperty;

public final class CoversProperty$ extends SimpleUnlistedProperty<Map<EnumFacing, ItemStack>>
{
    public static final CoversProperty$ MODULE$;
    
    static {
        new CoversProperty$();
    }
    
    private CoversProperty$() {
        super("COVERS", Map.class);
        MODULE$ = this;
    }
}
