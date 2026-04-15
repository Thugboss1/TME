// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui.style;

import java.util.function.IntSupplier;

public final class ImmutableTextStyle implements ITextStyle
{
    private final IntSupplier color;
    private final boolean bold;
    private final boolean italic;
    private final boolean underlined;
    private final boolean strikethrough;
    private final boolean obfuscated;
    private final boolean shadow;
    private final boolean unicode;
    
    public ImmutableTextStyle() {
        this(() -> 16777215, false, false, false, false, false, false, false);
    }
    
    public ImmutableTextStyle(final int color, final boolean bold, final boolean italic, final boolean underlined, final boolean strikethrough, final boolean obfuscated, final boolean shadow, final boolean unicode) {
        this(() -> color, bold, italic, underlined, strikethrough, obfuscated, shadow, unicode);
    }
    
    public ImmutableTextStyle(final IntSupplier color, final boolean bold, final boolean italic, final boolean underlined, final boolean strikethrough, final boolean obfuscated, final boolean shadow, final boolean unicode) {
        this.color = color;
        this.bold = bold;
        this.italic = italic;
        this.underlined = underlined;
        this.strikethrough = strikethrough;
        this.obfuscated = obfuscated;
        this.shadow = shadow;
        this.unicode = unicode;
    }
    
    @Override
    public int getColor() {
        return this.color.getAsInt();
    }
    
    @Override
    public boolean isBold() {
        return this.bold;
    }
    
    @Override
    public boolean isObfuscated() {
        return this.obfuscated;
    }
    
    @Override
    public boolean isStrikethrough() {
        return this.strikethrough;
    }
    
    @Override
    public boolean isUnderlined() {
        return this.underlined;
    }
    
    @Override
    public boolean isItalic() {
        return this.italic;
    }
    
    @Override
    public boolean isShadow() {
        return this.shadow;
    }
    
    @Override
    public boolean isUnicode() {
        return this.unicode;
    }
}
