// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.botania.commands;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import crafttweaker.mc1120.commands.SpecialMessagesChat;
import vazkii.botania.api.recipe.RecipeRuneAltar;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import java.util.Collection;
import com.blamejared.mtlib.helpers.StringHelper;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.recipe.RecipePureDaisy;
import vazkii.botania.api.recipe.RecipeManaInfusion;
import vazkii.botania.api.recipe.RecipeElvenTrade;
import vazkii.botania.api.recipe.RecipeBrew;
import com.blamejared.mtlib.helpers.LogHelper;
import crafttweaker.CraftTweakerAPI;
import vazkii.botania.api.recipe.RecipePetals;
import vazkii.botania.api.BotaniaAPI;
import java.util.Arrays;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import java.util.List;
import crafttweaker.mc1120.commands.CraftTweakerCommand;

public class BotaniaLogger extends CraftTweakerCommand
{
    private static final List<String> ARGS;
    
    public BotaniaLogger() {
        super("botania");
    }
    
    public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] arguments) {
        final List<String> args = Arrays.asList(arguments);
        if (args.contains("apothecary")) {
            for (final RecipePetals recipe : BotaniaAPI.petalRecipes) {
                CraftTweakerAPI.logCommand("Botania Apothecary Recipes");
                CraftTweakerAPI.logCommand(String.format("mods.botania.Apothecary.addRecipe(%s, %s);", LogHelper.getStackDescription((Object)recipe.getOutput()), LogHelper.getListDescription(recipe.getInputs())));
            }
        }
        else if (args.contains("brews")) {
            for (final RecipeBrew recipe2 : BotaniaAPI.brewRecipes) {
                CraftTweakerAPI.logCommand("Botania Brewing Recipes");
                CraftTweakerAPI.logCommand(String.format("mods.botania.Brew.addRecipe(%s, \"%s\");", LogHelper.getListDescription(recipe2.getInputs()), recipe2.getBrew().getKey()));
            }
        }
        else if (args.contains("trades")) {
            for (final RecipeElvenTrade recipe3 : BotaniaAPI.elvenTradeRecipes) {
                CraftTweakerAPI.logCommand("Botania Trading Recipes");
                CraftTweakerAPI.logCommand(String.format("mods.botania.ElvenTrade.addRecipe(%s, %s);", LogHelper.getStackDescription((Object)recipe3.getOutputs()), LogHelper.getListDescription(recipe3.getInputs())));
            }
        }
        else if (args.contains("infusions")) {
            for (final RecipeManaInfusion recipe4 : BotaniaAPI.manaInfusionRecipes) {
                CraftTweakerAPI.logCommand("Botania Infusion Recipes");
                CraftTweakerAPI.logCommand(String.format("mods.botania.ManaInfusion.add%s(%s, %s, %d);", recipe4.isAlchemy() ? "Alchemy" : (recipe4.isConjuration() ? "Conjuration" : "Infusion"), LogHelper.getStackDescription((Object)recipe4.getOutput()), LogHelper.getStackDescription(recipe4.getInput()), recipe4.getManaToConsume()));
            }
        }
        else if (args.contains("daisy")) {
            for (final RecipePureDaisy recipe5 : BotaniaAPI.pureDaisyRecipes) {
                CraftTweakerAPI.logCommand("Botania Daisy Recipes");
                CraftTweakerAPI.logCommand(String.format("mods.botania.PureDaisy.addRecipe(%s, %s);", LogHelper.getStackDescription(recipe5.getInput()), LogHelper.getStackDescription((Object)new ItemStack(recipe5.getOutputState().func_177230_c(), 1))));
            }
        }
        else {
            if (!args.contains("altar")) {
                if (sender != null) {
                    sender.func_145747_a((ITextComponent)new TextComponentString("Invalid arguments for command. Valid arguments: " + StringHelper.join((Collection)BotaniaLogger.ARGS, ", ")));
                }
                return;
            }
            for (final RecipeRuneAltar recipe6 : BotaniaAPI.runeAltarRecipes) {
                CraftTweakerAPI.logCommand("Botania Altar Recipes");
                CraftTweakerAPI.logCommand(String.format("mods.botania.RuneAltar.addRecipe(%s, %s, %d);", LogHelper.getStackDescription((Object)recipe6.getOutput()), LogHelper.getListDescription(recipe6.getInputs()), recipe6.getManaUsage()));
            }
        }
        if (sender != null) {
            sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("List generated;", sender));
        }
    }
    
    protected void init() {
    }
    
    static {
        ARGS = (List)ImmutableList.of((Object)"apothecary", (Object)"brews", (Object)"trades", (Object)"infusions", (Object)"daisy", (Object)"altar");
    }
}
