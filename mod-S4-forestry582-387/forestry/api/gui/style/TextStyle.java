// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui.style;

import java.util.function.IntSupplier;

public class TextStyle implements ITextStyle
{
    private IntSupplier color;
    private boolean bold;
    private boolean italic;
    private boolean underlined;
    private boolean strikethrough;
    private boolean obfuscated;
    private boolean shadow;
    private boolean unicode;
    
    public TextStyle() {
        this.color = (() -> 16777215);
        this.bold = false;
        this.italic = false;
        this.underlined = false;
        this.strikethrough = false;
        this.obfuscated = false;
        this.shadow = false;
        this.unicode = false;
    }
    
    public TextStyle(final IntSupplier color, final boolean bold, final boolean italic, final boolean underlined, final boolean strikethrough, final boolean obfuscated, final boolean shadow, final boolean unicode) {
        this.color = (() -> 16777215);
        this.bold = false;
        this.italic = false;
        this.underlined = false;
        this.strikethrough = false;
        this.obfuscated = false;
        this.shadow = false;
        this.unicode = false;
        this.color = color;
        this.bold = bold;
        this.italic = italic;
        this.underlined = underlined;
        this.strikethrough = strikethrough;
        this.obfuscated = obfuscated;
        this.shadow = shadow;
        this.unicode = unicode;
    }
    
    public TextStyle(final int color, final boolean bold, final boolean italic, final boolean underlined, final boolean strikethrough, final boolean obfuscated, final boolean shadow, final boolean unicode) {
        this.color = (() -> 16777215);
        this.bold = false;
        this.italic = false;
        this.underlined = false;
        this.strikethrough = false;
        this.obfuscated = false;
        this.shadow = false;
        this.unicode = false;
        this.color = (() -> color);
        this.bold = bold;
        this.italic = italic;
        this.underlined = underlined;
        this.strikethrough = strikethrough;
        this.obfuscated = obfuscated;
        this.shadow = shadow;
        this.unicode = unicode;
    }
    
    public TextStyle setColor(final int color) {
        this.color = (() -> color);
        return this;
    }
    
    public void setColor(final IntSupplier color) {
        this.color = color;
    }
    
    @Override
    public int getColor() {
        return this.color.getAsInt();
    }
    
    public TextStyle setBold(final boolean bold) {
        this.bold = bold;
        return this;
    }
    
    @Override
    public boolean isBold() {
        return this.bold;
    }
    
    public TextStyle setObfuscated(final boolean obfuscated) {
        this.obfuscated = obfuscated;
        return this;
    }
    
    @Override
    public boolean isObfuscated() {
        return this.obfuscated;
    }
    
    public TextStyle setStrikethrough(final boolean strikethrough) {
        this.strikethrough = strikethrough;
        return this;
    }
    
    @Override
    public boolean isStrikethrough() {
        return this.strikethrough;
    }
    
    public TextStyle setUnderlined(final boolean underlined) {
        this.underlined = underlined;
        return this;
    }
    
    @Override
    public boolean isUnderlined() {
        return this.underlined;
    }
    
    public TextStyle setItalic(final boolean italic) {
        this.italic = italic;
        return this;
    }
    
    @Override
    public boolean isItalic() {
        return this.italic;
    }
    
    public TextStyle setShadow(final boolean shadow) {
        this.shadow = shadow;
        return this;
    }
    
    @Override
    public boolean isShadow() {
        return this.shadow;
    }
    
    @Override
    public boolean isUnicode() {
        return this.unicode;
    }
    
    public TextStyle setUnicode(final boolean unicode) {
        this.unicode = unicode;
        return this;
    }
}
