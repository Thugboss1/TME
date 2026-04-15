// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.container.slot;

import net.minecraft.item.ItemStack;
import java.util.function.Predicate;
import vazkii.arl.recipe.RecipeHandler;
import net.minecraft.inventory.IInventory;

public class SlotIngredient extends SlotFiltered
{
    public SlotIngredient(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition, final Object obj) {
        super(inventoryIn, index, xPosition, yPosition, (Predicate<ItemStack>)RecipeHandler.asIngredient(obj));
    }
}
