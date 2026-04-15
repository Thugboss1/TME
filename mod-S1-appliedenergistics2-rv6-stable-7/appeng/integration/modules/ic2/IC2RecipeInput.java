// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.ic2;

import java.util.Collections;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import ic2.api.recipe.IRecipeInput;

public class IC2RecipeInput implements IRecipeInput
{
    @Nonnull
    private final ItemStack itemstack;
    private final int amount;
    
    public IC2RecipeInput(final ItemStack in, final int amount) {
        this.itemstack = in;
        this.amount = amount;
    }
    
    public boolean matches(final ItemStack itemStack) {
        return this.itemstack.func_77969_a(itemStack);
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    public List<ItemStack> getInputs() {
        return Collections.unmodifiableList((List<? extends ItemStack>)Collections.singletonList(this.itemstack));
    }
}
