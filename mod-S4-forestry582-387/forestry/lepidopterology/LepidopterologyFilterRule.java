// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology;

import forestry.api.genetics.IChromosomeType;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import forestry.sorting.DefaultFilterRuleType;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.api.genetics.IIndividual;
import forestry.api.lepidopterology.IButterfly;
import forestry.api.genetics.IFilterData;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.IFilterRuleType;
import forestry.api.genetics.IFilterRule;

public enum LepidopterologyFilterRule implements IFilterRule
{
    PURE_BREED((IFilterRuleType)DefaultFilterRuleType.PURE_BREED) {
        @Override
        protected boolean isValid(final IButterfly butterfly) {
            return butterfly.isPureBred(EnumButterflyChromosome.SPECIES);
        }
    }, 
    NOCTURNAL((IFilterRuleType)DefaultFilterRuleType.NOCTURNAL) {
        @Override
        protected boolean isValid(final IButterfly butterfly) {
            return butterfly.getGenome().getNocturnal();
        }
    }, 
    PURE_NOCTURNAL((IFilterRuleType)DefaultFilterRuleType.PURE_NOCTURNAL) {
        @Override
        protected boolean isValid(final IButterfly butterfly) {
            return butterfly.getGenome().getNocturnal() && butterfly.isPureBred(EnumButterflyChromosome.NOCTURNAL);
        }
    }, 
    FLYER((IFilterRuleType)DefaultFilterRuleType.FLYER) {
        @Override
        protected boolean isValid(final IButterfly butterfly) {
            return butterfly.getGenome().getTolerantFlyer();
        }
    }, 
    PURE_FLYER((IFilterRuleType)DefaultFilterRuleType.PURE_FLYER) {
        @Override
        protected boolean isValid(final IButterfly butterfly) {
            return butterfly.getGenome().getTolerantFlyer() && butterfly.isPureBred(EnumButterflyChromosome.TOLERANT_FLYER);
        }
    };
    
    private LepidopterologyFilterRule(final IFilterRuleType rule) {
        rule.addLogic(this);
    }
    
    public static void init() {
    }
    
    @Override
    public boolean isValid(final ItemStack itemStack, final IFilterData data) {
        if (!data.isPresent()) {
            return false;
        }
        final IIndividual individual = data.getIndividual();
        return individual instanceof IButterfly && this.isValid((IButterfly)individual);
    }
    
    protected boolean isValid(final IButterfly butterfly) {
        return false;
    }
    
    @Override
    public String getRootUID() {
        return ButterflyManager.butterflyRoot.getUID();
    }
}
