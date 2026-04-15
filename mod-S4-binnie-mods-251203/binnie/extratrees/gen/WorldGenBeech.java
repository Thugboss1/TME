// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.gen;

import forestry.api.world.ITreeGenData;

public class WorldGenBeech
{
    public static class CommonBeech extends BinnieWorldGenTree
    {
        public CommonBeech(final ITreeGenData tree) {
            super(tree, 5, 3);
        }
        
        @Override
        protected void generateLeaves() {
            float leafSpawn = (float)(this.height + 1);
            final float bottom = (float)WorldGenUtils.randBetween(this.rand, 2, 3);
            final float f = 0.0f;
            final float h = leafSpawn;
            leafSpawn = h - 1.0f;
            this.generateCylinder(new Vector(f, h, 0.0f), (float)this.girth, 1, this.leaf, false);
            final float f2 = 0.0f;
            final float h2 = leafSpawn;
            leafSpawn = h2 - 1.0f;
            this.generateCylinder(new Vector(f2, h2, 0.0f), this.girth + 1.5f, 1, this.leaf, false);
            while (leafSpawn > bottom) {
                final float f3 = 0.0f;
                final float h3 = leafSpawn;
                leafSpawn = h3 - 1.0f;
                this.generateCylinder(new Vector(f3, h3, 0.0f), this.girth + 2.5f, 1, this.leaf, false);
                final float f4 = 0.0f;
                final float h4 = leafSpawn;
                leafSpawn = h4 - 1.0f;
                this.generateCylinder(new Vector(f4, h4, 0.0f), this.girth + 1.85f, 1, this.leaf, false);
            }
            final float f5 = 0.0f;
            final float h5 = leafSpawn;
            leafSpawn = h5 - 1.0f;
            this.generateCylinder(new Vector(f5, h5, 0.0f), this.girth + 1.5f, 1, this.leaf, false);
        }
    }
    
    public static class CopperBeech extends CommonBeech
    {
        public CopperBeech(final ITreeGenData tree) {
            super(tree);
        }
    }
}
