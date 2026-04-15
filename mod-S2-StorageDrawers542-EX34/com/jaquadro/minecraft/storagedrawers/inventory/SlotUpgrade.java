// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.inventory;

import com.jaquadro.minecraft.storagedrawers.item.EnumUpgradeStorage;
import com.jaquadro.minecraft.storagedrawers.core.ModItems;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotUpgrade extends Slot
{
    public SlotUpgrade(final IInventory inventory, final int index, final int x, final int y) {
        super(inventory, index, x, y);
    }
    
    public boolean func_75214_a(@Nonnull final ItemStack stack) {
        return !stack.func_190926_b() && this.field_75224_c instanceof InventoryUpgrade && ((InventoryUpgrade)this.field_75224_c).canAddUpgrade(stack);
    }
    
    public boolean func_82869_a(final EntityPlayer player) {
        if (this.field_75224_c instanceof InventoryUpgrade) {
            final ItemStack stack = this.func_75211_c();
            if (stack.func_77973_b() == ModItems.upgradeStorage) {
                final EnumUpgradeStorage upgrade = EnumUpgradeStorage.byMetadata(stack.func_77960_j());
                return ((InventoryUpgrade)this.field_75224_c).canRemoveStorageUpgrade(this.getSlotIndex());
            }
            if (player != null && stack.func_77973_b() == ModItems.upgradeCreative && !player.field_71075_bZ.field_75098_d) {
                return false;
            }
        }
        return true;
    }
    
    public boolean canTakeStack() {
        return this.func_82869_a(null);
    }
}
