// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.overlay.bookmarks;

import mezz.jei.gui.ingredients.IIngredientListElement;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.GuiScreen;
import mezz.jei.util.CommandUtil;
import mezz.jei.gui.recipes.RecipesGui;
import javax.annotation.Nullable;
import mezz.jei.input.IClickedIngredient;
import mezz.jei.gui.overlay.IngredientGrid;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.Minecraft;
import java.util.Set;
import mezz.jei.config.Config;
import mezz.jei.gui.overlay.IIngredientGridSource;
import mezz.jei.gui.overlay.GridAlignment;
import mezz.jei.gui.GuiScreenHelper;
import mezz.jei.gui.GuiHelper;
import mezz.jei.bookmarks.BookmarkList;
import mezz.jei.gui.elements.GuiIconToggleButton;
import mezz.jei.gui.overlay.IngredientGridWithNavigation;
import java.awt.Rectangle;
import mezz.jei.api.IBookmarkOverlay;
import mezz.jei.input.IShowsRecipeFocuses;

public class BookmarkOverlay implements IShowsRecipeFocuses, ILeftAreaContent, IBookmarkOverlay
{
    private static final int BUTTON_SIZE = 20;
    private Rectangle parentArea;
    private Rectangle displayArea;
    private final IngredientGridWithNavigation contents;
    private final GuiIconToggleButton bookmarkButton;
    private boolean hasRoom;
    private final BookmarkList bookmarkList;
    
    public BookmarkOverlay(final BookmarkList bookmarkList, final GuiHelper guiHelper, final GuiScreenHelper guiScreenHelper) {
        this.parentArea = new Rectangle();
        this.displayArea = new Rectangle();
        this.hasRoom = false;
        this.bookmarkList = bookmarkList;
        this.bookmarkButton = BookmarkButton.create(this, bookmarkList, guiHelper);
        this.contents = new IngredientGridWithNavigation(bookmarkList, guiScreenHelper, GridAlignment.RIGHT);
        bookmarkList.addListener(() -> this.contents.updateLayout(false));
    }
    
    public boolean isListDisplayed() {
        return Config.isBookmarkOverlayEnabled() && this.hasRoom && !this.bookmarkList.isEmpty();
    }
    
    public boolean hasRoom() {
        return this.hasRoom;
    }
    
    @Override
    public void updateBounds(final Rectangle area, final Set<Rectangle> guiExclusionAreas) {
        this.parentArea = area;
        this.hasRoom = this.updateBounds(guiExclusionAreas);
    }
    
    @Override
    public void drawScreen(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.isListDisplayed()) {
            this.contents.draw(minecraft, mouseX, mouseY, partialTicks);
        }
        this.bookmarkButton.draw(minecraft, mouseX, mouseY, partialTicks);
    }
    
    @Override
    public void drawOnForeground(final GuiContainer gui, final int mouseX, final int mouseY) {
    }
    
    @Override
    public void drawTooltips(final Minecraft minecraft, final int mouseX, final int mouseY) {
        if (this.isListDisplayed()) {
            this.contents.drawTooltips(minecraft, mouseX, mouseY);
        }
        this.bookmarkButton.drawTooltips(minecraft, mouseX, mouseY);
    }
    
    private static int getMinWidth() {
        return Math.max(80, 4 * IngredientGrid.INGREDIENT_WIDTH);
    }
    
    public boolean updateBounds(final Set<Rectangle> guiExclusionAreas) {
        this.displayArea = new Rectangle(this.parentArea);
        final int minWidth = getMinWidth();
        if (this.displayArea.width < minWidth) {
            return false;
        }
        final Rectangle availableContentsArea = new Rectangle(this.displayArea.x, this.displayArea.y, this.displayArea.width, this.displayArea.height - 24);
        final boolean contentsHasRoom = this.contents.updateBounds(availableContentsArea, guiExclusionAreas, minWidth);
        final Rectangle contentsArea = this.contents.getArea();
        this.displayArea.x = contentsArea.x;
        this.displayArea.width = contentsArea.width;
        this.bookmarkButton.updateBounds(new Rectangle(this.displayArea.x, (int)Math.floor(this.displayArea.getMaxY()) - 20 - 2, 20, 20));
        this.contents.updateLayout(false);
        return contentsHasRoom;
    }
    
    @Nullable
    @Override
    public IClickedIngredient<?> getIngredientUnderMouse(final int mouseX, final int mouseY) {
        if (this.isListDisplayed()) {
            return this.contents.getIngredientUnderMouse(mouseX, mouseY);
        }
        return null;
    }
    
    @Override
    public boolean canSetFocusWithMouse() {
        return this.isListDisplayed() && this.contents.canSetFocusWithMouse();
    }
    
    @Override
    public boolean handleMouseScrolled(final int mouseX, final int mouseY, final int scrollDelta) {
        return this.isListDisplayed() && this.displayArea.contains(mouseX, mouseY) && this.contents.handleMouseScrolled(mouseX, mouseY, scrollDelta);
    }
    
    @Override
    public boolean handleMouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        if (this.isListDisplayed()) {
            if (this.displayArea.contains(mouseX, mouseY)) {
                final Minecraft minecraft = Minecraft.func_71410_x();
                final GuiScreen currentScreen = minecraft.field_71462_r;
                if (currentScreen != null && !(currentScreen instanceof RecipesGui) && (mouseButton == 0 || mouseButton == 1 || minecraft.field_71474_y.field_74322_I.isActiveAndMatches(mouseButton - 100))) {
                    final IClickedIngredient<?> clicked = this.getIngredientUnderMouse(mouseX, mouseY);
                    if (clicked != null && Config.isCheatItemsEnabled()) {
                        final ItemStack itemStack = clicked.getCheatItemStack();
                        if (!itemStack.func_190926_b()) {
                            CommandUtil.giveStack(itemStack, mouseButton);
                        }
                        clicked.onClickHandled();
                        return true;
                    }
                }
            }
            if (this.contents.isMouseOver(mouseX, mouseY)) {
                this.contents.handleMouseClicked(mouseX, mouseY, mouseButton);
            }
        }
        return this.bookmarkButton.isMouseOver(mouseX, mouseY) && this.bookmarkButton.handleMouseClick(mouseX, mouseY);
    }
    
    @Nullable
    @Override
    public Object getIngredientUnderMouse() {
        if (this.isListDisplayed()) {
            final IIngredientListElement elementUnderMouse = this.contents.getElementUnderMouse();
            if (elementUnderMouse != null) {
                return elementUnderMouse.getIngredient();
            }
        }
        return null;
    }
}
