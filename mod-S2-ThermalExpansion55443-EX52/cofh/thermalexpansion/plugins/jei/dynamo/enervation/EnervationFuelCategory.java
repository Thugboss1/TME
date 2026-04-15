// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.dynamo.enervation;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.plugins.jei.Drawables;
import java.util.Iterator;
import cofh.core.inventory.ComparableItemStackNBT;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import java.util.HashSet;
import cofh.redstoneflux.api.IEnergyContainerItem;
import net.minecraft.item.Item;
import cofh.core.inventory.ComparableItemStack;
import cofh.thermalexpansion.util.managers.dynamo.EnervationManager;
import java.util.ArrayList;
import java.util.List;
import cofh.thermalexpansion.block.dynamo.BlockDynamo;
import cofh.thermalexpansion.gui.client.dynamo.GuiDynamoEnervation;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategory;
import cofh.thermalexpansion.ThermalExpansion;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import cofh.thermalexpansion.plugins.jei.dynamo.BaseFuelCategory;

public class EnervationFuelCategory extends BaseFuelCategory<EnervationFuelWrapper>
{
    public static boolean enable;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        final String category = "Plugins.JEI";
        if (!(EnervationFuelCategory.enable = ThermalExpansion.CONFIG_CLIENT.get(category, "Dynamo.Enervation", EnervationFuelCategory.enable))) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new EnervationFuelCategory(guiHelper) });
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!EnervationFuelCategory.enable) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.enervation");
        registry.addRecipeClickArea((Class)GuiDynamoEnervation.class, 115, 35, 16, 16, new String[] { "thermalexpansion.enervation" });
        registry.addRecipeCatalyst((Object)BlockDynamo.dynamoEnervation, new String[] { "thermalexpansion.enervation" });
    }
    
    public static List<EnervationFuelWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<EnervationFuelWrapper> recipes = new ArrayList<EnervationFuelWrapper>();
        for (final ComparableItemStack fuel : EnervationManager.getFuels()) {
            final ItemStack fuelStack = fuel.toItemStack();
            recipes.add(new EnervationFuelWrapper(guiHelper, fuelStack, EnervationManager.getFuelEnergy(fuelStack)));
        }
        for (final Item item : Item.field_150901_e) {
            if (item instanceof IEnergyContainerItem) {
                try {
                    final HashSet<ComparableItemStack> processedStacks = new HashSet<ComparableItemStack>();
                    final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                    item.func_150895_a(item.func_77640_w(), (NonNullList)list);
                    for (final ItemStack fuel2 : list) {
                        final IEnergyContainerItem energyContainerItem = (IEnergyContainerItem)item;
                        final int maxEnergyStored = energyContainerItem.getMaxEnergyStored(fuel2);
                        if (maxEnergyStored != 0) {
                            energyContainerItem.receiveEnergy(fuel2, Integer.MAX_VALUE, false);
                            if (!processedStacks.add((ComparableItemStack)new ComparableItemStackNBT(fuel2))) {
                                continue;
                            }
                            final int energy = EnervationManager.getFuelEnergy(fuel2);
                            if (energy <= 0) {
                                continue;
                            }
                            recipes.add(new EnervationFuelWrapper(guiHelper, fuel2, energy, maxEnergyStored));
                        }
                    }
                }
                catch (final Exception e) {
                    ThermalExpansion.LOG.error("Exception thrown while getting Enervation Dynamo fuels.", (Throwable)e);
                }
            }
        }
        return recipes;
    }
    
    public EnervationFuelCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(GuiDynamoEnervation.TEXTURE, 26, 11, 70, 62, 0, 0, 16, 78);
        this.energyMeter = Drawables.getDrawables(guiHelper).getEnergyEmpty();
        this.durationEmpty = Drawables.getDrawables(guiHelper).getScale(6);
        this.localizedName = StringHelper.localize("tile.thermalexpansion.dynamo.enervation.name");
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.enervation";
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final EnervationFuelWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<ItemStack>> inputs = ingredients.getInputs((Class)ItemStack.class);
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 33, 23);
        guiItemStacks.set(0, (List)inputs.get(0));
    }
    
    static {
        EnervationFuelCategory.enable = true;
    }
}
