// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compress;

import java.util.Iterator;
import java.util.Set;
import java.util.HashSet;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public abstract class CompressionHandler
{
    public abstract ItemStack compressInventory(final ItemStack[] p0, final World p1);
    
    public int iterateThroughInventory(final ItemStack required, int kept, final ItemStack[] inv, int needed, final boolean doDrain) {
        final int oldNeeded = needed;
        int i = -1;
        final Set<Integer> consumeSet = new HashSet<Integer>();
        for (final ItemStack invStack : inv) {
            ++i;
            Label_0308: {
                if (!invStack.func_190926_b()) {
                    if (invStack.func_77969_a(required)) {
                        if (invStack.func_77978_p() == null) {
                            if (required.func_77978_p() != null) {
                                break Label_0308;
                            }
                        }
                        else if (!invStack.func_77978_p().equals((Object)required.func_77978_p())) {
                            break Label_0308;
                        }
                        final int stackSize = invStack.func_190916_E();
                        int used = 0;
                        if (kept > 0) {
                            final int remainingFromStack = Math.max(stackSize - kept, 0);
                            used += stackSize - remainingFromStack;
                        }
                        kept -= used;
                        if (kept <= 0 && needed > 0) {
                            final int remainingFromStack = Math.max(stackSize - used - needed, 0);
                            needed -= stackSize - used - remainingFromStack;
                            if (needed != 0 && needed < oldNeeded) {
                                consumeSet.add(i);
                            }
                            if (doDrain && (needed >= oldNeeded || needed == 0)) {
                                invStack.func_190920_e(remainingFromStack + used);
                                for (final Integer j : consumeSet) {
                                    inv[j].func_190920_e(0);
                                    inv[j] = ItemStack.field_190927_a;
                                }
                                consumeSet.clear();
                                if (invStack.func_190926_b()) {
                                    inv[i] = ItemStack.field_190927_a;
                                }
                            }
                        }
                        if (needed <= 0) {
                            return 0;
                        }
                    }
                }
            }
        }
        return needed;
    }
}
