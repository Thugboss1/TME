// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.controllers.data.Bank;
import net.minecraft.inventory.Container;

public class ContainerManageBanks extends Container
{
    public Bank bank;
    
    public ContainerManageBanks(final EntityPlayer player) {
        this.bank = new Bank();
        for (int i = 0; i < 6; ++i) {
            final int x = 36;
            int y = 38;
            y += i * 22;
            this.func_75146_a(new Slot((IInventory)this.bank.currencyInventory, i, x, y));
        }
        for (int i = 0; i < 6; ++i) {
            final int x = 142;
            int y = 38;
            y += i * 22;
            this.func_75146_a(new Slot((IInventory)this.bank.upgradeInventory, i, x, y));
        }
        for (int j1 = 0; j1 < 9; ++j1) {
            this.func_75146_a(new Slot((IInventory)player.field_71071_by, j1, 8 + j1 * 18, 171));
        }
    }
    
    public ItemStack func_82846_b(final EntityPlayer par1EntityPlayer, final int i) {
        return ItemStack.field_190927_a;
    }
    
    public boolean func_75145_c(final EntityPlayer entityplayer) {
        return true;
    }
    
    public void setBank(final Bank bank2) {
        for (int i = 0; i < 6; ++i) {
            this.bank.currencyInventory.func_70299_a(i, bank2.currencyInventory.func_70301_a(i));
            this.bank.upgradeInventory.func_70299_a(i, bank2.upgradeInventory.func_70301_a(i));
        }
    }
}
