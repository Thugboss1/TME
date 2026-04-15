// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.chisel;

import crafttweaker.mc1120.commands.CTChatCommand;
import team.chisel.api.carving.CarvingUtils;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import crafttweaker.mc1120.commands.SpecialMessagesChat;
import net.minecraft.util.text.ITextComponent;
import crafttweaker.mc1120.commands.CraftTweakerCommand;

public class Chisel
{
    public static void registerCommands() {
        CTChatCommand.registerCommand((CraftTweakerCommand)new CraftTweakerCommand("chiselGroups") {
            protected void init() {
                this.setDescription(new ITextComponent[] { SpecialMessagesChat.getClickableCommandText("§2/ct chiselGroups", "/ct chiselGroups", true), SpecialMessagesChat.getNormalMessage(" §3Dumps all the Chisel group names to the crafttweaker log") });
            }
            
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                CraftTweakerAPI.logCommand("Chisel Group Names:");
                CarvingUtils.getChiselRegistry().getSortedGroupNames().forEach(str -> CraftTweakerAPI.logCommand("- " + str));
                sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("Chisel Group Names list generated", sender));
            }
        });
    }
}
