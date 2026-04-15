// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.blocks;

import java.util.Locale;

public enum BlockAlvearyType
{
    PLAIN(false), 
    SWARMER(true), 
    FAN(true), 
    HEATER(true), 
    HYGRO(false), 
    STABILISER(false), 
    SIEVE(false);
    
    public static final BlockAlvearyType[] VALUES;
    public final boolean activatable;
    
    private BlockAlvearyType(final boolean activatable) {
        this.activatable = activatable;
    }
    
    @Override
    public String toString() {
        return super.toString().toLowerCase(Locale.ENGLISH);
    }
    
    static {
        VALUES = values();
    }
}
