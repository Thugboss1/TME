// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.fabricator;

import forestry.core.render.ForestryResource;
import mezz.jei.api.recipe.IRecipeWrapper;
import forestry.factory.recipes.FabricatorSmeltingRecipeManager;
import java.util.HashMap;
import java.util.Map;
import net.minecraftforge.fluids.FluidStack;
import java.util.Iterator;
import net.minecraftforge.fluids.Fluid;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IGuiIngredientGroup;
import mezz.jei.api.ingredients.VanillaTypes;
import forestry.api.recipes.IFabricatorSmeltingRecipe;
import java.util.List;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import forestry.api.recipes.IFabricatorRecipe;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.ICraftingGridHelper;
import net.minecraft.util.ResourceLocation;
import forestry.core.recipes.jei.ForestryRecipeCategory;

public class FabricatorRecipeCategory extends ForestryRecipeCategory<FabricatorRecipeWrapper>
{
    private static final int planSlot = 0;
    private static final int smeltingInputSlot = 1;
    private static final int craftOutputSlot = 2;
    private static final int craftInputSlot = 3;
    private static final int inputTank = 0;
    private static final ResourceLocation guiTexture;
    private final ICraftingGridHelper craftingGridHelper;
    
    public FabricatorRecipeCategory(final IGuiHelper guiHelper) {
        super((IDrawable)guiHelper.createDrawable(FabricatorRecipeCategory.guiTexture, 20, 16, 136, 54), "tile.for.fabricator.name");
        this.craftingGridHelper = guiHelper.createCraftingGridHelper(3, 2);
    }
    
    public String getUid() {
        return "forestry.fabricator";
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final FabricatorRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiItemStacks.init(0, true, 118, 0);
        guiItemStacks.init(1, true, 5, 4);
        guiItemStacks.init(2, false, 118, 36);
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 3; ++x) {
                final int index = 3 + x + y * 3;
                guiItemStacks.init(index, true, 46 + x * 18, y * 18);
            }
        }
        guiFluidStacks.init(0, true, 6, 32, 16, 16, 2000, false, (IDrawable)null);
        final IFabricatorRecipe recipe = recipeWrapper.getRecipe();
        final ItemStack plan = recipe.getPlan();
        if (!plan.func_190926_b()) {
            guiItemStacks.set(0, plan);
        }
        final List<ItemStack> smeltingInput = new ArrayList<ItemStack>();
        final Fluid recipeFluid = recipe.getLiquid().getFluid();
        for (final IFabricatorSmeltingRecipe s : getSmeltingInputs().get(recipeFluid)) {
            smeltingInput.add(s.getResource());
        }
        if (!smeltingInput.isEmpty()) {
            guiItemStacks.set(1, (List)smeltingInput);
        }
        final List<List<ItemStack>> itemOutputs = ingredients.getOutputs(VanillaTypes.ITEM);
        guiItemStacks.set(2, (List)itemOutputs.get(0));
        final List<List<ItemStack>> itemStackInputs = ingredients.getInputs(VanillaTypes.ITEM);
        this.craftingGridHelper.setInputs((IGuiIngredientGroup)guiItemStacks, (List)itemStackInputs, recipe.getWidth(), recipe.getHeight());
        final List<List<FluidStack>> fluidInputs = ingredients.getInputs(VanillaTypes.FLUID);
        if (!fluidInputs.isEmpty()) {
            guiFluidStacks.set(0, (List)fluidInputs.get(0));
        }
    }
    
    private static Map<Fluid, List<IFabricatorSmeltingRecipe>> getSmeltingInputs() {
        final Map<Fluid, List<IFabricatorSmeltingRecipe>> smeltingInputs = new HashMap<Fluid, List<IFabricatorSmeltingRecipe>>();
        for (final IFabricatorSmeltingRecipe smelting : FabricatorSmeltingRecipeManager.recipes) {
            final Fluid fluid = smelting.getProduct().getFluid();
            if (!smeltingInputs.containsKey(fluid)) {
                smeltingInputs.put(fluid, new ArrayList<IFabricatorSmeltingRecipe>());
            }
            smeltingInputs.get(fluid).add(smelting);
        }
        return smeltingInputs;
    }
    
    static {
        guiTexture = new ForestryResource("textures/gui/fabricator.png");
    }
}
