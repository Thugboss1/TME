// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.List;

public interface IBeekeepingMode
{
    String getName();
    
    List<String> getDescription();
    
    float getWearModifier();
    
    int getFinalFertility(final IBee p0, final World p1, final BlockPos p2);
    
    boolean isFatigued(final IBee p0, final IBeeHousing p1);
    
    @Deprecated
    default boolean isOverworked(final IBee queen, final IBeeHousing housing) {
        return false;
    }
    
    boolean isDegenerating(final IBee p0, final IBee p1, final IBeeHousing p2);
    
    boolean isNaturalOffspring(final IBee p0);
    
    boolean mayMultiplyPrincess(final IBee p0);
    
    IBeeModifier getBeeModifier();
}
