// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.recipes;

import mezz.jei.input.ClickedIngredient;
import mezz.jei.input.IClickedIngredient;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.api.recipe.IFocus;
import java.util.Collections;
import java.awt.Rectangle;
import mezz.jei.util.MathUtil;
import mezz.jei.gui.GuiHelper;
import mezz.jei.Internal;
import java.util.ArrayList;
import mezz.jei.gui.ingredients.GuiIngredient;
import java.util.List;
import mezz.jei.gui.elements.DrawableNineSliceTexture;
import mezz.jei.input.IShowsRecipeFocuses;

public class RecipeCatalysts implements IShowsRecipeFocuses
{
    private static final int ingredientSize = 16;
    private static final int ingredientBorderSize = 1;
    private static final int borderSize = 5;
    private static final int overlapSize = 6;
    private final DrawableNineSliceTexture backgroundTab;
    private final List<GuiIngredient<Object>> ingredients;
    private final DrawableNineSliceTexture slotBackground;
    private int left;
    private int top;
    private int width;
    private int height;
    
    public RecipeCatalysts() {
        this.left = 0;
        this.top = 0;
        this.width = 0;
        this.height = 0;
        this.ingredients = new ArrayList<GuiIngredient<Object>>();
        final GuiHelper guiHelper = Internal.getHelpers().getGuiHelper();
        this.backgroundTab = guiHelper.getCatalystTab();
        this.slotBackground = guiHelper.getNineSliceSlot();
    }
    
    public boolean isEmpty() {
        return this.ingredients.isEmpty();
    }
    
    public int getWidth() {
        return this.width - 6;
    }
    
    public void updateLayout(final List<Object> ingredients, final RecipesGui recipesGui) {
        this.ingredients.clear();
        if (!ingredients.isEmpty()) {
            final int availableHeight = recipesGui.getYSize() - 8;
            final int borderHeight = 12;
            int maxIngredientsPerColumn = (availableHeight - borderHeight) / 16;
            final int columnCount = MathUtil.divideCeil(ingredients.size(), maxIngredientsPerColumn);
            maxIngredientsPerColumn = MathUtil.divideCeil(ingredients.size(), columnCount);
            this.width = 12 + columnCount * 16;
            this.height = 12 + maxIngredientsPerColumn * 16;
            this.top = recipesGui.getGuiTop();
            this.left = recipesGui.getGuiLeft() - this.width + 6;
            for (int i = 0; i < ingredients.size(); ++i) {
                final Object ingredientForSlot = ingredients.get(i);
                final GuiIngredient<Object> guiIngredient = this.createGuiIngredient(ingredientForSlot, i, maxIngredientsPerColumn);
                this.ingredients.add(guiIngredient);
            }
        }
    }
    
    private <T> GuiIngredient<T> createGuiIngredient(final T ingredient, final int index, final int maxIngredientsPerColumn) {
        final IngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IIngredientRenderer<T> ingredientRenderer = ingredientRegistry.getIngredientRenderer(ingredient);
        final IIngredientHelper<T> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredient);
        final int column = index / maxIngredientsPerColumn;
        final int row = index % maxIngredientsPerColumn;
        final Rectangle rect = new Rectangle(this.left + 5 + column * 16 + 1, this.top + 5 + row * 16 + 1, 16, 16);
        final GuiIngredient<T> guiIngredient = new GuiIngredient<T>(index, true, ingredientRenderer, ingredientHelper, rect, 0, 0, 0);
        guiIngredient.set(Collections.singletonList(ingredient), null);
        return guiIngredient;
    }
    
    @Nullable
    public GuiIngredient draw(final Minecraft minecraft, final int mouseX, final int mouseY) {
        final int ingredientCount = this.ingredients.size();
        if (ingredientCount > 0) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179097_i();
            GlStateManager.func_179141_d();
            final int slotWidth = this.width - 10;
            final int slotHeight = this.height - 10;
            this.backgroundTab.draw(minecraft, this.left, this.top, this.width, this.height);
            this.slotBackground.draw(minecraft, this.left + 5, this.top + 5, slotWidth, slotHeight);
            GlStateManager.func_179118_c();
            GlStateManager.func_179126_j();
            GuiIngredient hovered = null;
            for (final GuiIngredient guiIngredient : this.ingredients) {
                if (guiIngredient.isMouseOver(0, 0, mouseX, mouseY)) {
                    hovered = guiIngredient;
                }
                guiIngredient.draw(minecraft, 0, 0);
            }
            return hovered;
        }
        return null;
    }
    
    @Nullable
    private GuiIngredient getHovered(final int mouseX, final int mouseY) {
        for (final GuiIngredient guiIngredient : this.ingredients) {
            if (guiIngredient.isMouseOver(0, 0, mouseX, mouseY)) {
                return guiIngredient;
            }
        }
        return null;
    }
    
    @Nullable
    @Override
    public IClickedIngredient<?> getIngredientUnderMouse(final int mouseX, final int mouseY) {
        final GuiIngredient hovered = this.getHovered(mouseX, mouseY);
        if (hovered != null) {
            final Object ingredientUnderMouse = hovered.getDisplayedIngredient();
            if (ingredientUnderMouse != null) {
                return ClickedIngredient.create(ingredientUnderMouse, hovered.getRect());
            }
        }
        return null;
    }
    
    @Override
    public boolean canSetFocusWithMouse() {
        return true;
    }
}
