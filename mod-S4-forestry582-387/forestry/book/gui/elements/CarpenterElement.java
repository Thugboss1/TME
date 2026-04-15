// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.gui.elements;

import forestry.api.recipes.IDescriptiveRecipe;
import forestry.core.gui.elements.IngredientElement;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import forestry.core.gui.elements.TankElement;
import net.minecraftforge.fluids.FluidTankInfo;
import java.util.Collection;
import java.util.function.Function;
import forestry.factory.recipes.CarpenterRecipeManager;
import java.util.stream.Stream;
import net.minecraft.item.ItemStack;
import forestry.core.gui.Drawable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.recipes.ICarpenterRecipe;

@SideOnly(Side.CLIENT)
public class CarpenterElement extends SelectionElement<ICarpenterRecipe>
{
    private static final ResourceLocation BOOK_CRAFTING_TEXTURE;
    private static final Drawable CARPENTER_BACKGROUND;
    private static final Drawable CARPENTER_TANK_OVERLAY;
    
    public CarpenterElement(final int xPos, final int yPos, final ItemStack stack) {
        this(0, 0, new ItemStack[] { stack });
    }
    
    public CarpenterElement(final int xPos, final int yPos, final ItemStack[] stacks) {
        this(0, 0, Stream.of(stacks).map((Function<? super ItemStack, ?>)CarpenterRecipeManager::getRecipes).flatMap((Function<? super Object, ? extends Stream<?>>)Collection::stream).toArray(ICarpenterRecipe[]::new));
    }
    
    public CarpenterElement(final int xPos, final int yPos, final ICarpenterRecipe[] recipes) {
        super(xPos, yPos, 108, 62, recipes, 2);
        this.drawable(0, 2, CarpenterElement.CARPENTER_BACKGROUND);
        this.add(this.selectedElement);
        this.setIndex(0);
    }
    
    @Override
    protected void onIndexUpdate(final int index, final ICarpenterRecipe recipe) {
        this.selectedElement.add(new TankElement(91, 1, null, () -> new FluidTankInfo(recipe.getFluidResource(), 10000), CarpenterElement.CARPENTER_TANK_OVERLAY));
        final IDescriptiveRecipe gridRecipe = recipe.getCraftingGridRecipe();
        final NonNullList<NonNullList<ItemStack>> ingredients = gridRecipe.getRawIngredients();
        for (int x = 0; x < 3; ++x) {
            for (int y = 0; y < 3; ++y) {
                final int ingredientIndex = y * 3 + x;
                if (ingredientIndex < ingredients.size()) {
                    final NonNullList<ItemStack> items = (NonNullList<ItemStack>)ingredients.get(ingredientIndex);
                    this.selectedElement.add(new IngredientElement(1 + x * 19, 3 + y * 19, Ingredient.func_193369_a((ItemStack[])items.toArray((Object[])new ItemStack[items.size()]))));
                }
            }
        }
        this.selectedElement.item(71, 41, gridRecipe.getOutput());
    }
    
    static {
        BOOK_CRAFTING_TEXTURE = new ResourceLocation("forestry", "textures/gui/almanac/crafting.png");
        CARPENTER_BACKGROUND = new Drawable(CarpenterElement.BOOK_CRAFTING_TEXTURE, 0, 0, 108, 60);
        CARPENTER_TANK_OVERLAY = new Drawable(CarpenterElement.BOOK_CRAFTING_TEXTURE, 109, 1, 16, 58);
    }
}
