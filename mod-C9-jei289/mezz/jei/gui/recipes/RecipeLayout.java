// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.recipes;

import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.gui.IGuiIngredientGroup;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import java.awt.Rectangle;
import java.util.List;
import mezz.jei.gui.ingredients.GuiIngredient;
import mezz.jei.gui.TooltipRenderer;
import java.util.Collection;
import java.util.ArrayList;
import mezz.jei.util.LegacyUtil;
import java.util.Iterator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.Internal;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.IdentityHashMap;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import mezz.jei.gui.Focus;
import mezz.jei.util.ErrorUtil;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.util.Log;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.ingredients.Ingredients;
import mezz.jei.gui.elements.DrawableNineSliceTexture;
import java.awt.Color;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.recipe.IRecipeWrapper;
import javax.annotation.Nullable;
import mezz.jei.gui.ingredients.GuiIngredientGroup;
import mezz.jei.api.recipe.IIngredientType;
import java.util.Map;
import mezz.jei.gui.ingredients.GuiFluidStackGroup;
import mezz.jei.gui.ingredients.GuiItemStackGroup;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.gui.IRecipeLayoutDrawable;

public class RecipeLayout implements IRecipeLayoutDrawable
{
    private static final int RECIPE_BUTTON_SIZE = 13;
    private static final int RECIPE_BORDER_PADDING = 4;
    public static final int recipeTransferButtonIndex = 100;
    private final int ingredientCycleOffset;
    private final IRecipeCategory recipeCategory;
    private final GuiItemStackGroup guiItemStackGroup;
    private final GuiFluidStackGroup guiFluidStackGroup;
    private final Map<IIngredientType, GuiIngredientGroup> guiIngredientGroups;
    @Nullable
    private final RecipeTransferButton recipeTransferButton;
    private final IRecipeWrapper recipeWrapper;
    @Nullable
    private final IFocus<?> focus;
    private final Color highlightColor;
    @Nullable
    private ShapelessIcon shapelessIcon;
    private final DrawableNineSliceTexture recipeBorder;
    private int posX;
    private int posY;
    
    @Nullable
    public static <T extends IRecipeWrapper> RecipeLayout create(final int index, final IRecipeCategory<T> recipeCategory, final T recipeWrapper, @Nullable final IFocus focus, final int posX, final int posY) {
        final RecipeLayout recipeLayout = new RecipeLayout(index, (IRecipeCategory<T>)recipeCategory, (T)recipeWrapper, focus, posX, posY);
        try {
            final IIngredients ingredients = new Ingredients();
            recipeWrapper.getIngredients(ingredients);
            recipeCategory.setRecipe(recipeLayout, recipeWrapper, ingredients);
            return recipeLayout;
        }
        catch (final RuntimeException | LinkageError e) {
            Log.get().error("Error caught from Recipe Category: {}", (Object)recipeCategory.getClass().getCanonicalName(), (Object)e);
            return null;
        }
    }
    
    private <T extends IRecipeWrapper> RecipeLayout(final int index, final IRecipeCategory<T> recipeCategory, final T recipeWrapper, @Nullable IFocus<?> focus, final int posX, final int posY) {
        this.ingredientCycleOffset = (int)(Math.random() * 10000.0 % 2.147483647E9);
        this.highlightColor = new Color(Integer.MAX_VALUE, true);
        ErrorUtil.checkNotNull(recipeCategory, "recipeCategory");
        ErrorUtil.checkNotNull(recipeWrapper, "recipeWrapper");
        if (focus != null) {
            focus = Focus.check(focus);
        }
        this.recipeCategory = recipeCategory;
        this.focus = focus;
        IFocus<ItemStack> itemStackFocus = null;
        IFocus<FluidStack> fluidStackFocus = null;
        if (focus != null) {
            final Object focusValue = focus.getValue();
            if (focusValue instanceof ItemStack) {
                itemStackFocus = (IFocus<ItemStack>)focus;
            }
            else if (focusValue instanceof FluidStack) {
                fluidStackFocus = (IFocus<FluidStack>)focus;
            }
        }
        this.guiItemStackGroup = new GuiItemStackGroup(itemStackFocus, this.ingredientCycleOffset);
        this.guiFluidStackGroup = new GuiFluidStackGroup(fluidStackFocus, this.ingredientCycleOffset);
        (this.guiIngredientGroups = new IdentityHashMap<IIngredientType, GuiIngredientGroup>()).put(VanillaTypes.ITEM, this.guiItemStackGroup);
        this.guiIngredientGroups.put(VanillaTypes.FLUID, this.guiFluidStackGroup);
        if (index >= 0) {
            final IDrawable icon = Internal.getHelpers().getGuiHelper().getRecipeTransfer();
            this.recipeTransferButton = new RecipeTransferButton(100 + index, 0, 0, 13, 13, icon, this);
        }
        else {
            this.recipeTransferButton = null;
        }
        this.setPosition(posX, posY);
        this.recipeWrapper = recipeWrapper;
        this.recipeBorder = Internal.getHelpers().getGuiHelper().getRecipeBackground();
    }
    
    @Override
    public void setPosition(final int posX, final int posY) {
        this.posX = posX;
        this.posY = posY;
        if (this.recipeTransferButton != null) {
            final int width = this.recipeCategory.getBackground().getWidth();
            final int height = this.recipeCategory.getBackground().getHeight();
            this.recipeTransferButton.field_146128_h = posX + width + 4 + 2;
            this.recipeTransferButton.field_146129_i = posY + height - 13;
        }
    }
    
    @Deprecated
    @Override
    public void draw(final Minecraft minecraft, final int mouseX, final int mouseY) {
        this.drawRecipe(minecraft, mouseX, mouseY);
        this.drawOverlays(minecraft, mouseX, mouseY);
    }
    
    @Override
    public void drawRecipe(final Minecraft minecraft, final int mouseX, final int mouseY) {
        final IDrawable background = this.recipeCategory.getBackground();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179140_f();
        GlStateManager.func_179141_d();
        final int recipeMouseX = mouseX - this.posX;
        final int recipeMouseY = mouseY - this.posY;
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)this.posX, (float)this.posY, 0.0f);
        final IDrawable categoryBackground = this.recipeCategory.getBackground();
        final int width = categoryBackground.getWidth() + 8;
        final int height = categoryBackground.getHeight() + 8;
        this.recipeBorder.draw(minecraft, -4, -4, width, height);
        background.draw(minecraft);
        this.recipeCategory.drawExtras(minecraft);
        this.recipeWrapper.drawInfo(minecraft, background.getWidth(), background.getHeight(), recipeMouseX, recipeMouseY);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.shapelessIcon != null) {
            this.shapelessIcon.draw(minecraft, background.getWidth());
        }
        GlStateManager.func_179121_F();
        for (final GuiIngredientGroup guiIngredientGroup : this.guiIngredientGroups.values()) {
            guiIngredientGroup.draw(minecraft, this.posX, this.posY, this.highlightColor, mouseX, mouseY);
        }
        if (this.recipeTransferButton != null) {
            final float partialTicks = minecraft.func_184121_ak();
            this.recipeTransferButton.func_191745_a(minecraft, mouseX, mouseY, partialTicks);
        }
        GlStateManager.func_179084_k();
        GlStateManager.func_179140_f();
        GlStateManager.func_179118_c();
    }
    
    @Override
    public void drawOverlays(final Minecraft minecraft, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179140_f();
        GlStateManager.func_179141_d();
        final int recipeMouseX = mouseX - this.posX;
        final int recipeMouseY = mouseY - this.posY;
        GuiIngredient hoveredIngredient = null;
        for (final GuiIngredientGroup guiIngredientGroup : this.guiIngredientGroups.values()) {
            hoveredIngredient = guiIngredientGroup.getHoveredIngredient(this.posX, this.posY, mouseX, mouseY);
            if (hoveredIngredient != null) {
                break;
            }
        }
        if (this.recipeTransferButton != null) {
            this.recipeTransferButton.drawToolTip(minecraft, mouseX, mouseY);
        }
        GlStateManager.func_179084_k();
        GlStateManager.func_179140_f();
        if (hoveredIngredient != null) {
            hoveredIngredient.drawOverlays(minecraft, this.posX, this.posY, recipeMouseX, recipeMouseY);
        }
        else if (this.isMouseOver(mouseX, mouseY)) {
            final List<String> categoryTooltipStrings = LegacyUtil.getTooltipStrings(this.recipeCategory, recipeMouseX, recipeMouseY);
            List<String> tooltipStrings = new ArrayList<String>(categoryTooltipStrings);
            final List<String> wrapperTooltips = this.recipeWrapper.getTooltipStrings(recipeMouseX, recipeMouseY);
            if (wrapperTooltips != null) {
                tooltipStrings.addAll(wrapperTooltips);
            }
            if (tooltipStrings.isEmpty() && this.shapelessIcon != null) {
                tooltipStrings = this.shapelessIcon.getTooltipStrings(recipeMouseX, recipeMouseY);
            }
            if (tooltipStrings != null && !tooltipStrings.isEmpty()) {
                TooltipRenderer.drawHoveringText(minecraft, tooltipStrings, mouseX, mouseY);
            }
        }
        GlStateManager.func_179118_c();
    }
    
    @Override
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        final IDrawable background = this.recipeCategory.getBackground();
        final Rectangle backgroundRect = new Rectangle(this.posX, this.posY, background.getWidth(), background.getHeight());
        return backgroundRect.contains(mouseX, mouseY) || (this.recipeTransferButton != null && this.recipeTransferButton.func_146115_a());
    }
    
    @Nullable
    @Override
    public Object getIngredientUnderMouse(final int mouseX, final int mouseY) {
        final GuiIngredient<?> guiIngredient = this.getGuiIngredientUnderMouse(mouseX, mouseY);
        if (guiIngredient != null) {
            return guiIngredient.getDisplayedIngredient();
        }
        return null;
    }
    
    @Nullable
    public GuiIngredient<?> getGuiIngredientUnderMouse(final int mouseX, final int mouseY) {
        for (final GuiIngredientGroup<?> guiIngredientGroup : this.guiIngredientGroups.values()) {
            final GuiIngredient<?> clicked = guiIngredientGroup.getHoveredIngredient(this.posX, this.posY, mouseX, mouseY);
            if (clicked != null) {
                return clicked;
            }
        }
        return null;
    }
    
    public boolean handleClick(final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
        return this.recipeWrapper.handleClick(minecraft, mouseX - this.posX, mouseY - this.posY, mouseButton);
    }
    
    @Override
    public GuiItemStackGroup getItemStacks() {
        return this.guiItemStackGroup;
    }
    
    @Override
    public IGuiFluidStackGroup getFluidStacks() {
        return this.guiFluidStackGroup;
    }
    
    @Override
    public <T> IGuiIngredientGroup<T> getIngredientsGroup(final IIngredientType<T> ingredientType) {
        GuiIngredientGroup<T> guiIngredientGroup = this.guiIngredientGroups.get(ingredientType);
        if (guiIngredientGroup == null) {
            IFocus<T> focus = null;
            if (this.focus != null) {
                final Object focusValue = this.focus.getValue();
                if (ingredientType.getIngredientClass().isInstance(focusValue)) {
                    focus = (IFocus<T>)this.focus;
                }
            }
            guiIngredientGroup = new GuiIngredientGroup<T>(ingredientType, focus, this.ingredientCycleOffset);
            this.guiIngredientGroups.put(ingredientType, guiIngredientGroup);
        }
        return guiIngredientGroup;
    }
    
    @Deprecated
    @Override
    public <T> IGuiIngredientGroup<T> getIngredientsGroup(final Class<T> ingredientClass) {
        final IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType((Class<? extends T>)ingredientClass);
        return this.getIngredientsGroup(ingredientType);
    }
    
    @Override
    public void setRecipeTransferButton(final int posX, final int posY) {
        if (this.recipeTransferButton != null) {
            this.recipeTransferButton.field_146128_h = posX + this.posX;
            this.recipeTransferButton.field_146129_i = posY + this.posY;
        }
    }
    
    @Override
    public void setShapeless() {
        this.shapelessIcon = new ShapelessIcon();
    }
    
    @Nullable
    @Override
    public IFocus<?> getFocus() {
        return this.focus;
    }
    
    @Nullable
    public RecipeTransferButton getRecipeTransferButton() {
        return this.recipeTransferButton;
    }
    
    @Override
    public IRecipeCategory getRecipeCategory() {
        return this.recipeCategory;
    }
    
    public int getPosX() {
        return this.posX;
    }
    
    public int getPosY() {
        return this.posY;
    }
}
