// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.world;

import forestry.api.arboriculture.ITreeGenome;
import net.minecraft.util.EnumFacing;
import java.util.Random;
import com.mojang.authlib.GameProfile;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface ITreeGenData
{
    int getGirth();
    
    float getHeightModifier();
    
    @Nullable
    BlockPos canGrow(final World p0, final BlockPos p1, final int p2, final int p3);
    
    @Deprecated
    boolean setLeaves(final World p0, @Nullable final GameProfile p1, final BlockPos p2);
    
    default boolean setLeaves(final World world, @Nullable final GameProfile owner, final BlockPos pos, final Random random) {
        return this.setLeaves(world, owner, pos);
    }
    
    boolean setLogBlock(final World p0, final BlockPos p1, final EnumFacing p2);
    
    boolean allowsFruitBlocks();
    
    boolean trySpawnFruitBlock(final World p0, final Random p1, final BlockPos p2);
    
    ITreeGenome getGenome();
}
