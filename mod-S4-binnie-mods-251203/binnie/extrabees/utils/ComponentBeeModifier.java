// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.utils;

import forestry.api.genetics.IIndividual;
import javax.annotation.Nullable;
import forestry.api.apiculture.IBeeGenome;
import binnie.core.machines.IMachine;
import binnie.core.machines.Machine;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;
import binnie.core.machines.MachineComponent;

public class ComponentBeeModifier extends MachineComponent implements IBeeModifier, IBeeListener
{
    public ComponentBeeModifier(final Machine machine) {
        super(machine);
    }
    
    public float getTerritoryModifier(final IBeeGenome genome, final float currentModifier) {
        return 1.0f;
    }
    
    public float getMutationModifier(final IBeeGenome genome, final IBeeGenome mate, final float currentModifier) {
        return 1.0f;
    }
    
    public float getLifespanModifier(final IBeeGenome genome, @Nullable final IBeeGenome mate, final float currentModifier) {
        return 1.0f;
    }
    
    public float getProductionModifier(final IBeeGenome genome, final float currentModifier) {
        return 1.0f;
    }
    
    public float getFloweringModifier(final IBeeGenome genome, final float currentModifier) {
        return 1.0f;
    }
    
    public boolean isSealed() {
        return false;
    }
    
    public boolean isSelfLighted() {
        return false;
    }
    
    public boolean isSunlightSimulated() {
        return false;
    }
    
    public boolean isHellish() {
        return false;
    }
    
    public void wearOutEquipment(final int amount) {
    }
    
    public float getGeneticDecay(final IBeeGenome genome, final float currentModifier) {
        return 1.0f;
    }
    
    public boolean onPollenRetrieved(final IIndividual individual) {
        return false;
    }
    
    public void onQueenDeath() {
    }
}
