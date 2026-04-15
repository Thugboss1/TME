// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import noppes.npcs.api.NpcAPI;
import noppes.npcs.NoppesUtilServer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import noppes.npcs.roles.RoleCompanion;
import net.minecraft.inventory.Slot;

class SlotCompanionWeapon extends Slot
{
    final RoleCompanion role;
    
    public SlotCompanionWeapon(final RoleCompanion role, final IInventory iinventory, final int id, final int x, final int y) {
        super(iinventory, id, x, y);
        this.role = role;
    }
    
    public int func_75219_a() {
        return 1;
    }
    
    public boolean func_75214_a(final ItemStack itemstack) {
        return !NoppesUtilServer.IsItemStackNull(itemstack) && this.role.canWearSword(NpcAPI.Instance().getIItemStack(itemstack));
    }
}
