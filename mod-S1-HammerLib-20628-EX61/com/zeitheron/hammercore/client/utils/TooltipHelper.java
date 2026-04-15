// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import java.util.function.Supplier;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraftforge.energy.IEnergyStorage;
import java.util.List;

public class TooltipHelper
{
    private static final ThreadLocal<List<String>> TOOLTIP;
    
    public static List<String> emptyTooltipList() {
        TooltipHelper.TOOLTIP.get().clear();
        return TooltipHelper.TOOLTIP.get();
    }
    
    public static List<String> generateEnergy(final IEnergyStorage storage) {
        if (storage == null) {
            return emptyTooltipList();
        }
        return generate("energy", storage.getEnergyStored(), storage.getMaxEnergyStored(), "fe");
    }
    
    public static List<String> generate(final String sub, final int val, final int max, final String def) {
        return generateCustom("gui.hammercore." + sub, val, max, def);
    }
    
    public static List<String> generateCustom(final String i18n, final int value, final int max, final String def) {
        final List<String> tip = TooltipHelper.TOOLTIP.get();
        tip.clear();
        tip.add(I18n.func_135052_a(i18n, new Object[0]));
        tip.add(String.format(TextFormatting.GRAY.toString() + "%,d" + ((max > 0) ? " / %,d" : "") + " %s", (max > 0) ? new Object[] { value, max, I18n.func_135052_a("definition.hammercore:" + def + "." + (GuiScreen.func_146272_n() ? "long" : "short"), new Object[0]) } : new Object[] { value, I18n.func_135052_a("definition.hammercore:" + def + "." + (GuiScreen.func_146272_n() ? "long" : "short"), new Object[0]) }));
        return tip;
    }
    
    public static String intToString(final long num) {
        return String.format("%,d", num);
    }
    
    static {
        TOOLTIP = ThreadLocal.withInitial((Supplier<? extends List<String>>)ArrayList::new);
    }
}
