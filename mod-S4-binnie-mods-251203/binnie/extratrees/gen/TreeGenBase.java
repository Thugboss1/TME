// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.gen;

import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.world.ITreeGenData;
import forestry.api.arboriculture.ITree;
import net.minecraft.world.gen.feature.WorldGenerator;

public class TreeGenBase extends WorldGenerator
{
    protected ITree tree;
    protected ITreeGenData treeGen;
    protected World world;
    protected Random rand;
    protected int startX;
    protected int startY;
    protected int startZ;
    protected int girth;
    protected int height;
    protected final int minHeight;
    protected final int maxHeight;
    protected final boolean spawnPods;
    protected final int minPodHeight;
    
    public TreeGenBase() {
        this.minHeight = 4;
        this.maxHeight = 80;
        this.spawnPods = false;
        this.minPodHeight = 3;
    }
    
    protected final int randBetween(final int a, final int b) {
        return a + this.rand.nextInt(b - a);
    }
    
    protected final float randBetween(final float a, final float b) {
        return a + this.rand.nextFloat() * (b - a);
    }
    
    public boolean func_180709_b(final World worldIn, final Random rand, final BlockPos position) {
        this.world = worldIn;
        this.startX = position.func_177958_n();
        this.startY = position.func_177956_o();
        this.startZ = position.func_177952_p();
        this.girth = this.tree.getGirth();
        this.height = (int)(this.randBetween(this.getHeight()[0], this.getHeight()[1]) * this.tree.getGenome().getHeight());
        if (this.tree.canGrow(this.world, position, this.girth, this.height) != null) {
            this.generate();
            return true;
        }
        return false;
    }
    
    protected void generate() {
    }
    
    protected int[] getHeight() {
        return new int[] { 5, 2 };
    }
}
