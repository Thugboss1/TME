// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.crafting;

import thaumcraft.api.ThaumcraftInvHelper;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

public class IngredientNBTTC extends Ingredient
{
    private final ItemStack stack;
    
    public IngredientNBTTC(final ItemStack stack) {
        super(new ItemStack[] { stack });
        this.stack = stack;
    }
    
    public boolean apply(@Nullable final ItemStack input) {
        return input != null && this.stack.func_77973_b() == input.func_77973_b() && this.stack.func_77952_i() == input.func_77952_i() && ThaumcraftInvHelper.areItemStackTagsEqualRelaxed(this.stack, input);
    }
    
    public boolean isSimple() {
        return false;
    }
}
