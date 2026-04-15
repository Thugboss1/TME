// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compress;

import net.minecraft.util.Tuple;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class AdvancedCompressionHandler extends CompressionHandler
{
    @Override
    public ItemStack compressInventory(final ItemStack[] inv, final World world) {
        for (final ItemStack invStack : inv) {
            if (!invStack.func_190926_b()) {
                for (int i = 3; i >= 2; --i) {
                    final ItemStack invStackCopy = invStack.func_77946_l();
                    invStackCopy.func_190920_e(1);
                    final Tuple<ItemStack, Integer> stackTuple = CompressionRegistry.compressionMap.get(invStackCopy);
                    ItemStack stack;
                    if (stackTuple == null) {
                        StorageBlockCraftingManager.reversibleCheck = invStack;
                        stack = StorageBlockCraftingManager.getRecipe(invStack, world, i);
                        if (stack.func_190926_b()) {
                            continue;
                        }
                        CompressionRegistry.compressionMap.put(invStackCopy, (Tuple<ItemStack, Integer>)new Tuple((Object)stack, (Object)(i * i)));
                    }
                    else {
                        stack = (ItemStack)stackTuple.func_76341_a();
                        if ((int)stackTuple.func_76340_b() != i * i) {
                            return ItemStack.field_190927_a;
                        }
                    }
                    if (!stack.func_190926_b()) {
                        final int needed = (i == 2) ? 4 : 9;
                        final int remaining = this.iterateThroughInventory(invStack, CompressionRegistry.getItemThreshold(invStack, needed), inv, needed, true);
                        if (remaining <= 0) {
                            return stack;
                        }
                    }
                }
            }
        }
        return ItemStack.field_190927_a;
    }
}
