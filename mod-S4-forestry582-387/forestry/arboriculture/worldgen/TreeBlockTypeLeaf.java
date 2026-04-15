// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.worldgen;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import java.util.Random;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import forestry.api.world.ITreeGenData;

public class TreeBlockTypeLeaf implements ITreeBlockType
{
    private final ITreeGenData tree;
    @Nullable
    private final GameProfile owner;
    @Nullable
    private final Random rand;
    
    public TreeBlockTypeLeaf(final ITreeGenData tree, @Nullable final GameProfile owner) {
        this(tree, owner, null);
    }
    
    public TreeBlockTypeLeaf(final ITreeGenData tree, @Nullable final GameProfile owner, @Nullable final Random rand) {
        this.tree = tree;
        this.owner = owner;
        this.rand = rand;
    }
    
    @Override
    public void setDirection(final EnumFacing facing) {
    }
    
    @Override
    public boolean setBlock(final World world, final BlockPos pos) {
        return this.tree.setLeaves(world, this.owner, pos, (this.rand == null) ? world.field_73012_v : this.rand);
    }
}
