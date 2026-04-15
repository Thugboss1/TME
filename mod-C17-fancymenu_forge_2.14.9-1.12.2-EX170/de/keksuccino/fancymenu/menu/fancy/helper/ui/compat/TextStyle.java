// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.compat;

import de.keksuccino.fancymenu.mixin.client.IMixinStyle;
import javax.annotation.Nullable;
import net.minecraft.util.text.Style;

public class TextStyle extends Style
{
    public static final TextStyle EMPTY;
    private Integer colorRGB;
    
    public TextStyle() {
        this.colorRGB = null;
    }
    
    public TextStyle setColorRGB(@Nullable final Integer colorRGB) {
        this.colorRGB = colorRGB;
        return this;
    }
    
    public int getColorRGB() {
        return (this.colorRGB == null && this.getAccessor().getParentStyleFancyMenu() instanceof TextStyle) ? ((TextStyle)this.getAccessor().getParentStyleFancyMenu()).getColorRGB() : ((this.colorRGB != null) ? this.colorRGB : -1);
    }
    
    public IMixinStyle getAccessor() {
        return (IMixinStyle)this;
    }
    
    public TextStyle applyTo(final TextStyle style) {
        if (this == TextStyle.EMPTY || this.func_150229_g()) {
            return style;
        }
        if (style == TextStyle.EMPTY || style.func_150229_g()) {
            return this;
        }
        final TextStyle s = new TextStyle();
        if (this.colorRGB != null) {
            s.setColorRGB(this.getColorRGB());
        }
        if (this.getAccessor().getColorFancyMenu() != null) {
            s.func_150238_a(this.getAccessor().getColorFancyMenu());
        }
        if (this.getAccessor().getBoldFancyMenu() != null) {
            s.func_150227_a(this.getAccessor().getBoldFancyMenu());
        }
        if (this.getAccessor().getItalicFancyMenu() != null) {
            s.func_150217_b(this.getAccessor().getItalicFancyMenu());
        }
        if (this.getAccessor().getUnderlinedFancyMenu() != null) {
            s.func_150228_d(this.getAccessor().getUnderlinedFancyMenu());
        }
        if (this.getAccessor().getStrikethroughFancyMenu() != null) {
            s.func_150225_c(this.getAccessor().getStrikethroughFancyMenu());
        }
        if (this.getAccessor().getObfuscatedFancyMenu() != null) {
            s.func_150237_e(this.getAccessor().getObfuscatedFancyMenu());
        }
        if (this.getAccessor().getClickEventFancyMenu() != null) {
            s.func_150241_a(this.getAccessor().getClickEventFancyMenu());
        }
        if (this.getAccessor().getHoverEventFancyMenu() != null) {
            s.func_150209_a(this.getAccessor().getHoverEventFancyMenu());
        }
        if (this.getAccessor().getInsertionFancyMenu() != null) {
            s.func_179989_a(this.getAccessor().getInsertionFancyMenu());
        }
        return s;
    }
    
    public TextStyle createDeepCopy() {
        final TextStyle style = new TextStyle();
        style.setColorRGB(this.getColorRGB());
        style.func_150227_a(Boolean.valueOf(this.func_150223_b()));
        style.func_150217_b(Boolean.valueOf(this.func_150242_c()));
        style.func_150225_c(Boolean.valueOf(this.func_150236_d()));
        style.func_150228_d(Boolean.valueOf(this.func_150234_e()));
        style.func_150237_e(Boolean.valueOf(this.func_150233_f()));
        style.func_150238_a(this.func_150215_a());
        style.func_150241_a(this.func_150235_h());
        style.func_150209_a(this.func_150210_i());
        style.func_179989_a(this.func_179986_j());
        return style;
    }
    
    public TextStyle createShallowCopy() {
        final TextStyle style = new TextStyle();
        style.setColorRGB(this.colorRGB);
        style.func_150227_a(this.getAccessor().getBoldFancyMenu());
        style.func_150217_b(this.getAccessor().getItalicFancyMenu());
        style.func_150225_c(this.getAccessor().getStrikethroughFancyMenu());
        style.func_150228_d(this.getAccessor().getUnderlinedFancyMenu());
        style.func_150237_e(this.getAccessor().getObfuscatedFancyMenu());
        style.func_150238_a(this.getAccessor().getColorFancyMenu());
        style.func_150241_a(this.getAccessor().getClickEventFancyMenu());
        style.func_150209_a(this.getAccessor().getHoverEventFancyMenu());
        style.func_150221_a(this.getAccessor().getParentStyleFancyMenu());
        style.func_179989_a(this.getAccessor().getInsertionFancyMenu());
        return style;
    }
    
    public boolean func_150229_g() {
        return super.func_150229_g() && this.colorRGB == null;
    }
    
    static {
        EMPTY = new TextStyle();
    }
}
