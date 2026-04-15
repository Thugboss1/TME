// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines.rainshield;

import binnie.core.machines.Machine;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;
import binnie.extrabees.utils.ComponentBeeModifier;

public class ComponentRainShield extends ComponentBeeModifier implements IBeeModifier, IBeeListener
{
    public ComponentRainShield(final Machine machine) {
        super(machine);
    }
    
    @Override
    public boolean isSealed() {
        return true;
    }
}
