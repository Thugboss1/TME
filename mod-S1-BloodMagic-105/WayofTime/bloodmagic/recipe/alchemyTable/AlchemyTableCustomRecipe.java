// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.recipe.alchemyTable;

import WayofTime.bloodmagic.iface.ICustomAlchemyConsumable;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;

public class AlchemyTableCustomRecipe extends AlchemyTableRecipe
{
    public AlchemyTableCustomRecipe(final Block result, final int lpDrained, final int ticksRequired, final int tierRequired, final Object... recipe) {
        this(new ItemStack(result), lpDrained, ticksRequired, tierRequired, recipe);
    }
    
    public AlchemyTableCustomRecipe(final Item result, final int lpDrained, final int ticksRequired, final int tierRequired, final Object... recipe) {
        this(new ItemStack(result), lpDrained, ticksRequired, tierRequired, recipe);
    }
    
    public AlchemyTableCustomRecipe(final ItemStack result, final int lpDrained, final int ticksRequired, final int tierRequired, final Object... recipe) {
        super(result, lpDrained, ticksRequired, tierRequired, recipe);
    }
    
    @Override
    protected ItemStack getContainerItem(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack copyStack = stack.func_77946_l();
        if (copyStack.func_77973_b() instanceof ICustomAlchemyConsumable) {
            return ((ICustomAlchemyConsumable)copyStack.func_77973_b()).drainUseOnAlchemyCraft(copyStack);
        }
        if (copyStack.func_77973_b().hasContainerItem(stack)) {
            return copyStack.func_77973_b().getContainerItem(copyStack);
        }
        copyStack.func_190918_g(1);
        if (copyStack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        return copyStack;
    }
}
