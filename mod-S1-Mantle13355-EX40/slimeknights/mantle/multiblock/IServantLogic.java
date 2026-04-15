// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.multiblock;

import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;

public interface IServantLogic
{
    BlockPos getMasterPosition();
    
    void notifyMasterOfChange();
    
    boolean setPotentialMaster(final IMasterLogic p0, final World p1, final BlockPos p2);
    
    boolean verifyMaster(final IMasterLogic p0, final World p1, final BlockPos p2);
    
    void invalidateMaster(final IMasterLogic p0, final World p1, final BlockPos p2);
}
