// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.circuits;

import forestry.core.utils.Translator;
import forestry.api.circuits.ICircuitSocketType;
import forestry.api.circuits.ICircuitLayout;

public class CircuitLayout implements ICircuitLayout
{
    private final String uid;
    private final ICircuitSocketType socketType;
    
    public CircuitLayout(final String uid, final ICircuitSocketType socketType) {
        this.uid = uid;
        this.socketType = socketType;
    }
    
    @Override
    public String getUID() {
        return "forestry." + this.uid;
    }
    
    @Override
    public String getName() {
        return Translator.translateToLocal("for.circuit.layout." + this.uid + ".name");
    }
    
    @Override
    public String getUsage() {
        return Translator.translateToLocal("for.circuit.layout." + this.uid + ".usage");
    }
    
    @Override
    public ICircuitSocketType getSocketType() {
        return this.socketType;
    }
}
