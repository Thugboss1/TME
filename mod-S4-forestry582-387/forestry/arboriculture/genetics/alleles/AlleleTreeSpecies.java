// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics.alleles;

import forestry.api.genetics.IAlleleProperty;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IAlleleSpecies;
import java.util.Map;
import java.util.Collection;
import java.util.Iterator;
import forestry.api.arboriculture.IFruitProvider;
import net.minecraft.item.ItemStack;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.arboriculture.TreeManager;
import forestry.api.arboriculture.ITreeRoot;
import forestry.api.genetics.IAllele;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.AlleleManager;
import forestry.arboriculture.genetics.LeafProvider;
import forestry.arboriculture.genetics.ClimateGrowthProvider;
import java.util.ArrayList;
import javax.annotation.Nullable;
import forestry.api.genetics.IClassification;
import forestry.api.arboriculture.IGrowthProvider;
import forestry.api.arboriculture.ILeafProvider;
import net.minecraftforge.common.EnumPlantType;
import forestry.api.genetics.IFruitFamily;
import java.util.List;
import forestry.api.arboriculture.ILeafSpriteProvider;
import forestry.api.arboriculture.IGermlingModelProvider;
import forestry.api.arboriculture.IWoodProvider;
import forestry.api.arboriculture.ITreeGenerator;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.arboriculture.IAlleleTreeSpeciesBuilder;
import forestry.core.genetics.alleles.AlleleSpecies;

public class AlleleTreeSpecies extends AlleleSpecies implements IAlleleTreeSpeciesBuilder, IAlleleTreeSpecies
{
    private final ITreeGenerator generator;
    private final IWoodProvider woodProvider;
    private final IGermlingModelProvider germlingModelProvider;
    private final ILeafSpriteProvider leafSpriteProvider;
    private final List<IFruitFamily> fruits;
    private EnumPlantType nativeType;
    private final ILeafProvider leafProvider;
    private IGrowthProvider growthProvider;
    private float rarity;
    
    public AlleleTreeSpecies(final String uid, final String unlocalizedName, final String authority, final String unlocalizedDescription, final boolean isDominant, final IClassification branch, final String binomial, final String modID, final ILeafSpriteProvider leafIconProvider, final IGermlingModelProvider germlingModelProvider, final IWoodProvider woodProvider, final ITreeGenerator generator, @Nullable final ILeafProvider leafProvider) {
        super(modID, uid, unlocalizedName, authority, unlocalizedDescription, isDominant, branch, binomial);
        this.fruits = new ArrayList<IFruitFamily>();
        this.nativeType = EnumPlantType.Plains;
        this.growthProvider = new ClimateGrowthProvider();
        this.rarity = 0.0f;
        this.generator = generator;
        this.germlingModelProvider = germlingModelProvider;
        this.woodProvider = woodProvider;
        this.leafSpriteProvider = leafIconProvider;
        if (leafProvider == null) {
            this.leafProvider = new LeafProvider();
        }
        else {
            this.leafProvider = leafProvider;
        }
    }
    
    @Override
    public IAlleleTreeSpecies build() {
        AlleleManager.alleleRegistry.registerAllele(this, EnumTreeChromosome.SPECIES);
        this.leafProvider.init(this);
        return this;
    }
    
    @Override
    public ITreeRoot getRoot() {
        return TreeManager.treeRoot;
    }
    
    @Override
    public AlleleTreeSpecies setPlantType(final EnumPlantType type) {
        this.nativeType = type;
        return this;
    }
    
    @Override
    public AlleleTreeSpecies addFruitFamily(final IFruitFamily family) {
        this.fruits.add(family);
        return this;
    }
    
    @Override
    public IAlleleTreeSpeciesBuilder setRarity(final float rarity) {
        this.rarity = rarity;
        return this;
    }
    
    @Override
    public float getRarity() {
        return this.rarity;
    }
    
    @Override
    public IAlleleTreeSpeciesBuilder setGrowthProvider(final IGrowthProvider growthProvider) {
        this.growthProvider = growthProvider;
        return this;
    }
    
    @Override
    public IGrowthProvider getGrowthProvider() {
        return this.growthProvider;
    }
    
    @Override
    public EnumPlantType getPlantType() {
        return this.nativeType;
    }
    
    @Override
    public List<IFruitFamily> getSuitableFruit() {
        return this.fruits;
    }
    
    @Override
    public ITreeGenerator getGenerator() {
        return this.generator;
    }
    
    @Override
    public ILeafSpriteProvider getLeafSpriteProvider() {
        return this.leafSpriteProvider;
    }
    
    @Override
    public int getSpriteColour(final int renderPass) {
        return this.leafSpriteProvider.getColor(false);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ModelResourceLocation getGermlingModel(final EnumGermlingType type) {
        return this.germlingModelProvider.getModel(type);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public int getGermlingColour(final EnumGermlingType type, final int renderPass) {
        return this.germlingModelProvider.getSpriteColor(type, renderPass);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels(final Item item, final IModelManager manager, final EnumGermlingType type) {
        this.germlingModelProvider.registerModels(item, manager, type);
    }
    
    @Override
    public IWoodProvider getWoodProvider() {
        return this.woodProvider;
    }
    
    @Override
    public ILeafProvider getLeafProvider() {
        return this.leafProvider;
    }
    
    @Override
    public float getResearchSuitability(final ItemStack itemstack) {
        if (itemstack.func_190926_b()) {
            return 0.0f;
        }
        final List<IFruitFamily> suitableFruit = this.getSuitableFruit();
        for (final IFruitFamily fruitFamily : suitableFruit) {
            final Collection<IFruitProvider> fruitProviders = TreeManager.treeRoot.getFruitProvidersForFruitFamily(fruitFamily);
            for (final IFruitProvider fruitProvider : fruitProviders) {
                final Map<ItemStack, Float> products = fruitProvider.getProducts();
                for (final ItemStack stack : products.keySet()) {
                    if (stack.func_77969_a(itemstack)) {
                        return 1.0f;
                    }
                }
                final Map<ItemStack, Float> specialtyChances = fruitProvider.getSpecialty();
                for (final ItemStack stack2 : specialtyChances.keySet()) {
                    if (stack2.func_77969_a(itemstack)) {
                        return 1.0f;
                    }
                }
            }
        }
        return super.getResearchSuitability(itemstack);
    }
    
    @Override
    public int compareTo(final IAlleleTreeSpecies o) {
        return 0;
    }
}
