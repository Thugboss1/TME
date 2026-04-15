// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import noppes.npcs.NoppesUtilServer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

class SlotNpcTraderItems extends Slot
{
    public SlotNpcTraderItems(final IInventory iinventory, final int i, final int j, final int k) {
        super(iinventory, i, j, k);
    }
    
    public ItemStack func_190901_a(final EntityPlayer player, final ItemStack itemstack) {
        if (NoppesUtilServer.IsItemStackNull(itemstack) || NoppesUtilServer.IsItemStackNull(this.func_75211_c())) {
            return itemstack;
        }
        if (itemstack.func_77973_b() != this.func_75211_c().func_77973_b()) {
            return itemstack;
        }
        itemstack.func_190918_g(1);
        return itemstack;
    }
    
    public int func_75219_a() {
        return 64;
    }
    
    public boolean func_75214_a(final ItemStack itemstack) {
        return false;
    }
}
