// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.roles.RoleFollower;
import net.minecraft.inventory.Container;

public class ContainerNPCFollowerSetup extends Container
{
    private RoleFollower role;
    
    public ContainerNPCFollowerSetup(final EntityNPCInterface npc, final EntityPlayer player) {
        this.role = (RoleFollower)npc.roleInterface;
        for (int i1 = 0; i1 < 3; ++i1) {
            this.func_75146_a(new Slot((IInventory)this.role.inventory, i1, 44, 39 + i1 * 25));
        }
        for (int i1 = 0; i1 < 3; ++i1) {
            for (int l1 = 0; l1 < 9; ++l1) {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, l1 + i1 * 9 + 9, 8 + l1 * 18, 113 + i1 * 18));
            }
        }
        for (int j1 = 0; j1 < 9; ++j1) {
            this.func_75146_a(new Slot((IInventory)player.field_71071_by, j1, 8 + j1 * 18, 171));
        }
    }
    
    public ItemStack func_82846_b(final EntityPlayer par1EntityPlayer, final int i) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(i);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (i >= 0 && i < 3) {
                if (!this.func_75135_a(itemstack2, 3, 38, true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (i >= 3 && i < 30) {
                if (!this.func_75135_a(itemstack2, 30, 38, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (i >= 30 && i < 38) {
                if (!this.func_75135_a(itemstack2, 3, 29, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack2, 3, 38, false)) {
                return ItemStack.field_190927_a;
            }
            if (itemstack2.func_190916_E() == 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            if (itemstack2.func_190916_E() == itemstack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slot.func_190901_a(par1EntityPlayer, itemstack2);
        }
        return itemstack;
    }
    
    public boolean func_75145_c(final EntityPlayer entityplayer) {
        return true;
    }
}
