// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.input;

import mezz.jei.util.ReflectionUtil;
import net.minecraft.client.gui.GuiTextField;
import mezz.jei.config.KeyBindings;
import org.lwjgl.input.Keyboard;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.config.IngredientBlacklistType;
import mezz.jei.gui.Focus;
import mezz.jei.api.recipe.IFocus;
import javax.annotation.Nullable;
import java.util.Iterator;
import mezz.jei.gui.recipes.RecipeClickableArea;
import net.minecraft.client.gui.inventory.GuiContainer;
import mezz.jei.config.Config;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Mouse;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.GuiScreenEvent;
import it.unimi.dsi.fastutil.ints.IntArraySet;
import java.util.ArrayList;
import mezz.jei.gui.GuiScreenHelper;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.runtime.JeiRuntime;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.util.List;
import mezz.jei.bookmarks.BookmarkList;
import mezz.jei.gui.overlay.bookmarks.LeftAreaDispatcher;
import mezz.jei.gui.overlay.IngredientListOverlay;
import mezz.jei.gui.recipes.RecipesGui;
import mezz.jei.ingredients.IngredientFilter;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.recipes.RecipeRegistry;

public class InputHandler
{
    private final RecipeRegistry recipeRegistry;
    private final IIngredientRegistry ingredientRegistry;
    private final IngredientFilter ingredientFilter;
    private final RecipesGui recipesGui;
    private final IngredientListOverlay ingredientListOverlay;
    private final LeftAreaDispatcher leftAreaDispatcher;
    private final BookmarkList bookmarkList;
    private final List<IShowsRecipeFocuses> showsRecipeFocuses;
    private final IntSet clickHandled;
    
    public InputHandler(final JeiRuntime runtime, final IngredientRegistry ingredientRegistry, final IngredientListOverlay ingredientListOverlay, final GuiScreenHelper guiScreenHelper, final LeftAreaDispatcher leftAreaDispatcher, final BookmarkList bookmarkList) {
        this.showsRecipeFocuses = new ArrayList<IShowsRecipeFocuses>();
        this.clickHandled = (IntSet)new IntArraySet();
        this.recipeRegistry = runtime.getRecipeRegistry();
        this.ingredientRegistry = ingredientRegistry;
        this.ingredientFilter = runtime.getIngredientFilter();
        this.recipesGui = runtime.getRecipesGui();
        this.ingredientListOverlay = ingredientListOverlay;
        this.leftAreaDispatcher = leftAreaDispatcher;
        this.bookmarkList = bookmarkList;
        this.showsRecipeFocuses.add(this.recipesGui);
        this.showsRecipeFocuses.add(ingredientListOverlay);
        this.showsRecipeFocuses.add(leftAreaDispatcher);
        this.showsRecipeFocuses.add(new GuiContainerWrapper(guiScreenHelper));
    }
    
    @SubscribeEvent
    public void onGuiKeyboardEvent(final GuiScreenEvent.KeyboardInputEvent.Pre event) {
        if (this.hasKeyboardFocus() && this.handleKeyEvent()) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public void onGuiKeyboardEvent(final GuiScreenEvent.KeyboardInputEvent.Post event) {
        if (!this.hasKeyboardFocus() && this.handleKeyEvent()) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public void onGuiMouseEvent(final GuiScreenEvent.MouseInputEvent.Pre event) {
        final GuiScreen guiScreen = event.getGui();
        final Minecraft minecraft = guiScreen.field_146297_k;
        if (minecraft != null) {
            final int x = Mouse.getEventX() * guiScreen.field_146294_l / minecraft.field_71443_c;
            final int y = guiScreen.field_146295_m - Mouse.getEventY() * guiScreen.field_146295_m / minecraft.field_71440_d - 1;
            if (this.handleMouseEvent(guiScreen, x, y)) {
                event.setCanceled(true);
            }
        }
    }
    
    public boolean handleMouseEvent(final GuiScreen guiScreen, final int mouseX, final int mouseY) {
        boolean cancelEvent = false;
        final int eventButton = Mouse.getEventButton();
        if (eventButton > -1) {
            if (Mouse.getEventButtonState()) {
                if (!this.clickHandled.contains(eventButton)) {
                    cancelEvent = this.handleMouseClick(guiScreen, eventButton, mouseX, mouseY);
                    if (cancelEvent) {
                        this.clickHandled.add(eventButton);
                    }
                }
            }
            else if (this.clickHandled.contains(eventButton)) {
                this.clickHandled.remove(eventButton);
                cancelEvent = true;
            }
        }
        else if (Mouse.getEventDWheel() != 0) {
            cancelEvent = this.handleMouseScroll(Mouse.getEventDWheel(), mouseX, mouseY);
        }
        return cancelEvent;
    }
    
    private boolean handleMouseScroll(final int dWheel, final int mouseX, final int mouseY) {
        return this.ingredientListOverlay.handleMouseScrolled(mouseX, mouseY, dWheel) || this.leftAreaDispatcher.handleMouseScrolled(mouseX, mouseY, dWheel);
    }
    
    private boolean handleMouseClick(final GuiScreen guiScreen, final int mouseButton, final int mouseX, final int mouseY) {
        final IClickedIngredient<?> clicked = this.getFocusUnderMouseForClick(mouseX, mouseY);
        if (Config.isEditModeEnabled() && clicked != null && this.handleClickEdit(clicked)) {
            return true;
        }
        if (this.ingredientListOverlay.handleMouseClicked(mouseX, mouseY, mouseButton)) {
            return true;
        }
        if (this.leftAreaDispatcher.handleMouseClicked(mouseX, mouseY, mouseButton)) {
            return true;
        }
        if (clicked != null && this.handleMouseClickedFocus(mouseButton, clicked)) {
            return true;
        }
        if (this.handleFocusKeybinds(mouseButton - 100)) {
            return true;
        }
        if (guiScreen instanceof GuiContainer) {
            final GuiContainer guiContainer = (GuiContainer)guiScreen;
            final RecipeClickableArea clickableArea = this.recipeRegistry.getRecipeClickableArea(guiContainer, mouseX - guiContainer.getGuiLeft(), mouseY - guiContainer.getGuiTop());
            if (clickableArea != null) {
                final List<String> recipeCategoryUids = clickableArea.getRecipeCategoryUids();
                this.recipesGui.showCategories(recipeCategoryUids);
                return true;
            }
        }
        return this.handleGlobalKeybinds(mouseButton - 100);
    }
    
    @Nullable
    private IClickedIngredient<?> getFocusUnderMouseForClick(final int mouseX, final int mouseY) {
        for (final IShowsRecipeFocuses gui : this.showsRecipeFocuses) {
            if (gui.canSetFocusWithMouse()) {
                final IClickedIngredient<?> clicked = gui.getIngredientUnderMouse(mouseX, mouseY);
                if (clicked != null) {
                    return clicked;
                }
                continue;
            }
        }
        return null;
    }
    
    @Nullable
    private IClickedIngredient<?> getIngredientUnderMouseForKey(final int mouseX, final int mouseY) {
        for (final IShowsRecipeFocuses gui : this.showsRecipeFocuses) {
            final IClickedIngredient<?> clicked = gui.getIngredientUnderMouse(mouseX, mouseY);
            if (clicked != null) {
                return clicked;
            }
        }
        return null;
    }
    
    private <V> boolean handleMouseClickedFocus(final int mouseButton, final IClickedIngredient<V> clicked) {
        if (mouseButton == 0) {
            final IFocus<?> focus = new Focus<Object>(IFocus.Mode.OUTPUT, clicked.getValue());
            this.recipesGui.show(focus);
            clicked.onClickHandled();
            return true;
        }
        if (mouseButton == 1) {
            final IFocus<?> focus = new Focus<Object>(IFocus.Mode.INPUT, clicked.getValue());
            this.recipesGui.show(focus);
            clicked.onClickHandled();
            return true;
        }
        return false;
    }
    
    private <V> boolean handleClickEdit(final IClickedIngredient<V> clicked) {
        final V ingredient = clicked.getValue();
        final IngredientBlacklistType blacklistType = GuiScreen.func_146271_m() ? IngredientBlacklistType.WILDCARD : IngredientBlacklistType.ITEM;
        final IIngredientHelper<V> ingredientHelper = this.ingredientRegistry.getIngredientHelper(ingredient);
        if (Config.isIngredientOnConfigBlacklist(ingredient, ingredientHelper)) {
            Config.removeIngredientFromConfigBlacklist(this.ingredientFilter, this.ingredientRegistry, ingredient, blacklistType, ingredientHelper);
        }
        else {
            Config.addIngredientToConfigBlacklist(this.ingredientFilter, this.ingredientRegistry, ingredient, blacklistType, ingredientHelper);
        }
        clicked.onClickHandled();
        return true;
    }
    
    private boolean hasKeyboardFocus() {
        return this.ingredientListOverlay.hasKeyboardFocus();
    }
    
    private boolean handleKeyEvent() {
        final char typedChar = Keyboard.getEventCharacter();
        final int eventKey = Keyboard.getEventKey();
        return ((eventKey == 0 && typedChar >= ' ') || Keyboard.getEventKeyState()) && this.handleKeyDown(typedChar, eventKey);
    }
    
    private boolean handleKeyDown(final char typedChar, final int eventKey) {
        if (this.ingredientListOverlay.hasKeyboardFocus()) {
            if (KeyBindings.isInventoryCloseKey(eventKey) || KeyBindings.isEnterKey(eventKey)) {
                this.ingredientListOverlay.setKeyboardFocus(false);
                return true;
            }
            if (this.ingredientListOverlay.onKeyPressed(typedChar, eventKey)) {
                return true;
            }
        }
        return this.handleGlobalKeybinds(eventKey) || (!this.isContainerTextFieldFocused() && (this.handleFocusKeybinds(eventKey) || this.ingredientListOverlay.onKeyPressed(typedChar, eventKey)));
    }
    
    private boolean handleGlobalKeybinds(final int eventKey) {
        if (KeyBindings.toggleOverlay.isActiveAndMatches(eventKey)) {
            Config.toggleOverlayEnabled();
            return false;
        }
        if (KeyBindings.toggleBookmarkOverlay.isActiveAndMatches(eventKey)) {
            Config.toggleBookmarkEnabled();
            return false;
        }
        return this.ingredientListOverlay.onGlobalKeyPressed(eventKey);
    }
    
    private boolean handleFocusKeybinds(final int eventKey) {
        final boolean showRecipe = KeyBindings.showRecipe.isActiveAndMatches(eventKey);
        final boolean showUses = KeyBindings.showUses.isActiveAndMatches(eventKey);
        final boolean bookmark = KeyBindings.bookmark.isActiveAndMatches(eventKey);
        if (showRecipe || showUses || bookmark) {
            final IClickedIngredient<?> clicked = this.getIngredientUnderMouseForKey(MouseHelper.getX(), MouseHelper.getY());
            if (clicked != null) {
                if (!bookmark) {
                    final IFocus.Mode mode = showRecipe ? IFocus.Mode.OUTPUT : IFocus.Mode.INPUT;
                    this.recipesGui.show(new Focus<Object>(mode, clicked.getValue()));
                    clicked.onClickHandled();
                    return true;
                }
                if (this.bookmarkList.remove(clicked.getValue())) {
                    if (this.bookmarkList.isEmpty() && Config.isBookmarkOverlayEnabled()) {
                        Config.toggleBookmarkEnabled();
                    }
                    return true;
                }
                if (!Config.isBookmarkOverlayEnabled()) {
                    Config.toggleBookmarkEnabled();
                }
                return this.bookmarkList.add(clicked.getValue());
            }
        }
        return false;
    }
    
    private boolean isContainerTextFieldFocused() {
        final GuiScreen gui = Minecraft.func_71410_x().field_71462_r;
        if (gui == null) {
            return false;
        }
        final GuiTextField textField = ReflectionUtil.getFieldWithClass(gui, GuiTextField.class);
        return textField != null && textField.func_146176_q() && textField.func_146206_l();
    }
}
