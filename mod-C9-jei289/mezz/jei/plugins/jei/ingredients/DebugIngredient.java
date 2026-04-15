// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.jei.ingredients;

import mezz.jei.api.recipe.IIngredientType;

public class DebugIngredient
{
    public static final IIngredientType<DebugIngredient> TYPE;
    private final int number;
    
    public DebugIngredient(final int number) {
        this.number = number;
    }
    
    public int getNumber() {
        return this.number;
    }
    
    public DebugIngredient copy() {
        return new DebugIngredient(this.number);
    }
    
    static {
        TYPE = (() -> DebugIngredient.class);
    }
}
