// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.anvil;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.IGuiIngredient;
import java.util.Map;

public class AnvilRecipeDisplayData
{
    @Nullable
    private Map<Integer, ? extends IGuiIngredient<ItemStack>> currentIngredients;
    @Nullable
    private ItemStack lastLeftStack;
    @Nullable
    private ItemStack lastRightStack;
    private int lastCost;
    
    public AnvilRecipeDisplayData() {
        this.currentIngredients = null;
    }
    
    @Nullable
    public Map<Integer, ? extends IGuiIngredient<ItemStack>> getCurrentIngredients() {
        return this.currentIngredients;
    }
    
    public void setCurrentIngredients(final Map<Integer, ? extends IGuiIngredient<ItemStack>> currentIngredients) {
        this.currentIngredients = currentIngredients;
    }
    
    @Nullable
    public ItemStack getLastLeftStack() {
        return this.lastLeftStack;
    }
    
    @Nullable
    public ItemStack getLastRightStack() {
        return this.lastRightStack;
    }
    
    public int getLastCost() {
        return this.lastCost;
    }
    
    public void setLast(final ItemStack leftStack, final ItemStack rightStack, final int lastCost) {
        this.lastLeftStack = leftStack;
        this.lastRightStack = rightStack;
        this.lastCost = lastCost;
    }
}
