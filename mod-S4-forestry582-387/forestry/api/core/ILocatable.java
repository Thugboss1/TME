// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;

public interface ILocatable
{
    BlockPos getCoordinates();
    
    World getWorldObj();
}
