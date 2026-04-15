// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import net.minecraft.util.text.TextComponentString;
import com.brandon3055.brandonscore.network.PacketDispatcher;
import net.minecraft.entity.player.EntityPlayerMP;
import com.brandon3055.brandonscore.BrandonsCore;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.command.ICommandSender;

public class ChatHelper
{
    public static void tranServer(final ICommandSender player, final String unlocalizedMessage, final Object... args) {
        if (!player.func_130014_f_().field_72995_K) {
            translate(player, unlocalizedMessage, args);
        }
    }
    
    public static void tranServer(final ICommandSender player, final String unlocalizedMessage, final TextFormatting colour, final Object... args) {
        if (!player.func_130014_f_().field_72995_K) {
            translate(player, unlocalizedMessage, colour, args);
        }
    }
    
    public static void tranServer(final ICommandSender player, final String unlocalizedMessage, final Style style, final Object... args) {
        if (!player.func_130014_f_().field_72995_K) {
            translate(player, unlocalizedMessage, style, args);
        }
    }
    
    public static void tranClient(final ICommandSender player, final String unlocalizedMessage, final Object... args) {
        if (player.func_130014_f_().field_72995_K) {
            translate(player, unlocalizedMessage, args);
        }
    }
    
    public static void tranClient(final ICommandSender player, final String unlocalizedMessage, final TextFormatting colour, final Object... args) {
        if (player.func_130014_f_().field_72995_K) {
            translate(player, unlocalizedMessage, colour, args);
        }
    }
    
    public static void tranClient(final ICommandSender player, final String unlocalizedMessage, final Style style, final Object... args) {
        if (player.func_130014_f_().field_72995_K) {
            translate(player, unlocalizedMessage, style, args);
        }
    }
    
    public static void translate(final ICommandSender player, final String unlocalizedMessage, final Object... args) {
        player.func_145747_a((ITextComponent)new TextComponentTranslation(unlocalizedMessage, args));
    }
    
    public static void translate(final ICommandSender player, final String unlocalizedMessage, final TextFormatting colour, final Object... args) {
        player.func_145747_a(new TextComponentTranslation(unlocalizedMessage, args).func_150255_a(new Style().func_150238_a(colour)));
    }
    
    public static void translate(final ICommandSender player, final String unlocalizedMessage, final Style style, final Object... args) {
        player.func_145747_a(new TextComponentTranslation(unlocalizedMessage, args).func_150255_a(style));
    }
    
    public static void indexedTrans(final ICommandSender player, final String unlocalizedMessage, final int index, final Object... args) {
        if (player.func_130014_f_().field_72995_K) {
            BrandonsCore.proxy.setChatAtIndex((ITextComponent)new TextComponentTranslation(unlocalizedMessage, args), index);
        }
        else if (player instanceof EntityPlayerMP) {
            PacketDispatcher.sendIndexedLocalizedChat((EntityPlayerMP)player, unlocalizedMessage, index);
        }
    }
    
    public static void indexedTrans(final ICommandSender player, final String unlocalizedMessage, final TextFormatting colour, final Object... args) {
        if (player.func_130014_f_().field_72995_K) {
            BrandonsCore.proxy.setChatAtIndex(new TextComponentTranslation(unlocalizedMessage, args).func_150255_a(new Style().func_150238_a(colour)), -330553055);
        }
    }
    
    public static void indexedTrans(final ICommandSender player, final String unlocalizedMessage, final Style style, final Object... args) {
        if (player.func_130014_f_().field_72995_K) {
            BrandonsCore.proxy.setChatAtIndex(new TextComponentTranslation(unlocalizedMessage, args).func_150255_a(style), -330553055);
        }
    }
    
    public static void msgServer(final ICommandSender player, final String message) {
        if (!player.func_130014_f_().field_72995_K) {
            message(player, message);
        }
    }
    
    public static void msgServer(final ICommandSender player, final String message, final TextFormatting colour) {
        if (!player.func_130014_f_().field_72995_K) {
            message(player, message, colour);
        }
    }
    
    public static void msgServer(final ICommandSender player, final String message, final Style style) {
        if (!player.func_130014_f_().field_72995_K) {
            message(player, message, style);
        }
    }
    
    public static void msgClient(final ICommandSender player, final String message) {
        if (player.func_130014_f_().field_72995_K) {
            message(player, message);
        }
    }
    
    public static void msgClient(final ICommandSender player, final String message, final TextFormatting colour) {
        if (player.func_130014_f_().field_72995_K) {
            message(player, message, colour);
        }
    }
    
    public static void msgClient(final ICommandSender player, final String message, final Style style) {
        if (player.func_130014_f_().field_72995_K) {
            message(player, message, style);
        }
    }
    
    public static void message(final ICommandSender player, final String message) {
        player.func_145747_a((ITextComponent)new TextComponentString(message));
    }
    
    public static void message(final ICommandSender player, final String message, final TextFormatting colour) {
        player.func_145747_a(new TextComponentString(message).func_150255_a(new Style().func_150238_a(colour)));
    }
    
    public static void message(final ICommandSender player, final String message, final Style style) {
        player.func_145747_a(new TextComponentString(message).func_150255_a(style));
    }
    
    public static void indexedMsg(final ICommandSender player, final String message, final int index) {
        if (player.func_130014_f_().field_72995_K) {
            BrandonsCore.proxy.setChatAtIndex((ITextComponent)new TextComponentString(message), index);
        }
    }
    
    public static void indexedMsg(final ICommandSender player, final String message) {
        if (player.func_130014_f_().field_72995_K) {
            BrandonsCore.proxy.setChatAtIndex((ITextComponent)new TextComponentString(message), -330553055);
        }
    }
    
    public static void indexedMsg(final ICommandSender player, final String message, final TextFormatting colour) {
        if (player.func_130014_f_().field_72995_K) {
            BrandonsCore.proxy.setChatAtIndex(new TextComponentString(message).func_150255_a(new Style().func_150238_a(colour)), -330553055);
        }
    }
    
    public static void indexedMsg(final ICommandSender player, final String message, final Style style) {
        if (player.func_130014_f_().field_72995_K) {
            BrandonsCore.proxy.setChatAtIndex(new TextComponentString(message).func_150255_a(style), -330553055);
        }
    }
}
