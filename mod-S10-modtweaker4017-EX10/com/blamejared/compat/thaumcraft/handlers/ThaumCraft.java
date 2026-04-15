// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thaumcraft.handlers;

import thaumcraft.api.aspects.AspectList;
import com.blamejared.compat.thaumcraft.handlers.aspects.CTAspectStack;
import com.blamejared.compat.thaumcraft.handlers.aspects.CTAspect;
import crafttweaker.mc1120.commands.CTChatCommand;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.crafting.IThaumcraftRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import thaumcraft.api.internal.WeightedRandomLoot;
import thaumcraft.api.crafting.IArcaneRecipe;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import thaumcraft.api.crafting.InfusionRecipe;
import thaumcraft.api.crafting.CrucibleRecipe;
import thaumcraft.api.aspects.Aspect;
import com.blamejared.mtlib.helpers.LogHelper;
import thaumcraft.api.internal.CommonInternals;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import crafttweaker.mc1120.commands.SpecialMessagesChat;
import net.minecraft.util.text.ITextComponent;
import crafttweaker.mc1120.commands.CraftTweakerCommand;
import crafttweaker.zenscript.IBracketHandler;
import crafttweaker.zenscript.GlobalRegistry;
import com.blamejared.compat.thaumcraft.handlers.brackets.BracketHandlerAspect;

public class ThaumCraft
{
    public static void preInit() {
        GlobalRegistry.registerBracketHandler((IBracketHandler)new BracketHandlerAspect());
    }
    
    public static void registerCommands() {
        CTChatCommand.registerCommand((CraftTweakerCommand)new CraftTweakerCommand("thaumcraftDump") {
            protected void init() {
                this.setDescription(new ITextComponent[] { SpecialMessagesChat.getClickableCommandText("§2/ct thaumcraftDump", "/ct thaumcraftDump", true), SpecialMessagesChat.getNormalMessage(" §3Dumps all the Thaumcraft information to the crafttweaker log") });
            }
            
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                CraftTweakerAPI.logCommand("Thaumcraft dump:");
                CraftTweakerAPI.logCommand("-Smelting Bonus:");
                CommonInternals.smeltingBonus.forEach(b -> CraftTweakerAPI.logCommand(String.format("--in: %s, out: %s, change: %s", LogHelper.getStackDescription(b.in), LogHelper.getStackDescription((Object)b.out), b.chance)));
                CraftTweakerAPI.logCommand("-Warp");
                CommonInternals.warpMap.forEach((key, val) -> CraftTweakerAPI.logCommand(String.format("--Item: %s has warp: %s", key, val)));
                CraftTweakerAPI.logCommand("-Aspects");
                Aspect.aspects.forEach((key, val) -> CraftTweakerAPI.logCommand("--Aspect " + val.getName()));
                CraftTweakerAPI.logCommand("-Recipes(Grouped)");
                CommonInternals.craftingRecipeCatalog.forEach((key, val) -> {
                    if (val instanceof CrucibleRecipe) {
                        final ItemStack recipeOutput = ((CrucibleRecipe)val).getRecipeOutput();
                        CraftTweakerAPI.logCommand(String.format("--Crucible: name: %s, group: %s, research: %s, output %s", key, val.getGroup(), val.getResearch(), LogHelper.getStackDescription((Object)recipeOutput)));
                    }
                    else if (val instanceof InfusionRecipe) {
                        final Object recipeOutput2 = ((InfusionRecipe)val).getRecipeOutput();
                        CraftTweakerAPI.logCommand(String.format("--Infusion: name: %s, group: %s, research: %s, output %s", key, val.getGroup(), val.getResearch(), LogHelper.getStackDescription(recipeOutput2)));
                    }
                    else {
                        CraftTweakerAPI.logCommand(String.format("--Unknown: name: %s, group: %s, research: %s", key, val.getGroup(), val.getResearch()));
                    }
                    return;
                });
                CraftTweakerAPI.logCommand("-ArcaneWorkbench");
                for (final IRecipe recipe : ForgeRegistries.RECIPES) {
                    if (recipe instanceof IArcaneRecipe) {
                        CraftTweakerAPI.logCommand(String.format("--Output: %s, name %s", LogHelper.getStackDescription((Object)recipe.func_77571_b()), recipe.getRegistryName()));
                    }
                }
                CraftTweakerAPI.logCommand("-Lootbags");
                CraftTweakerAPI.logCommand("--Common");
                WeightedRandomLoot.lootBagCommon.forEach(re -> CraftTweakerAPI.logCommand(LogHelper.getStackDescription((Object)re.item) + ""));
                CraftTweakerAPI.logCommand("--Uncommon");
                WeightedRandomLoot.lootBagUncommon.forEach(re -> CraftTweakerAPI.logCommand(LogHelper.getStackDescription((Object)re.item) + ""));
                CraftTweakerAPI.logCommand("--Rare");
                WeightedRandomLoot.lootBagRare.forEach(re -> CraftTweakerAPI.logCommand(LogHelper.getStackDescription((Object)re.item) + ""));
                sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("Thaumcraft dump generated", sender));
            }
        });
    }
    
    public static Aspect getAspect(final CTAspect aspect) {
        return aspect.getInternal();
    }
    
    public static Aspect getAspect(final CTAspectStack aspect) {
        return aspect.getInternal().getInternal();
    }
    
    public static AspectList getAspects(final CTAspectStack[] aspects) {
        final AspectList list = new AspectList();
        for (final CTAspectStack aspect : aspects) {
            list.add(getAspect(aspect), aspect.getAmount());
        }
        return list;
    }
}
