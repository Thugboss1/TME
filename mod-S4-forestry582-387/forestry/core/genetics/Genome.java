// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics;

import com.google.common.base.MoreObjects;
import java.util.Arrays;
import net.minecraft.nbt.NBTBase;
import forestry.core.utils.Log;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagList;
import forestry.api.genetics.IAlleleSpecies;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.genetics.IChromosome;
import forestry.api.genetics.IGenome;

public abstract class Genome implements IGenome
{
    private static final String SLOT_TAG = "Slot";
    private final IChromosome[] chromosomes;
    
    protected Genome(final NBTTagCompound nbttagcompound) {
        this.chromosomes = getChromosomes(nbttagcompound, this.getSpeciesRoot());
    }
    
    protected Genome(final IChromosome[] chromosomes) {
        this.checkChromosomes(chromosomes);
        this.chromosomes = chromosomes;
    }
    
    private void checkChromosomes(final IChromosome[] chromosomes) {
        if (chromosomes.length != this.getDefaultTemplate().length) {
            final String message = String.format("Tried to create a genome for '%s' from an invalid chromosome template.\n%s", this.getSpeciesRoot().getUID(), this.chromosomesToString(chromosomes));
            throw new IllegalArgumentException(message);
        }
        final IChromosomeType[] karyotype = this.getSpeciesRoot().getKaryotype();
        for (int i = 0; i < karyotype.length; ++i) {
            final IChromosomeType chromosomeType = karyotype[i];
            final IChromosome chromosome = chromosomes[i];
            if (chromosome == null) {
                final String message2 = String.format("Tried to create a genome for '%s' from an invalid chromosome template. Missing chromosome '%s'.\n%s", this.getSpeciesRoot().getUID(), chromosomeType.getName(), this.chromosomesToString(chromosomes));
                throw new IllegalArgumentException(message2);
            }
            final IAllele primary = chromosome.getPrimaryAllele();
            if (primary == null) {
                final String message3 = String.format("Tried to create a genome for '%s' from an invalid chromosome template. Missing primary allele for '%s'.\n%s", this.getSpeciesRoot().getUID(), chromosomeType.getName(), this.chromosomesToString(chromosomes));
                throw new IllegalArgumentException(message3);
            }
            final IAllele secondary = chromosome.getSecondaryAllele();
            if (secondary == null) {
                final String message4 = String.format("Tried to create a genome for '%s' from an invalid chromosome template. Missing secondary allele for '%s'.\n%s", this.getSpeciesRoot().getUID(), chromosomeType.getName(), this.chromosomesToString(chromosomes));
                throw new IllegalArgumentException(message4);
            }
            final Class<? extends IAllele> chromosomeAlleleClass = chromosomeType.getAlleleClass();
            if (!chromosomeAlleleClass.isAssignableFrom(primary.getClass())) {
                final String message5 = String.format("Tried to create a genome for '%s' from an invalid chromosome template. Incorrect type for primary allele '%s'.\n%s.", this.getSpeciesRoot().getUID(), chromosomeType.getName(), this.chromosomesToString(chromosomes));
                throw new IllegalArgumentException(message5);
            }
            if (!chromosomeAlleleClass.isAssignableFrom(secondary.getClass())) {
                final String message5 = String.format("Tried to create a genome for '%s' from an invalid chromosome template. Incorrect type for secondary allele '%s'.\n%s.", this.getSpeciesRoot().getUID(), chromosomeType.getName(), this.chromosomesToString(chromosomes));
                throw new IllegalArgumentException(message5);
            }
        }
    }
    
    private String chromosomesToString(final IChromosome[] chromosomes) {
        final StringBuilder stringBuilder = new StringBuilder();
        final IChromosomeType[] karyotype = this.getSpeciesRoot().getKaryotype();
        for (int i = 0; i < chromosomes.length; ++i) {
            final IChromosomeType chromosomeType = karyotype[i];
            final IChromosome chromosome = chromosomes[i];
            stringBuilder.append(chromosomeType.getName()).append(": ").append(chromosome).append("\n");
        }
        return stringBuilder.toString();
    }
    
    private IAllele[] getDefaultTemplate() {
        return this.getSpeciesRoot().getDefaultTemplate();
    }
    
    @Nullable
    public static IAlleleSpecies getSpeciesDirectly(final ISpeciesRoot speciesRoot, final ItemStack itemStack) {
        final NBTTagCompound nbtTagCompound = itemStack.func_77978_p();
        if (nbtTagCompound == null) {
            return null;
        }
        final NBTTagCompound genomeNBT = nbtTagCompound.func_74775_l("Genome");
        if (genomeNBT.func_82582_d()) {
            return null;
        }
        final NBTTagList chromosomesNBT = genomeNBT.func_150295_c("Chromosomes", 10);
        if (chromosomesNBT.func_82582_d()) {
            return null;
        }
        final NBTTagCompound chromosomeNBT = chromosomesNBT.func_150305_b(0);
        final Chromosome chromosome = Chromosome.create(null, null, speciesRoot.getSpeciesChromosomeType(), chromosomeNBT);
        final IAllele activeAllele = chromosome.getActiveAllele();
        if (!(activeAllele instanceof IAlleleSpecies)) {
            return null;
        }
        return (IAlleleSpecies)activeAllele;
    }
    
    @Nullable
    public static IAllele getSpeciesDirectly(final ItemStack itemStack, final IChromosomeType chromosomeType, final boolean active) {
        final NBTTagCompound nbtTagCompound = itemStack.func_77978_p();
        if (nbtTagCompound == null) {
            return null;
        }
        final NBTTagCompound genomeNBT = nbtTagCompound.func_74775_l("Genome");
        if (genomeNBT.func_82582_d()) {
            return null;
        }
        final NBTTagList chromosomesNBT = genomeNBT.func_150295_c("Chromosomes", 10);
        if (chromosomesNBT.func_82582_d()) {
            return null;
        }
        final NBTTagCompound chromosomeNBT = chromosomesNBT.func_150305_b(0);
        final Chromosome chromosome = Chromosome.create(null, null, chromosomeType, chromosomeNBT);
        return active ? chromosome.getActiveAllele() : chromosome.getInactiveAllele();
    }
    
    private static IChromosome getChromosome(final ItemStack itemStack, final IChromosomeType chromosomeType, final ISpeciesRoot speciesRoot) {
        NBTTagCompound nbtTagCompound = itemStack.func_77978_p();
        if (nbtTagCompound == null) {
            nbtTagCompound = new NBTTagCompound();
            itemStack.func_77982_d(nbtTagCompound);
        }
        NBTTagCompound genomeNbt = nbtTagCompound.func_74775_l("Genome");
        if (genomeNbt.func_82582_d()) {
            Log.error("Got a genetic item with no genome, setting it to a default value.", new Object[0]);
            genomeNbt = new NBTTagCompound();
            final IAllele[] defaultTemplate = speciesRoot.getDefaultTemplate();
            final IGenome genome = speciesRoot.templateAsGenome(defaultTemplate);
            genome.writeToNBT(genomeNbt);
            nbtTagCompound.func_74782_a("Genome", (NBTBase)genomeNbt);
        }
        final IChromosome[] chromosomes = getChromosomes(genomeNbt, speciesRoot);
        return chromosomes[chromosomeType.ordinal()];
    }
    
    private static IChromosome[] getChromosomes(final NBTTagCompound genomeNBT, final ISpeciesRoot speciesRoot) {
        final NBTTagList chromosomesNBT = genomeNBT.func_150295_c("Chromosomes", 10);
        final IChromosome[] chromosomes = new IChromosome[speciesRoot.getDefaultTemplate().length];
        String primarySpeciesUid = null;
        String secondarySpeciesUid = null;
        for (int i = 0; i < chromosomesNBT.func_74745_c(); ++i) {
            final NBTTagCompound chromosomeNBT = chromosomesNBT.func_150305_b(i);
            final byte chromosomeOrdinal = chromosomeNBT.func_74771_c("Slot");
            if (chromosomeOrdinal >= 0 && chromosomeOrdinal < chromosomes.length) {
                final IChromosomeType chromosomeType = speciesRoot.getKaryotype()[chromosomeOrdinal];
                final Chromosome chromosome = Chromosome.create(primarySpeciesUid, secondarySpeciesUid, chromosomeType, chromosomeNBT);
                chromosomes[chromosomeOrdinal] = chromosome;
                if (chromosomeOrdinal == speciesRoot.getSpeciesChromosomeType().ordinal()) {
                    primarySpeciesUid = chromosome.getPrimaryAllele().getUID();
                    secondarySpeciesUid = chromosome.getSecondaryAllele().getUID();
                }
            }
        }
        return chromosomes;
    }
    
    public static IAllele getAllele(final ItemStack itemStack, final IChromosomeType type, final boolean active) {
        IAllele allele = getSpeciesDirectly(itemStack, type, active);
        if (allele == null) {
            final IChromosome chromosome = getChromosome(itemStack, type, type.getSpeciesRoot());
            allele = (active ? chromosome.getActiveAllele() : chromosome.getInactiveAllele());
        }
        return allele;
    }
    
    @Nullable
    public static <A extends IAllele> A getAllele(final ItemStack itemStack, final IChromosomeType type, final boolean active, final Class<? extends A> alleleClass) {
        final IAllele allele = getAllele(itemStack, type, active);
        if (alleleClass.isInstance(allele)) {
            return (A)alleleClass.cast(allele);
        }
        return null;
    }
    
    protected static IAllele getActiveAllele(final ItemStack itemStack, final IChromosomeType chromosomeType, final ISpeciesRoot speciesRoot) {
        final IChromosome chromosome = getChromosome(itemStack, chromosomeType, speciesRoot);
        return chromosome.getActiveAllele();
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        final NBTTagList nbttaglist = new NBTTagList();
        for (int i = 0; i < this.chromosomes.length; ++i) {
            if (this.chromosomes[i] != null) {
                final NBTTagCompound nbttagcompound2 = new NBTTagCompound();
                nbttagcompound2.func_74774_a("Slot", (byte)i);
                this.chromosomes[i].writeToNBT(nbttagcompound2);
                nbttaglist.func_74742_a((NBTBase)nbttagcompound2);
            }
        }
        nbttagcompound.func_74782_a("Chromosomes", (NBTBase)nbttaglist);
        return nbttagcompound;
    }
    
    @Override
    public IChromosome[] getChromosomes() {
        return Arrays.copyOf(this.chromosomes, this.chromosomes.length);
    }
    
    @Override
    public IAllele getActiveAllele(final IChromosomeType chromosomeType) {
        return this.chromosomes[chromosomeType.ordinal()].getActiveAllele();
    }
    
    @Override
    public IAllele getInactiveAllele(final IChromosomeType chromosomeType) {
        return this.chromosomes[chromosomeType.ordinal()].getInactiveAllele();
    }
    
    @Override
    public boolean isGeneticEqual(final IGenome other) {
        final IChromosome[] genetics = other.getChromosomes();
        if (this.chromosomes.length != genetics.length) {
            return false;
        }
        for (int i = 0; i < this.chromosomes.length; ++i) {
            final IChromosome chromosome = this.chromosomes[i];
            final IChromosome otherChromosome = genetics[i];
            if (chromosome != null || otherChromosome != null) {
                if (chromosome == null || otherChromosome == null) {
                    return false;
                }
                if (!chromosome.getPrimaryAllele().getUID().equals(otherChromosome.getPrimaryAllele().getUID())) {
                    return false;
                }
                if (!chromosome.getSecondaryAllele().getUID().equals(otherChromosome.getSecondaryAllele().getUID())) {
                    return false;
                }
            }
        }
        return true;
    }
    
    @Override
    public String toString() {
        final MoreObjects.ToStringHelper toStringHelper = MoreObjects.toStringHelper((Object)this);
        int i = 0;
        for (final IChromosome chromosome : this.chromosomes) {
            toStringHelper.add(String.valueOf(i++), (Object)chromosome);
        }
        return toStringHelper.toString();
    }
}
