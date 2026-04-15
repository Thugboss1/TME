// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.furnace;

import java.util.Iterator;
import it.unimi.dsi.fastutil.ints.Int2BooleanMap;
import mezz.jei.api.recipe.IStackHelper;
import mezz.jei.api.IGuiHelper;
import java.util.Collection;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import it.unimi.dsi.fastutil.ints.Int2BooleanArrayMap;
import java.util.List;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.ingredients.IIngredientRegistry;

public final class FuelRecipeMaker
{
    private FuelRecipeMaker() {
    }
    
    public static List<FuelRecipe> getFuelRecipes(final IIngredientRegistry ingredientRegistry, final IJeiHelpers helpers) {
        final IGuiHelper guiHelper = helpers.getGuiHelper();
        final IStackHelper stackHelper = helpers.getStackHelper();
        final List<ItemStack> fuelStacks = ingredientRegistry.getFuels();
        final Int2BooleanMap oreIdsHaveRecipe = (Int2BooleanMap)new Int2BooleanArrayMap();
        final List<FuelRecipe> fuelRecipes = new ArrayList<FuelRecipe>(fuelStacks.size());
        for (final ItemStack fuelStack : fuelStacks) {
            final int burnTime = TileEntityFurnace.func_145952_a(fuelStack);
            final List<ItemStack> subtypes = stackHelper.getSubtypes(fuelStack);
            final List<ItemStack> fuels = new ArrayList<ItemStack>();
            for (final ItemStack subtype : subtypes) {
                if (TileEntityFurnace.func_145952_a(subtype) == burnTime) {
                    fuels.add(subtype);
                }
            }
            if (fuels.isEmpty()) {
                fuels.add(fuelStack);
            }
            if (fuels.size() <= 1) {
                final int[] oreIDs = OreDictionary.getOreIDs(fuelStack);
                boolean hasOreRecipe = false;
                for (final int oreId : oreIDs) {
                    if (!oreIdsHaveRecipe.containsKey(oreId)) {
                        final String oreName = OreDictionary.getOreName(oreId);
                        final List<ItemStack> ores = stackHelper.getAllSubtypes((Iterable)OreDictionary.getOres(oreName));
                        if (ores.size() > 1 && ores.stream().allMatch(itemStack -> TileEntityFurnace.func_145952_a(itemStack) == burnTime)) {
                            oreIdsHaveRecipe.put(oreId, true);
                            fuelRecipes.add(new FuelRecipe(guiHelper, ores, burnTime));
                        }
                        else {
                            oreIdsHaveRecipe.put(oreId, false);
                        }
                    }
                    hasOreRecipe |= oreIdsHaveRecipe.get(oreId);
                }
                if (hasOreRecipe) {
                    continue;
                }
                fuelRecipes.add(new FuelRecipe(guiHelper, fuels, burnTime));
            }
            else {
                fuelRecipes.add(new FuelRecipe(guiHelper, fuels, burnTime));
            }
        }
        return fuelRecipes;
    }
}
