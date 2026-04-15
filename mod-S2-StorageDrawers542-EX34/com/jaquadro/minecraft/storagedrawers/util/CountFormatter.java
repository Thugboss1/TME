// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.util;

import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import net.minecraft.client.gui.FontRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class CountFormatter
{
    public static String format(final FontRenderer font, final IDrawer drawer) {
        return formatApprox(font, drawer);
    }
    
    public static String formatStackNotation(final IDrawer drawer) {
        if (drawer == null || drawer.isEmpty()) {
            return "";
        }
        final int stacks = drawer.getStoredItemCount() / drawer.getStoredItemStackSize();
        final int remainder = drawer.getStoredItemCount() - stacks * drawer.getStoredItemStackSize();
        String text;
        if (stacks > 0 && remainder > 0) {
            text = stacks + "x" + drawer.getStoredItemStackSize() + "+" + remainder;
        }
        else if (stacks > 0) {
            text = stacks + "x" + drawer.getStoredItemStackSize();
        }
        else {
            text = String.valueOf(remainder);
        }
        return text;
    }
    
    public static String formatExact(final IDrawer drawer) {
        if (drawer == null || drawer.isEmpty()) {
            return "";
        }
        return String.valueOf(drawer.getStoredItemCount());
    }
    
    public static String formatApprox(final FontRenderer font, final IDrawer drawer) {
        if (drawer == null || drawer.isEmpty()) {
            return "";
        }
        final int count = drawer.getStoredItemCount();
        String text;
        if (count >= 1000000000) {
            text = String.format("%.1fG", count / 1000000.0f);
        }
        else if (count >= 100000000 || (count >= 1000000 && font.func_82883_a())) {
            text = String.format("%.0fM", count / 1000000.0f);
        }
        else if (count >= 1000000) {
            text = String.format("%.1fM", count / 1000000.0f);
        }
        else if (count >= 100000 || (count >= 10000 && font.func_82883_a())) {
            text = String.format("%.0fK", count / 1000.0f);
        }
        else if (count >= 10000) {
            text = String.format("%.1fK", count / 1000.0f);
        }
        else {
            text = String.valueOf(count);
        }
        return text;
    }
}
