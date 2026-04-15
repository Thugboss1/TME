// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.ingredients;

import mezz.jei.util.Translator;
import net.minecraft.client.gui.FontRenderer;
import mezz.jei.util.Log;
import mezz.jei.gui.TooltipRenderer;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.item.ItemStack;
import mezz.jei.startup.ForgeModIdHelper;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import java.awt.Color;
import mezz.jei.util.ErrorUtil;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import mezz.jei.ingredients.IngredientFilter;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.Internal;
import java.util.Collection;
import java.util.Collections;
import mezz.jei.api.recipe.IFocus;
import java.util.ArrayList;
import mezz.jei.api.gui.IDrawable;
import javax.annotation.Nullable;
import mezz.jei.api.gui.ITooltipCallback;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.IIngredientRenderer;
import java.util.List;
import java.awt.Rectangle;
import mezz.jei.api.gui.IGuiIngredient;
import net.minecraft.client.gui.Gui;

public class GuiIngredient<T> extends Gui implements IGuiIngredient<T>
{
    private static final String oreDictionaryIngredient;
    private final int slotIndex;
    private final boolean input;
    private final Rectangle rect;
    private final int xPadding;
    private final int yPadding;
    private final CycleTimer cycleTimer;
    private final List<T> displayIngredients;
    private final List<T> allIngredients;
    private final IIngredientRenderer<T> ingredientRenderer;
    private final IIngredientHelper<T> ingredientHelper;
    @Nullable
    private ITooltipCallback<T> tooltipCallback;
    @Nullable
    private IDrawable background;
    private boolean enabled;
    
    public GuiIngredient(final int slotIndex, final boolean input, final IIngredientRenderer<T> ingredientRenderer, final IIngredientHelper<T> ingredientHelper, final Rectangle rect, final int xPadding, final int yPadding, final int cycleOffset) {
        this.displayIngredients = new ArrayList<T>();
        this.allIngredients = new ArrayList<T>();
        this.ingredientRenderer = ingredientRenderer;
        this.ingredientHelper = ingredientHelper;
        this.slotIndex = slotIndex;
        this.input = input;
        this.rect = rect;
        this.xPadding = xPadding;
        this.yPadding = yPadding;
        this.cycleTimer = new CycleTimer(cycleOffset);
    }
    
    public Rectangle getRect() {
        return this.rect;
    }
    
    public boolean isMouseOver(final int xOffset, final int yOffset, final int mouseX, final int mouseY) {
        return this.enabled && mouseX >= xOffset + this.rect.x && mouseY >= yOffset + this.rect.y && mouseX < xOffset + this.rect.x + this.rect.width && mouseY < yOffset + this.rect.y + this.rect.height;
    }
    
    @Nullable
    public T getDisplayedIngredient() {
        return this.cycleTimer.getCycledItem(this.displayIngredients);
    }
    
    public List<T> getAllIngredients() {
        return this.allIngredients;
    }
    
    public void set(@Nullable final List<T> ingredients, @Nullable final IFocus<T> focus) {
        this.displayIngredients.clear();
        this.allIngredients.clear();
        List<T> displayIngredients;
        if (ingredients == null) {
            displayIngredients = Collections.emptyList();
        }
        else {
            displayIngredients = this.ingredientHelper.expandSubtypes(ingredients);
        }
        final T match = this.getMatch(displayIngredients, focus);
        if (match != null) {
            this.displayIngredients.add(match);
        }
        else {
            displayIngredients = this.filterOutHidden(displayIngredients);
            this.displayIngredients.addAll((Collection<? extends T>)displayIngredients);
        }
        if (ingredients != null) {
            this.allIngredients.addAll((Collection<? extends T>)ingredients);
        }
        this.enabled = !this.displayIngredients.isEmpty();
    }
    
    private List<T> filterOutHidden(final List<T> ingredients) {
        if (ingredients.isEmpty()) {
            return ingredients;
        }
        final IngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IngredientFilter ingredientFilter = Internal.getIngredientFilter();
        final List<T> visible = new ArrayList<T>();
        for (final T ingredient : ingredients) {
            if (ingredient == null || ingredientRegistry.isIngredientVisible(ingredient, ingredientFilter)) {
                visible.add(ingredient);
            }
            if (visible.size() > 100) {
                return visible;
            }
        }
        if (visible.size() > 0) {
            return visible;
        }
        return ingredients;
    }
    
    public void setBackground(final IDrawable background) {
        this.background = background;
    }
    
    @Nullable
    private T getMatch(final Collection<T> ingredients, @Nullable final IFocus<T> focus) {
        if (focus != null && this.isMode(focus.getMode())) {
            final T focusValue = focus.getValue();
            return this.ingredientHelper.getMatch(ingredients, focusValue);
        }
        return null;
    }
    
    public void setTooltipCallback(@Nullable final ITooltipCallback<T> tooltipCallback) {
        this.tooltipCallback = tooltipCallback;
    }
    
    public void draw(final Minecraft minecraft, final int xOffset, final int yOffset) {
        this.cycleTimer.onDraw();
        if (this.background != null) {
            this.background.draw(minecraft, xOffset + this.rect.x, yOffset + this.rect.y);
        }
        final T value = this.getDisplayedIngredient();
        try {
            this.ingredientRenderer.render(minecraft, xOffset + this.rect.x + this.xPadding, yOffset + this.rect.y + this.yPadding, value);
        }
        catch (final RuntimeException | LinkageError e) {
            if (value != null) {
                throw ErrorUtil.createRenderIngredientException(e, value);
            }
            throw e;
        }
    }
    
    public void drawHighlight(final Minecraft minecraft, final Color color, final int xOffset, final int yOffset) {
        final int x = this.rect.x + xOffset + this.xPadding;
        final int y = this.rect.y + yOffset + this.yPadding;
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        func_73734_a(x, y, x + this.rect.width - this.xPadding * 2, y + this.rect.height - this.yPadding * 2, color.getRGB());
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public void drawOverlays(final Minecraft minecraft, final int xOffset, final int yOffset, final int mouseX, final int mouseY) {
        final T value = this.getDisplayedIngredient();
        if (value != null) {
            this.drawTooltip(minecraft, xOffset, yOffset, mouseX, mouseY, value);
        }
    }
    
    private void drawTooltip(final Minecraft minecraft, final int xOffset, final int yOffset, final int mouseX, final int mouseY, final T value) {
        try {
            GlStateManager.func_179097_i();
            RenderHelper.func_74518_a();
            func_73734_a(xOffset + this.rect.x + this.xPadding, yOffset + this.rect.y + this.yPadding, xOffset + this.rect.x + this.rect.width - this.xPadding, yOffset + this.rect.y + this.rect.height - this.yPadding, Integer.MAX_VALUE);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            final ITooltipFlag.TooltipFlags tooltipFlag = minecraft.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL;
            List<String> tooltip = this.ingredientRenderer.getTooltip(minecraft, value, (ITooltipFlag)tooltipFlag);
            tooltip = ForgeModIdHelper.getInstance().addModNameToIngredientTooltip(tooltip, value, this.ingredientHelper);
            if (this.tooltipCallback != null) {
                this.tooltipCallback.onTooltip(this.slotIndex, this.input, value, tooltip);
            }
            final FontRenderer fontRenderer = this.ingredientRenderer.getFontRenderer(minecraft, value);
            if (value instanceof ItemStack) {
                final Collection<ItemStack> itemStacks = (Collection<ItemStack>)this.allIngredients;
                final String oreDictEquivalent = Internal.getStackHelper().getOreDictEquivalent(itemStacks);
                if (oreDictEquivalent != null) {
                    final String acceptsAny = String.format(GuiIngredient.oreDictionaryIngredient, oreDictEquivalent);
                    tooltip.add(TextFormatting.GRAY + acceptsAny);
                }
                TooltipRenderer.drawHoveringText((ItemStack)value, minecraft, tooltip, xOffset + mouseX, yOffset + mouseY, fontRenderer);
            }
            else {
                TooltipRenderer.drawHoveringText(minecraft, tooltip, xOffset + mouseX, yOffset + mouseY, fontRenderer);
            }
            GlStateManager.func_179126_j();
        }
        catch (final RuntimeException e) {
            Log.get().error("Exception when rendering tooltip on {}.", (Object)value, (Object)e);
        }
    }
    
    public boolean isInput() {
        return this.input;
    }
    
    public boolean isMode(final IFocus.Mode mode) {
        return (this.input && mode == IFocus.Mode.INPUT) || (!this.input && mode == IFocus.Mode.OUTPUT);
    }
    
    static {
        oreDictionaryIngredient = Translator.translateToLocal("jei.tooltip.recipe.ore.dict");
    }
}
