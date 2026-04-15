// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.formatting;

import net.minecraft.util.text.TextFormatting;
import crafttweaker.mc1120.text.expand.ExpandTextComponent;
import crafttweaker.api.text.ITextComponent;
import crafttweaker.api.formatting.IFormattedText;

public class FormattedString implements IMCFormattedString
{
    private final String value;
    
    public FormattedString(final String value) {
        this.value = value;
    }
    
    @Override
    public String getTooltipString() {
        return this.value;
    }
    
    @Override
    public String getTooltipString(final String context) {
        return this.value;
    }
    
    @Override
    public IFormattedText add(final IFormattedText other) {
        return this.cat(other);
    }
    
    @Override
    public IFormattedText cat(final IFormattedText other) {
        return new FormattedStringJoin(this, (IMCFormattedString)other);
    }
    
    @Override
    public String getText() {
        return this.getTooltipString();
    }
    
    @Override
    public String toString() {
        return this.getTooltipString();
    }
    
    @Override
    public ITextComponent asTextComponent() {
        final ITextComponent textComponent = ExpandTextComponent.fromString(this.getText());
        textComponent.getStyle().setColor(TextFormatting.RESET.name());
        return textComponent;
    }
}
