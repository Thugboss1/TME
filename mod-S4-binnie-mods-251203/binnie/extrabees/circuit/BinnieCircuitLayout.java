// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.circuit;

import binnie.core.util.I18N;
import binnie.core.ModId;
import forestry.api.circuits.ChipsetManager;
import forestry.api.circuits.ICircuitSocketType;
import forestry.api.circuits.ICircuitLayout;

public class BinnieCircuitLayout implements ICircuitLayout
{
    private final String uid;
    private final ICircuitSocketType socketType;
    
    public BinnieCircuitLayout(final String uid, final ICircuitSocketType socketType) {
        this.uid = uid;
        this.socketType = socketType;
        ChipsetManager.circuitRegistry.registerLayout((ICircuitLayout)this);
    }
    
    public String getUID() {
        return "binnie.circuitLayout" + this.uid;
    }
    
    public String getName() {
        return I18N.localise(ModId.EXTRA_BEES, "circuit.layout." + this.uid.toLowerCase(), new Object[0]);
    }
    
    public String getUsage() {
        return I18N.localise(ModId.EXTRA_BEES, "circuit.layout." + this.uid.toLowerCase() + ".usage", new Object[0]);
    }
    
    public ICircuitSocketType getSocketType() {
        return this.socketType;
    }
}
