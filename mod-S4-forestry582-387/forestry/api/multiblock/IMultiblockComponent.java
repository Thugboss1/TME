// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.multiblock;

import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import net.minecraft.util.math.BlockPos;

public interface IMultiblockComponent
{
    BlockPos getCoordinates();
    
    @Nullable
    GameProfile getOwner();
    
    IMultiblockLogic getMultiblockLogic();
    
    void onMachineAssembled(final IMultiblockController p0, final BlockPos p1, final BlockPos p2);
    
    void onMachineBroken();
}
