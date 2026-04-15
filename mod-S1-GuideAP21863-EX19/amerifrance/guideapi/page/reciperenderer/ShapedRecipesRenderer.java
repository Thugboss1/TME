// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.page.reciperenderer;

import java.util.List;
import amerifrance.guideapi.api.util.GuiHelper;
import net.minecraft.item.ItemStack;
import java.util.Arrays;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.ShapedRecipes;

public class ShapedRecipesRenderer extends BasicRecipeRenderer<ShapedRecipes>
{
    public ShapedRecipesRenderer(final ShapedRecipes recipe) {
        super((IRecipe)recipe);
    }
    
    @Override
    public void draw(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        super.draw(book, category, entry, guiLeft, guiTop, mouseX, mouseY, guiBase, fontRendererObj);
        for (int y = 0; y < ((ShapedRecipes)this.recipe).field_77577_c; ++y) {
            for (int x = 0; x < ((ShapedRecipes)this.recipe).field_77576_b; ++x) {
                final int stackX = (x + 1) * 17 + (guiLeft + 27) + x;
                final int stackY = (y + 1) * 17 + (guiTop + 38) + y;
                final Ingredient ingredient = (Ingredient)((ShapedRecipes)this.recipe).func_192400_c().get(y * ((ShapedRecipes)this.recipe).field_77576_b + x);
                final List<ItemStack> list = Arrays.asList(ingredient.func_193365_a());
                if (!list.isEmpty()) {
                    ItemStack stack = list.get(this.getRandomizedCycle(x + y * 3, list.size()));
                    if (stack.func_77952_i() == 32767) {
                        stack = this.getNextItem(stack, x);
                    }
                    GuiHelper.drawItemStack(stack, stackX, stackY);
                    if (GuiHelper.isMouseBetween(mouseX, mouseY, stackX, stackY, 15, 15)) {
                        this.tooltips = GuiHelper.getTooltip(stack);
                    }
                }
            }
        }
    }
}
