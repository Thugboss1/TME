// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines.transmission;

import binnie.core.machines.IMachine;
import binnie.core.machines.power.ComponentPowerReceptor;
import binnie.core.machines.Machine;
import binnie.core.gui.minecraft.IMachineInformation;
import binnie.extrabees.machines.ExtraBeeMachines;

public class AlvearyTransmission extends ExtraBeeMachines.AlvearyPackage implements IMachineInformation
{
    public AlvearyTransmission() {
        super("transmission");
    }
    
    @Override
    public void createMachine(final Machine machine) {
        new ComponentPowerReceptor(machine, 1000);
        new ComponentTransmission(machine);
    }
}
