// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.config;

public enum AccessRestriction
{
    NO_ACCESS(0), 
    READ(1), 
    WRITE(2), 
    READ_WRITE(3);
    
    private final int permissionBit;
    
    private AccessRestriction(final int v) {
        this.permissionBit = v;
    }
    
    public boolean hasPermission(final AccessRestriction ar) {
        return (this.permissionBit & ar.permissionBit) == ar.permissionBit;
    }
    
    public AccessRestriction restrictPermissions(final AccessRestriction ar) {
        return this.getPermByBit(this.permissionBit & ar.permissionBit);
    }
    
    private AccessRestriction getPermByBit(final int bit) {
        switch (bit) {
            default: {
                return AccessRestriction.NO_ACCESS;
            }
            case 1: {
                return AccessRestriction.READ;
            }
            case 2: {
                return AccessRestriction.WRITE;
            }
            case 3: {
                return AccessRestriction.READ_WRITE;
            }
        }
    }
    
    public AccessRestriction addPermissions(final AccessRestriction ar) {
        return this.getPermByBit(this.permissionBit | ar.permissionBit);
    }
    
    public AccessRestriction removePermissions(final AccessRestriction ar) {
        return this.getPermByBit(this.permissionBit & ~ar.permissionBit);
    }
}
