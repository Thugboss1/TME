// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.inventory;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import com.brandon3055.brandonscore.inventory.SlotCheckValid;
import com.brandon3055.brandonscore.blocks.TileBCBase;
import net.minecraft.entity.player.InventoryPlayer;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDissEnchanter;
import com.brandon3055.brandonscore.inventory.ContainerBCBase;

public class ContainerDissEnchanter extends ContainerBCBase<TileDissEnchanter>
{
    public ContainerDissEnchanter(final InventoryPlayer invPlayer, final TileDissEnchanter tile) {
        super(invPlayer.field_70458_d, (TileBCBase)tile);
        this.addPlayerSlots(8, 60);
        this.func_75146_a((Slot)new SlotCheckValid((IInventory)tile, 0, 27, 23));
        this.func_75146_a((Slot)new SlotCheckValid((IInventory)tile, 1, 76, 23));
        this.func_75146_a((Slot)new SlotCheckValid((IInventory)tile, 2, 134, 23));
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return ((TileDissEnchanter)this.tile).func_70300_a(player);
    }
    
    public ItemStack func_82846_b(final EntityPlayer player, final int i) {
        final Slot slot = this.func_75139_a(i);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack stack = slot.func_75211_c();
            final ItemStack result = stack.func_77946_l();
            if (i >= 36) {
                if (!this.func_75135_a(stack, 0, 36, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (stack.func_77973_b() == Items.field_151122_aG) {
                if (!this.func_75135_a(stack, 36, 38, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!((TileDissEnchanter)this.tile).func_94041_b(0, stack) || !this.func_75135_a(stack, 36, 36 + ((TileDissEnchanter)this.tile).func_70302_i_(), false)) {
                return ItemStack.field_190927_a;
            }
            if (stack.func_190916_E() == 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            slot.func_190901_a(player, stack);
            return result;
        }
        return ItemStack.field_190927_a;
    }
}
