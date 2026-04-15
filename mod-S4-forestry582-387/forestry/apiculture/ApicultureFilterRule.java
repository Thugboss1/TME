// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import forestry.api.genetics.IChromosomeType;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.sorting.DefaultFilterRuleType;
import forestry.api.apiculture.BeeManager;
import forestry.api.genetics.IIndividual;
import forestry.api.apiculture.IBee;
import forestry.api.genetics.IFilterData;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.IFilterRuleType;
import forestry.api.genetics.IFilterRule;

public enum ApicultureFilterRule implements IFilterRule
{
    PURE_BREED((IFilterRuleType)DefaultFilterRuleType.PURE_BREED) {
        @Override
        protected boolean isValid(final IBee bee) {
            return bee.isPureBred(EnumBeeChromosome.SPECIES);
        }
    }, 
    NOCTURNAL((IFilterRuleType)DefaultFilterRuleType.NOCTURNAL) {
        @Override
        protected boolean isValid(final IBee bee) {
            return bee.getGenome().getNeverSleeps();
        }
    }, 
    PURE_NOCTURNAL((IFilterRuleType)DefaultFilterRuleType.PURE_NOCTURNAL) {
        @Override
        protected boolean isValid(final IBee bee) {
            return bee.getGenome().getNeverSleeps() && bee.isPureBred(EnumBeeChromosome.NEVER_SLEEPS);
        }
    }, 
    FLYER((IFilterRuleType)DefaultFilterRuleType.FLYER) {
        @Override
        protected boolean isValid(final IBee bee) {
            return bee.getGenome().getToleratesRain();
        }
    }, 
    PURE_FLYER((IFilterRuleType)DefaultFilterRuleType.PURE_FLYER) {
        @Override
        protected boolean isValid(final IBee bee) {
            return bee.getGenome().getToleratesRain() && bee.isPureBred(EnumBeeChromosome.TOLERATES_RAIN);
        }
    }, 
    CAVE((IFilterRuleType)DefaultFilterRuleType.CAVE) {
        @Override
        protected boolean isValid(final IBee bee) {
            return bee.getGenome().getCaveDwelling();
        }
    }, 
    PURE_CAVE((IFilterRuleType)DefaultFilterRuleType.PURE_CAVE) {
        @Override
        protected boolean isValid(final IBee bee) {
            return bee.getGenome().getCaveDwelling() && bee.isPureBred(EnumBeeChromosome.CAVE_DWELLING);
        }
    };
    
    private ApicultureFilterRule(final IFilterRuleType rule) {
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
        return individual instanceof IBee && this.isValid((IBee)individual);
    }
    
    protected boolean isValid(final IBee bee) {
        return false;
    }
    
    @Override
    public String getRootUID() {
        return BeeManager.beeRoot.getUID();
    }
}
