// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.client.jei;

import java.util.Iterator;
import java.util.Collection;
import vazkii.arl.recipe.MultiRecipe;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.CraftingManager;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class JeiPlugin implements IModPlugin
{
    public void register(final IModRegistry registry) {
        for (final IRecipe recipe : CraftingManager.field_193380_a) {
            if (recipe instanceof MultiRecipe) {
                registry.addRecipes((Collection)((MultiRecipe)recipe).getRecipes(), "minecraft.crafting");
            }
        }
    }
}
