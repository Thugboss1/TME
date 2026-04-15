// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.genetics;

import binnie.core.resource.IBinnieTexture;
import binnie.core.gui.resource.textures.StandardTexture;
import binnie.core.texture.BinnieCoreTexture;
import binnie.core.api.gui.ITexture;
import binnie.core.gui.geometry.Point;
import java.util.HashMap;
import binnie.core.api.gui.IPoint;
import java.util.Map;
import binnie.core.api.genetics.IFieldKitPlugin;
import binnie.core.genetics.ForestryAllele;
import java.util.TreeSet;
import forestry.api.genetics.IIndividual;
import forestry.api.arboriculture.EnumGermlingType;
import javax.annotation.Nullable;
import forestry.api.genetics.ISpeciesType;
import java.util.Set;
import forestry.api.genetics.IFruitFamily;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import java.util.Iterator;
import java.util.Collection;
import forestry.api.arboriculture.IFruitProvider;
import net.minecraft.item.ItemStack;
import binnie.core.util.I18N;
import forestry.api.arboriculture.IAlleleFruit;
import forestry.api.genetics.IAlleleInteger;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;
import forestry.api.arboriculture.IArboristTracker;
import forestry.api.genetics.IBreedingTracker;
import forestry.api.arboriculture.TreeManager;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.arboriculture.ITreeMutation;
import forestry.api.arboriculture.ITreeGenome;
import forestry.api.genetics.IAlleleSpecies;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.genetics.IMutation;
import binnie.core.AbstractMod;
import binnie.genetics.Genetics;
import binnie.core.Binnie;
import binnie.core.util.UniqueItemStackSet;
import binnie.genetics.api.ITreeBreedingSystem;
import binnie.core.genetics.BreedingSystem;

public class TreeBreedingSystem extends BreedingSystem implements ITreeBreedingSystem
{
    private final UniqueItemStackSet allFruits;
    private final UniqueItemStackSet allWoods;
    private final UniqueItemStackSet discoveredPlanks;
    private final UniqueItemStackSet discoveredFruits;
    private final UniqueItemStackSet discoveredWoods;
    
    public TreeBreedingSystem() {
        this.allFruits = new UniqueItemStackSet();
        this.allWoods = new UniqueItemStackSet();
        this.discoveredFruits = new UniqueItemStackSet();
        this.discoveredWoods = new UniqueItemStackSet();
        this.discoveredPlanks = new UniqueItemStackSet();
        this.iconUndiscovered = Binnie.RESOURCE.getItemSprite(Genetics.instance, "icon/undiscovered_tree");
        this.iconDiscovered = Binnie.RESOURCE.getItemSprite(Genetics.instance, "icon/discovered_tree");
    }
    
    @Override
    public float getChance(final IMutation mutation, final EntityPlayer player, final IAlleleSpecies firstSpecies, final IAlleleSpecies secondSpecies) {
        final ISpeciesRoot speciesRoot = this.getSpeciesRoot();
        final ITreeGenome genome0 = (ITreeGenome)speciesRoot.templateAsGenome(speciesRoot.getTemplate(firstSpecies));
        final ITreeGenome genome2 = (ITreeGenome)speciesRoot.templateAsGenome(speciesRoot.getTemplate(secondSpecies));
        return ((ITreeMutation)mutation).getChance(player.field_70170_p, player.func_180425_c(), (IAlleleTreeSpecies)firstSpecies, (IAlleleTreeSpecies)secondSpecies, genome0, genome2);
    }
    
    @Override
    public ISpeciesRoot getSpeciesRoot() {
        return (ISpeciesRoot)TreeManager.treeRoot;
    }
    
    @Override
    public int getColour() {
        return 53006;
    }
    
    @Override
    public Class<? extends IBreedingTracker> getTrackerClass() {
        return (Class<? extends IBreedingTracker>)IArboristTracker.class;
    }
    
    @Override
    public String getAlleleName(final IChromosomeType chromosome, final IAllele allele) {
        if (chromosome == EnumTreeChromosome.GIRTH) {
            final IAlleleInteger alleleInteger = (IAlleleInteger)allele;
            return alleleInteger.getValue() + "x" + alleleInteger.getValue();
        }
        if (chromosome == EnumTreeChromosome.FRUITS && allele.getUID().contains(".")) {
            final IFruitProvider provider = ((IAlleleFruit)allele).getProvider();
            return provider.getProducts().isEmpty() ? I18N.localise("binniecore.allele.none") : provider.getProducts().keySet().iterator().next().func_82833_r();
        }
        return super.getAlleleName(chromosome, allele);
    }
    
    @Override
    public void onSyncBreedingTracker(final IBreedingTracker tracker) {
        this.discoveredFruits.clear();
        this.discoveredWoods.clear();
        for (final IAlleleSpecies species : this.getDiscoveredSpecies(tracker)) {
            final IAlleleTreeSpecies tSpecies = (IAlleleTreeSpecies)species;
            final ITreeGenome genome = (ITreeGenome)this.getSpeciesRoot().templateAsGenome(this.getSpeciesRoot().getTemplate((IAlleleSpecies)tSpecies));
            final IAlleleTreeSpecies treeSpecies = genome.getPrimary();
            final ItemStack wood = treeSpecies.getWoodProvider().getWoodStack();
            if (!wood.func_190926_b()) {
                this.discoveredWoods.add(wood);
            }
            this.discoveredFruits.addAll(genome.getFruitProvider().getProducts().keySet());
        }
    }
    
    @Override
    public final void calculateArrays() {
        super.calculateArrays();
        for (final IAlleleSpecies species : this.allActiveSpecies) {
            final IAlleleTreeSpecies tSpecies = (IAlleleTreeSpecies)species;
            final ITreeGenome genome = (ITreeGenome)this.getSpeciesRoot().templateAsGenome(this.getSpeciesRoot().getTemplate((IAlleleSpecies)tSpecies));
            final IAlleleTreeSpecies treeSpecies = genome.getPrimary();
            final ItemStack wood = treeSpecies.getWoodProvider().getWoodStack();
            if (!wood.func_190926_b()) {
                this.allWoods.add(wood);
            }
            this.allFruits.addAll(genome.getFruitProvider().getProducts().keySet());
        }
    }
    
    @Override
    public Collection<IAlleleSpecies> getTreesThatBearFruit(final ItemStack fruit, final boolean master, final World world, final GameProfile player) {
        final Collection<IAlleleSpecies> set = master ? this.getAllSpecies() : this.getDiscoveredSpecies(world, player);
        final List<IAlleleSpecies> found = new ArrayList<IAlleleSpecies>();
        for (final IAlleleSpecies species : set) {
            final IAlleleTreeSpecies tSpecies = (IAlleleTreeSpecies)species;
            final ITreeGenome genome = (ITreeGenome)this.getSpeciesRoot().templateAsGenome(this.getSpeciesRoot().getTemplate((IAlleleSpecies)tSpecies));
            for (final ItemStack fruit2 : genome.getFruitProvider().getProducts().keySet()) {
                if (fruit2.func_77969_a(fruit)) {
                    found.add(species);
                }
            }
        }
        return found;
    }
    
    @Override
    public Collection<IAlleleSpecies> getTreesThatCanBearFruit(final ItemStack fruit, final boolean master, final World world, final GameProfile player) {
        final Collection<IAlleleSpecies> set = master ? this.getAllSpecies() : this.getDiscoveredSpecies(world, player);
        final List<IAlleleSpecies> found = new ArrayList<IAlleleSpecies>();
        final Set<IFruitFamily> providers = new HashSet<IFruitFamily>();
        for (final IAlleleSpecies species : set) {
            final IAlleleTreeSpecies tSpecies = (IAlleleTreeSpecies)species;
            final ITreeGenome genome = (ITreeGenome)this.getSpeciesRoot().templateAsGenome(this.getSpeciesRoot().getTemplate((IAlleleSpecies)tSpecies));
            for (final ItemStack fruit2 : genome.getFruitProvider().getProducts().keySet()) {
                if (fruit2.func_77969_a(fruit)) {
                    providers.add(genome.getFruitProvider().getFamily());
                }
            }
        }
        for (final IAlleleSpecies species : set) {
            final IAlleleTreeSpecies tSpecies = (IAlleleTreeSpecies)species;
            for (final IFruitFamily family : providers) {
                if (tSpecies.getSuitableFruit().contains(family)) {
                    found.add(species);
                    break;
                }
            }
        }
        return found;
    }
    
    @Override
    public Collection<IAlleleSpecies> getTreesThatHaveWood(final ItemStack wood, final boolean master, final World world, final GameProfile player) {
        final Collection<IAlleleSpecies> set = master ? this.getAllSpecies() : this.getDiscoveredSpecies(world, player);
        final List<IAlleleSpecies> found = new ArrayList<IAlleleSpecies>();
        for (final IAlleleSpecies species : set) {
            final IAlleleTreeSpecies tSpecies = (IAlleleTreeSpecies)species;
            final ITreeGenome genome = TreeManager.treeRoot.templateAsGenome(TreeManager.treeRoot.getTemplate((IAlleleSpecies)tSpecies));
            final IAlleleTreeSpecies treeSpecies = genome.getPrimary();
            final ItemStack woodStack = treeSpecies.getWoodProvider().getWoodStack();
            if (woodStack.func_77969_a(wood)) {
                found.add(species);
            }
        }
        return found;
    }
    
    @Override
    public boolean isDNAManipulable(final ItemStack member) {
        final ISpeciesType type = this.getSpeciesRoot().getType(member);
        return this.isDNAManipulable(type);
    }
    
    @Override
    public boolean isDNAManipulable(@Nullable final ISpeciesType type) {
        return type == EnumGermlingType.POLLEN;
    }
    
    @Nullable
    @Override
    public IIndividual getConversion(final ItemStack stack) {
        return (IIndividual)TreeManager.treeRoot.getMember(stack);
    }
    
    @Override
    public ISpeciesType[] getActiveTypes() {
        return new ISpeciesType[] { (ISpeciesType)EnumGermlingType.SAPLING, (ISpeciesType)EnumGermlingType.POLLEN };
    }
    
    @Override
    public void addExtraAlleles(final IChromosomeType chromosome, final TreeSet<IAllele> alleles) {
        switch ((EnumTreeChromosome)chromosome) {
            case FERTILITY: {
                for (final ForestryAllele.Saplings a : ForestryAllele.Saplings.values()) {
                    alleles.add(a.getAllele());
                }
                break;
            }
            case GIRTH: {
                for (final ForestryAllele.Int a2 : ForestryAllele.Int.values()) {
                    alleles.add(a2.getAllele());
                }
                break;
            }
            case HEIGHT: {
                for (final ForestryAllele.TreeHeight a3 : ForestryAllele.TreeHeight.values()) {
                    alleles.add(a3.getAllele());
                }
                break;
            }
            case MATURATION: {
                for (final ForestryAllele.Maturation a4 : ForestryAllele.Maturation.values()) {
                    alleles.add(a4.getAllele());
                }
                break;
            }
            case SAPPINESS: {
                for (final ForestryAllele.Sappiness a5 : ForestryAllele.Sappiness.values()) {
                    alleles.add(a5.getAllele());
                }
                break;
            }
            case YIELD: {
                for (final ForestryAllele.Yield a6 : ForestryAllele.Yield.values()) {
                    alleles.add(a6.getAllele());
                }
                break;
            }
            case FIREPROOF: {
                for (final ForestryAllele.Bool a7 : ForestryAllele.Bool.values()) {
                    alleles.add(a7.getAllele());
                }
                break;
            }
        }
    }
    
    @Override
    public IFieldKitPlugin getFieldKitPlugin() {
        return new FieldKitPlugin();
    }
    
    @Override
    public Set<ItemStack> getAllFruits() {
        return this.allFruits;
    }
    
    @Override
    public Set<ItemStack> getAllWoods() {
        return this.allWoods;
    }
    
    private static class FieldKitPlugin implements IFieldKitPlugin
    {
        @Override
        public Map<IChromosomeType, IPoint> getChromosomePickerPositions() {
            final Map<IChromosomeType, IPoint> positions = new HashMap<IChromosomeType, IPoint>();
            positions.put((IChromosomeType)EnumTreeChromosome.SPECIES, new Point(48, 48));
            positions.put((IChromosomeType)EnumTreeChromosome.HEIGHT, new Point(43, 84));
            positions.put((IChromosomeType)EnumTreeChromosome.FERTILITY, new Point(25, 63));
            positions.put((IChromosomeType)EnumTreeChromosome.FRUITS, new Point(72, 57));
            positions.put((IChromosomeType)EnumTreeChromosome.YIELD, new Point(21, 43));
            positions.put((IChromosomeType)EnumTreeChromosome.SAPPINESS, new Point(15, 17));
            positions.put((IChromosomeType)EnumTreeChromosome.EFFECT, new Point(67, 15));
            positions.put((IChromosomeType)EnumTreeChromosome.MATURATION, new Point(70, 34));
            positions.put((IChromosomeType)EnumTreeChromosome.GIRTH, new Point(45, 67));
            positions.put((IChromosomeType)EnumTreeChromosome.FIREPROOF, new Point(5, 70));
            return positions;
        }
        
        @Override
        public ITexture getTypeTexture() {
            return new StandardTexture(96, 0, 96, 96, BinnieCoreTexture.GUI_BREEDING);
        }
    }
}
