// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.formatting;

import crafttweaker.mc1120.text.expand.ExpandTextComponent;
import crafttweaker.api.text.ITextComponent;
import crafttweaker.api.formatting.IFormattedText;
import net.minecraft.util.text.TextFormatting;

public class FormattedMarkupString implements IMCFormattedString
{
    private final TextFormatting markup;
    private final IMCFormattedString contents;
    
    public FormattedMarkupString(final TextFormatting markup, final IMCFormattedString contents) {
        this.markup = markup;
        this.contents = contents;
    }
    
    @Override
    public String getTooltipString() {
        return this.markup + this.contents.getTooltipString(this.markup.toString());
    }
    
    @Override
    public String getTooltipString(final String context) {
        return this.markup + this.contents.getTooltipString(context + this.markup);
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
    public ITextComponent asTextComponent() {
        final ITextComponent textComponent = ExpandTextComponent.fromString(this.getText());
        textComponent.getStyle().setColor(this.markup.name());
        return textComponent;
    }
}
