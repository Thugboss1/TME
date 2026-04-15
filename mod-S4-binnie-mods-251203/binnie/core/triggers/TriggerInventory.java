// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.triggers;

import net.minecraft.inventory.IInventory;

public class TriggerInventory
{
    private static Boolean isSlotEmpty(final IInventory inventory, final int slot) {
        return !inventory.func_70301_a(slot).func_190926_b();
    }
}
