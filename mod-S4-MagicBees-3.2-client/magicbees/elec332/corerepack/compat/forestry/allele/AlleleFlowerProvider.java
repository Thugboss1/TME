// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.elec332.corerepack.compat.forestry.allele;

import forestry.api.genetics.IFlowerAcceptableRule;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import forestry.api.apiculture.FlowerManager;
import forestry.api.genetics.IFlowerGrowthRule;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.api.genetics.IChromosomeType;
import net.minecraft.util.ResourceLocation;
import forestry.api.genetics.IFlowerProvider;
import forestry.api.genetics.IAlleleFlowers;

public class AlleleFlowerProvider extends AbstractAllele implements IAlleleFlowers
{
    private final IFlowerProvider flowerProvider;
    
    public AlleleFlowerProvider(final ResourceLocation rl, final IFlowerProvider flowerProvider) {
        super(rl, new IChromosomeType[] { (IChromosomeType)EnumBeeChromosome.FLOWER_PROVIDER });
        this.flowerProvider = flowerProvider;
    }
    
    public AlleleFlowerProvider(final String s, final IFlowerProvider flowerProvider) {
        super(s, new IChromosomeType[] { (IChromosomeType)EnumBeeChromosome.FLOWER_PROVIDER });
        this.flowerProvider = flowerProvider;
    }
    
    public AlleleFlowerProvider(final String uid, final String unlocalizedName, final IFlowerProvider flowerProvider) {
        super(uid, unlocalizedName, new IChromosomeType[] { (IChromosomeType)EnumBeeChromosome.FLOWER_PROVIDER });
        this.flowerProvider = flowerProvider;
    }
    
    public IFlowerProvider getProvider() {
        return this.flowerProvider;
    }
    
    public void registerGrowthRule(final IFlowerGrowthRule iFlowerGrowthRule) {
        FlowerManager.flowerRegistry.registerGrowthRule(iFlowerGrowthRule, new String[] { this.flowerProvider.getFlowerType() });
    }
    
    public void registerAcceptableFlower(final Block block) {
        FlowerManager.flowerRegistry.registerAcceptableFlower(block, new String[] { this.flowerProvider.getFlowerType() });
    }
    
    public void registerAcceptableFlower(final IBlockState iBlockState) {
        FlowerManager.flowerRegistry.registerAcceptableFlower(iBlockState, new String[] { this.flowerProvider.getFlowerType() });
    }
    
    public void registerAcceptableFlowerRule(final IFlowerAcceptableRule iFlowerAcceptableRule) {
        FlowerManager.flowerRegistry.registerAcceptableFlowerRule(iFlowerAcceptableRule, new String[] { this.flowerProvider.getFlowerType() });
    }
    
    public void registerPlantableFlower(final IBlockState iBlockState, final double v) {
        FlowerManager.flowerRegistry.registerPlantableFlower(iBlockState, v, new String[] { this.flowerProvider.getFlowerType() });
    }
}
