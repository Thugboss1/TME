// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.transfer;

import java.util.Collection;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class TransferResult
{
    public static final TransferResult FAILURE;
    private final NonNullList<ItemStack> remaining;
    private final boolean success;
    
    public TransferResult(final ItemStack... results) {
        this(true, results);
    }
    
    private TransferResult(final boolean success, final ItemStack... remaining) {
        this.success = success;
        Collections.addAll((Collection<? super ItemStack>)(this.remaining = (NonNullList<ItemStack>)NonNullList.func_191196_a()), remaining);
    }
    
    public boolean isSuccess() {
        return this.success;
    }
    
    public NonNullList<ItemStack> getRemaining() {
        return this.remaining;
    }
    
    static {
        FAILURE = new TransferResult(false, new ItemStack[] { ItemStack.field_190927_a });
    }
}
