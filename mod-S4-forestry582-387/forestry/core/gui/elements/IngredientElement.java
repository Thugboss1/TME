// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements;

import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class IngredientElement extends AbstractItemElement
{
    private final NonNullList<ItemStack> items;
    
    public IngredientElement(final int xPos, final int yPos, final Ingredient ingredient) {
        super(xPos, yPos);
        this.items = (NonNullList<ItemStack>)NonNullList.func_193580_a((Object)ItemStack.field_190927_a, (Object[])ingredient.func_193365_a());
    }
    
    public IngredientElement(final int xPos, final int yPos, final NonNullList<ItemStack> items) {
        super(xPos, yPos);
        this.items = items;
    }
    
    @Override
    protected ItemStack getStack() {
        if (this.items.isEmpty()) {
            return ItemStack.field_190927_a;
        }
        final int perm = (int)(System.currentTimeMillis() / 1000L % this.items.size());
        return (ItemStack)this.items.get(perm);
    }
}
