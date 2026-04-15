// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.component;

import net.minecraft.util.text.Style;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;

public class AdvancedTextComponentString extends TextComponentString
{
    public AdvancedTextComponentString(final String msg) {
        super(msg);
    }
    
    public AdvancedTextComponentString append(final ITextComponent component) {
        return (AdvancedTextComponentString)super.func_150257_a(component);
    }
    
    @Deprecated
    public final AdvancedTextComponentString appendSibling(final ITextComponent component) {
        return this.append(component);
    }
    
    @Deprecated
    public final AdvancedTextComponentString appendText(final String text) {
        return this.append((ITextComponent)Component.literal(text));
    }
    
    public AdvancedTextComponentString setStyle(final Style style) {
        return (AdvancedTextComponentString)super.func_150255_a(style);
    }
}
