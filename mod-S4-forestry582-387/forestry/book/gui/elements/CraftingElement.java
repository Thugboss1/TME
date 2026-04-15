// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.gui.elements;

import forestry.book.gui.GuiForesterBook;
import net.minecraft.util.NonNullList;
import forestry.core.gui.elements.IngredientElement;
import net.minecraft.item.crafting.Ingredient;
import forestry.api.gui.GuiElementAlignment;
import forestry.core.gui.Drawable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.crafting.IRecipe;

@SideOnly(Side.CLIENT)
public class CraftingElement extends SelectionElement<IRecipe>
{
    private static final Drawable CRAFTING_GRID;
    
    public CraftingElement(final int xPos, final int yPos, final IRecipe[] recipes) {
        super(xPos, yPos, 98, 62, recipes, 2);
        this.setAlign(GuiElementAlignment.TOP_CENTER);
        this.drawable(0, 2, CraftingElement.CRAFTING_GRID);
        this.add(this.selectedElement);
        this.setIndex(0);
    }
    
    @Override
    protected void onIndexUpdate(final int index, final IRecipe recipe) {
        final NonNullList<Ingredient> ingredients = (NonNullList<Ingredient>)recipe.func_192400_c();
        this.selectedElement.item(81, 21, recipe.func_77571_b());
        for (int x = 0; x < 3; ++x) {
            for (int y = 0; y < 3; ++y) {
                final int i = y * 3 + x;
                if (ingredients.size() > i) {
                    final Ingredient ingredient = (Ingredient)ingredients.get(i);
                    this.selectedElement.add(new IngredientElement(1 + x * 20, 1 + y * 20, ingredient));
                }
            }
        }
    }
    
    static {
        CRAFTING_GRID = new Drawable(GuiForesterBook.TEXTURE, 158, 181, 98, 58);
    }
}
