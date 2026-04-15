// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.recipes;

import net.minecraft.client.gui.inventory.GuiContainer;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.util.StringUtil;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;
import mezz.jei.transfer.RecipeTransferUtil;
import java.util.Collection;
import mezz.jei.util.ErrorUtil;
import mezz.jei.gui.Focus;
import mezz.jei.api.recipe.IFocus;
import net.minecraft.client.entity.EntityPlayerSP;
import mezz.jei.gui.overlay.IngredientListOverlay;
import mezz.jei.runtime.JeiRuntime;
import mezz.jei.input.MouseHelper;
import mezz.jei.config.KeyBindings;
import java.io.IOException;
import org.lwjgl.input.Mouse;
import mezz.jei.input.ClickedIngredient;
import mezz.jei.input.IClickedIngredient;
import mezz.jei.gui.ingredients.GuiIngredient;
import java.util.Iterator;
import mezz.jei.gui.TooltipRenderer;
import mezz.jei.util.Translator;
import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import mezz.jei.config.Config;
import net.minecraft.client.gui.FontRenderer;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.gui.GuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.gui.elements.GuiIconButtonSmall;
import mezz.jei.Internal;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.api.IRecipeRegistry;
import javax.annotation.Nullable;
import net.minecraft.client.gui.GuiButton;
import net.minecraftforge.fml.client.config.HoverChecker;
import mezz.jei.gui.elements.DrawableNineSliceTexture;
import java.util.List;
import mezz.jei.input.IShowsRecipeFocuses;
import mezz.jei.api.IRecipesGui;
import net.minecraft.client.gui.GuiScreen;

public class RecipesGui extends GuiScreen implements IRecipesGui, IShowsRecipeFocuses, IRecipeLogicStateListener
{
    private static final int borderPadding = 6;
    private static final int innerPadding = 14;
    private static final int buttonWidth = 13;
    private static final int buttonHeight = 13;
    private int headerHeight;
    private final IRecipeGuiLogic logic;
    private final List<RecipeLayout> recipeLayouts;
    private String pageString;
    private String title;
    private final DrawableNineSliceTexture background;
    private final RecipeCatalysts recipeCatalysts;
    private final RecipeGuiTabs recipeGuiTabs;
    private HoverChecker titleHoverChecker;
    private final GuiButton nextRecipeCategory;
    private final GuiButton previousRecipeCategory;
    private final GuiButton nextPage;
    private final GuiButton previousPage;
    @Nullable
    private GuiScreen parentScreen;
    private int xSize;
    private int ySize;
    private int guiLeft;
    private int guiTop;
    private boolean init;
    
    public RecipesGui(final IRecipeRegistry recipeRegistry, final IngredientRegistry ingredientRegistry) {
        this.recipeLayouts = new ArrayList<RecipeLayout>();
        this.pageString = "1/1";
        this.title = "";
        this.titleHoverChecker = new HoverChecker(0, 0, 0, 0, 0);
        this.init = false;
        this.logic = new RecipeGuiLogic(recipeRegistry, this, ingredientRegistry);
        this.recipeCatalysts = new RecipeCatalysts();
        this.recipeGuiTabs = new RecipeGuiTabs(this.logic);
        this.field_146297_k = Minecraft.func_71410_x();
        final GuiHelper guiHelper = Internal.getHelpers().getGuiHelper();
        final IDrawableStatic arrowNext = guiHelper.getArrowNext();
        final IDrawableStatic arrowPrevious = guiHelper.getArrowPrevious();
        this.nextRecipeCategory = new GuiIconButtonSmall(2, 0, 0, 13, 13, arrowNext);
        this.previousRecipeCategory = new GuiIconButtonSmall(3, 0, 0, 13, 13, arrowPrevious);
        this.nextPage = new GuiIconButtonSmall(4, 0, 0, 13, 13, arrowNext);
        this.previousPage = new GuiIconButtonSmall(5, 0, 0, 13, 13, arrowPrevious);
        this.background = guiHelper.getGuiBackground();
    }
    
    private static void drawCenteredString(final FontRenderer fontRenderer, final String string, final int guiWidth, final int xOffset, final int yPos, final int color, final boolean shadow) {
        fontRenderer.func_175065_a(string, (float)((guiWidth - fontRenderer.func_78256_a(string)) / 2 + xOffset), (float)yPos, color, shadow);
    }
    
    public int getGuiLeft() {
        return this.guiLeft;
    }
    
    public int getGuiTop() {
        return this.guiTop;
    }
    
    public int getXSize() {
        return this.xSize;
    }
    
    public int getYSize() {
        return this.ySize;
    }
    
    public int getRecipeCatalystExtraWidth() {
        if (this.recipeCatalysts.isEmpty()) {
            return 0;
        }
        return this.recipeCatalysts.getWidth();
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.xSize = 198;
        this.ySize = this.field_146295_m - 68;
        int extraSpace = 0;
        final int maxHeight = Config.getMaxRecipeGuiHeight();
        if (this.ySize > maxHeight) {
            extraSpace = this.ySize - maxHeight;
            this.ySize = maxHeight;
        }
        this.guiLeft = (this.field_146294_l - this.xSize) / 2;
        this.guiTop = 45 + extraSpace / 2;
        final int rightButtonX = this.guiLeft + this.xSize - 6 - 13;
        final int leftButtonX = this.guiLeft + 6;
        final int titleHeight = this.field_146289_q.field_78288_b + 6;
        final int recipeClassButtonTop = this.guiTop + titleHeight - 13 + 2;
        this.nextRecipeCategory.field_146128_h = rightButtonX;
        this.nextRecipeCategory.field_146129_i = recipeClassButtonTop;
        this.previousRecipeCategory.field_146128_h = leftButtonX;
        this.previousRecipeCategory.field_146129_i = recipeClassButtonTop;
        final int pageButtonTop = recipeClassButtonTop + 13 + 2;
        this.nextPage.field_146128_h = rightButtonX;
        this.nextPage.field_146129_i = pageButtonTop;
        this.previousPage.field_146128_h = leftButtonX;
        this.previousPage.field_146129_i = pageButtonTop;
        this.headerHeight = pageButtonTop + 13 - this.guiTop;
        this.addButtons();
        this.init = true;
        this.updateLayout();
    }
    
    private void addButtons() {
        this.field_146292_n.add(this.nextRecipeCategory);
        this.field_146292_n.add(this.previousRecipeCategory);
        this.field_146292_n.add(this.nextPage);
        this.field_146292_n.add(this.previousPage);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146297_k == null) {
            return;
        }
        this.func_146276_q_();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_73735_i = 0.0f;
        this.background.draw(Minecraft.func_71410_x(), this.guiLeft, this.guiTop, this.xSize, this.ySize);
        GlStateManager.func_179084_k();
        func_73734_a(this.guiLeft + 6 + 13, this.nextRecipeCategory.field_146129_i, this.guiLeft + this.xSize - 6 - 13, this.nextRecipeCategory.field_146129_i + 13, 805306368);
        func_73734_a(this.guiLeft + 6 + 13, this.nextPage.field_146129_i, this.guiLeft + this.xSize - 6 - 13, this.nextPage.field_146129_i + 13, 805306368);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final int textPadding = (13 - this.field_146289_q.field_78288_b) / 2;
        drawCenteredString(this.field_146289_q, this.title, this.xSize, this.guiLeft, this.nextRecipeCategory.field_146129_i + textPadding, Color.WHITE.getRGB(), true);
        drawCenteredString(this.field_146289_q, this.pageString, this.xSize, this.guiLeft, this.nextPage.field_146129_i + textPadding, Color.WHITE.getRGB(), true);
        this.nextRecipeCategory.func_191745_a(this.field_146297_k, mouseX, mouseY, partialTicks);
        this.previousRecipeCategory.func_191745_a(this.field_146297_k, mouseX, mouseY, partialTicks);
        this.nextPage.func_191745_a(this.field_146297_k, mouseX, mouseY, partialTicks);
        this.previousPage.func_191745_a(this.field_146297_k, mouseX, mouseY, partialTicks);
        RecipeLayout hoveredLayout = null;
        for (final RecipeLayout recipeLayout : this.recipeLayouts) {
            if (recipeLayout.isMouseOver(mouseX, mouseY)) {
                hoveredLayout = recipeLayout;
            }
            recipeLayout.drawRecipe(this.field_146297_k, mouseX, mouseY);
        }
        final GuiIngredient hoveredRecipeCatalyst = this.recipeCatalysts.draw(this.field_146297_k, mouseX, mouseY);
        this.recipeGuiTabs.draw(this.field_146297_k, mouseX, mouseY);
        if (hoveredLayout != null) {
            hoveredLayout.drawOverlays(this.field_146297_k, mouseX, mouseY);
        }
        if (hoveredRecipeCatalyst != null) {
            hoveredRecipeCatalyst.drawOverlays(this.field_146297_k, 0, 0, mouseX, mouseY);
        }
        if (this.titleHoverChecker.checkHover(mouseX, mouseY) && !this.logic.hasAllCategories()) {
            final String showAllRecipesString = Translator.translateToLocal("jei.tooltip.show.all.recipes");
            TooltipRenderer.drawHoveringText(this.field_146297_k, showAllRecipesString, mouseX, mouseY);
        }
    }
    
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        if (this.field_146297_k != null && this.field_146297_k.field_71462_r == this) {
            if (mouseX >= this.guiLeft && mouseY >= this.guiTop && mouseX < this.guiLeft + this.xSize && mouseY < this.guiTop + this.ySize) {
                return true;
            }
            for (final RecipeLayout recipeLayout : this.recipeLayouts) {
                if (recipeLayout.isMouseOver(mouseX, mouseY)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Nullable
    public IClickedIngredient<?> getIngredientUnderMouse(final int mouseX, final int mouseY) {
        if (this.isOpen()) {
            final IClickedIngredient<?> clicked = this.recipeCatalysts.getIngredientUnderMouse(mouseX, mouseY);
            if (clicked != null) {
                return clicked;
            }
            if (this.isMouseOver(mouseX, mouseY)) {
                for (final RecipeLayout recipeLayouts : this.recipeLayouts) {
                    final GuiIngredient<?> clicked2 = recipeLayouts.getGuiIngredientUnderMouse(mouseX, mouseY);
                    if (clicked2 != null) {
                        final Object displayedIngredient = clicked2.getDisplayedIngredient();
                        if (displayedIngredient != null) {
                            return ClickedIngredient.create(displayedIngredient, clicked2.getRect());
                        }
                        continue;
                    }
                }
            }
        }
        return null;
    }
    
    public boolean canSetFocusWithMouse() {
        return true;
    }
    
    public void func_146274_d() throws IOException {
        if (this.field_146297_k == null) {
            return;
        }
        final int x = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c;
        final int y = this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1;
        if (this.isMouseOver(x, y)) {
            final int scrollDelta = Mouse.getEventDWheel();
            if (scrollDelta < 0) {
                this.logic.nextPage();
                return;
            }
            if (scrollDelta > 0) {
                this.logic.previousPage();
                return;
            }
        }
        super.func_146274_d();
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.field_146297_k == null) {
            return;
        }
        if (this.isMouseOver(mouseX, mouseY)) {
            if (this.titleHoverChecker.checkHover(mouseX, mouseY)) {
                if (this.logic.setCategoryFocus()) {
                    return;
                }
            }
            else {
                for (final RecipeLayout recipeLayout : this.recipeLayouts) {
                    if (recipeLayout.handleClick(this.field_146297_k, mouseX, mouseY, mouseButton)) {
                        return;
                    }
                }
            }
        }
        if (this.recipeGuiTabs.isMouseOver(mouseX, mouseY) && this.recipeGuiTabs.handleMouseClicked(mouseX, mouseY, mouseButton)) {
            return;
        }
        if (this.handleKeybinds(mouseButton - 100)) {
            return;
        }
        super.func_73864_a(mouseX, mouseY, mouseButton);
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) {
        if (this.handleKeybinds(keyCode)) {
            this.keyHandled = true;
        }
    }
    
    private boolean handleKeybinds(final int eventKey) {
        if (KeyBindings.isInventoryCloseKey(eventKey) || KeyBindings.isInventoryToggleKey(eventKey)) {
            this.close();
            return true;
        }
        if (KeyBindings.recipeBack.isActiveAndMatches(eventKey)) {
            this.back();
            return true;
        }
        final JeiRuntime runtime = Internal.getRuntime();
        if (runtime != null) {
            final IngredientListOverlay itemListOverlay = runtime.getIngredientListOverlay();
            if (!itemListOverlay.isMouseOver(MouseHelper.getX(), MouseHelper.getY())) {
                if (KeyBindings.nextPage.isActiveAndMatches(eventKey)) {
                    this.logic.nextPage();
                    return true;
                }
                if (KeyBindings.previousPage.isActiveAndMatches(eventKey)) {
                    this.logic.previousPage();
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean isOpen() {
        return this.field_146297_k != null && this.field_146297_k.field_71462_r == this;
    }
    
    private void open() {
        if (this.field_146297_k == null) {
            return;
        }
        if (!this.isOpen()) {
            this.parentScreen = this.field_146297_k.field_71462_r;
        }
        this.field_146297_k.func_147108_a((GuiScreen)this);
    }
    
    public void close() {
        if (this.field_146297_k == null) {
            return;
        }
        if (this.isOpen()) {
            if (this.parentScreen != null) {
                this.field_146297_k.func_147108_a(this.parentScreen);
                this.parentScreen = null;
            }
            else {
                final EntityPlayerSP player = this.field_146297_k.field_71439_g;
                if (player != null) {
                    player.func_71053_j();
                }
            }
            this.logic.clearHistory();
        }
    }
    
    public <V> void show(IFocus<V> focus) {
        focus = Focus.check(focus);
        if (this.logic.setFocus(focus)) {
            this.open();
        }
    }
    
    public void showCategories(final List<String> recipeCategoryUids) {
        ErrorUtil.checkNotEmpty(recipeCategoryUids, "recipeCategoryUids");
        if (this.logic.setCategoryFocus(recipeCategoryUids)) {
            this.open();
        }
    }
    
    @Nullable
    public Object getIngredientUnderMouse() {
        final IClickedIngredient<?> ingredient = this.getIngredientUnderMouse(MouseHelper.getX(), MouseHelper.getY());
        if (ingredient != null) {
            return ingredient.getValue();
        }
        return null;
    }
    
    public void back() {
        this.logic.back();
    }
    
    protected void func_146284_a(final GuiButton guibutton) {
        if (guibutton.field_146127_k == this.nextPage.field_146127_k) {
            this.logic.nextPage();
        }
        else if (guibutton.field_146127_k == this.previousPage.field_146127_k) {
            this.logic.previousPage();
        }
        else if (guibutton.field_146127_k == this.nextRecipeCategory.field_146127_k) {
            this.logic.nextRecipeCategory();
        }
        else if (guibutton.field_146127_k == this.previousRecipeCategory.field_146127_k) {
            this.logic.previousRecipeCategory();
        }
        else if (guibutton.field_146127_k >= 100 && this.field_146297_k != null) {
            final int recipeIndex = guibutton.field_146127_k - 100;
            final RecipeLayout recipeLayout = this.recipeLayouts.get(recipeIndex);
            final boolean maxTransfer = GuiScreen.func_146272_n();
            final Container container = this.getParentContainer();
            final EntityPlayerSP player = this.field_146297_k.field_71439_g;
            if (container != null && player != null && RecipeTransferUtil.transferRecipe(container, recipeLayout, (EntityPlayer)player, maxTransfer)) {
                this.close();
            }
        }
    }
    
    private void updateLayout() {
        if (!this.init || this.field_146297_k == null) {
            return;
        }
        final IRecipeCategory recipeCategory = this.logic.getSelectedRecipeCategory();
        final IDrawable recipeBackground = recipeCategory.getBackground();
        int availableHeight = this.ySize - this.headerHeight;
        final int heightPerRecipe = recipeBackground.getHeight() + 14;
        int recipesPerPage = availableHeight / heightPerRecipe;
        if (recipesPerPage == 0) {
            availableHeight = heightPerRecipe;
            recipesPerPage = 1;
        }
        final int recipeXOffset = this.guiLeft + (this.xSize - recipeBackground.getWidth()) / 2;
        final int recipeSpacing = (availableHeight - recipesPerPage * recipeBackground.getHeight()) / (recipesPerPage + 1);
        this.logic.setRecipesPerPage(recipesPerPage);
        this.title = recipeCategory.getTitle();
        int titleWidth = this.field_146289_q.func_78256_a(this.title);
        final int availableTitleWidth = this.nextPage.field_146128_h - (this.previousPage.field_146128_h + this.previousPage.field_146120_f) - 28;
        if (titleWidth > availableTitleWidth) {
            this.title = StringUtil.truncateStringToWidth(this.title, availableTitleWidth, this.field_146289_q);
            titleWidth = this.field_146289_q.func_78256_a(this.title);
        }
        final int titleX = this.guiLeft + (this.xSize - titleWidth) / 2;
        final int titleY = this.guiTop + 6;
        this.titleHoverChecker = new HoverChecker(titleY, titleY + this.field_146289_q.field_78288_b, titleX, titleX + titleWidth, 0);
        final int spacingY = recipeBackground.getHeight() + recipeSpacing;
        this.recipeLayouts.clear();
        this.recipeLayouts.addAll(this.logic.getRecipeLayouts(recipeXOffset, this.guiTop + this.headerHeight + recipeSpacing, spacingY));
        this.addRecipeTransferButtons(this.field_146297_k, this.recipeLayouts);
        final GuiButton nextPage = this.nextPage;
        final GuiButton previousPage = this.previousPage;
        final boolean hasMultiplePages = this.logic.hasMultiplePages();
        previousPage.field_146124_l = hasMultiplePages;
        nextPage.field_146124_l = hasMultiplePages;
        final GuiButton nextRecipeCategory = this.nextRecipeCategory;
        final GuiButton previousRecipeCategory = this.previousRecipeCategory;
        final boolean hasMultipleCategories = this.logic.hasMultipleCategories();
        previousRecipeCategory.field_146124_l = hasMultipleCategories;
        nextRecipeCategory.field_146124_l = hasMultipleCategories;
        this.pageString = this.logic.getPageString();
        final List<Object> recipeCatalysts = this.logic.getRecipeCatalysts();
        this.recipeCatalysts.updateLayout(recipeCatalysts, this);
        this.recipeGuiTabs.initLayout(this);
    }
    
    private void addRecipeTransferButtons(final Minecraft minecraft, final List<RecipeLayout> recipeLayouts) {
        this.field_146292_n.clear();
        this.addButtons();
        final EntityPlayer player = (EntityPlayer)minecraft.field_71439_g;
        if (player != null) {
            final Container container = this.getParentContainer();
            for (final RecipeLayout recipeLayout : recipeLayouts) {
                final RecipeTransferButton button = recipeLayout.getRecipeTransferButton();
                if (button != null) {
                    button.init(container, player);
                    this.field_146292_n.add(button);
                }
            }
        }
    }
    
    @Nullable
    public GuiScreen getParentScreen() {
        return this.parentScreen;
    }
    
    @Nullable
    private Container getParentContainer() {
        if (this.parentScreen instanceof GuiContainer) {
            return ((GuiContainer)this.parentScreen).field_147002_h;
        }
        return null;
    }
    
    public void onStateChange() {
        this.updateLayout();
    }
}
