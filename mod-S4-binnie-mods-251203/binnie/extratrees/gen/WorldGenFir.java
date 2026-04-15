// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.gen;

import forestry.api.world.ITreeGenData;

public class WorldGenFir
{
    public static class DouglasFir extends BinnieWorldGenTree
    {
        public DouglasFir(final ITreeGenData tree) {
            super(tree, 7, 3);
        }
        
        @Override
        protected void generateLeaves() {
            int leafSpawn = this.height + 1;
            final int patchyBottom = (int)(this.height / 2.5f);
            final int bottom = 3 + this.rand.nextInt(2);
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), (float)this.girth, 1, this.leaf, false);
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), (float)(this.girth + 2), 1, this.leaf, false);
            while (leafSpawn > patchyBottom) {
                if (this.rand.nextFloat() < 0.45f) {
                    this.generateCylinder(new Vector((float)((this.girth - 1) * (this.rand.nextBoolean() ? -1 : 1)), (float)leafSpawn, (float)((this.girth - 1) * (this.rand.nextBoolean() ? -1 : 1))), this.girth + 0.75f, 1, this.leaf, false);
                }
                this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 2.9f, 1, this.leaf, false);
            }
            while (leafSpawn > bottom) {
                this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 2.3f - this.rand.nextInt(2), 1, this.leaf, false);
            }
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), (float)(this.girth + 1), 1, this.leaf, false);
            this.generateCylinder(new Vector(0.0f, (float)leafSpawn, 0.0f), this.girth - 0.2f, 1, this.leaf, false);
        }
    }
    
    public static class SilverFir extends BinnieWorldGenTree
    {
        public SilverFir(final ITreeGenData tree) {
            super(tree, 7, 3);
        }
        
        @Override
        protected void generateLeaves() {
            float leafSpawn = (float)(this.height + 2);
            final float bottom = (float)this.randBetween(2, 3);
            float width = this.height / this.randBetween(2.5f, 3.0f);
            if (width > 7.0f) {
                width = 7.0f;
            }
            final float coneHeight = leafSpawn - bottom;
            while (leafSpawn > bottom) {
                float radius = 1.0f - (leafSpawn - bottom) / coneHeight;
                radius *= width;
                final float f = 0.0f;
                final float h = leafSpawn;
                leafSpawn = h - 1.0f;
                this.generateCylinder(new Vector(f, h, 0.0f), radius, 1, this.leaf, false);
            }
            final float f2 = 0.0f;
            final float h2 = leafSpawn;
            leafSpawn = h2 - 1.0f;
            this.generateCylinder(new Vector(f2, h2, 0.0f), 0.7f * width, 1, this.leaf, false);
            this.generateCylinder(new Vector(0.0f, leafSpawn, 0.0f), 0.4f * width, 1, this.leaf, false);
        }
    }
    
    public static class BalsamFir extends BinnieWorldGenTree
    {
        public BalsamFir(final ITreeGenData tree) {
            super(tree, 6, 2);
        }
        
        @Override
        protected void generateLeaves() {
            float leafSpawn = (float)(this.height + 2);
            final float bottom = 1.0f;
            float width = this.height / this.randBetween(2.0f, 2.5f);
            if (width > 7.0f) {
                width = 7.0f;
            }
            final float coneHeight = leafSpawn - 1.0f;
            while (leafSpawn > 1.0f) {
                float radius = 1.0f - (leafSpawn - 1.0f) / coneHeight;
                radius *= width;
                final float f = 0.0f;
                final float h = leafSpawn;
                leafSpawn = h - 1.0f;
                this.generateCylinder(new Vector(f, h, 0.0f), radius, 1, this.leaf, false);
            }
            final float f2 = 0.0f;
            final float h2 = leafSpawn;
            leafSpawn = h2 - 1.0f;
            this.generateCylinder(new Vector(f2, h2, 0.0f), 0.7f * width, 1, this.leaf, false);
            this.generateCylinder(new Vector(0.0f, leafSpawn, 0.0f), 0.4f * width, 1, this.leaf, false);
        }
    }
}
