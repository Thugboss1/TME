// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.botania.lexicon.commands;

import java.util.Iterator;
import crafttweaker.mc1120.commands.SpecialMessagesChat;
import vazkii.botania.api.lexicon.LexiconCategory;
import vazkii.botania.api.BotaniaAPI;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import crafttweaker.mc1120.commands.CraftTweakerCommand;

public class LexiconCategoryLogger extends CraftTweakerCommand
{
    public LexiconCategoryLogger() {
        super("botlexcats");
    }
    
    public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] arguments) {
        CraftTweakerAPI.logCommand("Botania Lexicon Categories");
        for (final LexiconCategory category : BotaniaAPI.getAllCategories()) {
            CraftTweakerAPI.logCommand(category.getUnlocalizedName());
        }
        if (sender != null) {
            sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("List generated;", sender));
        }
    }
    
    protected void init() {
    }
}
