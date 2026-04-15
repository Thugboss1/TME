// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics;

import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.IGenome;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import binnie.botany.tile.TileEntityFlower;
import net.minecraft.util.math.BlockPos;
import java.util.Collection;
import forestry.api.genetics.IChromosomeType;
import net.minecraft.world.storage.WorldSavedData;
import binnie.botany.api.genetics.IBotanistTracker;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import forestry.api.genetics.IMutation;
import java.util.List;
import java.util.Collections;
import java.util.Random;
import forestry.core.genetics.alleles.IAlleleValue;
import forestry.core.genetics.alleles.EnumAllele;
import binnie.botany.api.genetics.EnumFlowerColor;
import forestry.core.genetics.alleles.AlleleHelper;
import binnie.botany.api.genetics.EnumFlowerChromosome;
import binnie.botany.api.genetics.IFlowerGenome;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import binnie.botany.modules.ModuleFlowers;
import binnie.botany.api.genetics.EnumFlowerStage;
import forestry.api.genetics.IAlyzerPlugin;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.ISpeciesType;
import java.util.Iterator;
import binnie.botany.api.genetics.IAlleleFlowerSpecies;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.AlleleManager;
import java.util.HashMap;
import net.minecraft.item.ItemStack;
import java.util.Map;
import binnie.botany.api.genetics.IColorMix;
import binnie.botany.api.genetics.IFlowerMutation;
import binnie.botany.api.genetics.IFlower;
import java.util.ArrayList;
import binnie.botany.api.genetics.IFlowerRoot;
import forestry.core.genetics.SpeciesRoot;

public class FlowerRoot extends SpeciesRoot implements IFlowerRoot
{
    private static final String UID = "rootFlowers";
    private static int flowerSpeciesCount;
    private static final ArrayList<IFlower> flowerTemplates;
    private static final ArrayList<IFlowerMutation> flowerMutations;
    private static final ArrayList<IColorMix> colourMixes;
    private final Map<ItemStack, IFlower> conversions;
    
    public FlowerRoot() {
        this.conversions = new HashMap<ItemStack, IFlower>();
    }
    
    public String getUID() {
        return "rootFlowers";
    }
    
    public int getSpeciesCount() {
        if (FlowerRoot.flowerSpeciesCount < 0) {
            FlowerRoot.flowerSpeciesCount = 0;
            for (final Map.Entry<String, IAllele> entry : AlleleManager.alleleRegistry.getRegisteredAlleles().entrySet()) {
                if (entry.getValue() instanceof IAlleleFlowerSpecies && ((IAlleleFlowerSpecies)entry.getValue()).isCounted()) {
                    ++FlowerRoot.flowerSpeciesCount;
                }
            }
        }
        return FlowerRoot.flowerSpeciesCount;
    }
    
    public boolean isMember(final ItemStack stack) {
        return !stack.func_190926_b() && this.getType(stack) != null;
    }
    
    public boolean isMember(final ItemStack stack, final ISpeciesType type) {
        return this.getType(stack) == type;
    }
    
    public boolean isMember(final IIndividual individual) {
        return individual instanceof IFlower;
    }
    
    public IAlyzerPlugin getAlyzerPlugin() {
        return (IAlyzerPlugin)FlowerAlyzerPlugin.INSTANCE;
    }
    
    public ISpeciesType getIconType() {
        return (ISpeciesType)EnumFlowerStage.FLOWER;
    }
    
    @Nullable
    public EnumFlowerStage getType(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        if (ModuleFlowers.flowerItem == item) {
            return EnumFlowerStage.SEED;
        }
        if (ModuleFlowers.pollen == item) {
            return EnumFlowerStage.POLLEN;
        }
        if (ModuleFlowers.seed == item) {
            return EnumFlowerStage.SEED;
        }
        return null;
    }
    
    public ItemStack getMemberStack(final IIndividual flower, final ISpeciesType type) {
        if (!this.isMember(flower)) {
            return ItemStack.field_190927_a;
        }
        Item flowerItem = ModuleFlowers.flowerItem;
        if (type == EnumFlowerStage.SEED) {
            flowerItem = ModuleFlowers.seed;
        }
        else if (type == EnumFlowerStage.POLLEN) {
            flowerItem = ModuleFlowers.pollen;
        }
        if (flowerItem != ModuleFlowers.flowerItem) {
            ((IFlower)flower).setAge(0);
        }
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        flower.writeToNBT(nbttagcompound);
        final ItemStack flowerStack = new ItemStack(flowerItem);
        flowerStack.func_77982_d(nbttagcompound);
        return flowerStack;
    }
    
    @Nullable
    public IFlower getMember(final ItemStack stack) {
        if (!this.isMember(stack) || stack.func_77978_p() == null) {
            return null;
        }
        return new Flower(stack.func_77978_p());
    }
    
    public IFlower getFlower(final IFlowerGenome genome) {
        return new Flower(genome, 2);
    }
    
    public IFlowerGenome templateAsGenome(final IAllele[] template) {
        return new FlowerGenome(this.templateAsChromosomes(template));
    }
    
    public IFlowerGenome templateAsGenome(final IAllele[] templateActive, final IAllele[] templateInactive) {
        return new FlowerGenome(this.templateAsChromosomes(templateActive, templateInactive));
    }
    
    public IFlower templateAsIndividual(final IAllele[] template) {
        return new Flower(this.templateAsGenome(template), 2);
    }
    
    public IFlower templateAsIndividual(final IAllele[] templateActive, final IAllele[] templateInactive) {
        return new Flower(this.templateAsGenome(templateActive, templateInactive), 2);
    }
    
    public ArrayList<IFlower> getIndividualTemplates() {
        return FlowerRoot.flowerTemplates;
    }
    
    public void registerTemplate(final IAllele[] template) {
        this.registerTemplate(template[0].getUID(), template);
    }
    
    public void registerTemplate(final String identifier, final IAllele[] template) {
        FlowerRoot.flowerTemplates.add(new Flower(this.templateAsGenome(template), 2));
        if (!this.speciesTemplates.containsKey(identifier)) {
            this.speciesTemplates.put(identifier, template);
        }
    }
    
    public IAllele[] getTemplate(final String identifier) {
        return this.speciesTemplates.get(identifier);
    }
    
    public IAllele[] getDefaultTemplate() {
        final IAllele[] alleles = new IAllele[EnumFlowerChromosome.values().length];
        AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SPECIES, (IAllele)FlowerDefinition.Poppy.getSpecies());
        AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PRIMARY, (IAllele)EnumFlowerColor.Red.getFlowerColorAllele());
        AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SECONDARY, (IAllele)EnumFlowerColor.Red.getFlowerColorAllele());
        AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.NORMAL);
        AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TERRITORY, (IAlleleValue)EnumAllele.Territory.AVERAGE);
        AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.EFFECT, (IAllele)ModuleFlowers.alleleEffectNone);
        AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.NORMAL);
        AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.NONE);
        AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.NONE);
        AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.NONE);
        AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.AVERAGE);
        AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.Green.getFlowerColorAllele());
        return alleles;
    }
    
    public IAllele[] getRandomTemplate(final Random rand) {
        return ((IAllele[][])this.speciesTemplates.values().toArray(new IAllele[0][]))[rand.nextInt(this.speciesTemplates.values().size())];
    }
    
    public ArrayList<IFlowerMutation> getMutations(final boolean shuffle) {
        if (shuffle) {
            Collections.shuffle(FlowerRoot.flowerMutations);
        }
        return FlowerRoot.flowerMutations;
    }
    
    public void registerMutation(final IMutation mutation) {
        if (AlleleManager.alleleRegistry.isBlacklisted(mutation.getTemplate()[0].getUID())) {
            return;
        }
        if (AlleleManager.alleleRegistry.isBlacklisted(mutation.getAllele0().getUID())) {
            return;
        }
        if (AlleleManager.alleleRegistry.isBlacklisted(mutation.getAllele1().getUID())) {
            return;
        }
        FlowerRoot.flowerMutations.add((IFlowerMutation)mutation);
    }
    
    public IBotanistTracker getBreedingTracker(final World world, @Nullable final GameProfile player) {
        final String filename = "BotanistTracker." + ((player == null) ? "common" : player.getId());
        BotanistTracker tracker = (BotanistTracker)world.func_72943_a((Class)BotanistTracker.class, filename);
        if (tracker == null) {
            tracker = new BotanistTracker(filename);
            world.func_72823_a(filename, (WorldSavedData)tracker);
        }
        return tracker;
    }
    
    public IIndividual getMember(final NBTTagCompound compound) {
        return (IIndividual)new Flower(compound);
    }
    
    public Class<IFlower> getMemberClass() {
        return IFlower.class;
    }
    
    public IChromosomeType[] getKaryotype() {
        return (IChromosomeType[])EnumFlowerChromosome.values();
    }
    
    public IChromosomeType getSpeciesChromosomeType() {
        return (IChromosomeType)EnumFlowerChromosome.SPECIES;
    }
    
    public void addConversion(final ItemStack itemstack, final IAllele[] template) {
        final IFlower flower = this.getFlower(this.templateAsGenome(template));
        this.conversions.put(itemstack, flower);
    }
    
    @Nullable
    public IFlower getConversion(final ItemStack itemstack) {
        for (final Map.Entry<ItemStack, IFlower> entry : this.conversions.entrySet()) {
            if (entry.getKey().func_77969_a(itemstack)) {
                return (IFlower)entry.getValue().copy();
            }
        }
        return null;
    }
    
    public void registerColourMix(final IColorMix colorMix) {
        FlowerRoot.colourMixes.add(colorMix);
    }
    
    public Collection<IColorMix> getColorMixes(final boolean shuffle) {
        if (shuffle) {
            Collections.shuffle(FlowerRoot.colourMixes);
        }
        return FlowerRoot.colourMixes;
    }
    
    public boolean plant(final World world, final BlockPos pos, final IFlower flower, final GameProfile owner) {
        final boolean set = world.func_175656_a(pos, ModuleFlowers.flower.func_176223_P());
        if (!set) {
            return false;
        }
        final TileEntity tile = world.func_175625_s(pos);
        final TileEntity below = world.func_175625_s(pos.func_177977_b());
        if (tile instanceof TileEntityFlower) {
            final TileEntityFlower tileFlower = (TileEntityFlower)tile;
            if (below instanceof TileEntityFlower) {
                tileFlower.setSection(((TileEntityFlower)below).getSection());
            }
            else {
                tileFlower.create(flower, owner);
            }
        }
        this.tryGrowSection(world, pos);
        return true;
    }
    
    public void tryGrowSection(final World world, final BlockPos pos) {
        if (world.field_72995_K) {
            return;
        }
        final TileEntity tileFlower = world.func_175625_s(pos);
        if (!(tileFlower instanceof TileEntityFlower)) {
            return;
        }
        final IFlower flower = ((TileEntityFlower)tileFlower).getFlower();
        final int section = ((TileEntityFlower)tileFlower).getSection();
        if (flower == null || section >= flower.getGenome().getPrimary().getType().getSections() - 1 || flower.getAge() <= 0) {
            return;
        }
        final BlockPos up = pos.func_177984_a();
        final IBlockState blockAbove = world.func_180495_p(up);
        if (blockAbove.func_177230_c().func_176200_f((IBlockAccess)world, up)) {
            world.func_175656_a(up, ModuleFlowers.flower.func_176223_P());
            final TileEntity flowerAbove = world.func_175625_s(up);
            if (flowerAbove instanceof TileEntityFlower) {
                ((TileEntityFlower)flowerAbove).setSection(section + 1);
            }
        }
    }
    
    public void onGrowFromSeed(final World world, final BlockPos pos) {
        this.tryGrowSection(world, pos);
    }
    
    static {
        FlowerRoot.flowerSpeciesCount = -1;
        flowerTemplates = new ArrayList<IFlower>();
        flowerMutations = new ArrayList<IFlowerMutation>();
        colourMixes = new ArrayList<IColorMix>();
    }
}
