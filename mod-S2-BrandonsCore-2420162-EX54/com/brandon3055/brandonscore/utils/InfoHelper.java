// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.utils;

import org.lwjgl.input.Keyboard;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import cofh.redstoneflux.api.IEnergyContainerItem;
import java.util.List;
import net.minecraft.item.ItemStack;

public class InfoHelper
{
    public static final int GUI_TITLE = 65535;
    
    public static void addEnergyInfo(final ItemStack stack, final List list) {
        final IEnergyContainerItem item = (IEnergyContainerItem)stack.func_77973_b();
        final String energy = Utils.formatNumber(item.getEnergyStored(stack));
        final String maxEnergy = Utils.formatNumber(item.getMaxEnergyStored(stack));
        list.add(I18n.func_135052_a("info.bc.charge.txt", new Object[0]) + ": " + energy + " / " + maxEnergy + " RF");
    }
    
    public static void addLore(final ItemStack stack, final List list, final boolean addLeadingLine) {
        final String[] lore = getLore(stack);
        if (addLeadingLine) {
            list.add("");
        }
        if (lore == null) {
            list.add("" + TextFormatting.ITALIC + "" + TextFormatting.DARK_PURPLE + "Invalid lore localization! (something is broken)");
            return;
        }
        for (final String s : lore) {
            list.add("" + TextFormatting.ITALIC + "" + TextFormatting.DARK_PURPLE + s);
        }
    }
    
    public static void addLore(final ItemStack stack, final List list) {
        addLore(stack, list, true);
    }
    
    public static void addEnergyAndLore(final ItemStack stack, final List list) {
        if (!isShiftKeyDown()) {
            list.add(I18n.func_135052_a("info.de.hold.txt", new Object[0]) + " " + TextFormatting.AQUA + "" + TextFormatting.ITALIC + I18n.func_135052_a("info.de.shift.txt", new Object[0]) + TextFormatting.RESET + " " + TextFormatting.GRAY + I18n.func_135052_a("info.de.forDetails.txt", new Object[0]));
        }
        else {
            addEnergyInfo(stack, list);
            addLore(stack, list);
        }
    }
    
    public static String[] getLore(final ItemStack stack) {
        final String unlocalizeLore = stack.func_77973_b().func_77658_a() + ".lore";
        String rawLore = I18n.func_135052_a(unlocalizeLore, new Object[0]);
        if (rawLore.contains(unlocalizeLore)) {
            return null;
        }
        final String lineCountS = rawLore.substring(0, 1);
        rawLore = rawLore.substring(1);
        int lineCount = 0;
        try {
            lineCount = Integer.parseInt(lineCountS);
        }
        catch (final NumberFormatException e) {
            LogHelperBC.error((Object)"Invalid Lore Format! Lore myst start with the number of lines \"3Line 1\\nLine 2\\nLine 3\"");
        }
        final String[] loreLines = new String[lineCount];
        for (int i = 0; i < lineCount; ++i) {
            if (rawLore.contains("\\n")) {
                loreLines[i] = rawLore.substring(0, rawLore.indexOf("\\n"));
            }
            else {
                loreLines[i] = rawLore;
            }
            if (rawLore.contains("\\n")) {
                rawLore = rawLore.substring(rawLore.indexOf("\\n") + 2);
            }
        }
        return loreLines;
    }
    
    public static boolean isShiftKeyDown() {
        return Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54);
    }
    
    public static boolean isCtrlKeyDown() {
        return Keyboard.isKeyDown(29) || Keyboard.isKeyDown(157);
    }
    
    public static boolean holdShiftForDetails(final List list, final boolean inverted) {
        if (isShiftKeyDown() == inverted) {
            list.add(I18n.func_135052_a("info.bc.holdShiftForDetails.txt", new Object[] { TextFormatting.AQUA + "" + TextFormatting.ITALIC, TextFormatting.RESET + "" + TextFormatting.GRAY }));
        }
        return isShiftKeyDown();
    }
    
    public static boolean holdShiftForDetails(final List list) {
        return holdShiftForDetails(list, false);
    }
    
    public static String ITC() {
        return "" + TextFormatting.RESET + "" + TextFormatting.DARK_AQUA;
    }
    
    public static String HITC() {
        return "" + TextFormatting.RESET + "" + TextFormatting.ITALIC + "" + TextFormatting.GOLD;
    }
}
