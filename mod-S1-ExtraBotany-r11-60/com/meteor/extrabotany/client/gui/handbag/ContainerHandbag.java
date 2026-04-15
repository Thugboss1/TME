// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.gui.handbag;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.inventory.IInventory;
import vazkii.botania.client.gui.SlotLocked;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;
import net.minecraft.inventory.Slot;
import com.meteor.extrabotany.client.gui.SlotArmor;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;

public class ContainerHandbag extends Container
{
    private final InventoryHandbag baubleBoxInv;
    
    public ContainerHandbag(final EntityPlayer player, final InventoryHandbag boxInv) {
        final IInventory playerInv = (IInventory)player.field_71071_by;
        this.baubleBoxInv = boxInv;
        this.func_75146_a((Slot)new SlotArmor(playerInv, 39, 8, 8, EntityEquipmentSlot.HEAD));
        this.func_75146_a((Slot)new SlotArmor(playerInv, 38, 8, 26, EntityEquipmentSlot.CHEST));
        this.func_75146_a((Slot)new SlotArmor(playerInv, 37, 8, 44, EntityEquipmentSlot.LEGS));
        this.func_75146_a((Slot)new SlotArmor(playerInv, 36, 8, 62, EntityEquipmentSlot.FEET));
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 6; ++j) {
                final int k = j + i * 6;
                this.func_75146_a((Slot)new SlotItemHandler((IItemHandler)this.baubleBoxInv, k, 62 + j * 18, 8 + i * 18));
            }
        }
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot(playerInv, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            if (playerInv.func_70301_a(i) == this.baubleBoxInv.box) {
                this.func_75146_a((Slot)new SlotLocked(playerInv, i, 8 + i * 18, 142));
            }
            else {
                this.func_75146_a(new Slot(playerInv, i, 8 + i * 18, 142));
            }
        }
    }
    
    public boolean func_75145_c(@Nonnull final EntityPlayer player) {
        return player.func_184614_ca() == this.baubleBoxInv.box || player.func_184592_cb() == this.baubleBoxInv.box;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190896_a(final List<ItemStack> l) {
        super.func_190896_a((List)l);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotIndex) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(slotIndex);
        if (slot != null && slot.func_75216_d() && this.func_75145_c(player)) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            final int boxStart = 4;
            final int boxEnd = boxStart + 24;
            final int invEnd = boxEnd + 36;
            if (slotIndex < boxEnd) {
                if (!this.func_75135_a(itemstack2, boxEnd, invEnd, true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!itemstack2.func_190926_b() && !this.func_75135_a(itemstack2, boxStart, boxEnd, false)) {
                return ItemStack.field_190927_a;
            }
            if (itemstack2.func_190926_b()) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            if (itemstack2.func_190916_E() == itemstack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slot.func_190901_a(player, itemstack2);
        }
        return itemstack;
    }
}
