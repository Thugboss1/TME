// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.dynamo.steam;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.plugins.jei.Drawables;
import java.util.Set;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import cofh.core.inventory.ComparableItemStack;
import cofh.thermalexpansion.util.managers.dynamo.SteamManager;
import java.util.ArrayList;
import java.util.List;
import cofh.thermalexpansion.block.dynamo.BlockDynamo;
import cofh.thermalexpansion.gui.client.dynamo.GuiDynamoSteam;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategory;
import cofh.thermalexpansion.ThermalExpansion;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import cofh.thermalexpansion.plugins.jei.dynamo.BaseFuelCategory;

public class SteamFuelCategory extends BaseFuelCategory<SteamFuelWrapper>
{
    public static boolean enable;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        final String category = "Plugins.JEI";
        if (!(SteamFuelCategory.enable = ThermalExpansion.CONFIG_CLIENT.get(category, "Dynamo.Steam", SteamFuelCategory.enable))) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new SteamFuelCategory(guiHelper) });
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!SteamFuelCategory.enable) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(registry, guiHelper), "thermalexpansion.steam");
        registry.addRecipeClickArea((Class)GuiDynamoSteam.class, 115, 35, 16, 16, new String[] { "thermalexpansion.steam" });
        registry.addRecipeCatalyst((Object)BlockDynamo.dynamoSteam, new String[] { "thermalexpansion.steam" });
    }
    
    public static List<SteamFuelWrapper> getRecipes(final IModRegistry registry, final IGuiHelper guiHelper) {
        final List<SteamFuelWrapper> recipes = new ArrayList<SteamFuelWrapper>();
        for (final ComparableItemStack fuel : SteamManager.getFuels()) {
            final ItemStack fuelStack = fuel.toItemStack();
            recipes.add(new SteamFuelWrapper(guiHelper, fuelStack, SteamManager.getFuelEnergy(fuelStack)));
        }
        final Set specificFuels = SteamManager.getFuels();
        for (final ItemStack fuel2 : registry.getIngredientRegistry().getFuels()) {
            if (specificFuels.contains(new ComparableItemStack(fuel2))) {
                continue;
            }
            final int energy = SteamManager.getFuelEnergy(fuel2);
            if (energy <= 0) {
                continue;
            }
            recipes.add(new SteamFuelWrapper(guiHelper, fuel2, energy));
        }
        return recipes;
    }
    
    public SteamFuelCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(GuiDynamoSteam.TEXTURE, 26, 11, 70, 62, 0, 0, 16, 78);
        this.energyMeter = Drawables.getDrawables(guiHelper).getEnergyEmpty();
        this.durationEmpty = Drawables.getDrawables(guiHelper).getScale(4);
        this.localizedName = StringHelper.localize("tile.thermalexpansion.dynamo.steam.name");
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.steam";
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final SteamFuelWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<ItemStack>> inputs = ingredients.getInputs((Class)ItemStack.class);
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 33, 23);
        guiItemStacks.set(0, (List)inputs.get(0));
    }
    
    static {
        SteamFuelCategory.enable = true;
    }
}
