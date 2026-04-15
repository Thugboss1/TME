// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;

public interface ILeafTickHandler
{
    boolean onRandomLeafTick(final ITree p0, final World p1, final Random p2, final BlockPos p3, final boolean p4);
}
