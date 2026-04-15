// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.inventory;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import com.brandon3055.brandonscore.blocks.TileBCBase;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.blocks.tileentity.TileFusionCraftingCore;
import com.brandon3055.brandonscore.inventory.ContainerBCBase;

public class ContainerFusionCraftingCore extends ContainerBCBase<TileFusionCraftingCore>
{
    public ContainerFusionCraftingCore(final EntityPlayer player, final TileFusionCraftingCore tile) {
        super(player, (TileBCBase)tile);
        this.addPlayerSlots(10, 116);
        this.func_75146_a(new Slot((IInventory)tile, 0, 82, 26));
        this.func_75146_a((Slot)new OutputSlot((IInventory)tile, 1, 82, 70));
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return ((TileFusionCraftingCore)this.tile).func_70300_a(player);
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
            else if (!((TileFusionCraftingCore)this.tile).func_94041_b(0, stack) || !this.func_75135_a(stack, 36, 36 + ((TileFusionCraftingCore)this.tile).func_70302_i_(), false)) {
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
    
    public class OutputSlot extends Slot
    {
        public OutputSlot(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition) {
            super(inventoryIn, index, xPosition, yPosition);
        }
        
        public boolean func_75214_a(@Nullable final ItemStack stack) {
            return false;
        }
    }
}
