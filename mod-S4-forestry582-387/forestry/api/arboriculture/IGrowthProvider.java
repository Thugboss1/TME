// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IGrowthProvider
{
    boolean canSpawn(final ITree p0, final World p1, final BlockPos p2);
    
    boolean isBiomeValid(final ITree p0, final Biome p1);
}
