// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.recipe;

import net.minecraft.item.ItemStack;

public class RecipeRuneAltar extends RecipePetals
{
    private final int mana;
    
    public RecipeRuneAltar(final ItemStack output, final int mana, final Object... inputs) {
        super(output, inputs);
        this.mana = mana;
    }
    
    public int getManaUsage() {
        return this.mana;
    }
}
