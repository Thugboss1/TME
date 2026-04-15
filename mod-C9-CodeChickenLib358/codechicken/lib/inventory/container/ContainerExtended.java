// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.inventory.container;

import codechicken.lib.packet.PacketCustom;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import java.util.Iterator;
import net.minecraft.inventory.IInventory;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import java.util.Collections;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.LinkedList;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Container;

public abstract class ContainerExtended extends Container implements IContainerListener
{
    public LinkedList<EntityPlayerMP> playerCrafters;
    
    public ContainerExtended() {
        this.playerCrafters = new LinkedList<EntityPlayerMP>();
        this.field_75149_d.add(this);
    }
    
    public void func_75132_a(@Nonnull final IContainerListener listener) {
        if (listener instanceof EntityPlayerMP) {
            this.playerCrafters.add((EntityPlayerMP)listener);
            this.sendContainerAndContentsToPlayer(this, (NonNullList<ItemStack>)this.func_75138_a(), Collections.singletonList((EntityPlayerMP)listener));
            this.func_75142_b();
        }
        else {
            super.func_75132_a(listener);
        }
    }
    
    public void func_82847_b(@Nonnull final IContainerListener listener) {
        if (listener instanceof EntityPlayerMP) {
            this.playerCrafters.remove(listener);
        }
        else {
            super.func_82847_b(listener);
        }
    }
    
    public void func_71110_a(@Nonnull final Container container, @Nonnull final NonNullList<ItemStack> list) {
        this.sendContainerAndContentsToPlayer(container, list, this.playerCrafters);
    }
    
    public void func_175173_a(@Nonnull final Container container, @Nonnull final IInventory inventory) {
    }
    
    public void sendContainerAndContentsToPlayer(final Container container, final NonNullList<ItemStack> list, final List<EntityPlayerMP> playerCrafters) {
        final LinkedList<ItemStack> largeStacks = new LinkedList<ItemStack>();
        for (int i = 0; i < list.size(); ++i) {
            final ItemStack stack = (ItemStack)list.get(i);
            if (!stack.func_190926_b() && stack.func_190916_E() > 127) {
                list.set(i, (Object)ItemStack.field_190927_a);
                largeStacks.add(stack);
            }
            else {
                largeStacks.add(ItemStack.field_190927_a);
            }
        }
        for (final EntityPlayerMP player : playerCrafters) {
            player.func_71110_a(container, (NonNullList)list);
        }
        for (int i = 0; i < largeStacks.size(); ++i) {
            final ItemStack stack = largeStacks.get(i);
            if (!stack.func_190926_b()) {
                this.sendLargeStack(stack, i, playerCrafters);
            }
        }
    }
    
    public void sendLargeStack(final ItemStack stack, final int slot, final List<EntityPlayerMP> players) {
    }
    
    public void func_71112_a(@Nonnull final Container container, final int i, final int j) {
        for (final EntityPlayerMP player : this.playerCrafters) {
            player.func_71112_a(container, i, j);
        }
    }
    
    public void func_71111_a(@Nonnull final Container container, final int slot, @Nonnull final ItemStack stack) {
        if (!stack.func_190926_b() && stack.func_190916_E() > 127) {
            this.sendLargeStack(stack, slot, this.playerCrafters);
        }
        else {
            for (final EntityPlayerMP player : this.playerCrafters) {
                player.func_71111_a(container, slot, stack);
            }
        }
    }
    
    @Nonnull
    public ItemStack func_184996_a(final int slot, final int dragType, @Nonnull final ClickType clickType, @Nonnull final EntityPlayer player) {
        if (slot >= 0 && slot < this.field_75151_b.size()) {
            final Slot actualSlot = this.func_75139_a(slot);
            if (actualSlot instanceof SlotHandleClicks) {
                return ((SlotHandleClicks)actualSlot).slotClick(this, player, dragType, clickType);
            }
        }
        return super.func_184996_a(slot, dragType, clickType, player);
    }
    
    @Nonnull
    public ItemStack func_82846_b(@Nonnull final EntityPlayer par1EntityPlayer, final int slotIndex) {
        ItemStack transferredStack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(slotIndex);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack stack = slot.func_75211_c();
            transferredStack = stack.func_77946_l();
            if (!this.doMergeStackAreas(slotIndex, stack)) {
                return ItemStack.field_190927_a;
            }
            if (stack.func_190916_E() == 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
        }
        return transferredStack;
    }
    
    public boolean func_75135_a(@Nonnull final ItemStack stack, final int startIndex, final int endIndex, final boolean reverse) {
        boolean merged = false;
        int slotIndex = reverse ? (endIndex - 1) : startIndex;
        if (stack.func_190926_b()) {
            return false;
        }
        if (stack.func_77985_e()) {
            while (stack.func_190916_E() > 0) {
                if (reverse) {
                    if (slotIndex < startIndex) {
                        break;
                    }
                }
                else if (slotIndex >= endIndex) {
                    break;
                }
                final Slot slot = this.field_75151_b.get(slotIndex);
                final ItemStack slotStack = slot.func_75211_c();
                if (!slotStack.func_190926_b() && slotStack.func_77973_b() == stack.func_77973_b() && (!stack.func_77981_g() || stack.func_77952_i() == slotStack.func_77952_i()) && ItemStack.func_77970_a(stack, slotStack)) {
                    final int totalStackSize = slotStack.func_190916_E() + stack.func_190916_E();
                    final int maxStackSize = Math.min(stack.func_77976_d(), slot.func_75219_a());
                    if (totalStackSize <= maxStackSize) {
                        stack.func_190920_e(0);
                        slotStack.func_190920_e(totalStackSize);
                        slot.func_75218_e();
                        merged = true;
                    }
                    else if (slotStack.func_190916_E() < maxStackSize) {
                        stack.func_190918_g(maxStackSize - slotStack.func_190916_E());
                        slotStack.func_190920_e(maxStackSize);
                        slot.func_75218_e();
                        merged = true;
                    }
                }
                slotIndex += (reverse ? -1 : 1);
            }
        }
        if (stack.func_190916_E() > 0) {
            slotIndex = (reverse ? (endIndex - 1) : startIndex);
            while (stack.func_190916_E() > 0) {
                if (reverse) {
                    if (slotIndex < startIndex) {
                        break;
                    }
                }
                else if (slotIndex >= endIndex) {
                    break;
                }
                final Slot slot = this.field_75151_b.get(slotIndex);
                if (!slot.func_75216_d() && slot.func_75214_a(stack)) {
                    final int maxStackSize2 = Math.min(stack.func_77976_d(), slot.func_75219_a());
                    if (stack.func_190916_E() <= maxStackSize2) {
                        slot.func_75215_d(stack.func_77946_l());
                        slot.func_75218_e();
                        stack.func_190920_e(0);
                        merged = true;
                    }
                    else {
                        slot.func_75215_d(stack.func_77979_a(maxStackSize2));
                        slot.func_75218_e();
                        merged = true;
                    }
                }
                slotIndex += (reverse ? -1 : 1);
            }
        }
        return merged;
    }
    
    public boolean doMergeStackAreas(final int slotIndex, final ItemStack stack) {
        return false;
    }
    
    protected void bindPlayerInventory(final InventoryPlayer inventoryPlayer) {
        this.bindPlayerInventory(inventoryPlayer, 8, 84);
    }
    
    protected void bindPlayerInventory(final InventoryPlayer inventoryPlayer, final int x, final int y) {
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, col + row * 9 + 9, x + col * 18, y + row * 18));
            }
        }
        for (int slot = 0; slot < 9; ++slot) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, slot, x + slot * 18, y + 58));
        }
    }
    
    public boolean func_75145_c(@Nonnull final EntityPlayer var1) {
        return true;
    }
    
    public void sendContainerPacket(final PacketCustom packet) {
        for (final EntityPlayerMP player : this.playerCrafters) {
            packet.sendToPlayer((EntityPlayer)player);
        }
    }
    
    public void handleOutputPacket(final PacketCustom packet) {
    }
    
    public void handleInputPacket(final PacketCustom packet) {
    }
    
    public void handleGuiChange(final int ID, final int value) {
    }
    
    public void sendProgressBarUpdate(final int barID, final int value) {
        for (final IContainerListener crafting : this.field_75149_d) {
            crafting.func_71112_a((Container)this, barID, value);
        }
    }
}
