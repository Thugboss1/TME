// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.box;

import vazkii.botania.api.mana.IManaItem;
import baubles.api.IBauble;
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
import baubles.common.container.SlotBauble;
import baubles.api.BaublesApi;
import net.minecraft.entity.player.EntityPlayer;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraft.inventory.Container;

public class ContainerBaubleBox extends Container
{
    private final InventoryBaubleBox baubleBoxInv;
    public IBaublesItemHandler baubles;
    
    public ContainerBaubleBox(final EntityPlayer player, final InventoryBaubleBox boxInv) {
        final IInventory playerInv = (IInventory)player.field_71071_by;
        this.baubleBoxInv = boxInv;
        this.baubles = BaublesApi.getBaublesHandler(player);
        this.func_75146_a((Slot)new SlotBauble(player, this.baubles, 0, 8, 8));
        this.func_75146_a((Slot)new SlotBauble(player, this.baubles, 1, 8, 26));
        this.func_75146_a((Slot)new SlotBauble(player, this.baubles, 2, 8, 44));
        this.func_75146_a((Slot)new SlotBauble(player, this.baubles, 3, 8, 62));
        this.func_75146_a((Slot)new SlotBauble(player, this.baubles, 4, 27, 8));
        this.func_75146_a((Slot)new SlotBauble(player, this.baubles, 5, 27, 26));
        this.func_75146_a((Slot)new SlotBauble(player, this.baubles, 6, 27, 44));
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
        this.baubles.setEventBlock(true);
        super.func_190896_a((List)l);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotIndex) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(slotIndex);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            final int boxStart = 7;
            final int boxEnd = boxStart + 24;
            final int invEnd = boxEnd + 36;
            if (slotIndex < boxEnd) {
                if (!this.func_75135_a(itemstack2, boxEnd, invEnd, true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!itemstack2.func_190926_b() && (itemstack2.func_77973_b() instanceof IBauble || itemstack2.func_77973_b() instanceof IManaItem) && !this.func_75135_a(itemstack2, boxStart, boxEnd, false)) {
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
