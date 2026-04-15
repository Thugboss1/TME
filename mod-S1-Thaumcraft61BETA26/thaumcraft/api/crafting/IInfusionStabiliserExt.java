// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.crafting;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IInfusionStabiliserExt extends IInfusionStabiliser
{
    float getStabilizationAmount(final World p0, final BlockPos p1);
    
    default boolean hasSymmetryPenalty(final World world, final BlockPos pos1, final BlockPos pos2) {
        return false;
    }
    
    default float getSymmetryPenalty(final World world, final BlockPos pos) {
        return 0.0f;
    }
}
