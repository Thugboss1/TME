// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.inventory;

import javax.annotation.Nonnull;
import com.jaquadro.minecraft.storagedrawers.item.ItemUpgrade;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.jaquadro.minecraft.storagedrawers.client.renderer.StorageRenderItem;
import net.minecraft.inventory.Slot;
import java.util.List;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;

public class ContainerDrawers extends Container
{
    private static final int InventoryX = 8;
    private static final int InventoryY = 117;
    private static final int HotbarY = 175;
    private static final int UpgradeX = 26;
    private static final int UpgradeY = 86;
    private IInventory upgradeInventory;
    private List<Slot> storageSlots;
    private List<Slot> upgradeSlots;
    private List<Slot> playerSlots;
    private List<Slot> hotbarSlots;
    @SideOnly(Side.CLIENT)
    public StorageRenderItem activeRenderItem;
    private boolean isRemote;
    
    public ContainerDrawers(final InventoryPlayer playerInventory, final TileEntityDrawers tileEntity) {
        this.upgradeInventory = (IInventory)new InventoryUpgrade(tileEntity);
        this.storageSlots = new ArrayList<Slot>();
        for (int i = 0; i < tileEntity.getDrawerCount(); ++i) {
            this.storageSlots.add(this.func_75146_a((Slot)new SlotDrawer(this, tileEntity.getGroup(), i, this.getStorageSlotX(i), this.getStorageSlotY(i))));
        }
        this.upgradeSlots = new ArrayList<Slot>();
        for (int i = 0; i < 7; ++i) {
            this.upgradeSlots.add(this.func_75146_a((Slot)new SlotUpgrade(this.upgradeInventory, i, 26 + i * 18, 86)));
        }
        this.playerSlots = new ArrayList<Slot>();
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.playerSlots.add(this.func_75146_a(new Slot((IInventory)playerInventory, j + i * 9 + 9, 8 + j * 18, 117 + i * 18)));
            }
        }
        this.hotbarSlots = new ArrayList<Slot>();
        for (int i = 0; i < 9; ++i) {
            this.hotbarSlots.add(this.func_75146_a(new Slot((IInventory)playerInventory, i, 8 + i * 18, 175)));
        }
        this.isRemote = tileEntity.func_145831_w().field_72995_K;
    }
    
    public void setLastAccessedItem(final ItemStack stack) {
        if (this.isRemote && this.activeRenderItem != null) {
            this.activeRenderItem.overrideStack = stack;
        }
    }
    
    protected int getStorageSlotX(final int slot) {
        return 0;
    }
    
    protected int getStorageSlotY(final int slot) {
        return 0;
    }
    
    public List<Slot> getStorageSlots() {
        return this.storageSlots;
    }
    
    public List<Slot> getUpgradeSlots() {
        return this.upgradeSlots;
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return this.upgradeInventory.func_70300_a(player);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotIndex) {
        ItemStack itemStack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(slotIndex);
        final int storageStart = this.storageSlots.get(0).field_75222_d;
        final int storageEnd = this.storageSlots.get(this.storageSlots.size() - 1).field_75222_d + 1;
        final int upgradeStart = this.upgradeSlots.get(0).field_75222_d;
        final int upgradeEnd = this.upgradeSlots.get(this.upgradeSlots.size() - 1).field_75222_d + 1;
        final int inventoryStart = this.playerSlots.get(0).field_75222_d;
        final int hotbarStart = this.hotbarSlots.get(0).field_75222_d;
        final int hotbarEnd = this.hotbarSlots.get(this.hotbarSlots.size() - 1).field_75222_d + 1;
        if (slot != null && slot.func_75216_d()) {
            final ItemStack slotStack = slot.func_75211_c();
            itemStack = slotStack.func_77946_l();
            if (slotIndex >= upgradeStart && slotIndex < upgradeEnd) {
                if (!this.func_75135_a(slotStack, inventoryStart, hotbarEnd, true)) {
                    return ItemStack.field_190927_a;
                }
                slot.func_75220_a(slotStack, itemStack);
            }
            else if (slotIndex >= inventoryStart && slotIndex < hotbarEnd && !slotStack.func_190926_b()) {
                if (slotStack.func_77973_b() instanceof ItemUpgrade) {
                    final ItemStack slotStack2 = slotStack.func_77946_l();
                    slotStack2.func_190920_e(1);
                    if (this.func_75135_a(slotStack2, upgradeStart, upgradeEnd, false)) {
                        slotStack.func_190918_g(1);
                        if (slotStack.func_190916_E() == 0) {
                            slot.func_75215_d(ItemStack.field_190927_a);
                        }
                        else {
                            slot.func_75218_e();
                        }
                        slot.func_190901_a(player, slotStack);
                        return ItemStack.field_190927_a;
                    }
                    if (slotIndex >= inventoryStart && slotIndex < hotbarStart) {
                        if (!this.func_75135_a(slotStack, hotbarStart, hotbarEnd, false)) {
                            return ItemStack.field_190927_a;
                        }
                    }
                    else if (slotIndex >= hotbarStart && slotIndex < hotbarEnd && !this.func_75135_a(slotStack, inventoryStart, hotbarStart, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (slotIndex >= inventoryStart && slotIndex < hotbarStart) {
                    if (!this.func_75135_a(slotStack, hotbarStart, hotbarEnd, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (slotIndex >= hotbarStart && slotIndex < hotbarEnd && !this.func_75135_a(slotStack, inventoryStart, hotbarStart, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(slotStack, inventoryStart, hotbarEnd, false)) {
                return ItemStack.field_190927_a;
            }
            final int slotStackSize = slotStack.func_190916_E();
            if (slotStackSize == 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            if (slotStackSize == itemStack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slot.func_190901_a(player, slotStack);
        }
        return itemStack;
    }
}
