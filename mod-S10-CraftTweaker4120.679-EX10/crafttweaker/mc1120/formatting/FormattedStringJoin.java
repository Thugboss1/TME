// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.formatting;

import crafttweaker.api.text.ITextComponent;
import java.util.Arrays;
import crafttweaker.api.formatting.IFormattedText;
import net.minecraft.util.text.TextFormatting;

public class FormattedStringJoin implements IMCFormattedString
{
    private final IMCFormattedString[] values;
    
    public FormattedStringJoin(final IMCFormattedString first, final IMCFormattedString second) {
        this.values = new IMCFormattedString[] { first, second };
    }
    
    public FormattedStringJoin(final IMCFormattedString[] values) {
        this.values = values;
    }
    
    @Override
    public String getTooltipString() {
        final StringBuilder result = new StringBuilder();
        for (final IMCFormattedString value : this.values) {
            result.append(value.getTooltipString());
        }
        return result.toString();
    }
    
    @Override
    public String getTooltipString(final String context) {
        boolean first = true;
        final StringBuilder result = new StringBuilder();
        for (final IMCFormattedString value : this.values) {
            if (first) {
                first = false;
            }
            else {
                result.append(context);
            }
            result.append(value.getTooltipString());
            result.append(TextFormatting.RESET);
        }
        return result.toString();
    }
    
    @Override
    public IFormattedText add(final IFormattedText other) {
        return this.cat(other);
    }
    
    @Override
    public IFormattedText cat(final IFormattedText other) {
        final IMCFormattedString[] newValues = Arrays.copyOf(this.values, this.values.length + 1);
        newValues[this.values.length] = (IMCFormattedString)other;
        return new FormattedStringJoin(newValues);
    }
    
    @Override
    public String getText() {
        return this.getTooltipString();
    }
    
    @Override
    public ITextComponent asTextComponent() {
        boolean first = true;
        ITextComponent textComponent = null;
        for (final IMCFormattedString value : this.values) {
            if (first) {
                textComponent = value.asTextComponent();
                first = false;
            }
            else {
                textComponent = textComponent.append(value.asTextComponent());
            }
        }
        return textComponent;
    }
}
