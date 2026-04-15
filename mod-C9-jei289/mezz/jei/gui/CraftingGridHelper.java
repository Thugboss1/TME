// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui;

import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.IGuiItemStackGroup;
import java.util.List;
import mezz.jei.api.gui.IGuiIngredientGroup;
import mezz.jei.api.gui.ICraftingGridHelper;

public class CraftingGridHelper implements ICraftingGridHelper
{
    private final int craftInputSlot1;
    private final int craftOutputSlot;
    
    public CraftingGridHelper(final int craftInputSlot1, final int craftOutputSlot) {
        this.craftInputSlot1 = craftInputSlot1;
        this.craftOutputSlot = craftOutputSlot;
    }
    
    @Override
    public <T> void setInputs(final IGuiIngredientGroup<T> ingredientGroup, final List<List<T>> inputs) {
        int width;
        int height;
        if (inputs.size() > 4) {
            height = (width = 3);
        }
        else if (inputs.size() > 1) {
            height = (width = 2);
        }
        else {
            height = (width = 1);
        }
        this.setInputs(ingredientGroup, inputs, width, height);
    }
    
    @Override
    public <T> void setInputs(final IGuiIngredientGroup<T> ingredientGroup, final List<List<T>> inputs, final int width, final int height) {
        for (int i = 0; i < inputs.size(); ++i) {
            final List<T> recipeItem = inputs.get(i);
            final int index = this.getCraftingIndex(i, width, height);
            this.setInput(ingredientGroup, index, recipeItem);
        }
    }
    
    private <T> void setInput(final IGuiIngredientGroup<T> guiIngredients, final int inputIndex, final List<T> input) {
        guiIngredients.set(this.craftInputSlot1 + inputIndex, input);
    }
    
    @Deprecated
    @Override
    public void setInputStacks(final IGuiItemStackGroup guiItemStacks, final List<List<ItemStack>> input) {
        int width;
        int height;
        if (input.size() > 4) {
            height = (width = 3);
        }
        else if (input.size() > 1) {
            height = (width = 2);
        }
        else {
            height = (width = 1);
        }
        this.setInputStacks(guiItemStacks, input, width, height);
    }
    
    @Deprecated
    @Override
    public void setInputStacks(final IGuiItemStackGroup guiItemStacks, final List<List<ItemStack>> input, final int width, final int height) {
        for (int i = 0; i < input.size(); ++i) {
            final List<ItemStack> recipeItem = input.get(i);
            final int index = this.getCraftingIndex(i, width, height);
            this.setInput(guiItemStacks, index, recipeItem);
        }
    }
    
    private int getCraftingIndex(final int i, final int width, final int height) {
        int index;
        if (width == 1) {
            if (height == 3) {
                index = i * 3 + 1;
            }
            else if (height == 2) {
                index = i * 3 + 1;
            }
            else {
                index = 4;
            }
        }
        else if (height == 1) {
            index = i + 3;
        }
        else if (width == 2) {
            if ((index = i) > 1) {
                ++index;
                if (i > 3) {
                    ++index;
                }
            }
        }
        else if (height == 2) {
            index = i + 3;
        }
        else {
            index = i;
        }
        return index;
    }
    
    @Override
    public void setOutput(final IGuiItemStackGroup guiItemStacks, final List<ItemStack> output) {
        guiItemStacks.set(this.craftOutputSlot, output);
    }
}
