// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.botania;

import com.blamejared.compat.botania.lexicon.commands.LexiconPageLogger;
import com.blamejared.compat.botania.lexicon.commands.LexiconKnowledgeTypesLogger;
import com.blamejared.compat.botania.lexicon.commands.LexiconEntryLogger;
import com.blamejared.compat.botania.lexicon.commands.LexiconCategoryLogger;
import com.blamejared.compat.botania.commands.BotaniaOrechidLogger;
import com.blamejared.compat.botania.commands.BotaniaLogger;
import crafttweaker.mc1120.commands.CraftTweakerCommand;
import crafttweaker.mc1120.commands.CTChatCommand;
import com.blamejared.compat.botania.commands.BotaniaBrewLogger;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import net.minecraft.item.ItemStack;

public class Botania
{
    public static boolean isSubtile(final ItemStack stack) {
        return stack.func_77973_b() instanceof ItemBlockSpecialFlower;
    }
    
    public static boolean subtileMatches(final ItemStack stack, final ItemStack stack2) {
        return ItemBlockSpecialFlower.getType(stack2).equals(ItemBlockSpecialFlower.getType(stack));
    }
    
    public static void registerCommands() {
        CTChatCommand.registerCommand((CraftTweakerCommand)new BotaniaBrewLogger());
        CTChatCommand.registerCommand((CraftTweakerCommand)new BotaniaLogger());
        CTChatCommand.registerCommand((CraftTweakerCommand)new BotaniaOrechidLogger());
        CTChatCommand.registerCommand((CraftTweakerCommand)new LexiconCategoryLogger());
        CTChatCommand.registerCommand((CraftTweakerCommand)new LexiconEntryLogger());
        CTChatCommand.registerCommand((CraftTweakerCommand)new LexiconKnowledgeTypesLogger());
        CTChatCommand.registerCommand((CraftTweakerCommand)new LexiconPageLogger());
    }
}
