// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mods.jei;

import crafttweaker.mods.jei.recipeWrappers.CraftingRecipeWrapperShaped;
import crafttweaker.mods.jei.recipeWrappers.CraftingRecipeWrapperShapeless;
import crafttweaker.mods.jei.recipeWrappers.BrewingRecipeCWrapper;
import java.util.Collection;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.function.Consumer;
import java.util.Iterator;
import mezz.jei.api.recipe.IRecipeCategory;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import crafttweaker.mc1120.commands.SpecialMessagesChat;
import net.minecraft.util.text.ITextComponent;
import crafttweaker.mc1120.commands.CraftTweakerCommand;
import crafttweaker.mc1120.commands.CTChatCommand;
import crafttweaker.mods.jei.commands.ConflictCommand;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "crafttweakerjei", name = "CraftTweaker JEI Support", version = "2.0.3", dependencies = "after:jei@[4.12.0,);", acceptedMinecraftVersions = "[1.12, 1.13)")
public class JEIMod
{
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        if (Loader.isModLoaded("jei")) {
            CTChatCommand.registerCommand(new ConflictCommand());
            CTChatCommand.registerCommand(new CraftTweakerCommand("jeiCategories") {
                @Override
                protected void init() {
                    this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct jeiCategories", "/ct jeiCategories", true), SpecialMessagesChat.getNormalMessage(" §3Lists all JEI recipe categories in the game"));
                }
                
                @Override
                public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                    CraftTweakerAPI.logCommand("--- JEI Categories ---");
                    for (final IRecipeCategory<?> category : JEIAddonPlugin.recipeRegistry.getRecipeCategories()) {
                        CraftTweakerAPI.logCommand(category.getUid());
                    }
                    sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("List of categories generated;", sender));
                }
            });
        }
        else {
            CTChatCommand.registerCommand(new CraftTweakerCommand("conflict") {
                @Override
                protected void init() {
                    this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct conflict", "/ct conflict", true), SpecialMessagesChat.getNormalMessage(" §3Lists all conflicting crafting recipes in the game"), SpecialMessagesChat.getNormalMessage(" §3Might take a bit of time depending on the size of the pack"), SpecialMessagesChat.getNormalMessage(" §3This needs to be run on a client and with JEI installed"));
                }
                
                @Override
                public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                    sender.func_145747_a(SpecialMessagesChat.getNormalMessage("§4This Command needs to be run with JEI installed"));
                }
            });
        }
    }
    
    public static void applyActions() {
        if (Loader.isModLoaded("jei")) {
            try {
                JEI.LATE_ACTIONS_PRE.forEach(CraftTweakerAPI::apply);
                JEI.LATE_ACTIONS_POST.forEach(CraftTweakerAPI::apply);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            if (JEIAddonPlugin.itemRegistry != null) {
                if (!JEI.HIDDEN_ITEMS.isEmpty()) {
                    JEIAddonPlugin.itemRegistry.removeIngredientsAtRuntime(VanillaTypes.ITEM, (Collection)JEI.HIDDEN_ITEMS);
                }
                if (!JEI.HIDDEN_LIQUIDS.isEmpty()) {
                    JEIAddonPlugin.itemRegistry.removeIngredientsAtRuntime(VanillaTypes.FLUID, (Collection)JEI.HIDDEN_LIQUIDS);
                }
            }
            if (JEIAddonPlugin.recipeRegistry != null && !JEI.HIDDEN_CATEGORIES.isEmpty()) {
                JEI.HIDDEN_CATEGORIES.forEach(str -> {
                    try {
                        JEIAddonPlugin.recipeRegistry.hideRecipeCategory(str);
                    }
                    catch (final RuntimeException e2) {
                        CraftTweakerAPI.logError("Failed to hide recipe category: " + str, e2);
                    }
                });
            }
        }
    }
    
    public static void onRegistered() {
        try {
            JEI.DESCRIPTIONS.forEach(CraftTweakerAPI::apply);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        BrewingRecipeCWrapper.registerBrewingRecipe();
        CraftingRecipeWrapperShapeless.registerCraftingRecipes();
        CraftingRecipeWrapperShaped.registerCraftingRecipes();
    }
}
