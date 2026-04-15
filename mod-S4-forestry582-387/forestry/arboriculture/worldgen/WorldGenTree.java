// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.worldgen;

import forestry.api.arboriculture.ITreeModifier;
import forestry.api.arboriculture.TreeManager;
import javax.annotation.Nullable;
import java.util.List;
import java.util.Collections;
import net.minecraft.util.EnumFacing;
import forestry.core.worldgen.WorldGenHelper;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.world.ITreeGenData;

public abstract class WorldGenTree extends WorldGenArboriculture
{
    private static final int minHeight = 4;
    private static final int maxHeight = 80;
    private final int baseHeight;
    private final int heightVariation;
    protected int girth;
    protected int height;
    
    protected WorldGenTree(final ITreeGenData tree, final int baseHeight, final int heightVariation) {
        super(tree);
        this.baseHeight = baseHeight;
        this.heightVariation = heightVariation;
    }
    
    public Set<BlockPos> generateTrunk(final World world, final Random rand, final TreeBlockTypeLog wood, final BlockPos startPos) {
        WorldGenHelper.generateTreeTrunk(world, rand, wood, startPos, this.height, this.girth, 0, 0.0f, null, 0.0f);
        return Collections.emptySet();
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        int leafHeight = this.height + 1;
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafHeight--, 0), this.girth, (float)this.girth, 1, WorldGenHelper.EnumReplaceMode.AIR);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafHeight--, 0), this.girth, 0.5f + this.girth, 1, WorldGenHelper.EnumReplaceMode.AIR);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafHeight--, 0), this.girth, 1.9f + this.girth, 1, WorldGenHelper.EnumReplaceMode.AIR);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafHeight, 0), this.girth, 1.9f + this.girth, 1, WorldGenHelper.EnumReplaceMode.AIR);
    }
    
    @Override
    protected void generateExtras(final World world, final Random rand, final BlockPos startPos) {
        if (this.hasPods()) {
            WorldGenHelper.generatePods(this.tree, world, rand, startPos, this.height, 3, this.girth, WorldGenHelper.EnumReplaceMode.AIR);
        }
    }
    
    @Nullable
    @Override
    public BlockPos getValidGrowthPos(final World world, final BlockPos pos) {
        return this.tree.canGrow(world, pos, this.girth, this.height);
    }
    
    @Override
    public final void preGenerate(final World world, final Random rand, final BlockPos startPos) {
        super.preGenerate(world, rand, startPos);
        this.height = this.determineHeight(world, rand, this.baseHeight, this.heightVariation);
        this.girth = this.tree.getGirth();
    }
    
    protected int modifyByHeight(final World world, final int val, final int min, final int max) {
        final ITreeModifier treeModifier = TreeManager.treeRoot.getTreekeepingMode(world);
        final int determined = Math.round(val * this.tree.getHeightModifier() * treeModifier.getHeightModifier(this.tree.getGenome(), 1.0f));
        return (determined < min) ? min : ((determined > max) ? max : determined);
    }
    
    private int determineHeight(final World world, final Random rand, final int required, final int variation) {
        final ITreeModifier treeModifier = TreeManager.treeRoot.getTreekeepingMode(world);
        final int baseHeight = required + rand.nextInt(variation);
        final int height = Math.round(baseHeight * this.tree.getHeightModifier() * treeModifier.getHeightModifier(this.tree.getGenome(), 1.0f));
        return (height < 4) ? 4 : ((height > 80) ? 80 : height);
    }
}
