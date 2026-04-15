// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.circuits;

public enum CircuitSocketType implements ICircuitSocketType
{
    NONE("none"), 
    FARM("forestry.farm"), 
    ELECTRIC_ENGINE("forestry.electric.engine"), 
    MACHINE("forestry.machine");
    
    private final String uid;
    
    private CircuitSocketType(final String uid) {
        this.uid = uid;
    }
    
    @Override
    public String getUid() {
        return this.uid;
    }
    
    @Override
    public boolean equals(final ICircuitSocketType socketType) {
        return this.uid.equals(socketType.getUid());
    }
}
