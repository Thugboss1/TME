// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.gui.elements;

import java.util.ArrayList;
import forestry.factory.recipes.FabricatorSmeltingRecipeManager;
import java.util.HashMap;
import java.util.Map;
import java.util.Iterator;
import net.minecraftforge.fluids.Fluid;
import forestry.api.recipes.IFabricatorSmeltingRecipe;
import java.util.List;
import forestry.core.gui.elements.IngredientElement;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import forestry.core.gui.elements.TankElement;
import net.minecraftforge.fluids.FluidTankInfo;
import java.util.Collection;
import java.util.function.Function;
import forestry.factory.recipes.FabricatorRecipeManager;
import java.util.stream.Stream;
import net.minecraft.item.ItemStack;
import forestry.core.gui.Drawable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.recipes.IFabricatorRecipe;

@SideOnly(Side.CLIENT)
public class FabricatorElement extends SelectionElement<IFabricatorRecipe>
{
    private static final ResourceLocation BOOK_CRAFTING_TEXTURE;
    private static final Drawable FABRICATOR_BACKGROUND;
    private static final Drawable FABRICATOR_TANK_OVERLAY;
    
    public FabricatorElement(final int xPos, final int yPos, final ItemStack stack) {
        this(0, 0, new ItemStack[] { stack });
    }
    
    public FabricatorElement(final int xPos, final int yPos, final ItemStack[] stacks) {
        this(0, 0, Stream.of(stacks).map((Function<? super ItemStack, ?>)FabricatorRecipeManager::getRecipes).flatMap((Function<? super Object, ? extends Stream<?>>)Collection::stream).toArray(IFabricatorRecipe[]::new));
    }
    
    public FabricatorElement(final int xPos, final int yPos, final IFabricatorRecipe[] recipes) {
        super(xPos, yPos, 108, 58, recipes, 2);
        this.drawable(0, 2, FabricatorElement.FABRICATOR_BACKGROUND);
        this.add(this.selectedElement);
        this.setIndex(0);
    }
    
    @Override
    protected void onIndexUpdate(final int index, final IFabricatorRecipe recipe) {
        this.selectedElement.add(new TankElement(1, 33, null, () -> new FluidTankInfo(recipe.getLiquid(), 2000), FabricatorElement.FABRICATOR_TANK_OVERLAY, 16, 16));
        final NonNullList<NonNullList<ItemStack>> ingredients = recipe.getIngredients();
        for (int x = 0; x < 3; ++x) {
            for (int y = 0; y < 3; ++y) {
                final int ingredientIndex = y * 3 + x;
                if (ingredientIndex < ingredients.size()) {
                    final NonNullList<ItemStack> items = (NonNullList<ItemStack>)ingredients.get(ingredientIndex);
                    this.selectedElement.add(new IngredientElement(21 + x * 19, 1 + y * 19, Ingredient.func_193369_a((ItemStack[])items.toArray((Object[])new ItemStack[items.size()]))));
                }
            }
        }
        final ItemStack plan = recipe.getPlan();
        if (!plan.func_190926_b()) {
            this.selectedElement.item(91, 1, plan);
        }
        this.selectedElement.item(91, 39, recipe.getRecipeOutput());
        final NonNullList<ItemStack> smeltingInput = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final Fluid recipeFluid = recipe.getLiquid().getFluid();
        for (final IFabricatorSmeltingRecipe s : getSmeltingInputs().get(recipeFluid)) {
            smeltingInput.add((Object)s.getResource());
        }
        if (!smeltingInput.isEmpty()) {
            this.selectedElement.add(new IngredientElement(1, 6, smeltingInput));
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
        BOOK_CRAFTING_TEXTURE = new ResourceLocation("forestry", "textures/gui/almanac/crafting.png");
        FABRICATOR_BACKGROUND = new Drawable(FabricatorElement.BOOK_CRAFTING_TEXTURE, 0, 60, 108, 56);
        FABRICATOR_TANK_OVERLAY = new Drawable(FabricatorElement.BOOK_CRAFTING_TEXTURE, 109, 61, 16, 16);
    }
}
