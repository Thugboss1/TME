// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.formatting;

import net.minecraft.util.text.TextFormatting;
import crafttweaker.api.formatting.IFormattedText;
import crafttweaker.api.formatting.IFormatter;

public class MCFormatter implements IFormatter
{
    @Override
    public IFormattedText string(final String text) {
        return new FormattedString(text);
    }
    
    @Override
    public IFormattedText black(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.BLACK, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText darkBlue(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.DARK_BLUE, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText darkGreen(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.DARK_GREEN, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText darkAqua(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.DARK_AQUA, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText darkRed(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.DARK_RED, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText darkPurple(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.DARK_PURPLE, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText gold(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.GOLD, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText gray(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.GRAY, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText darkGray(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.DARK_GRAY, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText blue(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.BLUE, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText green(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.GREEN, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText aqua(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.AQUA, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText red(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.RED, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText lightPurple(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.LIGHT_PURPLE, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText yellow(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.YELLOW, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText white(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.WHITE, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText obfuscated(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.OBFUSCATED, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText bold(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.BOLD, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText strikethrough(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.STRIKETHROUGH, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText underline(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.UNDERLINE, (IMCFormattedString)text);
    }
    
    @Override
    public IFormattedText italic(final IFormattedText text) {
        return new FormattedMarkupString(TextFormatting.ITALIC, (IMCFormattedString)text);
    }
}
