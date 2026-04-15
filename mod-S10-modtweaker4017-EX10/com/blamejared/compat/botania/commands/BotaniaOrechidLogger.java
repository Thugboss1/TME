// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.botania.commands;

import java.util.Iterator;
import crafttweaker.mc1120.commands.SpecialMessagesChat;
import crafttweaker.CraftTweakerAPI;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import crafttweaker.mc1120.commands.CraftTweakerCommand;

public class BotaniaOrechidLogger extends CraftTweakerCommand
{
    public BotaniaOrechidLogger() {
        super("botorechid");
    }
    
    public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] arguments) {
        for (final String str : BotaniaAPI.oreWeights.keySet()) {
            CraftTweakerAPI.logCommand(str + ": " + BotaniaAPI.oreWeights.get(str));
        }
        if (sender != null) {
            sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("List generated;", sender));
        }
    }
    
    protected void init() {
    }
}
