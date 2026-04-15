// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.buttonaction;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorFormattingRule;
import java.util.List;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;

public abstract class ButtonActionContainer
{
    private final String actionIdentifier;
    
    public ButtonActionContainer(@Nonnull final String uniqueActionIdentifier) {
        this.actionIdentifier = uniqueActionIdentifier;
    }
    
    public abstract String getAction();
    
    public abstract boolean hasValue();
    
    public abstract void execute(final String p0);
    
    public abstract String getActionDescription();
    
    public abstract String getValueDescription();
    
    @Nullable
    public abstract String getValueExample();
    
    @Nullable
    public List<TextEditorFormattingRule> getValueFormattingRules() {
        return null;
    }
    
    public String getIdentifier() {
        return this.actionIdentifier;
    }
}
