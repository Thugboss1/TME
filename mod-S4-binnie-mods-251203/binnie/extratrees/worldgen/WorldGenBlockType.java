// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.worldgen;

import java.util.Random;
import net.minecraft.util.math.BlockPos;
import forestry.api.world.ITreeGenData;
import net.minecraft.world.World;

public interface WorldGenBlockType
{
    void setBlock(final World p0, final ITreeGenData p1, final BlockPos p2, final Random p3);
}
