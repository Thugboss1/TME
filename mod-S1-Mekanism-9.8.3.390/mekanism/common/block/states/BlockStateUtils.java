// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block.states;

import net.minecraft.util.EnumFacing;
import java.util.function.Predicate;

public class BlockStateUtils
{
    public static final Predicate<EnumFacing> ALL_FACINGS;
    public static final Predicate<EnumFacing> NO_ROTATION;
    
    static {
        ALL_FACINGS = (enumFacing -> true);
        NO_ROTATION = (enumFacing -> false);
    }
}
