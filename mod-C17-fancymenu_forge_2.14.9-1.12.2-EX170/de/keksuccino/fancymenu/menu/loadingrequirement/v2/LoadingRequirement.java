// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.loadingrequirement.v2;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorFormattingRule;
import java.util.List;
import java.util.Objects;
import java.nio.charset.UnsupportedCharsetException;
import de.keksuccino.konkrete.input.CharacterFilter;

public abstract class LoadingRequirement
{
    protected final String identifier;
    
    public LoadingRequirement(final String uniqueRequirementIdentifier) {
        if (!CharacterFilter.getBasicFilenameCharacterFilter().isAllowed(uniqueRequirementIdentifier)) {
            throw new UnsupportedCharsetException("[FANCYMENU] Illegal characters in LoadingRequirement name: " + uniqueRequirementIdentifier);
        }
        this.identifier = Objects.requireNonNull(uniqueRequirementIdentifier);
    }
    
    public abstract boolean hasValue();
    
    public abstract boolean isRequirementMet(final String p0);
    
    public abstract String getDisplayName();
    
    public abstract List<String> getDescription();
    
    public abstract String getCategory();
    
    public abstract String getValueDisplayName();
    
    public abstract String getValuePreset();
    
    public abstract List<TextEditorFormattingRule> getValueFormattingRules();
    
    public String getIdentifier() {
        return this.identifier;
    }
}
