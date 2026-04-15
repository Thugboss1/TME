// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.furnace;

import crafttweaker.api.item.IIngredient;

public class SetFuelPattern
{
    private final IIngredient pattern;
    private final int value;
    
    public SetFuelPattern(final IIngredient pattern, final int value) {
        this.pattern = pattern;
        this.value = value;
    }
    
    public IIngredient getPattern() {
        return this.pattern;
    }
    
    public int getValue() {
        return this.value;
    }
}
