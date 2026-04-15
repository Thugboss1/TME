// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.jei;

import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.api.ingredients.IIngredientBlacklist;
import java.util.function.Consumer;
import thaumicenergistics.api.ThEApi;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class ThEJEI implements IModPlugin
{
    public void register(final IModRegistry registry) {
        ThEApi.instance().items().arcaneTerminal().maybeStack(1).ifPresent(stack -> {
            final IRecipeTransferHandler handler = (IRecipeTransferHandler)new ACTRecipeTransferHandler(registry.getJeiHelpers().recipeTransferHandlerHelper());
            registry.getRecipeTransferRegistry().addRecipeTransferHandler(handler, "minecraft.crafting");
            registry.getRecipeTransferRegistry().addRecipeTransferHandler(handler, "THAUMCRAFT_ARCANE_WORKBENCH");
            registry.addRecipeCatalyst((Object)stack, new String[] { "THAUMCRAFT_ARCANE_WORKBENCH" });
            return;
        });
        final IIngredientBlacklist blacklist = registry.getJeiHelpers().getIngredientBlacklist();
        ThEApi.instance().items().dummyAspect().maybeStack(1).ifPresent(blacklist::addIngredientToBlacklist);
    }
}
