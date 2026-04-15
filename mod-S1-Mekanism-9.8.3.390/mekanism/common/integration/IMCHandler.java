// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration;

import java.util.Iterator;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.MachineInput;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.Mekanism;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import java.util.List;

public class IMCHandler
{
    public void onIMCEvent(final List<FMLInterModComms.IMCMessage> messages) {
        for (final FMLInterModComms.IMCMessage msg : messages) {
            if (msg.isNBTMessage()) {
                boolean found = false;
                boolean delete = false;
                String message = msg.key;
                if (message.equals("ShapedMekanismRecipe") || message.equals("ShapelessMekanismRecipe") || message.equals("DeleteMekanismRecipes") || message.equals("RemoveMekanismRecipes")) {
                    Mekanism.logger.warn(msg.getSender() + " tried to send IMC " + message + " which has been deleted. Please notify the mod developer to use JSON recipes.");
                    found = true;
                }
                if (message.startsWith("Delete") || message.startsWith("Remove")) {
                    message = message.replace("Delete", "").replace("Remove", "");
                    delete = true;
                }
                for (final RecipeHandler.Recipe<?, ?, ?> type : RecipeHandler.Recipe.values()) {
                    if (message.equalsIgnoreCase(type.getRecipeName() + "Recipe")) {
                        this.handleRecipe(type, msg, delete);
                        found = true;
                        break;
                    }
                }
                if (found) {
                    continue;
                }
                Mekanism.logger.error(msg.getSender() + " sent unknown IMC message with key '" + msg.key + ".'");
            }
        }
    }
    
    private <INPUT extends MachineInput<INPUT>, OUTPUT extends MachineOutput<OUTPUT>, RECIPE extends MachineRecipe<INPUT, OUTPUT, RECIPE>> void handleRecipe(final RecipeHandler.Recipe<INPUT, OUTPUT, RECIPE> type, final FMLInterModComms.IMCMessage msg, final boolean delete) {
        final INPUT input = type.createInput(msg.getNBTValue());
        if (input != null && input.isValid()) {
            final RECIPE recipe = type.createRecipe(input, msg.getNBTValue());
            if (recipe != null && recipe.recipeOutput != null) {
                if (delete) {
                    RecipeHandler.removeRecipe(type, recipe);
                    Mekanism.logger.info(msg.getSender() + " removed recipe of type " + type.getRecipeName() + " from the recipe list.");
                }
                else {
                    RecipeHandler.addRecipe(type, recipe);
                    Mekanism.logger.info(msg.getSender() + " added recipe of type " + type.getRecipeName() + " to the recipe list.");
                }
            }
            else {
                Mekanism.logger.error(msg.getSender() + " attempted to " + (delete ? "remove" : "add") + " recipe of type " + type.getRecipeName() + " with an invalid output.");
            }
        }
        else {
            Mekanism.logger.error(msg.getSender() + " attempted to " + (delete ? "remove" : "add") + " recipe of type " + type.getRecipeName() + " with an invalid input.");
        }
    }
}
