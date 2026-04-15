// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import java.util.Random;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;
import forestry.api.world.ITreeGenData;

public interface ITreeGenerator
{
    WorldGenerator getWorldGenerator(final ITreeGenData p0);
    
    boolean setLogBlock(final ITreeGenome p0, final World p1, final BlockPos p2, final EnumFacing p3);
    
    @Deprecated
    boolean setLeaves(final ITreeGenome p0, final World p1, @Nullable final GameProfile p2, final BlockPos p3);
    
    default boolean setLeaves(final ITreeGenome genome, final World world, @Nullable final GameProfile owner, final BlockPos pos, final Random rand) {
        return this.setLeaves(genome, world, owner, pos);
    }
}
