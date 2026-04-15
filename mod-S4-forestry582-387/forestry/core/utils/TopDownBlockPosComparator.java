// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import net.minecraft.util.math.BlockPos;
import java.util.Comparator;

public class TopDownBlockPosComparator implements Comparator<BlockPos>
{
    public static final TopDownBlockPosComparator INSTANCE;
    
    private TopDownBlockPosComparator() {
    }
    
    @Override
    public int compare(final BlockPos o1, final BlockPos o2) {
        return Integer.compare(o2.func_177956_o(), o1.func_177956_o());
    }
    
    static {
        INSTANCE = new TopDownBlockPosComparator();
    }
}
