// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics;

import forestry.api.genetics.IChromosomeType;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.genetics.IIndividual;

public abstract class Individual implements IIndividual
{
    protected boolean isAnalyzed;
    
    protected Individual() {
        this.isAnalyzed = false;
    }
    
    protected Individual(final NBTTagCompound nbt) {
        this.isAnalyzed = nbt.func_74767_n("IsAnalyzed");
    }
    
    @Override
    public boolean isAnalyzed() {
        return this.isAnalyzed;
    }
    
    @Override
    public boolean analyze() {
        return !this.isAnalyzed && (this.isAnalyzed = true);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74757_a("IsAnalyzed", this.isAnalyzed);
        return nbttagcompound;
    }
    
    @Override
    public String getIdent() {
        return this.getGenome().getPrimary().getUID();
    }
    
    @Override
    public String getDisplayName() {
        return this.getGenome().getPrimary().getAlleleName();
    }
    
    @Override
    public boolean hasEffect() {
        return this.getGenome().getPrimary().hasEffect();
    }
    
    @Override
    public boolean isSecret() {
        return this.getGenome().getPrimary().isSecret();
    }
    
    @Override
    public boolean isGeneticEqual(final IIndividual other) {
        return this.getGenome().isGeneticEqual(other.getGenome());
    }
    
    @Override
    public boolean isPureBred(final IChromosomeType chromosomeType) {
        return this.getGenome().getActiveAllele(chromosomeType).getUID().equals(this.getGenome().getInactiveAllele(chromosomeType).getUID());
    }
}
