// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.overlay;

import mezz.jei.render.IngredientRenderer;
import java.util.Iterator;
import mezz.jei.render.IngredientListSlot;
import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import mezz.jei.input.IClickedIngredient;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.gui.GuiScreen;
import mezz.jei.util.CommandUtil;
import mezz.jei.input.MouseHelper;
import mezz.jei.gui.recipes.RecipesGui;
import mezz.jei.config.Config;
import mezz.jei.config.KeyBindings;
import net.minecraft.client.Minecraft;
import java.util.Collection;
import mezz.jei.util.MathUtil;
import java.util.Set;
import mezz.jei.gui.ingredients.IIngredientListElement;
import java.util.List;
import java.awt.Rectangle;
import mezz.jei.gui.GuiScreenHelper;
import mezz.jei.gui.PageNavigation;
import mezz.jei.input.IPaged;
import mezz.jei.gui.ghost.IGhostIngredientDragSource;
import mezz.jei.input.IMouseHandler;
import mezz.jei.input.IShowsRecipeFocuses;

public class IngredientGridWithNavigation implements IShowsRecipeFocuses, IMouseHandler, IGhostIngredientDragSource
{
    private static final int NAVIGATION_HEIGHT = 20;
    private int firstItemIndex;
    private final IPaged pageDelegate;
    private final PageNavigation navigation;
    private final GuiScreenHelper guiScreenHelper;
    private final IngredientGrid ingredientGrid;
    private final IIngredientGridSource ingredientSource;
    private Rectangle area;
    
    public IngredientGridWithNavigation(final IIngredientGridSource ingredientSource, final GuiScreenHelper guiScreenHelper, final GridAlignment alignment) {
        this.firstItemIndex = 0;
        this.area = new Rectangle();
        this.ingredientGrid = new IngredientGrid(alignment);
        this.ingredientSource = ingredientSource;
        this.guiScreenHelper = guiScreenHelper;
        this.pageDelegate = new IngredientGridPaged();
        this.navigation = new PageNavigation(this.pageDelegate, false);
    }
    
    public void updateLayout(final boolean resetToFirstPage) {
        if (resetToFirstPage) {
            this.firstItemIndex = 0;
        }
        final List<IIngredientListElement> ingredientList = this.ingredientSource.getIngredientList();
        if (this.firstItemIndex >= ingredientList.size()) {
            this.firstItemIndex = 0;
        }
        this.ingredientGrid.guiIngredientSlots.set(this.firstItemIndex, ingredientList);
        this.navigation.updatePageState();
    }
    
    public boolean updateBounds(final Rectangle availableArea, final Set<Rectangle> guiExclusionAreas, final int minWidth) {
        final Rectangle estimatedNavigationArea = new Rectangle(availableArea.x, availableArea.y, availableArea.width, 20);
        final Rectangle movedNavigationArea = MathUtil.moveDownToAvoidIntersection(guiExclusionAreas, estimatedNavigationArea);
        final int navigationMaxY = movedNavigationArea.y + movedNavigationArea.height;
        final Rectangle boundsWithoutNavigation = new Rectangle(availableArea.x, navigationMaxY, availableArea.width, availableArea.height - navigationMaxY);
        final boolean gridHasRoom = this.ingredientGrid.updateBounds(boundsWithoutNavigation, minWidth, guiExclusionAreas);
        if (!gridHasRoom) {
            return false;
        }
        final Rectangle displayArea = this.ingredientGrid.getArea();
        final Rectangle navigationArea = new Rectangle(displayArea.x, movedNavigationArea.y, displayArea.width, 20);
        this.navigation.updateBounds(navigationArea);
        this.area = displayArea.union(navigationArea);
        return true;
    }
    
    public Rectangle getArea() {
        return this.area;
    }
    
    public void draw(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        this.ingredientGrid.draw(minecraft, mouseX, mouseY);
        this.navigation.draw(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public void drawTooltips(final Minecraft minecraft, final int mouseX, final int mouseY) {
        this.ingredientGrid.drawTooltips(minecraft, mouseX, mouseY);
    }
    
    @Override
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        return this.area.contains(mouseX, mouseY) && !this.guiScreenHelper.isInGuiExclusionArea(mouseX, mouseY);
    }
    
    @Override
    public boolean handleMouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        return !this.guiScreenHelper.isInGuiExclusionArea(mouseX, mouseY) && (this.ingredientGrid.handleMouseClicked(mouseX, mouseY) || this.navigation.handleMouseClickedButtons(mouseX, mouseY));
    }
    
    @Override
    public boolean handleMouseScrolled(final int mouseX, final int mouseY, final int scrollDelta) {
        if (scrollDelta < 0) {
            this.pageDelegate.nextPage();
            return true;
        }
        if (scrollDelta > 0) {
            this.pageDelegate.previousPage();
            return true;
        }
        return false;
    }
    
    public boolean onKeyPressed(final char typedChar, final int keyCode) {
        if (KeyBindings.nextPage.isActiveAndMatches(keyCode)) {
            this.pageDelegate.nextPage();
            return true;
        }
        if (KeyBindings.previousPage.isActiveAndMatches(keyCode)) {
            this.pageDelegate.previousPage();
            return true;
        }
        return this.checkHotbarKeys(keyCode);
    }
    
    protected boolean checkHotbarKeys(final int keyCode) {
        final GuiScreen guiScreen = Minecraft.func_71410_x().field_71462_r;
        if (Config.isCheatItemsEnabled() && guiScreen != null && !(guiScreen instanceof RecipesGui)) {
            final int mouseX = MouseHelper.getX();
            final int mouseY = MouseHelper.getY();
            if (this.isMouseOver(mouseX, mouseY)) {
                final GameSettings gameSettings = Minecraft.func_71410_x().field_71474_y;
                for (int hotbarSlot = 0; hotbarSlot < 9; ++hotbarSlot) {
                    if (gameSettings.field_151456_ac[hotbarSlot].isActiveAndMatches(keyCode)) {
                        final IClickedIngredient<?> ingredientUnderMouse = this.getIngredientUnderMouse(mouseX, mouseY);
                        if (ingredientUnderMouse != null) {
                            final ItemStack itemStack = ingredientUnderMouse.getCheatItemStack();
                            if (!itemStack.func_190926_b()) {
                                CommandUtil.setHotbarStack(itemStack, hotbarSlot);
                            }
                            ingredientUnderMouse.onClickHandled();
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    @Nullable
    @Override
    public IClickedIngredient<?> getIngredientUnderMouse(final int mouseX, final int mouseY) {
        return this.ingredientGrid.getIngredientUnderMouse(mouseX, mouseY);
    }
    
    @Nullable
    @Override
    public IIngredientListElement getElementUnderMouse() {
        return this.ingredientGrid.getElementUnderMouse();
    }
    
    @Override
    public boolean canSetFocusWithMouse() {
        return this.ingredientGrid.canSetFocusWithMouse();
    }
    
    public List<IIngredientListElement> getVisibleElements() {
        final List<IIngredientListElement> visibleElements = new ArrayList<IIngredientListElement>();
        for (final IngredientListSlot slot : this.ingredientGrid.guiIngredientSlots.getAllGuiIngredientSlots()) {
            final IngredientRenderer renderer = slot.getIngredientRenderer();
            if (renderer != null) {
                visibleElements.add(renderer.getElement());
            }
        }
        return visibleElements;
    }
    
    private class IngredientGridPaged implements IPaged
    {
        @Override
        public boolean nextPage() {
            final int itemsCount = IngredientGridWithNavigation.this.ingredientSource.size();
            if (itemsCount > 0) {
                IngredientGridWithNavigation.this.firstItemIndex += IngredientGridWithNavigation.this.ingredientGrid.size();
                if (IngredientGridWithNavigation.this.firstItemIndex >= itemsCount) {
                    IngredientGridWithNavigation.this.firstItemIndex = 0;
                }
                IngredientGridWithNavigation.this.updateLayout(false);
                return true;
            }
            IngredientGridWithNavigation.this.firstItemIndex = 0;
            IngredientGridWithNavigation.this.updateLayout(false);
            return false;
        }
        
        @Override
        public boolean previousPage() {
            final int itemsPerPage = IngredientGridWithNavigation.this.ingredientGrid.size();
            if (itemsPerPage == 0) {
                IngredientGridWithNavigation.this.firstItemIndex = 0;
                IngredientGridWithNavigation.this.updateLayout(false);
                return false;
            }
            final int itemsCount = IngredientGridWithNavigation.this.ingredientSource.size();
            int pageNum = IngredientGridWithNavigation.this.firstItemIndex / itemsPerPage;
            if (pageNum == 0) {
                pageNum = itemsCount / itemsPerPage;
            }
            else {
                --pageNum;
            }
            IngredientGridWithNavigation.this.firstItemIndex = itemsPerPage * pageNum;
            if (IngredientGridWithNavigation.this.firstItemIndex > 0 && IngredientGridWithNavigation.this.firstItemIndex == itemsCount) {
                --pageNum;
                IngredientGridWithNavigation.this.firstItemIndex = itemsPerPage * pageNum;
            }
            IngredientGridWithNavigation.this.updateLayout(false);
            return true;
        }
        
        @Override
        public boolean hasNext() {
            final int itemsPerPage = IngredientGridWithNavigation.this.ingredientGrid.size();
            return itemsPerPage > 0 && IngredientGridWithNavigation.this.ingredientSource.size() > itemsPerPage;
        }
        
        @Override
        public boolean hasPrevious() {
            final int itemsPerPage = IngredientGridWithNavigation.this.ingredientGrid.size();
            return itemsPerPage > 0 && IngredientGridWithNavigation.this.ingredientSource.size() > itemsPerPage;
        }
        
        @Override
        public int getPageCount() {
            final int itemCount = IngredientGridWithNavigation.this.ingredientSource.size();
            final int stacksPerPage = IngredientGridWithNavigation.this.ingredientGrid.size();
            if (stacksPerPage == 0) {
                return 1;
            }
            int pageCount = MathUtil.divideCeil(itemCount, stacksPerPage);
            pageCount = Math.max(1, pageCount);
            return pageCount;
        }
        
        @Override
        public int getPageNumber() {
            final int stacksPerPage = IngredientGridWithNavigation.this.ingredientGrid.size();
            if (stacksPerPage == 0) {
                return 0;
            }
            return IngredientGridWithNavigation.this.firstItemIndex / stacksPerPage;
        }
    }
}
