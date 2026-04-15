// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.worldgen;

import java.util.Random;
import net.minecraft.util.math.BlockPos;
import forestry.api.world.ITreeGenData;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;

public class BlockTypeLeaf implements WorldGenBlockType
{
    @Nullable
    private final GameProfile owner;
    
    public BlockTypeLeaf(@Nullable final GameProfile owner) {
        this.owner = owner;
    }
    
    @Override
    public void setBlock(final World world, final ITreeGenData tree, final BlockPos pos, final Random random) {
        tree.setLeaves(world, this.owner, pos, random);
    }
}
