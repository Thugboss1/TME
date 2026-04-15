// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.climate;

import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IClimateRoot
{
    @Nullable
    IClimateListener getListener(final World p0, final BlockPos p1);
    
    IClimateState getState(final World p0, final BlockPos p1);
    
    IClimateState getBiomeState(final World p0, final BlockPos p1);
    
    IClimateProvider getDefaultClimate(final World p0, final BlockPos p1);
    
    IWorldClimateHolder getWorldClimate(final World p0);
}
