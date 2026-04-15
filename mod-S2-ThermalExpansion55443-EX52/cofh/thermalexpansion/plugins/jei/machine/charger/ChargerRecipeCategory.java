// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.charger;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.plugins.jei.Drawables;
import java.util.Iterator;
import cofh.core.inventory.ComparableItemStackNBT;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import cofh.core.inventory.ComparableItemStack;
import java.util.HashSet;
import cofh.redstoneflux.api.IEnergyContainerItem;
import net.minecraft.item.Item;
import cofh.thermalexpansion.util.managers.machine.ChargerManager;
import java.util.ArrayList;
import java.util.List;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.gui.client.machine.GuiCharger;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategory;
import cofh.thermalexpansion.ThermalExpansion;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeCategory;

public class ChargerRecipeCategory extends BaseRecipeCategory<ChargerRecipeWrapper>
{
    public static boolean enable;
    protected IDrawableStatic progress;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        final String category = "Plugins.JEI";
        if (!(ChargerRecipeCategory.enable = ThermalExpansion.CONFIG_CLIENT.get(category, "Machine.Charger", ChargerRecipeCategory.enable))) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new ChargerRecipeCategory(guiHelper) });
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!ChargerRecipeCategory.enable) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.charger");
        registry.addRecipeClickArea((Class)GuiCharger.class, 79, 53, 18, 16, new String[] { "thermalexpansion.charger" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineCharger, new String[] { "thermalexpansion.charger" });
    }
    
    public static List<ChargerRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<ChargerRecipeWrapper> recipes = new ArrayList<ChargerRecipeWrapper>();
        for (final ChargerManager.ChargerRecipe recipe : ChargerManager.getRecipeList()) {
            recipes.add(new ChargerRecipeWrapper(guiHelper, recipe));
        }
        for (final Item item : Item.field_150901_e) {
            if (item instanceof IEnergyContainerItem) {
                try {
                    final HashSet<ComparableItemStack> processedStacks = new HashSet<ComparableItemStack>();
                    final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                    item.func_150895_a(item.func_77640_w(), (NonNullList)list);
                    for (final ItemStack chargable : list) {
                        final IEnergyContainerItem energyContainerItem = (IEnergyContainerItem)item;
                        final int maxEnergyStored = energyContainerItem.getMaxEnergyStored(chargable);
                        if (maxEnergyStored != 0 && energyContainerItem.receiveEnergy(chargable, Integer.MAX_VALUE, true) > 0) {
                            final ItemStack input = chargable.func_77946_l();
                            final ItemStack output = chargable.func_77946_l();
                            energyContainerItem.extractEnergy(input, Integer.MAX_VALUE, false);
                            energyContainerItem.receiveEnergy(output, Integer.MAX_VALUE, false);
                            if (!processedStacks.add((ComparableItemStack)new ComparableItemStackNBT(input))) {
                                continue;
                            }
                            final ChargerManager.ChargerRecipe recipe2 = new ChargerManager.ChargerRecipe(input, output, maxEnergyStored);
                            recipes.add(new ChargerRecipeWrapper(guiHelper, recipe2));
                        }
                    }
                }
                catch (final Exception e) {
                    ThermalExpansion.LOG.error("Exception thrown while getting Charger recipes.", (Throwable)e);
                }
            }
        }
        return recipes;
    }
    
    public ChargerRecipeCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(GuiCharger.TEXTURE, 62, 11, 88, 62, 0, 0, 16, 60);
        this.energyMeter = Drawables.getDrawables(guiHelper).getEnergyEmpty();
        this.localizedName = StringHelper.localize("tile.thermalexpansion.machine.charger.name");
        this.progress = Drawables.getDrawables(guiHelper).getScale(6);
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.charger";
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        this.progress.draw(minecraft, 34, 43);
        this.energyMeter.draw(minecraft, 2, 8);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final ChargerRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<ItemStack>> inputs = ingredients.getInputs((Class)ItemStack.class);
        final List<List<ItemStack>> outputs = ingredients.getOutputs((Class)ItemStack.class);
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 33, 23);
        guiItemStacks.init(1, false, 78, 23);
        guiItemStacks.set(0, (List)inputs.get(0));
        guiItemStacks.set(1, (List)outputs.get(0));
    }
    
    static {
        ChargerRecipeCategory.enable = true;
    }
}
