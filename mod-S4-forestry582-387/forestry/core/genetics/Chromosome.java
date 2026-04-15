// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics;

import java.util.Random;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleManager;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.genetics.IChromosomeType;
import javax.annotation.Nullable;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosome;

public class Chromosome implements IChromosome
{
    private static final String UID0_TAG = "UID0";
    private static final String UID1_TAG = "UID1";
    private final IAllele primary;
    private final IAllele secondary;
    
    public static Chromosome create(@Nullable final String primarySpeciesUid, @Nullable final String secondarySpeciesUid, final IChromosomeType chromosomeType, final NBTTagCompound nbt) {
        IAllele primary = AlleleManager.alleleRegistry.getAllele(nbt.func_74779_i("UID0"));
        IAllele secondary = AlleleManager.alleleRegistry.getAllele(nbt.func_74779_i("UID1"));
        primary = validateAllele(primarySpeciesUid, chromosomeType, primary);
        secondary = validateAllele(secondarySpeciesUid, chromosomeType, secondary);
        return new Chromosome(primary, secondary);
    }
    
    private static IAllele validateAllele(@Nullable final String speciesUid, final IChromosomeType chromosomeType, @Nullable final IAllele allele) {
        if (!chromosomeType.getAlleleClass().isInstance(allele)) {
            final ISpeciesRoot speciesRoot = chromosomeType.getSpeciesRoot();
            IAllele[] template = null;
            if (speciesUid != null) {
                template = speciesRoot.getTemplate(speciesUid);
            }
            if (template == null) {
                template = speciesRoot.getDefaultTemplate();
            }
            return template[chromosomeType.ordinal()];
        }
        return allele;
    }
    
    public Chromosome(final IAllele allele) {
        this.secondary = allele;
        this.primary = allele;
    }
    
    public Chromosome(final IAllele primary, final IAllele secondary) {
        this.primary = primary;
        this.secondary = secondary;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74778_a("UID0", this.primary.getUID());
        nbttagcompound.func_74778_a("UID1", this.secondary.getUID());
        return nbttagcompound;
    }
    
    @Override
    public IAllele getPrimaryAllele() {
        return this.primary;
    }
    
    @Override
    public IAllele getSecondaryAllele() {
        return this.secondary;
    }
    
    @Override
    public IAllele getActiveAllele() {
        if (this.primary.isDominant()) {
            return this.primary;
        }
        if (this.secondary.isDominant()) {
            return this.secondary;
        }
        return this.primary;
    }
    
    @Override
    public IAllele getInactiveAllele() {
        if (!this.secondary.isDominant()) {
            return this.secondary;
        }
        if (!this.primary.isDominant()) {
            return this.primary;
        }
        return this.secondary;
    }
    
    public static IChromosome inheritChromosome(final Random rand, final IChromosome parent1, final IChromosome parent2) {
        IAllele choice1;
        if (rand.nextBoolean()) {
            choice1 = parent1.getPrimaryAllele();
        }
        else {
            choice1 = parent1.getSecondaryAllele();
        }
        IAllele choice2;
        if (rand.nextBoolean()) {
            choice2 = parent2.getPrimaryAllele();
        }
        else {
            choice2 = parent2.getSecondaryAllele();
        }
        if (rand.nextBoolean()) {
            return new Chromosome(choice1, choice2);
        }
        return new Chromosome(choice2, choice1);
    }
    
    @Override
    public String toString() {
        return "{" + this.primary + ", " + this.secondary + "}";
    }
}
