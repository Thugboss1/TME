// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.recipes;

import java.util.Iterator;
import mezz.jei.gui.TooltipRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import mezz.jei.api.recipe.IRecipeCategory;
import com.google.common.collect.ImmutableList;
import mezz.jei.util.MathUtil;
import java.util.ArrayList;
import java.awt.Rectangle;
import mezz.jei.gui.PageNavigation;
import java.util.List;
import mezz.jei.input.IPaged;
import mezz.jei.input.IMouseHandler;

public class RecipeGuiTabs implements IMouseHandler, IPaged
{
    private final IRecipeGuiLogic recipeGuiLogic;
    private final List<RecipeGuiTab> tabs;
    private final PageNavigation pageNavigation;
    private final Rectangle area;
    private int pageCount;
    private int pageNumber;
    private int categoriesPerPage;
    
    public RecipeGuiTabs(final IRecipeGuiLogic recipeGuiLogic) {
        this.tabs = new ArrayList<RecipeGuiTab>();
        this.area = new Rectangle();
        this.pageCount = 1;
        this.pageNumber = 0;
        this.categoriesPerPage = 1;
        this.recipeGuiLogic = recipeGuiLogic;
        this.pageNavigation = new PageNavigation(this, true);
    }
    
    public void initLayout(final RecipesGui recipesGui) {
        final ImmutableList<IRecipeCategory> categories = this.recipeGuiLogic.getRecipeCategories();
        if (!categories.isEmpty()) {
            int totalWidth = 0;
            this.categoriesPerPage = 0;
            for (int i = 0; i < categories.size() && totalWidth + 24 <= recipesGui.getXSize() - 4; totalWidth += 24, ++this.categoriesPerPage, ++i) {}
            this.area.width = totalWidth;
            this.area.height = 24;
            this.area.x = recipesGui.getGuiLeft() + 2;
            this.area.y = recipesGui.getGuiTop() - 24 + 3;
            this.pageCount = MathUtil.divideCeil(categories.size(), this.categoriesPerPage);
            final IRecipeCategory currentCategory = this.recipeGuiLogic.getSelectedRecipeCategory();
            final int categoryIndex = categories.indexOf((Object)currentCategory);
            this.pageNumber = categoryIndex / this.categoriesPerPage;
            final Rectangle navigationArea = new Rectangle(this.area);
            navigationArea.height = 20;
            navigationArea.translate(0, -(2 + navigationArea.height));
            this.pageNavigation.updateBounds(navigationArea);
            this.updateLayout();
        }
    }
    
    private void updateLayout() {
        this.tabs.clear();
        final ImmutableList<IRecipeCategory> categories = this.recipeGuiLogic.getRecipeCategories();
        int tabX = this.area.x;
        final int startIndex = this.pageNumber * this.categoriesPerPage;
        for (int i = 0; i < this.categoriesPerPage; ++i) {
            final int index = i + startIndex;
            if (index >= categories.size()) {
                break;
            }
            final IRecipeCategory category = (IRecipeCategory)categories.get(index);
            final RecipeGuiTab tab = new RecipeCategoryTab(this.recipeGuiLogic, category, tabX, this.area.y);
            this.tabs.add(tab);
            tabX += 24;
        }
        this.pageNavigation.updatePageState();
    }
    
    public void draw(final Minecraft minecraft, final int mouseX, final int mouseY) {
        final IRecipeCategory selectedCategory = this.recipeGuiLogic.getSelectedRecipeCategory();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RecipeGuiTab hovered = null;
        GlStateManager.func_179097_i();
        GlStateManager.func_179141_d();
        for (final RecipeGuiTab tab : this.tabs) {
            final boolean selected = tab.isSelected(selectedCategory);
            tab.draw(minecraft, selected, mouseX, mouseY);
            if (tab.isMouseOver(mouseX, mouseY)) {
                hovered = tab;
            }
        }
        GlStateManager.func_179118_c();
        GlStateManager.func_179126_j();
        this.pageNavigation.draw(minecraft, mouseX, mouseY, minecraft.func_184121_ak());
        if (hovered != null) {
            final List<String> tooltip = hovered.getTooltip();
            TooltipRenderer.drawHoveringText(minecraft, tooltip, mouseX, mouseY);
        }
    }
    
    @Override
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        return this.area.contains(mouseX, mouseY) || this.pageNavigation.isMouseOver();
    }
    
    @Override
    public boolean handleMouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        if (mouseButton == 0) {
            for (final RecipeGuiTab tab : this.tabs) {
                if (tab.isMouseOver(mouseX, mouseY)) {
                    tab.handleMouseClicked(mouseX, mouseY, mouseButton);
                    return true;
                }
            }
            if (this.pageNavigation.isMouseOver()) {
                return this.pageNavigation.handleMouseClickedButtons(mouseX, mouseY);
            }
        }
        return false;
    }
    
    @Override
    public boolean handleMouseScrolled(final int mouseX, final int mouseY, final int scrollDelta) {
        return false;
    }
    
    @Override
    public boolean nextPage() {
        if (this.hasNext()) {
            ++this.pageNumber;
        }
        else {
            this.pageNumber = 0;
        }
        this.updateLayout();
        return true;
    }
    
    @Override
    public boolean hasNext() {
        return this.pageNumber + 1 < this.pageCount;
    }
    
    @Override
    public boolean previousPage() {
        if (this.hasPrevious()) {
            --this.pageNumber;
        }
        else {
            this.pageNumber = this.pageCount - 1;
        }
        this.updateLayout();
        return true;
    }
    
    @Override
    public boolean hasPrevious() {
        return this.pageNumber > 0;
    }
    
    @Override
    public int getPageCount() {
        return this.pageCount;
    }
    
    @Override
    public int getPageNumber() {
        return this.pageNumber;
    }
}
