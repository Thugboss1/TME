// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture;

import java.util.Locale;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collections;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import forestry.api.arboriculture.TreeManager;
import forestry.api.genetics.IChromosomeType;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.arboriculture.IAlleleFruit;
import forestry.core.utils.BlockUtil;
import java.util.Random;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import forestry.api.arboriculture.ITreeGenome;
import java.util.HashMap;
import forestry.api.genetics.IFruitFamily;
import net.minecraft.item.ItemStack;
import java.util.Map;

public class FruitProviderPod extends FruitProviderNone
{
    private final EnumPodType type;
    private final Map<ItemStack, Float> drops;
    
    public FruitProviderPod(final String unlocalizedDescription, final IFruitFamily family, final EnumPodType type, final ItemStack... dropOnMature) {
        super(unlocalizedDescription, family);
        this.type = type;
        this.drops = new HashMap<ItemStack, Float>();
        for (final ItemStack drop : dropOnMature) {
            this.drops.put(drop, 1.0f);
        }
    }
    
    @Override
    public boolean requiresFruitBlocks() {
        return true;
    }
    
    @Override
    public NonNullList<ItemStack> getFruits(@Nullable final ITreeGenome genome, final World world, final BlockPos pos, final int ripeningTime) {
        if (this.drops.isEmpty()) {
            return (NonNullList<ItemStack>)NonNullList.func_191196_a();
        }
        if (ripeningTime >= 2) {
            final NonNullList<ItemStack> products = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            for (final ItemStack aDrop : this.drops.keySet()) {
                products.add((Object)aDrop.func_77946_l());
            }
            return products;
        }
        return (NonNullList<ItemStack>)NonNullList.func_191196_a();
    }
    
    @Override
    public boolean trySpawnFruitBlock(final ITreeGenome genome, final World world, final Random rand, final BlockPos pos) {
        if (rand.nextFloat() > this.getFruitChance(genome, world, pos)) {
            return false;
        }
        if (this.type == EnumPodType.COCOA) {
            return BlockUtil.tryPlantCocoaPod(world, pos);
        }
        final IAlleleFruit activeAllele = (IAlleleFruit)genome.getActiveAllele(EnumTreeChromosome.FRUITS);
        return TreeManager.treeRoot.setFruitBlock(world, genome, activeAllele, genome.getYield(), pos);
    }
    
    @Override
    public ResourceLocation getSprite(final ITreeGenome genome, final IBlockAccess world, final BlockPos pos, final int ripeningTime) {
        return null;
    }
    
    @Override
    public ResourceLocation getDecorativeSprite() {
        return null;
    }
    
    @Override
    public Map<ItemStack, Float> getProducts() {
        return Collections.unmodifiableMap((Map<? extends ItemStack, ? extends Float>)this.drops);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerSprites() {
    }
    
    @Override
    public String getModelName() {
        return this.type.getModelName();
    }
    
    public enum EnumPodType
    {
        COCOA, 
        DATES, 
        PAPAYA;
        
        public String getModelName() {
            return this.toString().toLowerCase(Locale.ENGLISH);
        }
    }
}
