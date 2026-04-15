// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import blusunrize.immersiveengineering.common.util.inventory.IEItemStackHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumHandSide;
import blusunrize.immersiveengineering.common.items.IEItemInterfaces;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;

public class ContainerRevolver extends ContainerInternalStorageItem
{
    public static int[][][] slotPositions;
    private EntityEquipmentSlot secondHand;
    public ItemStack secondRevolver;
    private int offset;
    
    public ContainerRevolver(final InventoryPlayer iinventory, final World world, final EntityEquipmentSlot slot, final ItemStack revolver) {
        super(iinventory, world, slot, revolver);
        this.offset = 0;
    }
    
    @Override
    int addSlots() {
        if (this.equipmentSlot == EntityEquipmentSlot.MAINHAND || this.equipmentSlot == EntityEquipmentSlot.OFFHAND) {
            final int bullets0 = ((IEItemInterfaces.IBulletContainer)this.heldItem.func_77973_b()).getBulletCount(this.heldItem);
            this.secondHand = ((this.equipmentSlot == EntityEquipmentSlot.MAINHAND) ? EntityEquipmentSlot.OFFHAND : EntityEquipmentSlot.MAINHAND);
            this.secondRevolver = this.player.func_184582_a(this.secondHand);
            if (!this.secondRevolver.func_190926_b() && this.secondRevolver.func_77973_b() instanceof IEItemInterfaces.IBulletContainer) {
                final int bullets2 = ((IEItemInterfaces.IBulletContainer)this.secondRevolver.func_77973_b()).getBulletCount(this.secondRevolver);
                this.offset = (((bullets0 >= 18) ? 150 : ((bullets0 > 8) ? 136 : 74)) + ((bullets2 >= 18) ? 150 : ((bullets2 > 8) ? 136 : 74)) + 4 - 176) / 2;
            }
            else {
                this.secondRevolver = ItemStack.field_190927_a;
                this.secondHand = null;
                this.offset = (((bullets0 >= 18) ? 150 : ((bullets0 > 8) ? 136 : 74)) - 176) / 2;
            }
        }
        int total = 0;
        int off = (this.offset < 0) ? (-this.offset) : 0;
        for (int hand = 0; hand < ((this.secondHand != null) ? 2 : 1); ++hand) {
            int i = 0;
            final ItemStack held = (this.secondHand == null) ? this.heldItem : ((hand == 0 == (this.player.func_184591_cq() == EnumHandSide.RIGHT)) ? this.secondRevolver : this.heldItem);
            final IItemHandler secondRevolverInventory = (IItemHandler)this.secondRevolver.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
            final IItemHandler inv = (this.secondHand == null) ? this.inv : ((hand == 0 == (this.player.func_184591_cq() == EnumHandSide.RIGHT)) ? secondRevolverInventory : this.inv);
            final int revolverSlots = ((IEItemInterfaces.IBulletContainer)held.func_77973_b()).getBulletCount(held);
            if (inv instanceof IEItemStackHandler) {
                ((IEItemStackHandler)inv).setInventoryForUpdate((IInventory)this.inventoryPlayer);
            }
            this.func_75146_a((Slot)new IESlot.Bullet(inv, i++, off + 29, 3, 1));
            final int slots = (revolverSlots >= 18) ? 2 : ((revolverSlots > 8) ? 1 : 0);
            for (final int[] slot : ContainerRevolver.slotPositions[slots]) {
                this.func_75146_a((Slot)new IESlot.Bullet(inv, i++, off + slot[0], slot[1], 1));
            }
            this.func_75146_a((Slot)new IESlot.Bullet(inv, i++, off + 48, 49, 1));
            this.func_75146_a((Slot)new IESlot.Bullet(inv, i++, off + 29, 57, 1));
            this.func_75146_a((Slot)new IESlot.Bullet(inv, i++, off + 10, 49, 1));
            this.func_75146_a((Slot)new IESlot.Bullet(inv, i++, off + 2, 30, 1));
            this.func_75146_a((Slot)new IESlot.Bullet(inv, i++, off + 10, 11, 1));
            off += ((revolverSlots >= 18) ? 150 : ((revolverSlots > 8) ? 136 : 74)) + 4;
            total += i;
        }
        this.bindPlayerInventory(this.inventoryPlayer);
        return total;
    }
    
    protected void bindPlayerInventory(final InventoryPlayer inventoryPlayer) {
        final int off = (this.offset > 0) ? this.offset : 0;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, off + 8 + j * 18, 85 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, off + 8 + i * 18, 143));
        }
    }
    
    @Override
    protected boolean allowShiftclicking() {
        return false;
    }
    
    @Override
    protected void updatePlayerItem() {
        super.updatePlayerItem();
    }
    
    @Override
    public void func_75134_a(final EntityPlayer par1EntityPlayer) {
        super.func_75134_a(par1EntityPlayer);
        for (int hand = 0; hand < ((this.secondHand != null) ? 2 : 1); ++hand) {
            final IItemHandler secondRevolverInventory = (IItemHandler)this.secondRevolver.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
            final IItemHandler inv = (this.secondHand == null) ? this.inv : ((hand == 0 == (this.player.func_184591_cq() == EnumHandSide.RIGHT)) ? secondRevolverInventory : this.inv);
            if (inv instanceof IEItemStackHandler) {
                ((IEItemStackHandler)inv).setInventoryForUpdate(null);
            }
        }
    }
    
    static {
        ContainerRevolver.slotPositions = new int[][][] { { { 48, 11 }, { 56, 30 } }, { { 48, 11 }, { 68, 3 }, { 78, 22 }, { 88, 3 }, { 98, 22 }, { 108, 3 }, { 118, 22 }, { 56, 30 } }, { { 48, 3 }, { 67, 3 }, { 86, 3 }, { 105, 3 }, { 124, 11 }, { 132, 30 }, { 124, 49 }, { 105, 57 }, { 86, 49 }, { 86, 30 }, { 67, 30 }, { 48, 30 } } };
    }
}
