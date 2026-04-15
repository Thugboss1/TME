// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import java.util.Locale;

public enum Resource
{
    IRON("Iron", 11505271), 
    GOLD("Gold", 15912295), 
    OSMIUM("Osmium", 1997251), 
    COPPER("Copper", 11160345), 
    TIN("Tin", 13421785), 
    SILVER("Silver", 12569037), 
    LEAD("Lead", 4013377);
    
    public final int tint;
    private String name;
    
    private Resource(final String s, final int t) {
        this.name = s;
        this.tint = t;
    }
    
    public static Resource getFromName(String s) {
        s = s.toLowerCase(Locale.ROOT);
        for (final Resource r : values()) {
            if (r.name.toLowerCase(Locale.ROOT).equals(s)) {
                return r;
            }
        }
        return null;
    }
    
    public String getName() {
        return this.name;
    }
}
