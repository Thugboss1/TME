// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.recipes;

import crafttweaker.api.item.IIngredient;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.item.IItemStack;

@Deprecated
public class UnknownRecipe implements ICraftingRecipe
{
    private final IItemStack output;
    
    public UnknownRecipe(final IItemStack output) {
        this.output = output;
    }
    
    @Override
    public boolean matches(final ICraftingInventory inventory) {
        return false;
    }
    
    @Override
    public IItemStack getCraftingResult(final ICraftingInventory inventory) {
        return this.output;
    }
    
    @Override
    public boolean hasTransformers() {
        return false;
    }
    
    @Override
    public boolean hasRecipeAction() {
        return false;
    }
    
    @Override
    public boolean hasRecipeFunction() {
        return false;
    }
    
    @Override
    public void applyTransformers(final ICraftingInventory inventory, final IPlayer byPlayer) {
    }
    
    @Override
    public IIngredient[] getIngredients1D() {
        return new IIngredient[0];
    }
    
    @Override
    public IIngredient[][] getIngredients2D() {
        return new IIngredient[0][];
    }
    
    @Override
    public boolean isHidden() {
        return false;
    }
    
    @Override
    public boolean isShaped() {
        return false;
    }
    
    @Override
    public IItemStack getOutput() {
        return this.output;
    }
    
    @Override
    public String toCommandString() {
        return "// unknown recipe type for " + this.output.toCommandString();
    }
    
    @Override
    public String getName() {
        return "unknown";
    }
    
    @Override
    public String getFullResourceName() {
        return null;
    }
    
    @Override
    public String getResourceDomain() {
        return null;
    }
}
