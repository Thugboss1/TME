// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.inventory;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.inventory.SlotCheckValid;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import com.brandon3055.brandonscore.blocks.TileBCBase;
import net.minecraft.entity.player.InventoryPlayer;
import com.brandon3055.draconicevolution.blocks.tileentity.TileGrinder;
import com.brandon3055.brandonscore.inventory.ContainerBCBase;

public class ContainerGrinder extends ContainerBCBase<TileGrinder>
{
    public ContainerGrinder(final InventoryPlayer invPlayer, final TileGrinder tile) {
        super(invPlayer.field_70458_d, (TileBCBase)tile);
        for (int x = 0; x < 9; ++x) {
            this.func_75146_a(new Slot((IInventory)invPlayer, x, 8 + 18 * x, 138));
        }
        for (int y = 0; y < 3; ++y) {
            for (int x2 = 0; x2 < 9; ++x2) {
                this.func_75146_a(new Slot((IInventory)invPlayer, x2 + y * 9 + 9, 8 + 18 * x2, 80 + y * 18));
            }
        }
        this.func_75146_a((Slot)new SlotCheckValid((IInventory)tile, 0, 97, 36));
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return ((TileGrinder)this.tile).func_70300_a(player);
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
            else if (!((TileGrinder)this.tile).func_94041_b(0, stack) || !this.func_75135_a(stack, 36, 36 + ((TileGrinder)this.tile).func_70302_i_(), false)) {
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
