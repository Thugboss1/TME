// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.tiles;

import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.IIndividual;
import forestry.core.worldgen.WorldGenBase;
import net.minecraft.world.gen.feature.WorldGenerator;
import forestry.arboriculture.worldgen.WorldGenArboriculture;
import forestry.api.arboriculture.ITreekeepingMode;
import forestry.api.arboriculture.TreeManager;
import forestry.api.arboriculture.ITree;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;

public class TileSapling extends TileTreeContainer
{
    private int timesTicked;
    
    public TileSapling() {
        this.timesTicked = 0;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.timesTicked = nbttagcompound.func_74762_e("TT");
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        nbttagcompound.func_74768_a("TT", this.timesTicked);
        return nbttagcompound;
    }
    
    @Override
    public void onBlockTick(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        ++this.timesTicked;
        this.tryGrow(rand, false);
    }
    
    private static int getRequiredMaturity(final World world, final ITree tree) {
        final ITreekeepingMode treekeepingMode = TreeManager.treeRoot.getTreekeepingMode(world);
        final float maturationModifier = treekeepingMode.getMaturationModifier(tree.getGenome(), 1.0f);
        return Math.round(tree.getRequiredMaturity() * maturationModifier);
    }
    
    public boolean canAcceptBoneMeal(final Random rand) {
        final ITree tree = this.getTree();
        if (tree == null) {
            return false;
        }
        final int maturity = getRequiredMaturity(this.field_145850_b, tree);
        if (this.timesTicked < maturity) {
            return true;
        }
        final WorldGenerator generator = tree.getTreeGenerator(this.field_145850_b, this.func_174877_v(), true);
        if (generator instanceof WorldGenArboriculture) {
            final WorldGenArboriculture arboricultureGenerator = (WorldGenArboriculture)generator;
            arboricultureGenerator.preGenerate(this.field_145850_b, rand, this.func_174877_v());
            return arboricultureGenerator.getValidGrowthPos(this.field_145850_b, this.func_174877_v()) != null;
        }
        return true;
    }
    
    public void tryGrow(final Random random, final boolean bonemealed) {
        final ITree tree = this.getTree();
        if (tree == null) {
            return;
        }
        final int maturity = getRequiredMaturity(this.field_145850_b, tree);
        if (this.timesTicked < maturity) {
            if (bonemealed) {
                this.timesTicked = maturity;
            }
            return;
        }
        final WorldGenerator generator = tree.getTreeGenerator(this.field_145850_b, this.func_174877_v(), bonemealed);
        boolean generated;
        if (generator instanceof WorldGenBase) {
            generated = ((WorldGenBase)generator).generate(this.field_145850_b, random, this.func_174877_v(), false);
        }
        else {
            generated = generator.func_180709_b(this.field_145850_b, random, this.func_174877_v());
        }
        if (generated) {
            final IBreedingTracker breedingTracker = TreeManager.treeRoot.getBreedingTracker(this.field_145850_b, this.getOwnerHandler().getOwner());
            breedingTracker.registerBirth(tree);
        }
    }
}
