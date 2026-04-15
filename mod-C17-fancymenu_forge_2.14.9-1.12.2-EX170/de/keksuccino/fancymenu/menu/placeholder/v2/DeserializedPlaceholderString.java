// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2;

import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class DeserializedPlaceholderString
{
    public String placeholder;
    public Map<String, String> values;
    public String originalString;
    
    public DeserializedPlaceholderString() {
        this.values = new LinkedHashMap<String, String>();
    }
    
    @Override
    public String toString() {
        if (this.values != null && !this.values.isEmpty()) {
            String values = "";
            for (final Map.Entry<String, String> m : this.values.entrySet()) {
                if (values.length() > 0) {
                    values += ",";
                }
                values = values + "\"" + m.getKey() + "\":\"" + m.getValue() + "\"";
            }
            return "{\"placeholder\":\"" + this.placeholder + "\",\"values\":{" + values + "}}";
        }
        return "{\"placeholder\":\"" + this.placeholder + "\"}";
    }
    
    public static DeserializedPlaceholderString build(@Nonnull final String placeholderId, @Nullable final Map<String, String> values) {
        final DeserializedPlaceholderString dps = new DeserializedPlaceholderString();
        dps.placeholder = placeholderId;
        dps.values = values;
        if (dps.values == null) {
            dps.values = new LinkedHashMap<String, String>();
        }
        return dps;
    }
}
