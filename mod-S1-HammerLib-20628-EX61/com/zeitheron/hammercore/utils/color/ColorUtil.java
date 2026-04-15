// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.color;

import net.minecraft.util.EnumHand;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.item.ItemDye;
import net.minecraft.item.EnumDyeColor;
import java.util.List;
import java.util.ArrayList;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;

public class ColorUtil
{
    private static final String[] defDyeNames;
    
    public static boolean isDye(final ItemStack stack) {
        final int[] oreIDs = OreDictionary.getOreIDs(stack);
        final List<String> ores = new ArrayList<String>();
        for (final int id : oreIDs) {
            ores.add(OreDictionary.getOreName(id));
        }
        for (final String dye : ColorUtil.defDyeNames) {
            if (ores.contains("dye" + dye)) {
                return true;
            }
        }
        return false;
    }
    
    public static EnumDyeColor getDyeColor(final ItemStack stack) {
        final int[] oreIDs = OreDictionary.getOreIDs(stack);
        final List<String> ores = new ArrayList<String>();
        for (final int id : oreIDs) {
            ores.add(OreDictionary.getOreName(id));
        }
        int meta = 0;
        for (final String dye : ColorUtil.defDyeNames) {
            if (ores.contains("dye" + dye)) {
                return EnumDyeColor.func_176764_b(15 - meta);
            }
            ++meta;
        }
        return null;
    }
    
    public static int getDyeColorInt(final ItemStack stack) {
        final int[] oreIDs = OreDictionary.getOreIDs(stack);
        final List<String> ores = new ArrayList<String>();
        for (final int id : oreIDs) {
            ores.add(OreDictionary.getOreName(id));
        }
        int meta = 0;
        for (final String dye : ColorUtil.defDyeNames) {
            if (ores.contains("dye" + dye)) {
                return ItemDye.field_150922_c[meta];
            }
            ++meta;
        }
        return 16777215;
    }
    
    public static String format(String src) {
        for (final TextFormatting f : TextFormatting.values()) {
            final String s = f.toString();
            src = src.replaceAll("&" + s.substring(1), s);
        }
        return src;
    }
    
    public static float[] reverse(final float... rgb) {
        for (int i = 0; i < rgb.length; ++i) {
            rgb[i] = 1.0f - rgb[i];
        }
        return rgb;
    }
    
    public static float[] checkHandReverse(final EnumHand hand, final float... rgb) {
        return (hand == EnumHand.MAIN_HAND) ? rgb : reverse(rgb);
    }
    
    static {
        defDyeNames = new String[] { "Black", "Red", "Green", "Brown", "Blue", "Purple", "Cyan", "LightGray", "Gray", "Pink", "Lime", "Yellow", "LightBlue", "Magenta", "Orange", "White" };
    }
}
