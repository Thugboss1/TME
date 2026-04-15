// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.inspirations;

import crafttweaker.mc1120.commands.CTChatCommand;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import java.util.TreeSet;
import net.minecraft.potion.PotionType;
import net.minecraft.item.EnumDyeColor;
import crafttweaker.CraftTweakerAPI;
import java.util.Arrays;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import crafttweaker.mc1120.commands.SpecialMessagesChat;
import net.minecraft.util.text.ITextComponent;
import crafttweaker.mc1120.commands.CraftTweakerCommand;

public class Inspirations
{
    public static void registerCommands() {
        CTChatCommand.registerCommand((CraftTweakerCommand)new CraftTweakerCommand("inspirations") {
            protected void init() {
                this.setDescription(new ITextComponent[] { SpecialMessagesChat.getClickableCommandText("§2/ct inspirations {dyes|potions}", "/ct inspirations {dyes|potions}", false), SpecialMessagesChat.getNormalMessage(" §3Dumps all the dye names or potion type resource locations to the log") });
            }
            
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] arguments) {
                final List<String> args = Arrays.asList(arguments);
                if (args.contains("dyes")) {
                    CraftTweakerAPI.logCommand("Inspirations Dye Colors:");
                    for (final EnumDyeColor dye : EnumDyeColor.values()) {
                        CraftTweakerAPI.logCommand(dye.func_176610_l());
                    }
                }
                else if (args.contains("potions")) {
                    CraftTweakerAPI.logCommand("Inspirations Potion Types:");
                    for (final ResourceLocation potion : new TreeSet(PotionType.field_185176_a.func_148742_b())) {
                        CraftTweakerAPI.logCommand(potion.toString());
                    }
                }
                else if (sender != null) {
                    sender.func_145747_a((ITextComponent)new TextComponentString("Invalid arguments for command. Valid arguments: dyes, potions"));
                }
                if (sender != null) {
                    sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("List generated;", sender));
                }
            }
        });
    }
}
