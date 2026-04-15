// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.api.genetics.IGenome;
import forestry.api.genetics.IIndividual;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.Map;
import java.util.Iterator;
import forestry.api.arboriculture.IArboristTracker;
import forestry.core.config.Config;
import forestry.api.arboriculture.ITreeMutation;
import forestry.api.genetics.IMutation;
import forestry.api.genetics.IAlleleSpecies;
import forestry.core.genetics.Chromosome;
import forestry.api.genetics.IChromosome;
import forestry.api.arboriculture.TreeManager;
import java.util.ArrayList;
import forestry.api.genetics.IAllele;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.arboriculture.genetics.alleles.AlleleFruits;
import forestry.api.genetics.IAlleleBoolean;
import net.minecraft.util.text.TextFormatting;
import forestry.core.utils.Translator;
import java.util.List;
import forestry.api.genetics.IFruitFamily;
import java.util.Collection;
import forestry.api.arboriculture.IFruitProvider;
import java.util.Random;
import com.mojang.authlib.GameProfile;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import forestry.api.world.ITreeGenData;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.genetics.IChromosomeType;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.arboriculture.IAlleleLeafEffect;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.genetics.IEffectData;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import forestry.api.arboriculture.ITreeGenome;
import net.minecraftforge.common.IPlantable;
import forestry.api.arboriculture.ITree;
import forestry.core.genetics.Individual;

public class Tree extends Individual implements ITree, IPlantable
{
    private final ITreeGenome genome;
    @Nullable
    private ITreeGenome mate;
    
    public Tree(final ITreeGenome genome) {
        this.genome = genome;
    }
    
    public Tree(final NBTTagCompound nbttagcompound) {
        super(nbttagcompound);
        if (nbttagcompound.func_74764_b("Genome")) {
            this.genome = new TreeGenome(nbttagcompound.func_74775_l("Genome"));
            if (nbttagcompound.func_74764_b("Mate")) {
                this.mate = new TreeGenome(nbttagcompound.func_74775_l("Mate"));
            }
            return;
        }
        throw new IllegalArgumentException("Nbt has no Genome " + nbttagcompound);
    }
    
    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.writeToNBT(nbttagcompound);
        final NBTTagCompound nbtGenome = new NBTTagCompound();
        this.genome.writeToNBT(nbtGenome);
        nbttagcompound.func_74782_a("Genome", (NBTBase)nbtGenome);
        if (this.mate != null) {
            final NBTTagCompound nbtMate = new NBTTagCompound();
            this.mate.writeToNBT(nbtMate);
            nbttagcompound.func_74782_a("Mate", (NBTBase)nbtMate);
        }
        return nbttagcompound;
    }
    
    @Override
    public void mate(final ITree other) {
        this.mate = new TreeGenome(other.getGenome().getChromosomes());
    }
    
    @Override
    public IEffectData[] doEffect(final IEffectData[] storedData, final World world, final BlockPos pos) {
        final IAlleleLeafEffect effect = (IAlleleLeafEffect)this.getGenome().getActiveAllele(EnumTreeChromosome.EFFECT);
        storedData[0] = this.doEffect(effect, storedData[0], world, pos);
        if (!effect.isCombinable()) {
            return storedData;
        }
        final IAlleleLeafEffect secondary = (IAlleleLeafEffect)this.getGenome().getInactiveAllele(EnumTreeChromosome.EFFECT);
        if (!secondary.isCombinable()) {
            return storedData;
        }
        storedData[1] = this.doEffect(secondary, storedData[1], world, pos);
        return storedData;
    }
    
    private IEffectData doEffect(final IAlleleLeafEffect effect, IEffectData storedData, final World world, final BlockPos pos) {
        storedData = effect.validateStorage(storedData);
        return effect.doEffect(this.getGenome(), storedData, world, pos);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IEffectData[] doFX(final IEffectData[] storedData, final World world, final BlockPos pos) {
        return storedData;
    }
    
    @Override
    public WorldGenerator getTreeGenerator(final World world, final BlockPos pos, final boolean wasBonemealed) {
        return this.genome.getPrimary().getGenerator().getWorldGenerator(this);
    }
    
    @Override
    public boolean canStay(final IBlockAccess world, final BlockPos pos) {
        final BlockPos blockPos = pos.func_177977_b();
        final IBlockState blockState = world.func_180495_p(blockPos);
        final Block block = blockState.func_177230_c();
        return block.canSustainPlant(blockState, world, blockPos, EnumFacing.UP, (IPlantable)this);
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return this.genome.getPrimary().getPlantType();
    }
    
    public IBlockState getPlant(final IBlockAccess world, final BlockPos pos) {
        return world.func_180495_p(pos);
    }
    
    @Nullable
    @Override
    public BlockPos canGrow(final World world, final BlockPos pos, final int expectedGirth, final int expectedHeight) {
        return TreeGrowthHelper.canGrow(world, this.genome, pos, expectedGirth, expectedHeight);
    }
    
    @Override
    public int getRequiredMaturity() {
        return this.genome.getMaturationTime();
    }
    
    @Override
    public int getGirth() {
        return this.genome.getGirth();
    }
    
    @Override
    public int getResilience() {
        final int base = (int)(this.getGenome().getFertility() * this.getGenome().getSappiness() * 100.0f);
        return ((base > 1) ? base : 1) * 10;
    }
    
    public float getHeightModifier() {
        return this.genome.getHeight();
    }
    
    public boolean setLeaves(final World world, @Nullable final GameProfile owner, final BlockPos pos, final Random rand) {
        return this.genome.getPrimary().getGenerator().setLeaves(this.genome, world, owner, pos, rand);
    }
    
    public boolean setLeaves(final World world, @Nullable final GameProfile owner, final BlockPos pos) {
        return this.setLeaves(world, owner, pos, world.field_73012_v);
    }
    
    public boolean setLogBlock(final World world, final BlockPos pos, final EnumFacing facing) {
        return this.genome.getPrimary().getGenerator().setLogBlock(this.genome, world, pos, facing);
    }
    
    public boolean allowsFruitBlocks() {
        final IFruitProvider provider = this.getGenome().getFruitProvider();
        if (!provider.requiresFruitBlocks()) {
            return false;
        }
        final Collection<IFruitFamily> suitable = this.genome.getPrimary().getSuitableFruit();
        return suitable.contains(provider.getFamily());
    }
    
    public boolean trySpawnFruitBlock(final World world, final Random rand, final BlockPos pos) {
        final IFruitProvider provider = this.getGenome().getFruitProvider();
        final Collection<IFruitFamily> suitable = this.genome.getPrimary().getSuitableFruit();
        return suitable.contains(provider.getFamily()) && provider.trySpawnFruitBlock(this.getGenome(), world, rand, pos);
    }
    
    @Override
    public ITreeGenome getGenome() {
        return this.genome;
    }
    
    @Override
    public ITree copy() {
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        this.writeToNBT(nbttagcompound);
        return new Tree(nbttagcompound);
    }
    
    @Nullable
    @Override
    public ITreeGenome getMate() {
        return this.mate;
    }
    
    @Override
    public boolean isPureBred(final EnumTreeChromosome chromosome) {
        return this.genome.getActiveAllele(chromosome).getUID().equals(this.genome.getInactiveAllele(chromosome).getUID());
    }
    
    public void addTooltip(final List<String> list) {
        if (!this.isAnalyzed) {
            list.add("<" + Translator.translateToLocal("for.gui.unknown") + ">");
            return;
        }
        final IAlleleTreeSpecies primary = this.genome.getPrimary();
        final IAlleleTreeSpecies secondary = this.genome.getSecondary();
        if (!this.isPureBred(EnumTreeChromosome.SPECIES)) {
            list.add(TextFormatting.BLUE + Translator.translateToLocal("for.trees.hybrid").replaceAll("%PRIMARY", primary.getAlleleName()).replaceAll("%SECONDARY", secondary.getAlleleName()));
        }
        final String sappiness = TextFormatting.GOLD + "S: " + this.genome.getActiveAllele(EnumTreeChromosome.SAPPINESS).getAlleleName();
        final String maturation = TextFormatting.RED + "M: " + this.genome.getActiveAllele(EnumTreeChromosome.MATURATION).getAlleleName();
        final String height = TextFormatting.LIGHT_PURPLE + "H: " + this.genome.getActiveAllele(EnumTreeChromosome.HEIGHT).getAlleleName();
        final String girth = TextFormatting.AQUA + "G: " + String.format("%sx%s", this.genome.getGirth(), this.genome.getGirth());
        final String saplings = TextFormatting.YELLOW + "S: " + this.genome.getActiveAllele(EnumTreeChromosome.FERTILITY).getAlleleName();
        final String yield = TextFormatting.WHITE + "Y: " + this.genome.getActiveAllele(EnumTreeChromosome.YIELD).getAlleleName();
        list.add(String.format("%s, %s", saplings, maturation));
        list.add(String.format("%s, %s", height, girth));
        list.add(String.format("%s, %s", yield, sappiness));
        final IAlleleBoolean primaryFireproof = (IAlleleBoolean)this.genome.getActiveAllele(EnumTreeChromosome.FIREPROOF);
        if (primaryFireproof.getValue()) {
            list.add(TextFormatting.RED + Translator.translateToLocal("for.gui.fireresist"));
        }
        final IAllele fruit = this.getGenome().getActiveAllele(EnumTreeChromosome.FRUITS);
        if (fruit != AlleleFruits.fruitNone) {
            String strike = "";
            if (!this.canBearFruit()) {
                strike = TextFormatting.STRIKETHROUGH.toString();
            }
            list.add(strike + TextFormatting.GREEN + "F: " + this.genome.getFruitProvider().getDescription());
        }
    }
    
    @Override
    public List<ITree> getSaplings(final World world, @Nullable final GameProfile playerProfile, final BlockPos pos, final float modifier) {
        final List<ITree> prod = new ArrayList<ITree>();
        final float chance = this.genome.getFertility() * modifier;
        if (world.field_73012_v.nextFloat() <= chance) {
            if (this.mate == null) {
                prod.add(TreeManager.treeRoot.getTree(world, new TreeGenome(this.genome.getChromosomes())));
            }
            else {
                prod.add(this.createOffspring(world, this.mate, playerProfile, pos));
            }
        }
        return prod;
    }
    
    private ITree createOffspring(final World world, final ITreeGenome mate, @Nullable final GameProfile playerProfile, final BlockPos pos) {
        final IChromosome[] chromosomes = new IChromosome[this.genome.getChromosomes().length];
        final IChromosome[] parent1 = this.genome.getChromosomes();
        final IChromosome[] parent2 = mate.getChromosomes();
        IChromosome[] mutated = mutateSpecies(world, playerProfile, pos, this.genome, mate);
        if (mutated == null) {
            mutated = mutateSpecies(world, playerProfile, pos, mate, this.genome);
        }
        if (mutated != null) {
            return new Tree(new TreeGenome(mutated));
        }
        for (int i = 0; i < parent1.length; ++i) {
            if (parent1[i] != null && parent2[i] != null) {
                chromosomes[i] = Chromosome.inheritChromosome(world.field_73012_v, parent1[i], parent2[i]);
            }
        }
        return new Tree(new TreeGenome(chromosomes));
    }
    
    @Nullable
    private static IChromosome[] mutateSpecies(final World world, @Nullable final GameProfile playerProfile, final BlockPos pos, final ITreeGenome genomeOne, final ITreeGenome genomeTwo) {
        final IChromosome[] parent1 = genomeOne.getChromosomes();
        final IChromosome[] parent2 = genomeTwo.getChromosomes();
        IAlleleTreeSpecies allele0;
        IAlleleTreeSpecies allele2;
        ITreeGenome genome0;
        ITreeGenome genome2;
        if (world.field_73012_v.nextBoolean()) {
            allele0 = (IAlleleTreeSpecies)parent1[EnumTreeChromosome.SPECIES.ordinal()].getPrimaryAllele();
            allele2 = (IAlleleTreeSpecies)parent2[EnumTreeChromosome.SPECIES.ordinal()].getSecondaryAllele();
            genome0 = genomeOne;
            genome2 = genomeTwo;
        }
        else {
            allele0 = (IAlleleTreeSpecies)parent2[EnumTreeChromosome.SPECIES.ordinal()].getPrimaryAllele();
            allele2 = (IAlleleTreeSpecies)parent1[EnumTreeChromosome.SPECIES.ordinal()].getSecondaryAllele();
            genome0 = genomeTwo;
            genome2 = genomeOne;
        }
        IArboristTracker breedingTracker = null;
        if (playerProfile != null) {
            breedingTracker = TreeManager.treeRoot.getBreedingTracker(world, playerProfile);
        }
        final List<IMutation> combinations = TreeManager.treeRoot.getCombinations(allele0, allele2, true);
        for (final IMutation mutation : combinations) {
            final ITreeMutation treeMutation = (ITreeMutation)mutation;
            float chance = treeMutation.getChance(world, pos, allele0, allele2, genome0, genome2);
            if (chance <= 0.0f) {
                continue;
            }
            if (breedingTracker != null && breedingTracker.isResearched(treeMutation)) {
                float mutationBoost = chance * (Config.researchMutationBoostMultiplier - 1.0f);
                mutationBoost = Math.min(Config.maxResearchMutationBoostPercent, mutationBoost);
                chance += mutationBoost;
            }
            if (chance > world.field_73012_v.nextFloat() * 100.0f) {
                return TreeManager.treeRoot.templateAsChromosomes(treeMutation.getTemplate());
            }
        }
        return null;
    }
    
    @Override
    public boolean canBearFruit() {
        return this.genome.getPrimary().getSuitableFruit().contains(this.genome.getFruitProvider().getFamily());
    }
    
    @Override
    public Map<ItemStack, Float> getProducts() {
        return this.genome.getFruitProvider().getProducts();
    }
    
    @Override
    public Map<ItemStack, Float> getSpecialties() {
        return this.genome.getFruitProvider().getSpecialty();
    }
    
    @Override
    public NonNullList<ItemStack> produceStacks(final World world, final BlockPos pos, final int ripeningTime) {
        return this.genome.getFruitProvider().getFruits(this.genome, world, pos, ripeningTime);
    }
}
