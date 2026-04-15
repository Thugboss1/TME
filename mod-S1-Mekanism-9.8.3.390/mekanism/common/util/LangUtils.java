// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import java.util.IllegalFormatException;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.fluids.FluidStack;

public final class LangUtils
{
    public static String transOnOff(final boolean b) {
        return localize(transOnOffKey(b));
    }
    
    public static String transOnOffKey(final boolean b) {
        return "gui." + (b ? "on" : "off");
    }
    
    public static String transYesNo(final boolean b) {
        return localize("tooltip." + (b ? "yes" : "no"));
    }
    
    public static String transOutputInput(final boolean b) {
        return localize("gui." + (b ? "output" : "input"));
    }
    
    public static String localizeFluidStack(final FluidStack fluidStack) {
        return (fluidStack == null) ? null : fluidStack.getFluid().getLocalizedName(fluidStack);
    }
    
    public static String localize(final String s) {
        return I18n.func_74838_a(s);
    }
    
    public static boolean canLocalize(final String s) {
        return I18n.func_94522_b(s);
    }
    
    public static String localizeWithFormat(final String key, final Object... format) {
        final String s = localize(key);
        try {
            return String.format(s, format);
        }
        catch (final IllegalFormatException e) {
            return "Format error: " + s;
        }
    }
    
    public static TextComponentTranslation translationWithColour(final String langKey, final TextFormatting color) {
        final TextComponentTranslation translation = new TextComponentTranslation(langKey, new Object[0]);
        translation.func_150256_b().func_150238_a(color);
        return translation;
    }
    
    public static <T extends ITextComponent> T withColor(final T component, final TextFormatting color) {
        component.func_150256_b().func_150238_a(color);
        return component;
    }
    
    public static TextComponentTranslation onOffColoured(final boolean isOn) {
        final TextComponentTranslation translation = new TextComponentTranslation(transOnOffKey(isOn), new Object[0]);
        translation.func_150256_b().func_150238_a(isOn ? TextFormatting.DARK_GREEN : TextFormatting.DARK_RED);
        return translation;
    }
}
