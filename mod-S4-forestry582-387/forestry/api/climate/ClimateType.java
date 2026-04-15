// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.climate;

import java.util.Locale;

public enum ClimateType
{
    TEMPERATURE, 
    HUMIDITY;
    
    public String getName() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
}
