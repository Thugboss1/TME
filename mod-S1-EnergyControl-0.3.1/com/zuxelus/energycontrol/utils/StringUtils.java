// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.utils;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.client.Minecraft;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.translation.I18n;
import java.text.DecimalFormatSymbols;
import java.text.DecimalFormat;

public class StringUtils
{
    private static DecimalFormat formatter;
    
    private static DecimalFormat getFormatter() {
        if (StringUtils.formatter == null) {
            final DecimalFormat lFormatter = new DecimalFormat("#,###.###");
            final DecimalFormatSymbols smb = new DecimalFormatSymbols();
            smb.setGroupingSeparator(' ');
            lFormatter.setDecimalFormatSymbols(smb);
            StringUtils.formatter = lFormatter;
        }
        return StringUtils.formatter;
    }
    
    public static String getFormatted(final String resourceName, final String value, final boolean showLabels) {
        if (showLabels) {
            return I18n.func_74837_a(resourceName, new Object[] { value });
        }
        return value;
    }
    
    public static String getFormatted(final String resourceName, final double value, final boolean showLabels) {
        return getFormatted(resourceName, getFormatter().format(value), showLabels);
    }
    
    public static String getFormattedKey(final String resourceName, final Object... arguments) {
        return I18n.func_74837_a(resourceName, arguments);
    }
    
    public static String getItemId(final ItemStack stack) {
        return ((ResourceLocation)Item.field_150901_e.func_177774_c((Object)stack.func_77973_b())).toString();
    }
    
    @SideOnly(Side.CLIENT)
    public static String getItemName(final ItemStack stack) {
        final List<String> list = stack.func_82840_a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (ITooltipFlag)ITooltipFlag.TooltipFlags.NORMAL);
        if (list.size() == 0) {
            return stack.func_77973_b().func_77658_a();
        }
        return list.get(0);
    }
}
