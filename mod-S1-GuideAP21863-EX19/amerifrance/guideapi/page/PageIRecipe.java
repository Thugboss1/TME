// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.page;

import amerifrance.guideapi.page.reciperenderer.ShapelessOreRecipeRenderer;
import amerifrance.guideapi.page.reciperenderer.ShapedOreRecipeRenderer;
import amerifrance.guideapi.page.reciperenderer.ShapelessRecipesRenderer;
import net.minecraft.item.crafting.ShapelessRecipes;
import amerifrance.guideapi.page.reciperenderer.ShapedRecipesRenderer;
import net.minecraft.item.crafting.ShapedRecipes;
import amerifrance.guideapi.util.LogHelper;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapedOreRecipe;
import amerifrance.guideapi.gui.GuiEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import amerifrance.guideapi.api.IRecipeRenderer;
import net.minecraft.item.crafting.IRecipe;
import amerifrance.guideapi.api.impl.Page;

public class PageIRecipe extends Page
{
    public IRecipe recipe;
    public IRecipeRenderer iRecipeRenderer;
    protected boolean isValid;
    
    public PageIRecipe(final IRecipe recipe) {
        this(recipe, getRenderer(recipe));
    }
    
    public PageIRecipe(final IRecipe recipe, final IRecipeRenderer iRecipeRenderer) {
        this.recipe = recipe;
        this.iRecipeRenderer = iRecipeRenderer;
        this.isValid = (recipe != null && iRecipeRenderer != null);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        if (this.isValid) {
            super.draw(book, category, entry, guiLeft, guiTop, mouseX, mouseY, guiBase, fontRendererObj);
            this.iRecipeRenderer.draw(book, category, entry, guiLeft, guiTop, mouseX, mouseY, guiBase, fontRendererObj);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawExtras(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        if (this.isValid) {
            super.drawExtras(book, category, entry, guiLeft, guiTop, mouseX, mouseY, guiBase, fontRendererObj);
            this.iRecipeRenderer.drawExtras(book, category, entry, guiLeft, guiTop, mouseX, mouseY, guiBase, fontRendererObj);
        }
    }
    
    @Override
    public boolean canSee(final Book book, final CategoryAbstract category, final EntryAbstract entry, final EntityPlayer player, final ItemStack bookStack, final GuiEntry guiEntry) {
        return this.isValid;
    }
    
    public static PageIRecipe newShaped(final ItemStack output, final Object... input) {
        return new PageIRecipe((IRecipe)new ShapedOreRecipe((ResourceLocation)null, output, input));
    }
    
    public static PageIRecipe newShapeless(final ItemStack output, final Object... input) {
        return new PageIRecipe((IRecipe)new ShapelessOreRecipe((ResourceLocation)null, output, input));
    }
    
    static IRecipeRenderer getRenderer(final IRecipe recipe) {
        if (recipe == null) {
            LogHelper.error("Cannot get renderer for null recipe.");
            return null;
        }
        if (recipe instanceof ShapedRecipes) {
            return new ShapedRecipesRenderer((ShapedRecipes)recipe);
        }
        if (recipe instanceof ShapelessRecipes) {
            return new ShapelessRecipesRenderer((ShapelessRecipes)recipe);
        }
        if (recipe instanceof ShapedOreRecipe) {
            return new ShapedOreRecipeRenderer((ShapedOreRecipe)recipe);
        }
        if (recipe instanceof ShapelessOreRecipe) {
            return new ShapelessOreRecipeRenderer((ShapelessOreRecipe)recipe);
        }
        LogHelper.error("Cannot get renderer for recipe type " + recipe.getClass().toString());
        return null;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PageIRecipe)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final PageIRecipe that = (PageIRecipe)o;
        if (this.recipe != null) {
            if (this.recipe.equals(that.recipe)) {
                return (this.iRecipeRenderer != null) ? this.iRecipeRenderer.equals(that.iRecipeRenderer) : (that.iRecipeRenderer == null);
            }
        }
        else if (that.recipe == null) {
            return (this.iRecipeRenderer != null) ? this.iRecipeRenderer.equals(that.iRecipeRenderer) : (that.iRecipeRenderer == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + ((this.recipe != null) ? this.recipe.hashCode() : 0);
        result = 31 * result + ((this.iRecipeRenderer != null) ? this.iRecipeRenderer.hashCode() : 0);
        return result;
    }
}
