// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.gen;

import net.minecraft.util.math.BlockPos;
import java.util.List;
import forestry.arboriculture.worldgen.TreeBlockTypeLeaf;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.world.ITreeGenData;

public class WorldGenApple
{
    public static class OrchardApple extends BinnieWorldGenTree
    {
        public OrchardApple(final ITreeGenData tree) {
            super(tree, 3, 6);
        }
        
        @Override
        protected void generateLeaves() {
            int leafSpawn = this.height;
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 0.5f, 1, this.leaf, false);
            while (leafSpawn > 2) {
                this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 1.5f, 1, this.leaf, false);
            }
            this.generateCylinder(new Vector(0.0f, (float)leafSpawn, 0.0f), (float)(this.girth + 1), 1, this.leaf, false);
        }
    }
    
    public static class SweetCrabapple extends BinnieWorldGenTree
    {
        public SweetCrabapple(final ITreeGenData tree) {
            super(tree, 4, 4);
        }
        
        @Override
        protected void generateLeaves() {
            int leafSpawn = this.height;
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 0.5f, 1, this.leaf, false);
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 1.5f, 1, this.leaf, false);
            while (leafSpawn > 3) {
                this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), (float)(this.girth + 2), 1, this.leaf, false);
            }
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 2.5f, 1, this.leaf, false);
            this.generateCylinder(new Vector(0.0f, (float)leafSpawn, 0.0f), this.girth + 0.5f, 1, this.leaf, false);
        }
    }
    
    public static class FloweringCrabapple extends BinnieWorldGenTree
    {
        public FloweringCrabapple(final ITreeGenData tree) {
            super(tree, 3, 6);
        }
        
        @Override
        protected void generateLeaves() {
            int leafSpawn = this.height;
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 0.5f, 1, this.leaf, false);
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), (float)(this.girth + 2), 1, this.leaf, false);
            while (leafSpawn > 3) {
                this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), (float)(this.girth + 3), 1, this.leaf, false);
            }
            this.generateCylinder(new Vector(0.0f, (float)leafSpawn, 0.0f), (float)(this.girth + 1), 1, this.leaf, false);
        }
    }
    
    public static class PrairieCrabapple extends BinnieWorldGenTree
    {
        public PrairieCrabapple(final ITreeGenData tree) {
            super(tree, 4, 4);
        }
        
        protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
            int leafSpawn = this.height;
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 0.5f, 1, this.leaf, false);
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 1.5f, 1, this.leaf, false);
            while (leafSpawn > 3) {
                this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 1.85f, 1, this.leaf, false);
            }
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 1.85f, 1, this.leaf, false);
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 1.5f, 1, this.leaf, false);
        }
    }
}
