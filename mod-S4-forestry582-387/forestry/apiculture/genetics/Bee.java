// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import forestry.api.genetics.IGenome;
import forestry.api.genetics.IFlowerProvider;
import forestry.api.apiculture.FlowerManager;
import net.minecraft.block.state.IBlockState;
import forestry.api.genetics.IPollinatable;
import java.util.Random;
import forestry.core.utils.GeneticsUtil;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.api.genetics.ICheckPollinatable;
import forestry.core.utils.VectUtil;
import net.minecraft.util.math.Vec3i;
import forestry.api.apiculture.IApiaristTracker;
import com.mojang.authlib.GameProfile;
import forestry.core.config.Config;
import forestry.api.apiculture.IBeeMutation;
import forestry.api.genetics.IMutation;
import forestry.api.genetics.IAlleleSpecies;
import forestry.core.genetics.Chromosome;
import forestry.api.genetics.IChromosome;
import java.util.Collections;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import forestry.api.apiculture.IBeekeepingMode;
import forestry.api.genetics.IAllele;
import forestry.core.genetics.GenericRatings;
import forestry.api.genetics.IAlleleTolerance;
import net.minecraft.item.EnumRarity;
import net.minecraft.util.text.TextFormatting;
import forestry.core.utils.Translator;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.biome.Biome;
import forestry.api.core.EnumHumidity;
import forestry.api.genetics.EnumTolerance;
import forestry.api.core.EnumTemperature;
import forestry.api.apiculture.IAlleleBeeSpecies;
import forestry.api.apiculture.IBeeModifier;
import net.minecraft.world.World;
import forestry.api.genetics.AlleleManager;
import forestry.core.errors.EnumErrorCode;
import forestry.api.apiculture.BeeManager;
import java.util.HashSet;
import forestry.api.core.IErrorState;
import java.util.Set;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.genetics.IChromosomeType;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.api.apiculture.IAlleleBeeEffect;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.genetics.IEffectData;
import forestry.api.genetics.IIndividual;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.apiculture.IBee;
import forestry.core.genetics.IndividualLiving;

public class Bee extends IndividualLiving implements IBee
{
    private int generation;
    private boolean isNatural;
    private final IBeeGenome genome;
    @Nullable
    private IBeeGenome mate;
    
    public Bee(final NBTTagCompound nbt) {
        super(nbt);
        this.isNatural = true;
        if (nbt.func_74764_b("NA")) {
            this.isNatural = nbt.func_74767_n("NA");
        }
        if (nbt.func_74764_b("GEN")) {
            this.generation = nbt.func_74762_e("GEN");
        }
        if (nbt.func_74764_b("Genome")) {
            this.genome = BeeGenome.fromNBT(nbt.func_74775_l("Genome"));
        }
        else {
            this.genome = BeeDefinition.FOREST.getGenome();
        }
        if (nbt.func_74764_b("Mate")) {
            this.mate = BeeGenome.fromNBT(nbt.func_74775_l("Mate"));
        }
    }
    
    public Bee(final IBeeGenome genome, final IBee mate) {
        this(genome);
        this.mate = mate.getGenome();
    }
    
    public Bee(final IBeeGenome genome) {
        this(genome, true, 0);
    }
    
    private Bee(final IBeeGenome genome, final boolean isNatural, final int generation) {
        super(genome.getLifespan());
        this.isNatural = true;
        this.genome = genome;
        this.isNatural = isNatural;
        this.generation = generation;
    }
    
    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.writeToNBT(nbttagcompound);
        if (!this.isNatural) {
            nbttagcompound.func_74757_a("NA", false);
        }
        if (this.generation > 0) {
            nbttagcompound.func_74768_a("GEN", this.generation);
        }
        return nbttagcompound;
    }
    
    @Override
    public void setIsNatural(final boolean flag) {
        this.isNatural = flag;
    }
    
    @Override
    public boolean isNatural() {
        return this.isNatural;
    }
    
    @Override
    public int getGeneration() {
        return this.generation;
    }
    
    @Override
    public void mate(final IIndividual individual) {
        if (!(individual instanceof IBee)) {
            return;
        }
        final IBee drone = (IBee)individual;
        this.mate = drone.getGenome();
    }
    
    @Override
    public IEffectData[] doEffect(final IEffectData[] storedData, final IBeeHousing housing) {
        final IAlleleBeeEffect effect = this.genome.getEffect();
        storedData[0] = this.doEffect(effect, storedData[0], housing);
        if (!effect.isCombinable()) {
            return storedData;
        }
        final IAlleleBeeEffect secondary = (IAlleleBeeEffect)this.genome.getInactiveAllele(EnumBeeChromosome.EFFECT);
        if (!secondary.isCombinable()) {
            return storedData;
        }
        storedData[1] = this.doEffect(secondary, storedData[1], housing);
        return storedData;
    }
    
    private IEffectData doEffect(final IAlleleBeeEffect effect, IEffectData storedData, final IBeeHousing housing) {
        storedData = effect.validateStorage(storedData);
        return effect.doEffect(this.genome, storedData, housing);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IEffectData[] doFX(final IEffectData[] storedData, final IBeeHousing housing) {
        final IAlleleBeeEffect effect = this.genome.getEffect();
        storedData[0] = this.doFX(effect, storedData[0], housing);
        if (!effect.isCombinable()) {
            return storedData;
        }
        final IAlleleBeeEffect secondary = (IAlleleBeeEffect)this.genome.getInactiveAllele(EnumBeeChromosome.EFFECT);
        if (!secondary.isCombinable()) {
            return storedData;
        }
        storedData[1] = this.doFX(secondary, storedData[1], housing);
        return storedData;
    }
    
    @SideOnly(Side.CLIENT)
    private IEffectData doFX(final IAlleleBeeEffect effect, final IEffectData storedData, final IBeeHousing housing) {
        return effect.doFX(this.genome, storedData, housing);
    }
    
    @Override
    public IBeeGenome getGenome() {
        return this.genome;
    }
    
    @Nullable
    @Override
    public IBeeGenome getMate() {
        return this.mate;
    }
    
    @Override
    public IBee copy() {
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        this.writeToNBT(nbttagcompound);
        return new Bee(nbttagcompound);
    }
    
    @Override
    public boolean canSpawn() {
        return this.mate != null;
    }
    
    @Override
    public Set<IErrorState> getCanWork(final IBeeHousing housing) {
        final World world = housing.getWorldObj();
        final Set<IErrorState> errorStates = new HashSet<IErrorState>();
        final IBeeModifier beeModifier = BeeManager.beeRoot.createBeeHousingModifier(housing);
        if (housing.isRaining() && !this.canFlyInRain(beeModifier)) {
            errorStates.add(EnumErrorCode.IS_RAINING);
        }
        if (world.func_72935_r()) {
            if (!this.canWorkDuringDay()) {
                errorStates.add(EnumErrorCode.NOT_NIGHT);
            }
        }
        else if (!this.canWorkAtNight(beeModifier)) {
            errorStates.add(EnumErrorCode.NOT_DAY);
        }
        if (housing.getBlockLightValue() > 11) {
            if (!this.canWorkDuringDay()) {
                errorStates.add(EnumErrorCode.NOT_GLOOMY);
            }
        }
        else if (!this.canWorkAtNight(beeModifier)) {
            errorStates.add(EnumErrorCode.NOT_BRIGHT);
        }
        if (!world.field_73011_w.func_177495_o() && !housing.canBlockSeeTheSky() && !this.canWorkUnderground(beeModifier)) {
            errorStates.add(EnumErrorCode.NO_SKY);
        }
        final IAlleleBeeSpecies species = this.genome.getPrimary();
        final EnumTemperature actualTemperature = housing.getTemperature();
        final EnumTemperature beeBaseTemperature = species.getTemperature();
        final EnumTolerance beeToleranceTemperature = this.genome.getToleranceTemp();
        if (!AlleleManager.climateHelper.isWithinLimits(actualTemperature, beeBaseTemperature, beeToleranceTemperature)) {
            if (beeBaseTemperature.ordinal() > actualTemperature.ordinal()) {
                errorStates.add(EnumErrorCode.TOO_COLD);
            }
            else {
                errorStates.add(EnumErrorCode.TOO_HOT);
            }
        }
        final EnumHumidity actualHumidity = housing.getHumidity();
        final EnumHumidity beeBaseHumidity = species.getHumidity();
        final EnumTolerance beeToleranceHumidity = this.genome.getToleranceHumid();
        if (!AlleleManager.climateHelper.isWithinLimits(actualHumidity, beeBaseHumidity, beeToleranceHumidity)) {
            if (beeBaseHumidity.ordinal() > actualHumidity.ordinal()) {
                errorStates.add(EnumErrorCode.TOO_ARID);
            }
            else {
                errorStates.add(EnumErrorCode.TOO_HUMID);
            }
        }
        return errorStates;
    }
    
    private boolean canWorkAtNight(final IBeeModifier beeModifier) {
        return this.genome.getPrimary().isNocturnal() || this.genome.getNeverSleeps() || beeModifier.isSelfLighted();
    }
    
    private boolean canWorkDuringDay() {
        return !this.genome.getPrimary().isNocturnal() || this.genome.getNeverSleeps();
    }
    
    private boolean canWorkUnderground(final IBeeModifier beeModifier) {
        return this.genome.getCaveDwelling() || beeModifier.isSunlightSimulated();
    }
    
    private boolean canFlyInRain(final IBeeModifier beeModifier) {
        return this.genome.getToleratesRain() || beeModifier.isSealed();
    }
    
    private boolean isSuitableBiome(final Biome biome) {
        final EnumTemperature temperature = EnumTemperature.getFromBiome(biome);
        final EnumHumidity humidity = EnumHumidity.getFromValue(biome.func_76727_i());
        return this.isSuitableClimate(temperature, humidity);
    }
    
    private boolean isSuitableClimate(final EnumTemperature temperature, final EnumHumidity humidity) {
        return AlleleManager.climateHelper.isWithinLimits(temperature, humidity, this.genome.getPrimary().getTemperature(), this.genome.getToleranceTemp(), this.genome.getPrimary().getHumidity(), this.genome.getToleranceHumid());
    }
    
    @Override
    public List<Biome> getSuitableBiomes() {
        final List<Biome> suitableBiomes = new ArrayList<Biome>();
        for (final Biome biome : Biome.field_185377_q) {
            if (this.isSuitableBiome(biome)) {
                suitableBiomes.add(biome);
            }
        }
        return suitableBiomes;
    }
    
    @Override
    public void addTooltip(final List<String> list) {
        if (!this.isAnalyzed) {
            list.add("<" + Translator.translateToLocal("for.gui.unknown") + ">");
            return;
        }
        final IAlleleBeeSpecies primary = this.genome.getPrimary();
        final IAlleleBeeSpecies secondary = this.genome.getSecondary();
        if (!this.isPureBred(EnumBeeChromosome.SPECIES)) {
            list.add(TextFormatting.BLUE + Translator.translateToLocal("for.bees.hybrid").replaceAll("%PRIMARY", primary.getAlleleName()).replaceAll("%SECONDARY", secondary.getAlleleName()));
        }
        if (this.generation > 0) {
            EnumRarity rarity;
            if (this.generation >= 1000) {
                rarity = EnumRarity.EPIC;
            }
            else if (this.generation >= 100) {
                rarity = EnumRarity.RARE;
            }
            else if (this.generation >= 10) {
                rarity = EnumRarity.UNCOMMON;
            }
            else {
                rarity = EnumRarity.COMMON;
            }
            final String generationString = rarity.field_77937_e + Translator.translateToLocalFormatted("for.gui.beealyzer.generations", this.generation);
            list.add(generationString);
        }
        final IAllele speedAllele = this.genome.getActiveAllele(EnumBeeChromosome.SPEED);
        final IAlleleTolerance tempToleranceAllele = (IAlleleTolerance)this.getGenome().getActiveAllele(EnumBeeChromosome.TEMPERATURE_TOLERANCE);
        final IAlleleTolerance humidToleranceAllele = (IAlleleTolerance)this.getGenome().getActiveAllele(EnumBeeChromosome.HUMIDITY_TOLERANCE);
        final String unlocalizedCustomSpeed = "for.tooltip.worker." + speedAllele.getUnlocalizedName().replaceAll("(.*)\\.", "");
        String speed;
        if (Translator.canTranslateToLocal(unlocalizedCustomSpeed)) {
            speed = Translator.translateToLocal(unlocalizedCustomSpeed);
        }
        else {
            speed = speedAllele.getAlleleName() + ' ' + Translator.translateToLocal("for.gui.worker");
        }
        final String lifespan = this.genome.getActiveAllele(EnumBeeChromosome.LIFESPAN).getAlleleName() + ' ' + Translator.translateToLocal("for.gui.life");
        final String tempTolerance = TextFormatting.GREEN + "T: " + AlleleManager.climateHelper.toDisplay(this.genome.getPrimary().getTemperature()) + " / " + tempToleranceAllele.getAlleleName();
        final String humidTolerance = TextFormatting.GREEN + "H: " + AlleleManager.climateHelper.toDisplay(this.genome.getPrimary().getHumidity()) + " / " + humidToleranceAllele.getAlleleName();
        final String flowers = this.genome.getFlowerProvider().getDescription();
        list.add(lifespan);
        list.add(speed);
        list.add(tempTolerance);
        list.add(humidTolerance);
        list.add(flowers);
        if (this.genome.getNeverSleeps()) {
            list.add(TextFormatting.RED + GenericRatings.rateActivityTime(this.genome.getNeverSleeps(), false));
        }
        if (this.genome.getToleratesRain()) {
            list.add(TextFormatting.WHITE + Translator.translateToLocal("for.gui.flyer.tooltip"));
        }
    }
    
    @Override
    public void age(final World world, final float housingLifespanModifier) {
        final IBeekeepingMode mode = BeeManager.beeRoot.getBeekeepingMode(world);
        final IBeeModifier beeModifier = mode.getBeeModifier();
        final float finalModifier = housingLifespanModifier * beeModifier.getLifespanModifier(this.genome, this.mate, housingLifespanModifier);
        super.age(world, finalModifier);
    }
    
    @Override
    public NonNullList<ItemStack> getProduceList() {
        final NonNullList<ItemStack> products = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final IAlleleBeeSpecies primary = this.genome.getPrimary();
        final IAlleleBeeSpecies secondary = this.genome.getSecondary();
        products.addAll((Collection)primary.getProductChances().keySet());
        final Set<ItemStack> secondaryProducts = secondary.getProductChances().keySet();
        for (final ItemStack second : secondaryProducts) {
            boolean skip = false;
            for (final ItemStack compare : products) {
                if (second.func_77969_a(compare)) {
                    skip = true;
                    break;
                }
            }
            if (!skip) {
                products.add((Object)second);
            }
        }
        return products;
    }
    
    @Override
    public NonNullList<ItemStack> getSpecialtyList() {
        final Set<ItemStack> specialties = this.genome.getPrimary().getSpecialtyChances().keySet();
        final NonNullList<ItemStack> specialtyList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        specialtyList.addAll((Collection)specialties);
        return specialtyList;
    }
    
    @Override
    public NonNullList<ItemStack> produceStacks(final IBeeHousing housing) {
        final World world = housing.getWorldObj();
        final IBeekeepingMode mode = BeeManager.beeRoot.getBeekeepingMode(world);
        final NonNullList<ItemStack> products = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final IAlleleBeeSpecies primary = this.genome.getPrimary();
        final IAlleleBeeSpecies secondary = this.genome.getSecondary();
        final IBeeModifier beeHousingModifier = BeeManager.beeRoot.createBeeHousingModifier(housing);
        final IBeeModifier beeModeModifier = mode.getBeeModifier();
        final float speed = this.genome.getSpeed() * beeHousingModifier.getProductionModifier(this.genome, 1.0f) * beeModeModifier.getProductionModifier(this.genome, 1.0f);
        for (final Map.Entry<ItemStack, Float> entry : primary.getProductChances().entrySet()) {
            if (world.field_73012_v.nextFloat() < entry.getValue() * speed) {
                products.add((Object)entry.getKey().func_77946_l());
            }
        }
        for (final Map.Entry<ItemStack, Float> entry : secondary.getProductChances().entrySet()) {
            if (world.field_73012_v.nextFloat() < Math.round(entry.getValue() / 2.0f) * speed) {
                products.add((Object)entry.getKey().func_77946_l());
            }
        }
        if (primary.isJubilant(this.genome, housing) && secondary.isJubilant(this.genome, housing)) {
            for (final Map.Entry<ItemStack, Float> entry : primary.getSpecialtyChances().entrySet()) {
                if (world.field_73012_v.nextFloat() < entry.getValue() * speed) {
                    products.add((Object)entry.getKey().func_77946_l());
                }
            }
        }
        final BlockPos housingCoordinates = housing.getCoordinates();
        return this.genome.getFlowerProvider().affectProducts(world, this, housingCoordinates, products);
    }
    
    @Nullable
    @Override
    public IBee spawnPrincess(final IBeeHousing housing) {
        if (this.mate == null) {
            return null;
        }
        if (BeeManager.beeRoot.getBeekeepingMode(housing.getWorldObj()).isFatigued(this, housing)) {
            return null;
        }
        return this.createOffspring(housing, this.mate, this.getGeneration() + 1);
    }
    
    @Override
    public List<IBee> spawnDrones(final IBeeHousing housing) {
        final World world = housing.getWorldObj();
        if (this.mate == null) {
            return Collections.emptyList();
        }
        final List<IBee> bees = new ArrayList<IBee>();
        final BlockPos housingPos = housing.getCoordinates();
        int toCreate = BeeManager.beeRoot.getBeekeepingMode(world).getFinalFertility(this, world, housingPos);
        if (toCreate <= 0) {
            toCreate = 1;
        }
        for (int i = 0; i < toCreate; ++i) {
            final IBee offspring = this.createOffspring(housing, this.mate, 0);
            offspring.setIsNatural(true);
            bees.add(offspring);
        }
        return bees;
    }
    
    private IBee createOffspring(final IBeeHousing housing, final IBeeGenome mate, final int generation) {
        final World world = housing.getWorldObj();
        final IChromosome[] chromosomes = new IChromosome[this.genome.getChromosomes().length];
        IChromosome[] parent1 = this.genome.getChromosomes();
        IChromosome[] parent2 = mate.getChromosomes();
        final IChromosome[] mutated1 = mutateSpecies(housing, this.genome, mate);
        if (mutated1 != null) {
            parent1 = mutated1;
        }
        final IChromosome[] mutated2 = mutateSpecies(housing, mate, this.genome);
        if (mutated2 != null) {
            parent2 = mutated2;
        }
        for (int i = 0; i < parent1.length; ++i) {
            if (parent1[i] != null && parent2[i] != null) {
                chromosomes[i] = Chromosome.inheritChromosome(world.field_73012_v, parent1[i], parent2[i]);
            }
        }
        final IBeekeepingMode mode = BeeManager.beeRoot.getBeekeepingMode(world);
        return new Bee(new BeeGenome(chromosomes), mode.isNaturalOffspring(this), generation);
    }
    
    @Nullable
    private static IChromosome[] mutateSpecies(final IBeeHousing housing, final IBeeGenome genomeOne, final IBeeGenome genomeTwo) {
        final World world = housing.getWorldObj();
        final IChromosome[] parent1 = genomeOne.getChromosomes();
        final IChromosome[] parent2 = genomeTwo.getChromosomes();
        IAlleleBeeSpecies allele0;
        IAlleleBeeSpecies allele2;
        IBeeGenome genome0;
        IBeeGenome genome2;
        if (world.field_73012_v.nextBoolean()) {
            allele0 = (IAlleleBeeSpecies)parent1[EnumBeeChromosome.SPECIES.ordinal()].getPrimaryAllele();
            allele2 = (IAlleleBeeSpecies)parent2[EnumBeeChromosome.SPECIES.ordinal()].getSecondaryAllele();
            genome0 = genomeOne;
            genome2 = genomeTwo;
        }
        else {
            allele0 = (IAlleleBeeSpecies)parent2[EnumBeeChromosome.SPECIES.ordinal()].getPrimaryAllele();
            allele2 = (IAlleleBeeSpecies)parent1[EnumBeeChromosome.SPECIES.ordinal()].getSecondaryAllele();
            genome0 = genomeTwo;
            genome2 = genomeOne;
        }
        final GameProfile playerProfile = housing.getOwner();
        final IApiaristTracker breedingTracker = BeeManager.beeRoot.getBreedingTracker(world, playerProfile);
        final List<IMutation> combinations = BeeManager.beeRoot.getCombinations(allele0, allele2, true);
        for (final IMutation mutation : combinations) {
            final IBeeMutation beeMutation = (IBeeMutation)mutation;
            float chance = beeMutation.getChance(housing, allele0, allele2, genome0, genome2);
            if (chance <= 0.0f) {
                continue;
            }
            if (breedingTracker.isResearched(beeMutation)) {
                float mutationBoost = chance * (Config.researchMutationBoostMultiplier - 1.0f);
                mutationBoost = Math.min(Config.maxResearchMutationBoostPercent, mutationBoost);
                chance += mutationBoost;
            }
            if (chance > world.field_73012_v.nextFloat() * 100.0f) {
                breedingTracker.registerMutation(mutation);
                return BeeManager.beeRoot.templateAsChromosomes(mutation.getTemplate());
            }
        }
        return null;
    }
    
    @Nullable
    @Override
    public IIndividual retrievePollen(final IBeeHousing housing) {
        final IBeeModifier beeModifier = BeeManager.beeRoot.createBeeHousingModifier(housing);
        final int chance = Math.round(this.genome.getFlowering() * beeModifier.getFloweringModifier(this.getGenome(), 1.0f));
        final World world = housing.getWorldObj();
        final Random random = world.field_73012_v;
        if (random.nextInt(100) >= chance) {
            return null;
        }
        final Vec3i area = getArea(this.genome, beeModifier);
        final Vec3i offset = new Vec3i(-area.func_177958_n() / 2, -area.func_177956_o() / 4, -area.func_177952_p() / 2);
        final BlockPos housingPos = housing.getCoordinates();
        IIndividual pollen = null;
        for (int i = 0; i < 20; ++i) {
            final BlockPos randomPos = VectUtil.getRandomPositionInArea(random, area);
            final BlockPos blockPos = VectUtil.add((Vec3i)housingPos, (Vec3i)randomPos, offset);
            final ICheckPollinatable pitcher = TileUtil.getTile((IBlockAccess)world, blockPos, ICheckPollinatable.class);
            if (pitcher != null) {
                if (this.genome.getFlowerProvider().isAcceptedPollinatable(world, pitcher)) {
                    pollen = pitcher.getPollen();
                }
            }
            else {
                pollen = GeneticsUtil.getPollen(world, blockPos);
            }
            if (pollen != null) {
                return pollen;
            }
        }
        return null;
    }
    
    @Override
    public boolean pollinateRandom(final IBeeHousing housing, final IIndividual pollen) {
        final IBeeModifier beeModifier = BeeManager.beeRoot.createBeeHousingModifier(housing);
        final int chance = (int)(this.genome.getFlowering() * beeModifier.getFloweringModifier(this.getGenome(), 1.0f));
        final World world = housing.getWorldObj();
        final Random random = world.field_73012_v;
        if (random.nextInt(100) >= chance) {
            return false;
        }
        final Vec3i area = getArea(this.genome, beeModifier);
        final Vec3i offset = new Vec3i(-area.func_177958_n() / 2, -area.func_177956_o() / 4, -area.func_177952_p() / 2);
        final BlockPos housingPos = housing.getCoordinates();
        for (int i = 0; i < 30; ++i) {
            final BlockPos randomPos = VectUtil.getRandomPositionInArea(random, area);
            final BlockPos posBlock = VectUtil.add((Vec3i)housingPos, (Vec3i)randomPos, offset);
            final ICheckPollinatable checkPollinatable = GeneticsUtil.getCheckPollinatable(world, posBlock);
            if (checkPollinatable != null) {
                if (this.genome.getFlowerProvider().isAcceptedPollinatable(world, checkPollinatable)) {
                    if (checkPollinatable.canMateWith(pollen)) {
                        final IPollinatable realPollinatable = GeneticsUtil.getOrCreatePollinatable(housing.getOwner(), world, posBlock, Config.pollinateVanillaTrees);
                        if (realPollinatable != null) {
                            realPollinatable.mateWith(pollen);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
    
    @Override
    public void plantFlowerRandom(final IBeeHousing housing) {
        this.plantFlowerRandom(housing, null);
    }
    
    @Override
    public BlockPos plantFlowerRandom(final IBeeHousing housing, @Nullable final List<IBlockState> potentialFlowers) {
        final IBeeModifier beeModifier = BeeManager.beeRoot.createBeeHousingModifier(housing);
        final int chance = Math.round(this.genome.getFlowering() * beeModifier.getFloweringModifier(this.getGenome(), 1.0f));
        final World world = housing.getWorldObj();
        final Random random = world.field_73012_v;
        if (random.nextInt(100) >= chance) {
            return null;
        }
        final IFlowerProvider provider = this.genome.getFlowerProvider();
        final Vec3i area = getArea(this.genome, beeModifier);
        final Vec3i offset = new Vec3i(-area.func_177958_n() / 2, -area.func_177956_o() / 4, -area.func_177952_p() / 2);
        final BlockPos housingPos = housing.getCoordinates();
        for (int i = 0; i < 10; ++i) {
            final BlockPos randomPos = VectUtil.getRandomPositionInArea(random, area);
            final BlockPos posBlock = VectUtil.add((Vec3i)housingPos, (Vec3i)randomPos, offset);
            if (potentialFlowers != null) {
                if (FlowerManager.flowerRegistry.growFlower(provider.getFlowerType(), world, this, posBlock, potentialFlowers)) {
                    return posBlock;
                }
            }
            else if (FlowerManager.flowerRegistry.growFlower(provider.getFlowerType(), world, this, posBlock)) {
                return posBlock;
            }
        }
        return null;
    }
    
    private static Vec3i getArea(final IBeeGenome genome, final IBeeModifier beeModifier) {
        final Vec3i genomeTerritory = genome.getTerritory();
        final float housingModifier = beeModifier.getTerritoryModifier(genome, 1.0f);
        return (Vec3i)VectUtil.scale(genomeTerritory, housingModifier * 3.0f);
    }
}
