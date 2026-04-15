// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.api;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface ITransmutationController
{
    boolean addTransmutationHandler(final ITransmutationHandler p0);
    
    boolean transmute(final World p0, final BlockPos p1);
}
