// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv;

import appeng.api.networking.security.IActionSource;
import appeng.api.config.Actionable;
import appeng.util.item.AEItemStack;
import net.minecraft.item.ItemStack;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEInventory;

public class IMEInventoryDestination implements IInventoryDestination
{
    private final IMEInventory<IAEItemStack> me;
    
    public IMEInventoryDestination(final IMEInventory<IAEItemStack> o) {
        this.me = o;
    }
    
    @Override
    public boolean canInsert(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        final IAEItemStack failed = this.me.injectItems(AEItemStack.fromItemStack(stack), Actionable.SIMULATE, null);
        return failed == null || failed.getStackSize() != stack.func_190916_E();
    }
}
