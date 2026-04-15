// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.centrifuge;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IDrawable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.item.ItemAugment;
import java.util.Collection;
import mezz.jei.api.IModRegistry;

public class CentrifugeRecipeCategoryMobs extends CentrifugeRecipeCategory
{
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.centrifuge_mobs");
        registry.addRecipeCatalyst((Object)ItemAugment.machineCentrifugeMobs, new String[] { "thermalexpansion.centrifuge_mobs" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineCentrifuge, new String[] { "thermalexpansion.centrifuge_mobs" });
    }
    
    public static List<CentrifugeRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<CentrifugeRecipeWrapper> recipes = new ArrayList<CentrifugeRecipeWrapper>();
        for (final CentrifugeManager.CentrifugeRecipe recipe : CentrifugeManager.getRecipeListMobs()) {
            recipes.add(new CentrifugeRecipeWrapper(guiHelper, recipe, "thermalexpansion.centrifuge_mobs"));
        }
        return recipes;
    }
    
    public CentrifugeRecipeCategoryMobs(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.localizedName = StringHelper.localize("item.thermalexpansion.augment.machineCentrifugeMobs.name");
    }
    
    @Nonnull
    @Override
    public String getUid() {
        return "thermalexpansion.centrifuge_mobs";
    }
    
    @Override
    public void setRecipe(final IRecipeLayout recipeLayout, final CentrifugeRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<ItemStack>> inputs = ingredients.getInputs((Class)ItemStack.class);
        final List<List<ItemStack>> outputs = ingredients.getOutputs((Class)ItemStack.class);
        final List<List<FluidStack>> outputFluids = ingredients.getOutputs((Class)FluidStack.class);
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiItemStacks.init(0, true, 33, 14);
        guiItemStacks.init(1, false, 96, 14);
        guiItemStacks.init(2, false, 114, 14);
        guiItemStacks.init(3, false, 96, 32);
        guiItemStacks.init(4, false, 114, 32);
        guiFluidStacks.init(0, false, 141, 1, 16, 60, 4000, false, (IDrawable)this.tankOverlay);
        guiItemStacks.set(0, (List)inputs.get(0));
        for (int i = 0; i < outputs.size(); ++i) {
            guiItemStacks.set(i + 1, (List)outputs.get(i));
        }
        guiFluidStacks.set(0, (List)outputFluids.get(0));
        guiItemStacks.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> {
            if (!recipeWrapper.chance.isEmpty() && slotIndex >= 1 && slotIndex <= 4 && recipeWrapper.chance.get(slotIndex - 1) < 100) {
                if (recipeWrapper.outputs.get(slotIndex - 1).func_190916_E() > 1) {
                    tooltip.add(StringHelper.localize("gui.thermalexpansion.jei.centrifuge.mobNotice"));
                }
                tooltip.add(StringHelper.localize("gui.thermalexpansion.jei.centrifuge.mobChance") + ": " + recipeWrapper.chance.get(slotIndex - 1) + "%");
            }
        });
    }
}
