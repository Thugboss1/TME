// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import forestry.api.apiculture.EnumBeeChromosome;
import forestry.core.genetics.alleles.AlleleHelper;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.apiculture.IBee;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.genetics.IAllele;

public abstract class BeeVariation implements IBeeDefinition
{
    private final IAllele[] template;
    private final IBeeGenome genome;
    
    protected BeeVariation(final IBeeDefinition bee) {
        this.initializeTemplate(this.template = bee.getTemplate());
        this.genome = BeeManager.beeRoot.templateAsGenome(this.template);
    }
    
    protected abstract void initializeTemplate(final IAllele[] p0);
    
    @Override
    public IAllele[] getTemplate() {
        return this.template;
    }
    
    @Override
    public IBeeGenome getGenome() {
        return this.genome;
    }
    
    @Override
    public IBee getIndividual() {
        return new Bee(this.genome);
    }
    
    @Override
    public final ItemStack getMemberStack(final EnumBeeType beeType) {
        final IBee bee = this.getIndividual();
        return BeeManager.beeRoot.getMemberStack(bee, beeType);
    }
    
    public static class RainResist extends BeeVariation
    {
        public RainResist(final IBeeDefinition bee) {
            super(bee);
        }
        
        @Override
        protected void initializeTemplate(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.TOLERATES_RAIN, true);
        }
    }
}
