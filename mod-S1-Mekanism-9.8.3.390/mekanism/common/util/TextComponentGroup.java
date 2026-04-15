// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import net.minecraft.util.text.TextComponentTranslation;
import java.util.Iterator;
import net.minecraft.util.text.ITextComponent;
import javax.annotation.Nonnull;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TextComponentString;

public class TextComponentGroup extends TextComponentString
{
    public TextComponentGroup() {
        super("");
    }
    
    public TextComponentGroup(final TextFormatting color) {
        super("");
        this.func_150256_b().func_150238_a(color);
    }
    
    @Nonnull
    public String func_150261_e() {
        return "";
    }
    
    @Nonnull
    public TextComponentGroup createCopy() {
        final TextComponentGroup textcomponentstring = new TextComponentGroup();
        textcomponentstring.func_150255_a(this.func_150256_b().func_150232_l());
        for (final ITextComponent itextcomponent : this.func_150253_a()) {
            textcomponentstring.func_150257_a(itextcomponent.func_150259_f());
        }
        return textcomponentstring;
    }
    
    public TextComponentGroup string(final String s) {
        this.func_150257_a((ITextComponent)new TextComponentString(s));
        return this;
    }
    
    public TextComponentGroup string(final String s, final TextFormatting color) {
        final ITextComponent t = (ITextComponent)new TextComponentString(s);
        t.func_150256_b().func_150238_a(color);
        this.func_150257_a(t);
        return this;
    }
    
    public TextComponentGroup translation(final String key) {
        this.func_150257_a((ITextComponent)new TextComponentTranslation(key, new Object[0]));
        return this;
    }
    
    public TextComponentGroup translation(final String key, final Object... args) {
        this.func_150257_a((ITextComponent)new TextComponentTranslation(key, args));
        return this;
    }
    
    public TextComponentGroup translation(final String key, final TextFormatting color) {
        final ITextComponent t = (ITextComponent)new TextComponentTranslation(key, new Object[0]);
        t.func_150256_b().func_150238_a(color);
        this.func_150257_a(t);
        return this;
    }
    
    public TextComponentGroup translation(final String key, final TextFormatting color, final Object... args) {
        final ITextComponent t = (ITextComponent)new TextComponentTranslation(key, args);
        t.func_150256_b().func_150238_a(color);
        this.func_150257_a(t);
        return this;
    }
    
    public TextComponentGroup component(final ITextComponent component) {
        this.func_150257_a(component);
        return this;
    }
    
    public TextComponentGroup component(final ITextComponent component, final TextFormatting color) {
        component.func_150256_b().func_150238_a(color);
        this.func_150257_a(component);
        return this;
    }
}
