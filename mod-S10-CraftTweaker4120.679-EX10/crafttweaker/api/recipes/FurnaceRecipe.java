// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.recipes;

import crafttweaker.api.item.IItemStack;

public class FurnaceRecipe implements IFurnaceRecipe
{
    private final IItemStack input;
    private final IItemStack output;
    private final float xp;
    
    public FurnaceRecipe(final IItemStack input, final IItemStack output, final float xp) {
        this.input = input;
        this.output = output;
        this.xp = xp;
    }
    
    @Override
    public String toCommandString() {
        return String.format("furnace.addRecipe(%s, %s, %f)", this.output.toCommandString(), this.input.toCommandString(), this.xp);
    }
    
    @Override
    public IItemStack getInput() {
        return this.input;
    }
    
    @Override
    public IItemStack getOutput() {
        return this.output;
    }
    
    @Override
    public float getXp() {
        return this.xp;
    }
}
