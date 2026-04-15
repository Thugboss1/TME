// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.init;

import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.ModItems;
import tk.zeitheron.botanicadds.api.GaiaPlateRecipes;

public class GaiaPlateRecipesBA
{
    public static GaiaPlateRecipes.RecipeGaiaPlate TERRA_STEEL;
    public static GaiaPlateRecipes.RecipeGaiaPlate GAIA_STEEL;
    
    public static void init() {
        GaiaPlateRecipesBA.TERRA_STEEL = GaiaPlateRecipes.registerGaiaPlateRecipe(new ItemStack(ModItems.manaResource, 1, 4), 300000, "manaDiamond", "manaPearl", "ingotManasteel");
        GaiaPlateRecipesBA.GAIA_STEEL = GaiaPlateRecipes.registerGaiaPlateRecipe(new ItemStack(ItemsBA.GAIASTEEL_INGOT), 1000000, "elvenDragonstone", "elvenPixieDust", "gaiaIngot");
    }
}
