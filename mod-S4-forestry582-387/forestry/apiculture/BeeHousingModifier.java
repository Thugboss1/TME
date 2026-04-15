// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import javax.annotation.Nullable;
import java.util.Iterator;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.IBeeModifier;

public class BeeHousingModifier implements IBeeModifier
{
    private final IBeeHousing beeHousing;
    
    public BeeHousingModifier(final IBeeHousing beeHousing) {
        this.beeHousing = beeHousing;
    }
    
    @Override
    public float getTerritoryModifier(final IBeeGenome genome, final float currentModifier) {
        float modifierValue = 1.0f;
        for (final IBeeModifier modifier : this.beeHousing.getBeeModifiers()) {
            modifierValue *= modifier.getTerritoryModifier(genome, modifierValue * currentModifier);
        }
        return modifierValue;
    }
    
    @Override
    public float getMutationModifier(final IBeeGenome genome, final IBeeGenome mate, final float currentModifier) {
        float modifierValue = 1.0f;
        for (final IBeeModifier modifier : this.beeHousing.getBeeModifiers()) {
            modifierValue *= modifier.getMutationModifier(genome, mate, modifierValue * currentModifier);
        }
        return modifierValue;
    }
    
    @Override
    public float getLifespanModifier(final IBeeGenome genome, @Nullable final IBeeGenome mate, final float currentModifier) {
        float modifierValue = 1.0f;
        for (final IBeeModifier modifier : this.beeHousing.getBeeModifiers()) {
            modifierValue *= modifier.getLifespanModifier(genome, mate, modifierValue * currentModifier);
        }
        return modifierValue;
    }
    
    @Override
    public float getProductionModifier(final IBeeGenome genome, final float currentModifier) {
        float modifierValue = 1.0f;
        for (final IBeeModifier modifier : this.beeHousing.getBeeModifiers()) {
            modifierValue *= modifier.getProductionModifier(genome, modifierValue * currentModifier);
        }
        return modifierValue;
    }
    
    @Override
    public float getFloweringModifier(final IBeeGenome genome, final float currentModifier) {
        float modifierValue = 1.0f;
        for (final IBeeModifier modifier : this.beeHousing.getBeeModifiers()) {
            modifierValue *= modifier.getFloweringModifier(genome, modifierValue * currentModifier);
        }
        return modifierValue;
    }
    
    @Override
    public float getGeneticDecay(final IBeeGenome genome, final float currentModifier) {
        float modifierValue = 1.0f;
        for (final IBeeModifier modifier : this.beeHousing.getBeeModifiers()) {
            modifierValue *= modifier.getGeneticDecay(genome, modifierValue * currentModifier);
        }
        return modifierValue;
    }
    
    @Override
    public boolean isSealed() {
        for (final IBeeModifier modifier : this.beeHousing.getBeeModifiers()) {
            if (modifier.isSealed()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isSelfLighted() {
        for (final IBeeModifier modifier : this.beeHousing.getBeeModifiers()) {
            if (modifier.isSelfLighted()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isSunlightSimulated() {
        for (final IBeeModifier modifier : this.beeHousing.getBeeModifiers()) {
            if (modifier.isSunlightSimulated()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isHellish() {
        for (final IBeeModifier modifier : this.beeHousing.getBeeModifiers()) {
            if (modifier.isHellish()) {
                return true;
            }
        }
        return false;
    }
}
