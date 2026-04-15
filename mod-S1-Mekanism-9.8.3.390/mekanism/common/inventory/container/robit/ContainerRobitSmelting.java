// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container.robit;

import net.minecraft.inventory.SlotFurnaceOutput;
import net.minecraft.inventory.IInventory;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import mekanism.common.entity.EntityRobit;
import net.minecraft.entity.player.InventoryPlayer;

public class ContainerRobitSmelting extends ContainerRobit
{
    private int lastCookTime;
    private int lastBurnTime;
    private int lastItemBurnTime;
    
    public ContainerRobitSmelting(final InventoryPlayer inventory, final EntityRobit entity) {
        super(entity, inventory);
        this.lastCookTime = 0;
        this.lastBurnTime = 0;
        this.lastItemBurnTime = 0;
    }
    
    public void func_75132_a(final IContainerListener icrafting) {
        super.func_75132_a(icrafting);
        icrafting.func_71112_a((Container)this, 0, this.robit.furnaceCookTime);
        icrafting.func_71112_a((Container)this, 1, this.robit.furnaceBurnTime);
        icrafting.func_71112_a((Container)this, 2, this.robit.currentItemBurnTime);
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        for (final IContainerListener listener : this.field_75149_d) {
            if (this.lastCookTime != this.robit.furnaceCookTime) {
                listener.func_71112_a((Container)this, 0, this.robit.furnaceCookTime);
            }
            if (this.lastBurnTime != this.robit.furnaceBurnTime) {
                listener.func_71112_a((Container)this, 1, this.robit.furnaceBurnTime);
            }
            if (this.lastItemBurnTime != this.robit.currentItemBurnTime) {
                listener.func_71112_a((Container)this, 2, this.robit.currentItemBurnTime);
            }
        }
        this.lastCookTime = this.robit.furnaceCookTime;
        this.lastBurnTime = this.robit.furnaceBurnTime;
        this.lastItemBurnTime = this.robit.currentItemBurnTime;
    }
    
    public void func_75137_b(final int i, final int j) {
        if (i == 0) {
            this.robit.furnaceCookTime = j;
        }
        if (i == 1) {
            this.robit.furnaceBurnTime = j;
        }
        if (i == 2) {
            this.robit.currentItemBurnTime = j;
        }
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotID) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot currentSlot = this.field_75151_b.get(slotID);
        if (currentSlot != null && currentSlot.func_75216_d()) {
            final ItemStack slotStack = currentSlot.func_75211_c();
            stack = slotStack.func_77946_l();
            if (slotID == 2) {
                if (!this.func_75135_a(slotStack, 3, 39, true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID != 1 && slotID != 0) {
                if (!FurnaceRecipes.func_77602_a().func_151395_a(slotStack).func_190926_b()) {
                    if (!this.func_75135_a(slotStack, 0, 1, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (TileEntityFurnace.func_145954_b(slotStack)) {
                    if (!this.func_75135_a(slotStack, 1, 2, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (slotID < 30) {
                    if (!this.func_75135_a(slotStack, 30, 39, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (slotID < 39 && !this.func_75135_a(slotStack, 3, 30, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(slotStack, 3, 39, false)) {
                return ItemStack.field_190927_a;
            }
            if (slotStack.func_190916_E() == 0) {
                currentSlot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                currentSlot.func_75218_e();
            }
            if (slotStack.func_190916_E() == stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            currentSlot.func_190901_a(player, slotStack);
        }
        return stack;
    }
    
    @Override
    protected void addSlots() {
        this.func_75146_a(new Slot((IInventory)this.robit, 28, 56, 17));
        this.func_75146_a(new Slot((IInventory)this.robit, 29, 56, 53));
    }
    
    @Override
    protected void addInventorySlots(final InventoryPlayer inventory) {
        this.func_75146_a((Slot)new SlotFurnaceOutput(inventory.field_70458_d, (IInventory)this.robit, 30, 116, 35));
        super.addInventorySlots(inventory);
    }
}
