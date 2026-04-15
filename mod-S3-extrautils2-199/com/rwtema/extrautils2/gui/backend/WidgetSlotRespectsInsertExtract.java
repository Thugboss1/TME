// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ISidedInventory;

public class WidgetSlotRespectsInsertExtract extends WidgetSlot
{
    public WidgetSlotRespectsInsertExtract(final ISidedInventory inv, final int slot, final int x, final int y) {
        super((IInventory)inv, slot, x, y);
    }
    
    @Override
    public boolean func_82869_a(final EntityPlayer par1EntityPlayer) {
        return StackHelper.isNonNull(this.func_75211_c()) && ((ISidedInventory)this.field_75224_c).func_180461_b(this.getSlotIndex(), this.func_75211_c(), EnumFacing.DOWN);
    }
    
    @Override
    public boolean func_75214_a(final ItemStack par1ItemStack) {
        return !this.func_75216_d() && super.func_75214_a(par1ItemStack) && ((ISidedInventory)this.field_75224_c).func_180462_a(this.getSlotIndex(), par1ItemStack, EnumFacing.DOWN);
    }
}
