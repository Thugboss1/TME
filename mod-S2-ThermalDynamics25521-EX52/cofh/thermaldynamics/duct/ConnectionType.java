// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct;

public enum ConnectionType
{
    NORMAL(true, true), 
    BLOCKED(false, false), 
    ENERGY(false, true), 
    FORCED(true, true);
    
    public static final ConnectionType[] VALUES;
    public final boolean allowTransfer;
    public final boolean allowEnergy;
    
    private ConnectionType(final boolean allowTransfer, final boolean allowEnergy) {
        this.allowTransfer = allowTransfer;
        this.allowEnergy = allowEnergy;
    }
    
    public ConnectionType next() {
        if (this == ConnectionType.NORMAL) {
            return ConnectionType.BLOCKED;
        }
        return ConnectionType.NORMAL;
    }
    
    static {
        VALUES = values();
    }
}
