// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.guide.pages;

import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import de.teamlapen.vampirism.inventory.ShapelessHunterWeaponRecipe;

public class ShapelessWeaponTableRecipeRenderer extends BasicWeaponTableRecipeRenderer<ShapelessHunterWeaponRecipe>
{
    public ShapelessWeaponTableRecipeRenderer(final ShapelessHunterWeaponRecipe recipe) {
        super(recipe);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        super.draw(book, category, entry, guiLeft, guiTop, mouseX, mouseY, guiBase, fontRendererObj);
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 3; ++x) {
                final int i = 3 * y + x;
                if (i < ((ShapelessHunterWeaponRecipe)this.recipe).recipeItems.size()) {
                    final int stackX = (x + 1) * 17 + (guiLeft + 29);
                    final int stackY = (y + 1) * 17 + (guiTop + 30);
                    final ItemStack stack = ((ShapelessHunterWeaponRecipe)this.recipe).recipeItems.get(i);
                    this.drawStack(stack, x, stackX, stackY, mouseX, mouseY);
                }
            }
        }
    }
    
    @Override
    protected String getRecipeName() {
        return UtilLib.translate("text.shapeless.crafting");
    }
}
