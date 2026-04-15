// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.circuit;

import forestry.api.circuits.ICircuitSocketType;

public enum BinnieCircuitSocketType implements ICircuitSocketType
{
    STIMULATOR("binnie.extrabees.stimulator");
    
    private final String uid;
    
    private BinnieCircuitSocketType(final String uid) {
        this.uid = uid;
    }
    
    public String getUid() {
        return this.uid;
    }
    
    public boolean equals(final ICircuitSocketType socketType) {
        return this.uid.equals(socketType.getUid());
    }
}
