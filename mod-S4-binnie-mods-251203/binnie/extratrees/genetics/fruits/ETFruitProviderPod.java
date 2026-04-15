// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics.fruits;

import java.util.Iterator;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import forestry.api.arboriculture.TreeManager;
import forestry.api.genetics.IChromosomeType;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.arboriculture.IAlleleFruit;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.arboriculture.ITreeGenome;
import forestry.api.genetics.IFruitFamily;
import javax.annotation.Nullable;

public class ETFruitProviderPod extends ETFruitProviderNone
{
    @Nullable
    private final FruitPod pod;
    
    public ETFruitProviderPod(final String name, final IFruitFamily family, final FruitPod pod) {
        super(name, family);
        this.pod = pod;
    }
    
    @Override
    public boolean trySpawnFruitBlock(final ITreeGenome genome, final World world, final Random rand, final BlockPos pos) {
        if (rand.nextFloat() > genome.getSappiness()) {
            return false;
        }
        final IAlleleFruit activeAllele = (IAlleleFruit)genome.getActiveAllele((IChromosomeType)EnumTreeChromosome.FRUITS);
        return TreeManager.treeRoot.setFruitBlock(world, genome, activeAllele, genome.getYield(), pos);
    }
    
    @Override
    public NonNullList<ItemStack> getFruits(final ITreeGenome genome, final World world, final BlockPos pos, final int ripeningTime) {
        final NonNullList<ItemStack> products = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        if (this.pod != null && ripeningTime >= 2) {
            for (final Map.Entry<ItemStack, Float> product : this.products.entrySet()) {
                final ItemStack single = product.getKey().func_77946_l();
                single.func_190920_e(1);
                for (int i = 0; i < product.getKey().func_190916_E(); ++i) {
                    if (world.field_73012_v.nextFloat() <= product.getValue()) {
                        products.add((Object)single.func_77946_l());
                    }
                }
            }
        }
        return products;
    }
    
    @Override
    public boolean requiresFruitBlocks() {
        return true;
    }
    
    @Nullable
    @Override
    public String getModelName() {
        if (this.pod != null) {
            return this.pod.getModelName();
        }
        return null;
    }
}
