// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.gen;

import forestry.api.world.ITreeGenData;
import forestry.api.arboriculture.ITree;

public class WorldGenSpruce
{
    public static class GiantSpruce extends BinnieWorldGenTree
    {
        public GiantSpruce(final ITree tree) {
            super((ITreeGenData)tree, 15, 4);
        }
        
        @Override
        protected void generateLeaves() {
            float leafSpawn = (float)(this.height + 3);
            final float bottom = (float)this.randBetween(3, 4);
            final float width = this.height / this.randBetween(2.5f, 3.0f);
            final float coneHeight = leafSpawn - bottom;
            while (leafSpawn > bottom) {
                float radius = 1.0f - (leafSpawn - bottom) / coneHeight;
                radius = 0.15f + 0.85f * radius;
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
    
    public static class AlpineSpruce extends BinnieWorldGenTree
    {
        public AlpineSpruce(final ITree tree) {
            super((ITreeGenData)tree, 5, 3);
        }
        
        @Override
        protected void generateLeaves() {
            float leafSpawn = (float)(this.height + 5);
            final float bottom = (float)this.randBetween(2, 3);
            final float width = this.height / this.randBetween(2.0f, 2.5f);
            final float coneHeight = leafSpawn - bottom;
            leafSpawn -= 2.0f;
            while (leafSpawn > bottom) {
                float radius = 1.0f - (leafSpawn - bottom) / coneHeight;
                radius *= radius;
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
    
    public static class WhiteSpruce extends BinnieWorldGenTree
    {
        public WhiteSpruce(final ITree tree) {
            super((ITreeGenData)tree, 6, 2);
        }
        
        @Override
        protected void generateLeaves() {
            float leafSpawn = (float)(this.height + 2);
            final float bottom = (float)this.randBetween(2, 3);
            final float width = this.height / this.randBetween(2.2f, 2.5f);
            final float coneHeight = leafSpawn - bottom;
            while (leafSpawn > bottom) {
                float radius = 1.0f - (leafSpawn - bottom) / coneHeight;
                radius = (float)Math.sqrt(radius);
                radius *= width;
                final float f = 0.0f;
                final float h = leafSpawn;
                leafSpawn = h - 1.0f;
                this.generateCylinder(new Vector(f, h, 0.0f), radius, 1, this.leaf, false);
            }
            this.generateCylinder(new Vector(0.0f, leafSpawn, 0.0f), 0.7f * width, 1, this.leaf, false);
        }
    }
    
    public static class BlackSpruce extends BinnieWorldGenTree
    {
        public BlackSpruce(final ITree tree) {
            super((ITreeGenData)tree, 6, 2);
        }
        
        @Override
        protected void generateLeaves() {
            float leafSpawn = (float)(this.height + 2);
            final float bottom = (float)this.randBetween(2, 3);
            final float width = this.height / this.randBetween(2.2f, 2.5f);
            final float coneHeight = leafSpawn - bottom;
            while (leafSpawn > bottom) {
                float radius = 1.0f - (leafSpawn - bottom) / coneHeight;
                radius = (float)Math.sqrt(radius);
                radius *= width;
                final float f = 0.0f;
                final float h = leafSpawn;
                leafSpawn = h - 1.0f;
                this.generateCylinder(new Vector(f, h, 0.0f), radius, 1, this.leaf, false);
            }
            this.generateCylinder(new Vector(0.0f, leafSpawn, 0.0f), 0.7f * width, 1, this.leaf, false);
        }
    }
}
