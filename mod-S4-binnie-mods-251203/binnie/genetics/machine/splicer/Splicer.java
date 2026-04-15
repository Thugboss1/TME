// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.splicer;

import forestry.api.genetics.IChromosome;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.ISpeciesRoot;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.apiculture.IBee;
import forestry.api.genetics.IAllele;
import com.google.common.base.Preconditions;
import forestry.api.genetics.AlleleManager;
import net.minecraft.item.ItemStack;
import binnie.core.api.genetics.IGene;

public class Splicer
{
    public static final int SLOT_SERUM_VIAL = 0;
    public static final int[] SLOT_SERUM_RESERVE;
    public static final int[] SLOT_SERUM_EXPENDED;
    public static final int[] SLOT_RESERVE;
    public static final int SLOT_TARGET = 9;
    public static final int[] SLOT_FINISHED;
    
    public static void setGene(final IGene gene, final ItemStack target, final boolean setPrimary, final boolean setSecondary) {
        final int chromosomeID = gene.getChromosome().ordinal();
        final Class<? extends IAllele> cls = gene.getChromosome().getAlleleClass();
        if (!cls.isInstance(gene.getAllele())) {
            return;
        }
        final NBTTagCompound targetTag = target.func_77978_p();
        NBTTagCompound mate = null;
        if (targetTag != null && targetTag.func_74764_b("Mate")) {
            mate = targetTag.func_74775_l("Mate").func_74737_b();
        }
        final ISpeciesRoot speciesRoot = AlleleManager.alleleRegistry.getSpeciesRoot(target);
        Preconditions.checkNotNull((Object)speciesRoot);
        final IIndividual original = speciesRoot.getMember(target);
        Preconditions.checkNotNull((Object)original);
        final IChromosome[] chromosomes = original.getGenome().getChromosomes();
        final IAllele[] primaryAlleles = new IAllele[chromosomes.length];
        final IAllele[] secondaryAlleles = new IAllele[chromosomes.length];
        for (int i = 0; i < chromosomes.length; ++i) {
            final IChromosome chromosome = chromosomes[i];
            if (i == chromosomeID && setPrimary) {
                primaryAlleles[i] = gene.getAllele();
            }
            else {
                primaryAlleles[i] = chromosome.getPrimaryAllele();
            }
            if (i == chromosomeID && setSecondary) {
                secondaryAlleles[i] = gene.getAllele();
            }
            else {
                secondaryAlleles[i] = chromosome.getSecondaryAllele();
            }
        }
        final IIndividual individual = speciesRoot.templateAsIndividual(primaryAlleles, secondaryAlleles);
        if (original.isAnalyzed()) {
            individual.analyze();
        }
        if (original instanceof IBee) {
            final IBee individualBee = (IBee)individual;
            final IBee originalBee = (IBee)original;
            individualBee.setIsNatural(originalBee.isNatural());
        }
        final NBTTagCompound nbt = new NBTTagCompound();
        individual.writeToNBT(nbt);
        if (mate != null) {
            nbt.func_74782_a("Mate", (NBTBase)mate);
        }
        target.func_77982_d(nbt);
    }
    
    static {
        SLOT_SERUM_RESERVE = new int[] { 1, 2 };
        SLOT_SERUM_EXPENDED = new int[] { 3, 4 };
        SLOT_RESERVE = new int[] { 5, 6, 7, 8, 9 };
        SLOT_FINISHED = new int[] { 10, 11, 12, 13 };
    }
}
