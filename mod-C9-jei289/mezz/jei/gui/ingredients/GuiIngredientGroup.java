// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.ingredients;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import mezz.jei.api.ingredients.IIngredients;
import java.awt.Rectangle;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.Internal;
import mezz.jei.gui.Focus;
import mezz.jei.util.ErrorUtil;
import java.util.HashSet;
import java.util.HashMap;
import mezz.jei.api.gui.ITooltipCallback;
import javax.annotation.Nullable;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.recipe.IIngredientType;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientHelper;
import java.util.Set;
import java.util.Map;
import mezz.jei.api.gui.IGuiIngredientGroup;

public class GuiIngredientGroup<T> implements IGuiIngredientGroup<T>
{
    private final Map<Integer, GuiIngredient<T>> guiIngredients;
    private final Set<Integer> inputSlots;
    private final IIngredientHelper<T> ingredientHelper;
    private final IIngredientRenderer<T> ingredientRenderer;
    private final IIngredientType<T> ingredientType;
    private final int cycleOffset;
    @Nullable
    private IFocus<T> focus;
    @Nullable
    private ITooltipCallback<T> tooltipCallback;
    
    public GuiIngredientGroup(final IIngredientType<T> ingredientType, @Nullable final IFocus<T> focus, final int cycleOffset) {
        this.guiIngredients = new HashMap<Integer, GuiIngredient<T>>();
        this.inputSlots = new HashSet<Integer>();
        ErrorUtil.checkNotNull(ingredientType, "ingredientType");
        this.ingredientType = ingredientType;
        if (focus == null) {
            this.focus = null;
        }
        else {
            this.focus = Focus.check(focus);
        }
        final IngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        this.ingredientHelper = ingredientRegistry.getIngredientHelper(ingredientType);
        this.ingredientRenderer = ingredientRegistry.getIngredientRenderer(ingredientType);
        this.cycleOffset = cycleOffset;
    }
    
    @Override
    public void init(final int slotIndex, final boolean input, final int xPosition, final int yPosition) {
        this.init(slotIndex, input, this.ingredientRenderer, xPosition, yPosition, 16, 16, 0, 0);
    }
    
    @Override
    public void init(final int slotIndex, final boolean input, final IIngredientRenderer<T> ingredientRenderer, final int xPosition, final int yPosition, final int width, final int height, final int xPadding, final int yPadding) {
        final Rectangle rect = new Rectangle(xPosition, yPosition, width, height);
        final GuiIngredient<T> guiIngredient = new GuiIngredient<T>(slotIndex, input, ingredientRenderer, this.ingredientHelper, rect, xPadding, yPadding, this.cycleOffset);
        this.guiIngredients.put(slotIndex, guiIngredient);
        if (input) {
            this.inputSlots.add(slotIndex);
        }
    }
    
    @Override
    public void set(final IIngredients ingredients) {
        final List<List<T>> inputs = ingredients.getInputs(this.ingredientType);
        final List<List<T>> outputs = ingredients.getOutputs(this.ingredientType);
        int inputIndex = 0;
        int outputIndex = 0;
        final List<Integer> slots = new ArrayList<Integer>(this.guiIngredients.keySet());
        Collections.sort(slots);
        for (final Integer slot : slots) {
            if (this.inputSlots.contains(slot)) {
                if (inputIndex >= inputs.size()) {
                    continue;
                }
                final List<T> input = inputs.get(inputIndex);
                ++inputIndex;
                this.set(slot, input);
            }
            else {
                if (outputIndex >= outputs.size()) {
                    continue;
                }
                final List<T> output = outputs.get(outputIndex);
                ++outputIndex;
                this.set(slot, output);
            }
        }
    }
    
    @Override
    public void set(final int slotIndex, @Nullable final List<T> ingredients) {
        if (ingredients != null) {
            for (final T ingredient : ingredients) {
                final Class<? extends T> ingredientClass = this.ingredientType.getIngredientClass();
                if (!ingredientClass.isInstance(ingredient) && ingredient != null) {
                    Log.get().error("Received wrong type of ingredient. Expected {}, got {}", (Object)ingredientClass, (Object)ingredient.getClass(), (Object)new IllegalArgumentException());
                    return;
                }
            }
        }
        final GuiIngredient<T> guiIngredient = this.guiIngredients.get(slotIndex);
        final IFocus.Mode ingredientMode = guiIngredient.isInput() ? IFocus.Mode.INPUT : IFocus.Mode.OUTPUT;
        if (this.focus == null || this.focus.getMode() == ingredientMode) {
            guiIngredient.set(ingredients, this.focus);
        }
        else {
            guiIngredient.set(ingredients, null);
        }
    }
    
    @Override
    public void set(final int slotIndex, @Nullable final T value) {
        this.set(slotIndex, Collections.singletonList(value));
    }
    
    @Override
    public void setBackground(final int slotIndex, final IDrawable background) {
        final GuiIngredient<T> guiIngredient = this.guiIngredients.get(slotIndex);
        guiIngredient.setBackground(background);
    }
    
    @Override
    public void addTooltipCallback(final ITooltipCallback<T> tooltipCallback) {
        this.tooltipCallback = tooltipCallback;
    }
    
    @Override
    public Map<Integer, GuiIngredient<T>> getGuiIngredients() {
        return this.guiIngredients;
    }
    
    @Nullable
    public GuiIngredient<T> getHoveredIngredient(final int xOffset, final int yOffset, final int mouseX, final int mouseY) {
        for (final GuiIngredient<T> ingredient : this.guiIngredients.values()) {
            if (ingredient.isMouseOver(xOffset, yOffset, mouseX, mouseY)) {
                return ingredient;
            }
        }
        return null;
    }
    
    public void draw(final Minecraft minecraft, final int xOffset, final int yOffset, final Color highlightColor, final int mouseX, final int mouseY) {
        for (final GuiIngredient<T> ingredient : this.guiIngredients.values()) {
            ingredient.draw(minecraft, xOffset, yOffset);
            if (ingredient.isMouseOver(xOffset, yOffset, mouseX, mouseY)) {
                ingredient.setTooltipCallback(this.tooltipCallback);
                ingredient.drawHighlight(minecraft, highlightColor, xOffset, yOffset);
            }
        }
    }
    
    @Override
    public void setOverrideDisplayFocus(@Nullable final IFocus<T> focus) {
        if (focus == null) {
            this.focus = null;
        }
        else {
            this.focus = Focus.check(focus);
        }
    }
}
