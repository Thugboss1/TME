// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.localization;

import java.util.HashMap;
import java.util.Map;

public class LocalizationPackage
{
    private final String language;
    private final Map<String, String> locals;
    
    protected LocalizationPackage(final String language) {
        this.locals = new HashMap<String, String>();
        this.language = language;
    }
    
    public String getLanguage() {
        return this.language;
    }
    
    public boolean isEmpty() {
        return this.locals.isEmpty();
    }
    
    public boolean containsKey(final String key) {
        return this.locals.containsKey(key);
    }
    
    public void addLocalizedString(final String key, final String value) {
        this.locals.put(key, value);
    }
    
    public void removeLocalizedString(final String key) {
        if (this.locals.containsKey(key)) {
            this.locals.remove(key);
        }
    }
    
    public String getLocalizedString(final String key) {
        return this.locals.get(key);
    }
}
