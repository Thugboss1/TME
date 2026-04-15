// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.visibilityrequirements;

import de.keksuccino.konkrete.input.CharacterFilter;
import java.util.List;
import javax.annotation.Nullable;

@Deprecated
public abstract class VisibilityRequirement
{
    protected final String identifier;
    
    @Deprecated
    public VisibilityRequirement(final String uniqueRequirementIdentifier) {
        this.identifier = uniqueRequirementIdentifier;
    }
    
    @Deprecated
    public abstract boolean hasValue();
    
    @Deprecated
    public abstract boolean isRequirementMet(@Nullable final String p0);
    
    @Deprecated
    public abstract String getDisplayName();
    
    @Deprecated
    public abstract List<String> getDescription();
    
    @Deprecated
    public abstract String getValueDisplayName();
    
    @Deprecated
    public abstract String getValuePreset();
    
    @Deprecated
    public abstract CharacterFilter getValueInputFieldFilter();
    
    @Deprecated
    public String getIdentifier() {
        return this.identifier;
    }
}
