// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics;

import forestry.api.genetics.ISpeciesType;
import forestry.api.lepidopterology.EnumFlutterType;
import forestry.lepidopterology.ModuleLepidopterology;
import net.minecraft.entity.EntityCreature;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import forestry.api.lepidopterology.IEntityButterfly;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.IAllele;
import forestry.api.lepidopterology.IButterflyMutation;
import forestry.core.genetics.Chromosome;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IChromosome;
import java.util.Iterator;
import net.minecraft.world.biome.Biome;
import java.util.Collection;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.util.math.BlockPos;
import forestry.api.core.EnumHumidity;
import forestry.api.genetics.EnumTolerance;
import forestry.api.core.EnumTemperature;
import net.minecraft.world.World;
import forestry.core.utils.ClimateUtil;
import forestry.core.errors.EnumErrorCode;
import java.util.HashSet;
import forestry.api.core.IErrorState;
import java.util.Set;
import forestry.api.lepidopterology.IButterflyCocoon;
import forestry.api.lepidopterology.IButterflyNursery;
import forestry.api.lepidopterology.IAlleleButterflySpecies;
import forestry.core.genetics.GenericRatings;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.IAlleleTolerance;
import java.util.Locale;
import forestry.core.utils.Translator;
import net.minecraft.util.text.TextFormatting;
import forestry.api.genetics.IChromosomeType;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import java.util.List;
import forestry.api.lepidopterology.ButterflyManager;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import forestry.api.lepidopterology.IButterflyGenome;
import java.util.Random;
import forestry.api.lepidopterology.IButterfly;
import forestry.core.genetics.IndividualLiving;

public class Butterfly extends IndividualLiving implements IButterfly
{
    private static final Random rand;
    private final IButterflyGenome genome;
    @Nullable
    private IButterflyGenome mate;
    
    public Butterfly(final NBTTagCompound nbt) {
        super(nbt);
        if (nbt.func_74764_b("Genome")) {
            this.genome = new ButterflyGenome(nbt.func_74775_l("Genome"));
        }
        else {
            this.genome = ButterflyManager.butterflyRoot.templateAsGenome(ButterflyManager.butterflyRoot.getDefaultTemplate());
        }
        if (nbt.func_74764_b("Mate")) {
            this.mate = new ButterflyGenome(nbt.func_74775_l("Mate"));
        }
    }
    
    public Butterfly(final IButterflyGenome genome) {
        super(genome.getLifespan());
        this.genome = genome;
    }
    
    @Override
    public void addTooltip(final List<String> list) {
        final IAlleleButterflySpecies primary = this.genome.getPrimary();
        final IAlleleButterflySpecies secondary = this.genome.getSecondary();
        if (!this.isPureBred(EnumButterflyChromosome.SPECIES)) {
            list.add(TextFormatting.BLUE + Translator.translateToLocal("for.butterflies.hybrid").replaceAll("%PRIMARY", primary.getAlleleName()).replaceAll("%SECONDARY", secondary.getAlleleName()));
        }
        if (this.getMate() != null) {
            list.add(TextFormatting.RED + Translator.translateToLocal("for.gui.fecundated").toUpperCase(Locale.ENGLISH));
        }
        list.add(TextFormatting.YELLOW + this.genome.getActiveAllele(EnumButterflyChromosome.SIZE).getAlleleName());
        list.add(TextFormatting.DARK_GREEN + this.genome.getActiveAllele(EnumButterflyChromosome.SPEED).getAlleleName());
        list.add(this.genome.getActiveAllele(EnumButterflyChromosome.LIFESPAN).getAlleleName() + ' ' + Translator.translateToLocal("for.gui.life"));
        final IAlleleTolerance tempTolerance = (IAlleleTolerance)this.getGenome().getActiveAllele(EnumButterflyChromosome.TEMPERATURE_TOLERANCE);
        list.add(TextFormatting.GREEN + "T: " + AlleleManager.climateHelper.toDisplay(this.genome.getPrimary().getTemperature()) + " / " + tempTolerance.getAlleleName());
        final IAlleleTolerance humidTolerance = (IAlleleTolerance)this.getGenome().getActiveAllele(EnumButterflyChromosome.HUMIDITY_TOLERANCE);
        list.add(TextFormatting.GREEN + "H: " + AlleleManager.climateHelper.toDisplay(this.genome.getPrimary().getHumidity()) + " / " + humidTolerance.getAlleleName());
        list.add(TextFormatting.RED + GenericRatings.rateActivityTime(this.genome.getNocturnal(), this.genome.getPrimary().isNocturnal()));
        if (this.genome.getTolerantFlyer()) {
            list.add(TextFormatting.WHITE + Translator.translateToLocal("for.gui.flyer.tooltip"));
        }
    }
    
    @Override
    public IButterfly copy() {
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        this.writeToNBT(nbttagcompound);
        return new Butterfly(nbttagcompound);
    }
    
    @Override
    public IButterflyGenome getGenome() {
        return this.genome;
    }
    
    @Nullable
    @Override
    public IButterflyGenome getMate() {
        return this.mate;
    }
    
    @Override
    public Set<IErrorState> getCanSpawn(final IButterflyNursery nursery, @Nullable final IButterflyCocoon cocoon) {
        final World world = nursery.getWorldObj();
        final Set<IErrorState> errorStates = new HashSet<IErrorState>();
        final boolean isDaytime = world.func_72935_r();
        if (!this.isActiveThisTime(isDaytime)) {
            if (isDaytime) {
                errorStates.add(EnumErrorCode.NOT_NIGHT);
            }
            else {
                errorStates.add(EnumErrorCode.NOT_DAY);
            }
        }
        final IAlleleButterflySpecies species = this.genome.getPrimary();
        final EnumTemperature actualTemperature = nursery.getTemperature();
        final EnumTemperature baseTemperature = species.getTemperature();
        final EnumTolerance toleranceTemperature = this.genome.getToleranceTemp();
        final EnumHumidity actualHumidity = nursery.getHumidity();
        final EnumHumidity baseHumidity = species.getHumidity();
        final EnumTolerance toleranceHumidity = this.genome.getToleranceHumid();
        ClimateUtil.addClimateErrorStates(actualTemperature, actualHumidity, baseTemperature, toleranceTemperature, baseHumidity, toleranceHumidity, errorStates);
        return errorStates;
    }
    
    @Override
    public Set<IErrorState> getCanGrow(final IButterflyNursery nursery, @Nullable final IButterflyCocoon cocoon) {
        final World world = nursery.getWorldObj();
        final Set<IErrorState> errorStates = new HashSet<IErrorState>();
        final IAlleleButterflySpecies species = this.genome.getPrimary();
        final EnumTemperature actualTemperature = nursery.getTemperature();
        final EnumTemperature baseTemperature = species.getTemperature();
        final EnumTolerance toleranceTemperature = this.genome.getToleranceTemp();
        final EnumHumidity actualHumidity = nursery.getHumidity();
        final EnumHumidity baseHumidity = species.getHumidity();
        final EnumTolerance toleranceHumidity = this.genome.getToleranceHumid();
        ClimateUtil.addClimateErrorStates(actualTemperature, actualHumidity, baseTemperature, toleranceTemperature, baseHumidity, toleranceHumidity, errorStates);
        return errorStates;
    }
    
    @Override
    public boolean canSpawn(final World world, final double x, final double y, final double z) {
        if (!this.canFly(world)) {
            return false;
        }
        final Biome biome = world.func_180494_b(new BlockPos(x, 0.0, z));
        if (!this.getGenome().getPrimary().getSpawnBiomes().isEmpty()) {
            boolean noneMatched = true;
            if (this.getGenome().getPrimary().strictSpawnMatch()) {
                final Set<BiomeDictionary.Type> types = BiomeDictionary.getTypes(biome);
                if (types.size() == 1 && this.getGenome().getPrimary().getSpawnBiomes().containsAll(types)) {
                    noneMatched = false;
                }
            }
            else {
                for (final BiomeDictionary.Type type : this.getGenome().getPrimary().getSpawnBiomes()) {
                    if (BiomeDictionary.hasType(biome, type)) {
                        noneMatched = false;
                        break;
                    }
                }
            }
            if (noneMatched) {
                return false;
            }
        }
        return this.isAcceptedEnvironment(world, x, y, z);
    }
    
    @Override
    public boolean canTakeFlight(final World world, final double x, final double y, final double z) {
        return this.canFly(world) && this.isAcceptedEnvironment(world, x, y, z);
    }
    
    private boolean canFly(final World world) {
        return (!world.func_72896_J() || this.getGenome().getTolerantFlyer()) && this.isActiveThisTime(world.func_72935_r());
    }
    
    @Override
    public boolean isAcceptedEnvironment(final World world, final double x, final double y, final double z) {
        return this.isAcceptedEnvironment(world, (int)x, (int)y, (int)z);
    }
    
    private boolean isAcceptedEnvironment(final World world, final int x, final int y, final int z) {
        final BlockPos pos = new BlockPos(x, y, z);
        final Biome biome = world.func_180494_b(pos);
        final EnumTemperature biomeTemperature = EnumTemperature.getFromBiome(biome, pos);
        final EnumHumidity biomeHumidity = EnumHumidity.getFromValue(biome.func_76727_i());
        return AlleleManager.climateHelper.isWithinLimits(biomeTemperature, biomeHumidity, this.getGenome().getPrimary().getTemperature(), this.getGenome().getToleranceTemp(), this.getGenome().getPrimary().getHumidity(), this.getGenome().getToleranceHumid());
    }
    
    @Nullable
    @Override
    public IButterfly spawnCaterpillar(final World world, final IButterflyNursery nursery) {
        if (this.mate == null) {
            return null;
        }
        final IChromosome[] chromosomes = new IChromosome[this.genome.getChromosomes().length];
        IChromosome[] parent1 = this.genome.getChromosomes();
        IChromosome[] parent2 = this.mate.getChromosomes();
        final IChromosome[] mutated1 = mutateSpecies(world, nursery, this.genome, this.mate);
        if (mutated1 != null) {
            parent1 = mutated1;
        }
        final IChromosome[] mutated2 = mutateSpecies(world, nursery, this.mate, this.genome);
        if (mutated2 != null) {
            parent2 = mutated2;
        }
        for (int i = 0; i < parent1.length; ++i) {
            if (parent1[i] != null && parent2[i] != null) {
                chromosomes[i] = Chromosome.inheritChromosome(Butterfly.rand, parent1[i], parent2[i]);
            }
        }
        return new Butterfly(new ButterflyGenome(chromosomes));
    }
    
    @Nullable
    private static IChromosome[] mutateSpecies(final World world, final IButterflyNursery nursery, final IGenome genomeOne, final IGenome genomeTwo) {
        final IChromosome[] parent1 = genomeOne.getChromosomes();
        final IChromosome[] parent2 = genomeTwo.getChromosomes();
        IAllele allele0;
        IAllele allele2;
        IGenome genome0;
        IGenome genome2;
        if (Butterfly.rand.nextBoolean()) {
            allele0 = parent1[EnumButterflyChromosome.SPECIES.ordinal()].getPrimaryAllele();
            allele2 = parent2[EnumButterflyChromosome.SPECIES.ordinal()].getSecondaryAllele();
            genome0 = genomeOne;
            genome2 = genomeTwo;
        }
        else {
            allele0 = parent2[EnumButterflyChromosome.SPECIES.ordinal()].getPrimaryAllele();
            allele2 = parent1[EnumButterflyChromosome.SPECIES.ordinal()].getSecondaryAllele();
            genome0 = genomeTwo;
            genome2 = genomeOne;
        }
        for (final IButterflyMutation mutation : ButterflyManager.butterflyRoot.getMutations(true)) {
            final float chance = mutation.getChance(world, nursery, allele0, allele2, genome0, genome2);
            if (chance > Butterfly.rand.nextFloat() * 100.0f) {
                return ButterflyManager.butterflyRoot.templateAsChromosomes(mutation.getTemplate());
            }
        }
        return null;
    }
    
    private boolean isActiveThisTime(final boolean isDayTime) {
        return this.getGenome().getNocturnal() || isDayTime != this.getGenome().getPrimary().isNocturnal();
    }
    
    @Override
    public float getSize() {
        return this.getGenome().getSize();
    }
    
    @Override
    public void mate(final IIndividual individual) {
        if (!(individual instanceof IButterfly)) {
            return;
        }
        this.mate = ((IButterfly)individual).getGenome();
    }
    
    @Override
    public NonNullList<ItemStack> getLootDrop(final IEntityButterfly entity, final boolean playerKill, final int lootLevel) {
        final NonNullList<ItemStack> drop = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final EntityCreature creature = entity.getEntity();
        final float metabolism = this.getGenome().getMetabolism() / 10.0f;
        for (final Map.Entry<ItemStack, Float> entry : this.getGenome().getPrimary().getButterflyLoot().entrySet()) {
            if (creature.field_70170_p.field_73012_v.nextFloat() < entry.getValue() * metabolism) {
                drop.add((Object)entry.getKey().func_77946_l());
            }
        }
        return drop;
    }
    
    @Override
    public NonNullList<ItemStack> getCaterpillarDrop(final IButterflyNursery nursery, final boolean playerKill, final int lootLevel) {
        final NonNullList<ItemStack> drop = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final float metabolism = this.getGenome().getMetabolism() / 10.0f;
        for (final Map.Entry<ItemStack, Float> entry : this.getGenome().getPrimary().getCaterpillarLoot().entrySet()) {
            if (Butterfly.rand.nextFloat() < entry.getValue() * metabolism) {
                drop.add((Object)entry.getKey().func_77946_l());
            }
        }
        return drop;
    }
    
    @Override
    public NonNullList<ItemStack> getCocoonDrop(final IButterflyCocoon cocoon) {
        final NonNullList<ItemStack> drop = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final float metabolism = this.getGenome().getMetabolism() / 10.0f;
        for (final Map.Entry<ItemStack, Float> entry : this.getGenome().getCocoon().getCocoonLoot().entrySet()) {
            if (Butterfly.rand.nextFloat() < entry.getValue() * metabolism) {
                drop.add((Object)entry.getKey().func_77946_l());
            }
        }
        if (ModuleLepidopterology.getSerumChance() > 0.0f && Butterfly.rand.nextFloat() < ModuleLepidopterology.getSerumChance() * metabolism) {
            final ItemStack stack = ButterflyManager.butterflyRoot.getMemberStack(this, EnumFlutterType.SERUM);
            if (ModuleLepidopterology.getSecondSerumChance() > 0.0f && Butterfly.rand.nextFloat() < ModuleLepidopterology.getSecondSerumChance() * metabolism) {
                stack.func_190920_e(2);
            }
            drop.add((Object)ButterflyManager.butterflyRoot.getMemberStack(this, EnumFlutterType.SERUM));
        }
        if (cocoon.isSolid()) {
            drop.add((Object)ButterflyManager.butterflyRoot.getMemberStack(this, EnumFlutterType.BUTTERFLY));
        }
        return drop;
    }
    
    static {
        rand = new Random();
    }
}
