// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import java.util.Iterator;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import noppes.npcs.roles.RoleFollower;
import net.minecraft.inventory.Slot;

class SlotNpcMercenaryCurrency extends Slot
{
    RoleFollower role;
    
    public SlotNpcMercenaryCurrency(final RoleFollower role, final IInventory inv, final int i, final int j, final int k) {
        super(inv, i, j, k);
        this.role = role;
    }
    
    public int func_75219_a() {
        return 64;
    }
    
    public boolean func_75214_a(final ItemStack itemstack) {
        final Item item = itemstack.func_77973_b();
        for (final ItemStack is : this.role.inventory.items) {
            if (item == is.func_77973_b()) {
                if (itemstack.func_77981_g() && itemstack.func_77952_i() != is.func_77952_i()) {
                    continue;
                }
                return true;
            }
        }
        return false;
    }
}
