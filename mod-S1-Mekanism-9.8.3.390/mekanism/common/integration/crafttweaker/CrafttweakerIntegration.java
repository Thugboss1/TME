// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker;

import java.util.LinkedList;
import mekanism.common.integration.crafttweaker.commands.MekRecipesCommand;
import mekanism.common.integration.crafttweaker.commands.InfuseTypesCommand;
import crafttweaker.mc1120.commands.CraftTweakerCommand;
import crafttweaker.mc1120.commands.CTChatCommand;
import mekanism.common.integration.crafttweaker.commands.GasesCommand;
import mekanism.common.Mekanism;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.IAction;
import java.util.List;

public class CrafttweakerIntegration
{
    public static final List<IAction> LATE_REMOVALS;
    public static final List<IAction> LATE_ADDITIONS;
    
    public static void applyRecipeChanges() {
        applyChanges(CrafttweakerIntegration.LATE_REMOVALS);
        applyChanges(CrafttweakerIntegration.LATE_ADDITIONS);
    }
    
    private static void applyChanges(final List<IAction> actions) {
        actions.forEach(action -> {
            try {
                CraftTweakerAPI.apply(action);
            }
            catch (final Exception e) {
                Mekanism.logger.error("CT action failed", (Throwable)e);
                CraftTweakerAPI.logError("Mekanism CT action failed", (Throwable)e);
            }
        });
    }
    
    public static void registerCommands() {
        CTChatCommand.registerCommand((CraftTweakerCommand)new GasesCommand());
        CTChatCommand.registerCommand((CraftTweakerCommand)new InfuseTypesCommand());
        CTChatCommand.registerCommand((CraftTweakerCommand)new MekRecipesCommand());
    }
    
    static {
        LATE_REMOVALS = new LinkedList<IAction>();
        LATE_ADDITIONS = new LinkedList<IAction>();
    }
}
