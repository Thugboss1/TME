// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib;

import net.minecraft.util.text.event.HoverEvent;
import net.minecraft.util.text.event.ClickEvent;
import javax.annotation.Nullable;
import net.minecraft.util.text.Style;
import net.minecraft.server.management.PlayerList;
import net.minecraft.command.ICommand;
import java.util.Set;
import net.minecraft.command.CommandHandler;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.inventory.IContainerListener;
import java.util.List;
import net.minecraft.inventory.Container;

public final class ATHelper
{
    public static List<IContainerListener> getContainerListeners(final Container container) {
        return container.field_75149_d;
    }
    
    public static TextFormatting getTextFormattingFromDyeColor(final EnumDyeColor color) {
        return color.field_176793_x;
    }
    
    public static char getTextFormattingChar(final TextFormatting formatting) {
        return formatting.field_96329_z;
    }
    
    public static Set<ICommand> getCommandSet(final CommandHandler handler) {
        return handler.field_71561_b;
    }
    
    public static boolean areCommandsAllowedForAll(final PlayerList playerList) {
        return playerList.field_72407_n;
    }
    
    @Nullable
    public static Boolean getBold(final Style style) {
        return style.field_150248_c;
    }
    
    @Nullable
    public static Boolean getItalic(final Style style) {
        return style.field_150245_d;
    }
    
    @Nullable
    public static Boolean getStriketrough(final Style style) {
        return style.field_150243_f;
    }
    
    @Nullable
    public static Boolean getUnderlined(final Style style) {
        return style.field_150246_e;
    }
    
    @Nullable
    public static Boolean getObfuscated(final Style style) {
        return style.field_150244_g;
    }
    
    @Nullable
    public static TextFormatting getColor(final Style style) {
        return style.field_150247_b;
    }
    
    @Nullable
    public static ClickEvent getClickEvent(final Style style) {
        return style.field_150251_h;
    }
    
    @Nullable
    public static HoverEvent getHoverEvent(final Style style) {
        return style.field_150252_i;
    }
    
    @Nullable
    public static String getInsertion(final Style style) {
        return style.field_179990_j;
    }
}
