// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.gen;

import forestry.api.world.ITreeGenData;

public class WorldGenEucalyptus
{
    public static class SwampGum extends BinnieWorldGenTree
    {
        public SwampGum(final ITreeGenData tree) {
            super(tree, 14, 3);
        }
        
        @Override
        protected void generateLeaves() {
            int leafSpawn = this.height + 2;
            final int weakerBottom = (int)(this.height * (0.5 + this.rand.nextFloat() * 0.3f));
            final int bottom = (int)(this.height * (0.45 + this.rand.nextFloat() * 0.2f));
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 0.75f, 1, this.leaf, false);
            this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 1.75f, 1, this.leaf, false);
            while (leafSpawn > weakerBottom) {
                this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 1.0f + 1.75f * this.rand.nextFloat(), 1, this.leaf, false);
            }
            while (leafSpawn > bottom) {
                this.generateCylinder(new Vector(0.0f, (float)(leafSpawn--), 0.0f), this.girth + 0.75f + 1.25f * this.rand.nextFloat(), 1, this.leaf, false);
            }
            for (int i = 0; i < 7; ++i) {
                if (this.rand.nextFloat() > 0.45) {
                    --leafSpawn;
                }
                else {
                    this.generateSphere(new Vector((float)(this.rand.nextInt(this.girth) * (this.rand.nextBoolean() ? -1 : 1)), (float)(leafSpawn--), (float)(this.rand.nextInt(this.girth) * (this.rand.nextBoolean() ? -1 : 1))), 1, this.leaf, false);
                }
            }
        }
    }
    
    public static class RoseGum extends BinnieWorldGenTree
    {
        public RoseGum(final ITreeGenData tree) {
            super(tree, 9, 3);
        }
        
        @Override
        protected void generateLeaves() {
            final int offset = (this.girth - 1) / 2;
            for (int x = 0; x < this.girth; ++x) {
                for (int y = 0; y < this.girth; ++y) {
                    for (int i = 0; i < 2; ++i) {}
                }
            }
            float leafSpawn = (float)(this.height + 2);
            final float bottom = this.randBetween(0.4f, 0.5f) * this.height;
            float width = this.height * this.randBetween(0.05f, 0.1f);
            if (width < 1.5f) {
                width = 1.5f;
            }
            this.bushiness = 0.5f;
            final float f = 0.0f;
            final float h = leafSpawn;
            leafSpawn = h - 1.0f;
            this.generateCylinder(new Vector(f, h, 0.0f), 0.4f * width, 1, this.leaf, false);
            final float f2 = 0.0f;
            final float h2 = leafSpawn;
            leafSpawn = h2 - 1.0f;
            this.generateCylinder(new Vector(f2, h2, 0.0f), 0.7f * width, 1, this.leaf, false);
            this.bushiness = 0.1f;
            while (leafSpawn > bottom) {
                final float f3 = 0.0f;
                final float h3 = leafSpawn;
                leafSpawn = h3 - 1.0f;
                this.generateCylinder(new Vector(f3, h3, 0.0f), this.randBetween(0.9f, 1.1f) * width, 1, this.leaf, false);
            }
        }
    }
    
    public static class RainbowGum extends BinnieWorldGenTree
    {
        public RainbowGum(final ITreeGenData tree) {
            super(tree, 7, 3);
        }
        
        @Override
        protected void generateLeaves() {
            float leafSpawn = (float)(this.height + 2);
            final float bottom = this.randBetween(0.5f, 0.6f) * this.height;
            float width = this.height * this.randBetween(0.15f, 0.2f);
            if (width < 1.5f) {
                width = 1.5f;
            }
            final float f = 0.0f;
            final float h = leafSpawn;
            leafSpawn = h - 1.0f;
            this.generateCylinder(new Vector(f, h, 0.0f), 0.4f * width, 1, this.leaf, false);
            final float f2 = 0.0f;
            final float h2 = leafSpawn;
            leafSpawn = h2 - 1.0f;
            this.generateCylinder(new Vector(f2, h2, 0.0f), 0.7f * width, 1, this.leaf, false);
            while (leafSpawn > bottom) {
                final float f3 = 0.0f;
                final float h3 = leafSpawn;
                leafSpawn = h3 - 1.0f;
                this.generateCylinder(new Vector(f3, h3, 0.0f), width, 1, this.leaf, false);
                final float f4 = 0.0f;
                final float h4 = leafSpawn;
                leafSpawn = h4 - 1.0f;
                this.generateCylinder(new Vector(f4, h4, 0.0f), width - 0.5f, 1, this.leaf, false);
            }
        }
    }
}
