// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.container;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.ClickType;
import thelm.packagedauto.api.MiscUtil;
import thelm.packagedauto.slot.SlotFalseCopy;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import it.unimi.dsi.fastutil.ints.Int2IntRBTreeMap;
import it.unimi.dsi.fastutil.ints.Int2IntMap;
import thelm.packagedauto.inventory.InventoryTileBase;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import thelm.packagedauto.tile.TileBase;

public class ContainerTileBase<TILE extends TileBase> extends Container
{
    public final TILE tile;
    public final InventoryPlayer playerInventory;
    public final InventoryTileBase inventory;
    public final Int2IntMap prevSyncValues;
    
    public ContainerTileBase(final InventoryPlayer playerInventory, final TILE tile) {
        this.prevSyncValues = (Int2IntMap)new Int2IntRBTreeMap();
        this.tile = tile;
        this.playerInventory = playerInventory;
        this.inventory = ((tile != null) ? tile.getInventory() : new InventoryTileBase(null, 0));
    }
    
    public int getPlayerInvY() {
        return 84;
    }
    
    public int getPlayerInvX() {
        return 8;
    }
    
    public void setupPlayerInventory() {
        final int xOffset = this.getPlayerInvX();
        final int yOffset = this.getPlayerInvY();
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)this.playerInventory, j + i * 9 + 9, xOffset + j * 18, yOffset + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)this.playerInventory, i, xOffset + i * 18, yOffset + 58));
        }
    }
    
    public int getSizeInventory() {
        return this.inventory.func_70302_i_();
    }
    
    public boolean supportsShiftClick(final EntityPlayer player, final int slotIndex) {
        return true;
    }
    
    public boolean performMerge(final EntityPlayer player, final int slotIndex, final ItemStack stack) {
        final int invBase = this.getSizeInventory();
        final int invFull = this.field_75151_b.size();
        if (slotIndex < invBase) {
            return this.func_75135_a(stack, invBase, invFull, true);
        }
        return this.func_75135_a(stack, 0, invBase, false);
    }
    
    public ItemStack func_82846_b(final EntityPlayer player, final int slotIndex) {
        if (!this.supportsShiftClick(player, slotIndex)) {
            return ItemStack.field_190927_a;
        }
        ItemStack stack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(slotIndex);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack stackInSlot = slot.func_75211_c();
            stack = stackInSlot.func_77946_l();
            if (!this.performMerge(player, slotIndex, stackInSlot)) {
                return ItemStack.field_190927_a;
            }
            slot.func_75220_a(stackInSlot, stack);
            if (stackInSlot.func_190916_E() <= 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75215_d(stackInSlot);
            }
            if (stackInSlot.func_190916_E() == stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slot.func_190901_a(player, stackInSlot);
        }
        return stack;
    }
    
    protected boolean func_75135_a(final ItemStack stack, final int slotMin, final int slotMax, final boolean ascending) {
        boolean successful = false;
        int i = ascending ? (slotMax - 1) : slotMin;
        final int iterOrder = ascending ? -1 : 1;
        if (stack.func_77985_e()) {
            while (stack.func_190916_E() > 0 && ((!ascending && i < slotMax) || (ascending && i >= slotMin))) {
                final Slot slot = this.field_75151_b.get(i);
                if (slot instanceof SlotFalseCopy) {
                    i += iterOrder;
                }
                else {
                    final ItemStack existingStack = slot.func_75211_c();
                    if (!existingStack.func_190926_b()) {
                        final int maxStack = Math.min(stack.func_77976_d(), slot.func_75219_a());
                        final int rmv = Math.min(maxStack, stack.func_190916_E());
                        if (slot.func_75214_a(MiscUtil.cloneStack(stack, rmv)) && existingStack.func_77973_b().equals(stack.func_77973_b()) && (!stack.func_77981_g() || stack.func_77952_i() == existingStack.func_77952_i()) && ItemStack.func_77970_a(stack, existingStack)) {
                            final int existingSize = existingStack.func_190916_E() + stack.func_190916_E();
                            if (existingSize <= maxStack) {
                                stack.func_190920_e(0);
                                existingStack.func_190920_e(existingSize);
                                slot.func_75215_d(existingStack);
                                successful = true;
                            }
                            else if (existingStack.func_190916_E() < maxStack) {
                                stack.func_190918_g(maxStack - existingStack.func_190916_E());
                                existingStack.func_190920_e(maxStack);
                                slot.func_75215_d(existingStack);
                                successful = true;
                            }
                        }
                    }
                    i += iterOrder;
                }
            }
        }
        if (stack.func_190916_E() > 0) {
            for (i = (ascending ? (slotMax - 1) : slotMin); stack.func_190916_E() > 0 && ((!ascending && i < slotMax) || (ascending && i >= slotMin)); i += iterOrder) {
                final Slot slot = this.field_75151_b.get(i);
                if (!(slot instanceof SlotFalseCopy)) {
                    ItemStack existingStack = slot.func_75211_c();
                    if (existingStack.func_190926_b()) {
                        final int maxStack = Math.min(stack.func_77976_d(), slot.func_75219_a());
                        final int rmv = Math.min(maxStack, stack.func_190916_E());
                        if (slot.func_75214_a(MiscUtil.cloneStack(stack, rmv))) {
                            existingStack = stack.func_77979_a(rmv);
                            slot.func_75215_d(existingStack);
                            successful = true;
                        }
                    }
                }
            }
        }
        return successful;
    }
    
    public ItemStack func_184996_a(final int slotId, final int mouseButton, final ClickType clickType, final EntityPlayer player) {
        final Slot slot = (slotId < 0) ? null : this.field_75151_b.get(slotId);
        if (slot instanceof SlotFalseCopy) {
            final ItemStack stack = slot.func_75211_c().func_77946_l();
            switch (mouseButton) {
                case 0: {
                    slot.func_75215_d(player.field_71071_by.func_70445_o().func_190926_b() ? ItemStack.field_190927_a : player.field_71071_by.func_70445_o().func_77946_l());
                    break;
                }
                case 1: {
                    if (!player.field_71071_by.func_70445_o().func_190926_b()) {
                        final ItemStack toPut = player.field_71071_by.func_70445_o().func_77946_l();
                        if (stack.func_77973_b() == toPut.func_77973_b() && stack.func_77952_i() == toPut.func_77952_i() && ItemStack.areItemStackShareTagsEqual(stack, toPut) && stack.func_190916_E() < stack.func_77976_d()) {
                            stack.func_190917_f(1);
                            slot.func_75215_d(stack);
                        }
                        else {
                            toPut.func_190920_e(1);
                            slot.func_75215_d(toPut);
                        }
                        break;
                    }
                    if (!stack.func_190926_b()) {
                        stack.func_190918_g(1);
                        slot.func_75215_d(stack);
                        break;
                    }
                    break;
                }
                case 2: {
                    if (player.field_71075_bZ.field_75098_d) {
                        return super.func_184996_a(slotId, mouseButton, clickType, player);
                    }
                    if (!stack.func_190926_b() && stack.func_190916_E() < stack.func_77976_d()) {
                        stack.func_190917_f(1);
                        slot.func_75215_d(stack);
                        break;
                    }
                    break;
                }
            }
            return player.field_71071_by.func_70445_o();
        }
        return super.func_184996_a(slotId, mouseButton, clickType, player);
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return this.inventory.func_70300_a(player);
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        for (int i = 0; i < this.inventory.func_174890_g(); ++i) {
            final int val = this.inventory.func_174887_a_(i);
            if (!this.prevSyncValues.containsKey(i) || this.prevSyncValues.get(i) != val) {
                for (final IContainerListener listener : this.field_75149_d) {
                    listener.func_71112_a((Container)this, i, val);
                }
                this.prevSyncValues.put(i, val);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_75137_b(final int id, final int data) {
        this.inventory.func_174885_b(id, data);
    }
}
