// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.overlay;

import java.util.Iterator;
import java.util.List;
import com.google.common.collect.ImmutableList;
import mezz.jei.gui.ingredients.IIngredientListElement;
import mezz.jei.config.KeyBindings;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.item.ItemStack;
import mezz.jei.util.CommandUtil;
import mezz.jei.gui.recipes.RecipesGui;
import mezz.jei.input.IClickedIngredient;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import java.util.Set;
import net.minecraft.client.gui.GuiScreen;
import mezz.jei.util.Log;
import mezz.jei.gui.ghost.IGhostIngredientDragSource;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.config.Config;
import javax.annotation.Nullable;
import mezz.jei.api.gui.IGuiProperties;
import java.awt.Rectangle;
import mezz.jei.gui.ghost.GhostIngredientDragManager;
import mezz.jei.input.GuiTextFieldFilter;
import mezz.jei.gui.GuiScreenHelper;
import mezz.jei.gui.elements.GuiIconToggleButton;
import mezz.jei.ingredients.IngredientFilter;
import mezz.jei.input.IShowsRecipeFocuses;
import mezz.jei.input.IMouseHandler;
import mezz.jei.api.IIngredientListOverlay;

public class IngredientListOverlay implements IIngredientListOverlay, IMouseHandler, IShowsRecipeFocuses
{
    private static final int BORDER_PADDING = 2;
    private static final int BUTTON_SIZE = 20;
    private static final int SEARCH_HEIGHT = 20;
    private boolean hasRoom;
    private final IngredientFilter ingredientFilter;
    private final GuiIconToggleButton configButton;
    private final IngredientGridWithNavigation contents;
    private final GuiScreenHelper guiScreenHelper;
    private final GuiTextFieldFilter searchField;
    private final GhostIngredientDragManager ghostIngredientDragManager;
    private Rectangle displayArea;
    @Nullable
    private IGuiProperties guiProperties;
    
    private static boolean isSearchBarCentered(final IGuiProperties guiProperties) {
        return Config.isCenterSearchBarEnabled() && guiProperties.getGuiTop() + guiProperties.getGuiYSize() + 20 < guiProperties.getScreenHeight();
    }
    
    public IngredientListOverlay(final IngredientFilter ingredientFilter, final IngredientRegistry ingredientRegistry, final GuiScreenHelper guiScreenHelper) {
        this.displayArea = new Rectangle();
        this.ingredientFilter = ingredientFilter;
        this.guiScreenHelper = guiScreenHelper;
        this.contents = new IngredientGridWithNavigation(ingredientFilter, guiScreenHelper, GridAlignment.LEFT);
        ingredientFilter.addListener(() -> this.onSetFilterText(Config.getFilterText()));
        this.searchField = new GuiTextFieldFilter(0, ingredientFilter);
        this.configButton = ConfigButton.create(this);
        this.ghostIngredientDragManager = new GhostIngredientDragManager(this.contents, guiScreenHelper, ingredientRegistry);
        this.setKeyboardFocus(false);
    }
    
    public void rebuildItemFilter() {
        Log.get().info("Updating ingredient filter...");
        final long start_time = System.currentTimeMillis();
        this.ingredientFilter.modesChanged();
        Log.get().info("Updated  ingredient filter in {} ms", (Object)(System.currentTimeMillis() - start_time));
        this.updateLayout(true);
    }
    
    public boolean isListDisplayed() {
        return Config.isOverlayEnabled() && this.guiProperties != null && this.hasRoom;
    }
    
    private static Rectangle getDisplayArea(final IGuiProperties guiProperties) {
        final int x = guiProperties.getGuiLeft() + guiProperties.getGuiXSize() + 2;
        final int y = 2;
        final int width = guiProperties.getScreenWidth() - x - 2;
        final int height = guiProperties.getScreenHeight() - 2 - 2;
        return new Rectangle(x, 2, width, height);
    }
    
    public void updateScreen(@Nullable final GuiScreen guiScreen, final boolean forceUpdate) {
        final boolean wasDisplayed = this.isListDisplayed();
        final IGuiProperties guiProperties = this.guiScreenHelper.getGuiProperties(guiScreen);
        if (guiProperties == null) {
            if (this.guiProperties != null) {
                this.guiProperties = null;
                this.setKeyboardFocus(false);
                this.ghostIngredientDragManager.stopDrag();
            }
        }
        else if (forceUpdate || this.guiProperties == null || !GuiProperties.areEqual(this.guiProperties, guiProperties)) {
            this.guiProperties = guiProperties;
            this.displayArea = getDisplayArea(guiProperties);
            final boolean searchBarCentered = isSearchBarCentered(guiProperties);
            final int searchHeight = searchBarCentered ? 0 : 22;
            final Set<Rectangle> guiExclusionAreas = this.guiScreenHelper.getGuiExclusionAreas();
            final Rectangle availableContentsArea = new Rectangle(this.displayArea.x, this.displayArea.y, this.displayArea.width, this.displayArea.height - searchHeight);
            this.hasRoom = this.contents.updateBounds(availableContentsArea, guiExclusionAreas, 80);
            final Rectangle contentsArea = this.contents.getArea();
            this.displayArea.x = contentsArea.x;
            this.displayArea.width = contentsArea.width;
            if (searchBarCentered && this.isListDisplayed()) {
                this.searchField.updateBounds(new Rectangle(guiProperties.getGuiLeft(), guiProperties.getScreenHeight() - 20 - 2, guiProperties.getGuiXSize() - 20 + 1, 20));
            }
            else {
                this.searchField.updateBounds(new Rectangle(this.displayArea.x, this.displayArea.y + this.displayArea.height - 20 - 2, this.displayArea.width - 20 + 1, 20));
            }
            this.configButton.updateBounds(new Rectangle(this.searchField.field_146209_f + this.searchField.field_146218_h - 1, this.searchField.field_146210_g, 20, 20));
            this.updateLayout(false);
        }
        if (wasDisplayed && !this.isListDisplayed()) {
            Config.saveFilterText();
        }
    }
    
    public void updateLayout(final boolean filterChanged) {
        this.contents.updateLayout(filterChanged);
        this.searchField.update();
    }
    
    public void drawScreen(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.guiProperties != null) {
            if (this.isListDisplayed()) {
                GlStateManager.func_179140_f();
                this.searchField.func_146194_f();
                this.contents.draw(minecraft, mouseX, mouseY, partialTicks);
                this.configButton.draw(minecraft, mouseX, mouseY, partialTicks);
            }
            else {
                this.configButton.draw(minecraft, mouseX, mouseY, partialTicks);
            }
        }
    }
    
    public void drawTooltips(final Minecraft minecraft, final int mouseX, final int mouseY) {
        if (this.isListDisplayed()) {
            this.configButton.drawTooltips(minecraft, mouseX, mouseY);
            this.ghostIngredientDragManager.drawTooltips(minecraft, mouseX, mouseY);
            this.contents.drawTooltips(minecraft, mouseX, mouseY);
        }
        else if (this.guiProperties != null) {
            this.configButton.drawTooltips(minecraft, mouseX, mouseY);
        }
    }
    
    public void drawOnForeground(final Minecraft minecraft, final GuiContainer gui, final int mouseX, final int mouseY) {
        if (this.isListDisplayed()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(-gui.getGuiLeft()), (float)(-gui.getGuiTop()), 0.0f);
            this.ghostIngredientDragManager.drawOnForeground(minecraft, mouseX, mouseY);
            GlStateManager.func_179121_F();
        }
    }
    
    public void handleTick() {
        if (this.isListDisplayed()) {
            this.searchField.func_146178_a();
        }
    }
    
    @Override
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        if (this.isListDisplayed()) {
            return (Config.isCenterSearchBarEnabled() && this.searchField.isMouseOver(mouseX, mouseY)) || this.displayArea.contains(mouseX, mouseY);
        }
        return this.guiProperties != null && this.configButton.isMouseOver(mouseX, mouseY);
    }
    
    @Nullable
    @Override
    public IClickedIngredient<?> getIngredientUnderMouse(final int mouseX, final int mouseY) {
        if (this.isListDisplayed()) {
            final IClickedIngredient<?> clicked = this.contents.getIngredientUnderMouse(mouseX, mouseY);
            if (clicked != null) {
                clicked.setOnClickHandler(() -> this.setKeyboardFocus(false));
                return clicked;
            }
        }
        return null;
    }
    
    @Override
    public boolean canSetFocusWithMouse() {
        return this.isListDisplayed() && this.contents.canSetFocusWithMouse();
    }
    
    @Override
    public boolean handleMouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        if (this.isListDisplayed()) {
            if (this.ghostIngredientDragManager.handleMouseClicked(mouseX, mouseY)) {
                return true;
            }
            if (this.configButton.handleMouseClick(mouseX, mouseY)) {
                return true;
            }
            if (!this.isMouseOver(mouseX, mouseY)) {
                this.setKeyboardFocus(false);
                return false;
            }
            if (this.contents.handleMouseClicked(mouseX, mouseY, mouseButton)) {
                this.setKeyboardFocus(false);
                return true;
            }
            final boolean searchClicked = this.searchField.isMouseOver(mouseX, mouseY);
            this.setKeyboardFocus(searchClicked);
            if (searchClicked) {
                final boolean updated = this.searchField.handleMouseClicked(mouseX, mouseY, mouseButton);
                if (updated) {
                    this.updateLayout(false);
                }
                return true;
            }
            final Minecraft minecraft = Minecraft.func_71410_x();
            final GuiScreen currentScreen = minecraft.field_71462_r;
            if (currentScreen != null && !(currentScreen instanceof RecipesGui) && (mouseButton == 0 || mouseButton == 1 || minecraft.field_71474_y.field_74322_I.isActiveAndMatches(mouseButton - 100))) {
                final IClickedIngredient<?> clicked = this.getIngredientUnderMouse(mouseX, mouseY);
                if (clicked != null) {
                    if (Config.isCheatItemsEnabled()) {
                        final ItemStack itemStack = clicked.getCheatItemStack();
                        if (!itemStack.func_190926_b()) {
                            CommandUtil.giveStack(itemStack, mouseButton);
                        }
                        clicked.onClickHandled();
                        return true;
                    }
                    final EntityPlayerSP player = minecraft.field_71439_g;
                    if (player != null) {
                        final ItemStack mouseItem = player.field_71071_by.func_70445_o();
                        if (mouseItem.func_190926_b() && this.ghostIngredientDragManager.handleClickGhostIngredient(currentScreen, clicked)) {
                            return true;
                        }
                    }
                }
            }
        }
        else if (this.guiProperties != null) {
            return this.configButton.handleMouseClick(mouseX, mouseY);
        }
        return false;
    }
    
    @Override
    public boolean handleMouseScrolled(final int mouseX, final int mouseY, final int scrollDelta) {
        return this.isListDisplayed() && this.isMouseOver(mouseX, mouseY) && this.contents.handleMouseScrolled(mouseX, mouseY, scrollDelta);
    }
    
    @Override
    public boolean hasKeyboardFocus() {
        return this.isListDisplayed() && this.searchField.func_146206_l();
    }
    
    public void setKeyboardFocus(final boolean keyboardFocus) {
        this.searchField.func_146195_b(keyboardFocus);
    }
    
    public boolean onGlobalKeyPressed(final int eventKey) {
        if (this.isListDisplayed()) {
            if (KeyBindings.toggleCheatMode.isActiveAndMatches(eventKey)) {
                Config.toggleCheatItemsEnabled();
                return true;
            }
            if (KeyBindings.toggleEditMode.isActiveAndMatches(eventKey)) {
                Config.toggleEditModeEnabled();
                return true;
            }
            if (KeyBindings.focusSearch.isActiveAndMatches(eventKey)) {
                this.setKeyboardFocus(true);
                return true;
            }
        }
        return false;
    }
    
    public boolean onKeyPressed(final char typedChar, final int eventKey) {
        if (!this.isListDisplayed()) {
            return false;
        }
        if (this.hasKeyboardFocus() && this.searchField.func_146201_a(typedChar, eventKey)) {
            final boolean changed = Config.setFilterText(this.searchField.func_146179_b());
            if (changed) {
                this.updateLayout(true);
            }
            return true;
        }
        return this.contents.onKeyPressed(typedChar, eventKey);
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
    
    public void onSetFilterText(final String filterText) {
        this.searchField.func_146180_a(filterText);
        this.updateLayout(true);
    }
    
    @Override
    public ImmutableList<Object> getVisibleIngredients() {
        if (this.isListDisplayed()) {
            final ImmutableList.Builder<Object> visibleIngredients = (ImmutableList.Builder<Object>)ImmutableList.builder();
            final List<IIngredientListElement> visibleElements = this.contents.getVisibleElements();
            for (final IIngredientListElement element : visibleElements) {
                final Object ingredient = element.getIngredient();
                visibleIngredients.add(ingredient);
            }
            return (ImmutableList<Object>)visibleIngredients.build();
        }
        return (ImmutableList<Object>)ImmutableList.of();
    }
}
