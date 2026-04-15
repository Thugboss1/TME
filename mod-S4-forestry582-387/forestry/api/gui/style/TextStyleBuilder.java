// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui.style;

import java.util.function.IntSupplier;

public final class TextStyleBuilder
{
    private IntSupplier color;
    private boolean bold;
    private boolean italic;
    private boolean underlined;
    private boolean strikethrough;
    private boolean obfuscated;
    private boolean shadow;
    private boolean unicode;
    
    public TextStyleBuilder() {
        this(16777215, false, false, false, false, false, false, false);
    }
    
    public TextStyleBuilder(final ITextStyle style) {
        this(style.getColor(), style.isBold(), style.isItalic(), style.isUnderlined(), style.isStrikethrough(), style.isObfuscated(), style.isShadow(), style.isUnicode());
    }
    
    public TextStyleBuilder(final int color, final boolean bold, final boolean italic, final boolean underlined, final boolean strikethrough, final boolean obfuscated, final boolean shadow, final boolean unicode) {
        this(() -> color, bold, italic, underlined, strikethrough, obfuscated, shadow, unicode);
    }
    
    public TextStyleBuilder(final IntSupplier color, final boolean bold, final boolean italic, final boolean underlined, final boolean strikethrough, final boolean obfuscated, final boolean shadow, final boolean unicode) {
        this.color = color;
        this.bold = bold;
        this.italic = italic;
        this.underlined = underlined;
        this.strikethrough = strikethrough;
        this.obfuscated = obfuscated;
        this.shadow = shadow;
        this.unicode = unicode;
    }
    
    public TextStyleBuilder color(final int color) {
        this.color = (() -> color);
        return this;
    }
    
    public TextStyleBuilder color(final IntSupplier color) {
        this.color = color;
        return this;
    }
    
    public TextStyleBuilder bold(final boolean bold) {
        this.bold = bold;
        return this;
    }
    
    public TextStyleBuilder obfuscated(final boolean obfuscated) {
        this.obfuscated = obfuscated;
        return this;
    }
    
    public TextStyleBuilder strikethrough(final boolean strikethrough) {
        this.strikethrough = strikethrough;
        return this;
    }
    
    public TextStyleBuilder underlined(final boolean underlined) {
        this.underlined = underlined;
        return this;
    }
    
    public TextStyleBuilder italic(final boolean italic) {
        this.italic = italic;
        return this;
    }
    
    public TextStyleBuilder shadow(final boolean shadow) {
        this.shadow = shadow;
        return this;
    }
    
    public TextStyleBuilder unicode(final boolean unicode) {
        this.unicode = unicode;
        return this;
    }
    
    public ITextStyle build() {
        return new ImmutableTextStyle(this.color, this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated, this.shadow, this.unicode);
    }
}
