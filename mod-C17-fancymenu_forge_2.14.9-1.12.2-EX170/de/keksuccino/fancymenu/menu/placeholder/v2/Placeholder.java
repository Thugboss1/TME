// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.List;

public abstract class Placeholder
{
    protected final String id;
    
    public Placeholder(final String id) {
        this.id = id;
    }
    
    public abstract String getReplacementFor(final DeserializedPlaceholderString p0);
    
    @Nullable
    public abstract List<String> getValueNames();
    
    @Nonnull
    public abstract String getDisplayName();
    
    @Nullable
    public abstract List<String> getDescription();
    
    public abstract String getCategory();
    
    @Nonnull
    public abstract DeserializedPlaceholderString getDefaultPlaceholderString();
    
    public String getIdentifier() {
        return this.id;
    }
}
