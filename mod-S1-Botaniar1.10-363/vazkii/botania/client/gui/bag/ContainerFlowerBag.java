// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.bag;

import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.client.gui.SlotLocked;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;

public class ContainerFlowerBag extends Container
{
    private final InventoryFlowerBag flowerBagInv;
    
    public ContainerFlowerBag(final InventoryPlayer playerInv, final InventoryFlowerBag flowerBagInv) {
        this.flowerBagInv = flowerBagInv;
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 8; ++j) {
                final int k = j + i * 8;
                this.func_75146_a((Slot)new SlotItemHandler((IItemHandler)flowerBagInv, k, 17 + j * 18, 26 + i * 18));
            }
        }
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)playerInv, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            if (playerInv.func_70301_a(i) == flowerBagInv.bag) {
                this.func_75146_a((Slot)new SlotLocked((IInventory)playerInv, i, 8 + i * 18, 142));
            }
            else {
                this.func_75146_a(new Slot((IInventory)playerInv, i, 8 + i * 18, 142));
            }
        }
    }
    
    public boolean func_75145_c(@Nonnull final EntityPlayer player) {
        return player.func_184614_ca() == this.flowerBagInv.bag || player.func_184592_cb() == this.flowerBagInv.bag;
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotIndex) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(slotIndex);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (slotIndex < 16) {
                if (!this.func_75135_a(itemstack2, 16, 52, true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else {
                final int i = itemstack.func_77952_i();
                if (i < 16) {
                    final Slot slot2 = this.field_75151_b.get(i);
                    if (slot2.func_75214_a(itemstack) && !this.func_75135_a(itemstack2, i, i + 1, true)) {
                        return ItemStack.field_190927_a;
                    }
                }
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
