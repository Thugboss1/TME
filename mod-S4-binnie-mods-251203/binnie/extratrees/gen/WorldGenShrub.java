// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.gen;

import forestry.api.arboriculture.ITreeModifier;
import forestry.api.arboriculture.TreeManager;
import javax.annotation.Nullable;
import java.util.List;
import forestry.arboriculture.worldgen.TreeBlockTypeLeaf;
import java.util.Collections;
import net.minecraft.util.EnumFacing;
import forestry.arboriculture.worldgen.ITreeBlockType;
import forestry.core.worldgen.WorldGenHelper;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import forestry.arboriculture.worldgen.TreeBlockTypeLog;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.world.ITreeGenData;
import forestry.arboriculture.worldgen.WorldGenArboriculture;

public class WorldGenShrub
{
    public static class Shrub extends WorldGenArboriculture
    {
        private static final int minHeight = 1;
        private static final int maxHeight = 10;
        protected int girth;
        protected int height;
        
        public Shrub(final ITreeGenData tree) {
            super(tree);
        }
        
        public Set<BlockPos> generateTrunk(final World world, final Random rand, final TreeBlockTypeLog wood, final BlockPos startPos) {
            WorldGenHelper.generateTreeTrunk(world, rand, (ITreeBlockType)wood, startPos, this.height, this.girth, 0, 0.0f, (EnumFacing)null, 0.0f);
            return Collections.emptySet();
        }
        
        protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
            float leafSpawn = (float)this.height;
            final double n = 0.0;
            final float n2 = leafSpawn;
            leafSpawn = n2 - 1.0f;
            WorldGenHelper.generateCylinderFromTreeStartPos(world, (ITreeBlockType)leaf, startPos.func_177963_a(n, (double)n2, 0.0), this.girth, (float)this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
            final double n3 = 0.0;
            final float n4 = leafSpawn;
            leafSpawn = n4 - 1.0f;
            WorldGenHelper.generateCylinderFromTreeStartPos(world, (ITreeBlockType)leaf, startPos.func_177963_a(n3, (double)n4, 0.0), this.girth, this.girth + 1.0f, 1, WorldGenHelper.EnumReplaceMode.SOFT);
            int i = 0;
            while (leafSpawn >= 0.0f) {
                final double n5 = 0.0;
                final float n6 = leafSpawn;
                leafSpawn = n6 - 1.0f;
                WorldGenHelper.generateCylinderFromTreeStartPos(world, (ITreeBlockType)leaf, startPos.func_177963_a(n5, (double)n6, 0.0), this.girth, this.girth + 2.0f + i, 1, WorldGenHelper.EnumReplaceMode.SOFT);
                ++i;
            }
        }
        
        protected void generateExtras(final World world, final Random rand, final BlockPos startPos) {
        }
        
        @Nullable
        public BlockPos getValidGrowthPos(final World world, final BlockPos pos) {
            return this.tree.canGrow(world, pos, this.girth, this.height);
        }
        
        public final void preGenerate(final World world, final Random rand, final BlockPos startPos) {
            super.preGenerate(world, rand, startPos);
            this.height = this.determineHeight(world, rand, 1, 1);
            this.girth = this.tree.getGirth();
        }
        
        private int determineHeight(final World world, final Random rand, final int required, final int variation) {
            final ITreeModifier treeModifier = (ITreeModifier)TreeManager.treeRoot.getTreekeepingMode(world);
            final int baseHeight = required + rand.nextInt(variation);
            final int height = Math.round(baseHeight * this.tree.getHeightModifier() * treeModifier.getHeightModifier(this.tree.getGenome(), 1.0f));
            return (height < 1) ? 1 : Math.min(height, 10);
        }
    }
}
