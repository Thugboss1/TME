// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.recipe;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.crafting.IngredientNBT;

public class IngredientNBTCapabilities extends IngredientNBT
{
    public static final IngredientNBTCapabilities EMPTY;
    protected ItemStack stack;
    
    public IngredientNBTCapabilities(final ItemStack s) {
        super(s);
        this.stack = s;
    }
    
    public boolean apply(@Nullable final ItemStack input) {
        return super.apply(input) && this.stack.areCapsCompatible(input);
    }
    
    public ItemStack[] func_193365_a() {
        return new ItemStack[] { this.stack };
    }
    
    static {
        EMPTY = new IngredientNBTCapabilities(ItemStack.field_190927_a);
    }
}
