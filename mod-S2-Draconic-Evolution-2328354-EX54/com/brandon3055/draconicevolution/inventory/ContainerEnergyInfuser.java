// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.inventory;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import com.brandon3055.brandonscore.inventory.SlotCheckValid;
import com.brandon3055.brandonscore.blocks.TileBCBase;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyInfuser;
import com.brandon3055.brandonscore.inventory.ContainerBCBase;

public class ContainerEnergyInfuser extends ContainerBCBase<TileEnergyInfuser>
{
    public ContainerEnergyInfuser(final EntityPlayer player, final TileEnergyInfuser tile) {
        super(player, (TileBCBase)tile);
        this.addPlayerSlots(8, 58);
        this.func_75146_a((Slot)new SlotCheckValid((IInventory)tile, 0, 80, 22));
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return ((TileEnergyInfuser)this.tile).func_70300_a(playerIn);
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
            else if (!this.func_75135_a(stack, 36, 36 + ((TileEnergyInfuser)this.tile).func_70302_i_(), false)) {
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
