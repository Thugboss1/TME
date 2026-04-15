// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics;

import forestry.api.genetics.IGenome;
import forestry.api.genetics.IIndividual;
import java.util.Iterator;
import binnie.botany.api.genetics.IFlowerColor;
import binnie.botany.api.genetics.IFlowerMutation;
import forestry.api.genetics.IAllele;
import binnie.botany.api.genetics.IColorMix;
import forestry.core.genetics.Chromosome;
import forestry.api.genetics.IChromosome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTBase;
import binnie.core.util.I18N;
import net.minecraft.util.text.TextFormatting;
import forestry.api.genetics.IChromosomeType;
import binnie.botany.api.genetics.EnumFlowerChromosome;
import java.util.List;
import binnie.botany.api.genetics.IAlleleFlowerSpecies;
import binnie.botany.core.BotanyCore;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import binnie.botany.api.genetics.IFlowerGenome;
import binnie.botany.api.genetics.IFlower;
import forestry.core.genetics.Individual;

public class Flower extends Individual implements IFlower
{
    private final IFlowerGenome genome;
    @Nullable
    private IFlowerGenome mate;
    private int age;
    private boolean wilting;
    private boolean flowered;
    
    public Flower(final NBTTagCompound compound) {
        super(compound);
        if (compound.func_74764_b("Age")) {
            this.age = compound.func_74762_e("Age");
        }
        else {
            this.age = 0;
        }
        this.wilting = (compound.func_74764_b("Wilt") && compound.func_74767_n("Wilt"));
        if (compound.func_74764_b("Flowered")) {
            this.flowered = compound.func_74767_n("Flowered");
        }
        else {
            this.flowered = (this.age > 0);
        }
        if (compound.func_74764_b("Genome")) {
            this.genome = new FlowerGenome(compound.func_74775_l("Genome"));
        }
        else {
            this.genome = BotanyCore.getFlowerRoot().templateAsGenome(BotanyCore.getFlowerRoot().getDefaultTemplate());
        }
        if (compound.func_74764_b("Mate")) {
            this.mate = new FlowerGenome(compound.func_74775_l("Mate"));
        }
    }
    
    public Flower(final IFlowerGenome genome, final int age) {
        this.genome = genome;
        this.age = age;
        this.wilting = false;
        this.flowered = (age > 0);
    }
    
    public String getDisplayName() {
        final IAlleleFlowerSpecies species = this.getGenome().getPrimary();
        String name = species.getAlleleName();
        if (this.age == 0) {
            name += "";
        }
        return name;
    }
    
    public void addTooltip(final List<String> list) {
        final IAlleleFlowerSpecies primary = this.genome.getPrimary();
        final IAlleleFlowerSpecies secondary = this.genome.getSecondary();
        if (!this.isPureBred((IChromosomeType)EnumFlowerChromosome.SPECIES)) {
            list.add(TextFormatting.BLUE + I18N.localise("for.flowers.hybrid", primary.getAlleleName(), secondary.getAlleleName()));
        }
        list.add(TextFormatting.GOLD + I18N.localise("item.botany.flower.age", this.getAge()));
        list.add(TextFormatting.GREEN + "T: " + this.getGenome().getPrimary().getTemperature() + " / " + this.getGenome().getToleranceTemperature());
        list.add(TextFormatting.AQUA + "M: " + this.getGenome().getPrimary().getMoisture() + " / " + this.getGenome().getToleranceMoisture());
        list.add(TextFormatting.AQUA + "pH: " + this.getGenome().getPrimary().getHumidity() + " / " + this.getGenome().getTolerancePH());
        list.add(TextFormatting.GOLD + "Fert: " + this.getGenome().getFertility() + 'x');
    }
    
    public String getIdent() {
        return this.getGenome().getPrimary().getUID();
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
        super.writeToNBT(compound);
        compound.func_74768_a("Age", this.age);
        compound.func_74757_a("Wilt", this.wilting);
        compound.func_74757_a("Flowered", this.flowered);
        final NBTTagCompound compoundGenome = new NBTTagCompound();
        this.genome.writeToNBT(compoundGenome);
        compound.func_74782_a("Genome", (NBTBase)compoundGenome);
        if (this.mate != null) {
            final NBTTagCompound compundMate = new NBTTagCompound();
            this.mate.writeToNBT(compundMate);
            compound.func_74782_a("Mate", (NBTBase)compundMate);
        }
        return compound;
    }
    
    public IFlowerGenome getGenome() {
        return this.genome;
    }
    
    public void mate(final IFlower other) {
        this.mate = new FlowerGenome(other.getGenome().getChromosomes());
    }
    
    @Nullable
    public IFlowerGenome getMate() {
        return this.mate;
    }
    
    public IFlower copy() {
        final NBTTagCompound compound = new NBTTagCompound();
        this.writeToNBT(compound);
        return new Flower(compound);
    }
    
    public int getAge() {
        return this.age;
    }
    
    public void setAge(final int i) {
        this.age = i;
    }
    
    public void age() {
        if (this.age < 15) {
            ++this.age;
        }
    }
    
    public int getMaxAge() {
        return this.getGenome().getLifespan();
    }
    
    public boolean isWilted() {
        return this.wilting;
    }
    
    public void setWilted(final boolean wilted) {
        this.wilting = wilted;
    }
    
    public boolean hasFlowered() {
        return this.flowered;
    }
    
    public void setFlowered(final boolean flowered) {
        this.flowered = flowered;
    }
    
    public void removeMate() {
        this.mate = null;
    }
    
    public IFlower getOffspring(final World world, final BlockPos pos) {
        if (this.mate != null) {
            final IChromosome[] chromosomes = new IChromosome[this.genome.getChromosomes().length];
            final IChromosome[] parentFirst = this.mutateSpecies(world, pos, this.genome, this.mate);
            final IChromosome[] parentSecond = this.mutateSpecies(world, pos, this.mate, this.genome);
            for (int i = 0; i < parentFirst.length; ++i) {
                if (parentFirst[i] != null && parentSecond[i] != null) {
                    chromosomes[i] = Chromosome.inheritChromosome(world.field_73012_v, parentFirst[i], parentSecond[i]);
                }
            }
            return new Flower(new FlowerGenome(chromosomes), 0);
        }
        final NBTTagCompound nbt = new NBTTagCompound();
        this.writeToNBT(nbt);
        return new Flower(nbt);
    }
    
    private IChromosome[] mutateSpecies(final World world, final BlockPos pos, final IFlowerGenome genomeFirst, final IFlowerGenome genomeSecond) {
        IChromosome[] parentFirst = genomeFirst.getChromosomes();
        final IChromosome[] parentSecond = genomeSecond.getChromosomes();
        IAlleleFlowerSpecies alleleFirst;
        IAlleleFlowerSpecies alleleSecond;
        IFlowerGenome genome0;
        IFlowerGenome genome2;
        if (world.field_73012_v.nextBoolean()) {
            alleleFirst = (IAlleleFlowerSpecies)parentFirst[EnumFlowerChromosome.SPECIES.ordinal()].getPrimaryAllele();
            alleleSecond = (IAlleleFlowerSpecies)parentSecond[EnumFlowerChromosome.SPECIES.ordinal()].getSecondaryAllele();
            genome0 = genomeFirst;
            genome2 = genomeSecond;
        }
        else {
            alleleFirst = (IAlleleFlowerSpecies)parentSecond[EnumFlowerChromosome.SPECIES.ordinal()].getPrimaryAllele();
            alleleSecond = (IAlleleFlowerSpecies)parentFirst[EnumFlowerChromosome.SPECIES.ordinal()].getSecondaryAllele();
            genome0 = genomeSecond;
            genome2 = genomeFirst;
        }
        IFlowerColor colorFirst = genome0.getPrimaryColor();
        IFlowerColor colorSecond = genome2.getPrimaryColor();
        if (colorFirst != colorSecond) {
            for (final IColorMix mutation : BotanyCore.getFlowerRoot().getColorMixes(true)) {
                if (mutation.isMutation(colorFirst, colorSecond) && world.field_73012_v.nextFloat() * 100.0f < mutation.getChance()) {
                    parentFirst[EnumFlowerChromosome.PRIMARY.ordinal()] = (IChromosome)new Chromosome((IAllele)mutation.getResult().getAllele());
                }
            }
        }
        colorFirst = genome0.getSecondaryColor();
        colorSecond = genome2.getSecondaryColor();
        if (colorFirst != colorSecond) {
            for (final IColorMix mutation : BotanyCore.getFlowerRoot().getColorMixes(true)) {
                if (mutation.isMutation(colorFirst, colorSecond) && world.field_73012_v.nextFloat() * 100.0f < mutation.getChance()) {
                    parentFirst[EnumFlowerChromosome.SECONDARY.ordinal()] = (IChromosome)new Chromosome((IAllele)mutation.getResult().getAllele());
                }
            }
        }
        colorFirst = genome0.getStemColor();
        colorSecond = genome2.getStemColor();
        if (colorFirst != colorSecond) {
            for (final IColorMix mutation : BotanyCore.getFlowerRoot().getColorMixes(true)) {
                if (mutation.isMutation(colorFirst, colorSecond) && world.field_73012_v.nextFloat() * 100.0f < mutation.getChance()) {
                    parentFirst[EnumFlowerChromosome.STEM.ordinal()] = (IChromosome)new Chromosome((IAllele)mutation.getResult().getAllele());
                }
            }
        }
        IChromosome[] template = null;
        for (final IFlowerMutation mutation2 : BotanyCore.getFlowerRoot().getMutations(false)) {
            if (mutation2.getAllele0().equals(alleleFirst) && mutation2.getAllele1().equals(alleleSecond)) {
                final float chance = mutation2.getChance(world, pos, alleleFirst, alleleSecond, genome0, genome2);
                if (chance > 0.0f && world.field_73012_v.nextFloat() * 100.0f < chance) {
                    template = BotanyCore.getFlowerRoot().templateAsChromosomes(mutation2.getTemplate());
                    break;
                }
                continue;
            }
        }
        if (template != null) {
            parentFirst = template;
        }
        return parentFirst;
    }
}
