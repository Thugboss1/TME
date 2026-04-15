// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.gen;

import forestry.api.world.ITreeGenData;

public class WorldGenWalnut
{
    public static class BlackWalnut extends BinnieWorldGenTree
    {
        public BlackWalnut(final ITreeGenData tree) {
            super(tree, 9, 6);
        }
        
        @Override
        protected void generateLeaves() {
            int leafSpawn = this.height + 1;
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), (float)this.girth, 1, this.leaf, false);
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 1.6f, 1, this.leaf, false);
            while (leafSpawn > 3) {
                this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 1.8f, 1, this.leaf, false);
            }
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 0.7f, 1, this.leaf, false);
            this.generateCylinder(new Vector(0.0f, (float)leafSpawn, 0.0f), this.girth - 0.2f, 1, this.leaf, false);
        }
    }
    
    public static class Butternut extends BinnieWorldGenTree
    {
        public Butternut(final ITreeGenData tree) {
            super(tree, 6, 3);
        }
        
        @Override
        protected void generateLeaves() {
            int leafSpawn = this.height + 1;
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), (float)this.girth, 1, this.leaf, false);
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 0.9f, 1, this.leaf, false);
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 1.9f, 1, this.leaf, false);
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 2.9f, 1, this.leaf, false);
            while (leafSpawn > 3) {
                this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 2.9f, 1, this.leaf, false);
            }
            if (this.rand.nextBoolean()) {
                this.generateCylinder(new Vector(0.0f, (float)leafSpawn, 0.0f), this.girth + 1.9f, 1, this.leaf, false);
            }
        }
    }
}
