// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.tconstruct;

import crafttweaker.mc1120.commands.CTChatCommand;
import java.util.Iterator;
import net.minecraft.util.text.TextFormatting;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.TinkerRegistry;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import crafttweaker.mc1120.commands.SpecialMessagesChat;
import net.minecraft.util.text.ITextComponent;
import crafttweaker.mc1120.commands.CraftTweakerCommand;

public class TConstruct
{
    public static void registerCommands() {
        CTChatCommand.registerCommand((CraftTweakerCommand)new CraftTweakerCommand("ticmat") {
            protected void init() {
                this.setDescription(new ITextComponent[] { SpecialMessagesChat.getClickableCommandText("§2/ct ticmat", "/ct ticmat", true), SpecialMessagesChat.getNormalMessage(" §3Dumps all the Tinkers Construct material names to the crafttweaker log") });
            }
            
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                CraftTweakerAPI.logCommand("Tinkers Construct Materials:");
                for (final Material material : TinkerRegistry.getAllMaterials()) {
                    final StringBuilder builder = new StringBuilder("-").append(material.identifier).append("\n");
                    for (final IMaterialStats stats : material.getAllStats()) {
                        for (final String s : stats.getLocalizedInfo()) {
                            builder.append(s.replaceAll(TextFormatting.RESET.toString(), "").replaceAll("[^\\x00-\\x7F]", "")).append("\n");
                        }
                    }
                    CraftTweakerAPI.logCommand(builder.toString());
                }
                sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("Tinkers Construct Materials list generated", sender));
            }
        });
    }
}
