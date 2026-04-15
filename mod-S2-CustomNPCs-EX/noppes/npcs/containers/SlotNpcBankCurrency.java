// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import noppes.npcs.NoppesUtilServer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;

public class SlotNpcBankCurrency extends Slot
{
    public ItemStack item;
    
    public SlotNpcBankCurrency(final ContainerNPCBankInterface containerplayer, final IInventory iinventory, final int i, final int j, final int k) {
        super(iinventory, i, j, k);
        this.item = ItemStack.field_190927_a;
    }
    
    public int func_75219_a() {
        return 64;
    }
    
    public boolean func_75214_a(final ItemStack itemstack) {
        return !NoppesUtilServer.IsItemStackNull(itemstack) && (this.item.func_77973_b() == itemstack.func_77973_b() && (!this.item.func_77981_g() || this.item.func_77952_i() == itemstack.func_77952_i()));
    }
}
