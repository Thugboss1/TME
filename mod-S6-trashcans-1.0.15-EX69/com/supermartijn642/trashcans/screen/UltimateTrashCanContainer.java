// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.screen;

import javax.annotation.Nonnull;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import com.supermartijn642.trashcans.filter.LiquidTrashCanFilters;
import com.supermartijn642.trashcans.filter.ItemFilter;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ClickType;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.Slot;
import net.minecraftforge.items.SlotItemHandler;
import com.supermartijn642.trashcans.TrashCanTile;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;

public class UltimateTrashCanContainer extends TrashCanContainer
{
    public UltimateTrashCanContainer(final EntityPlayer player, final BlockPos pos) {
        super(player, pos, 202, 247);
    }
    
    protected void addSlots(final EntityPlayer player, final TrashCanTile tile) {
        this.func_75146_a((Slot)new SlotItemHandler(tile.ITEM_HANDLER, 0, 63, 25));
        this.func_75146_a((Slot)new SlotItemHandler(tile.LIQUID_ITEM_HANDLER, 0, 93, 25));
        this.func_75146_a((Slot)new SlotItemHandler(tile.ENERGY_ITEM_HANDLER, 0, 123, 25));
        for (int column = 0; column < 9; ++column) {
            this.func_75146_a((Slot)new SlotItemHandler(this.itemFilterHandler(), column, 8 + column * 18, 64) {
                public boolean func_82869_a(final EntityPlayer playerIn) {
                    return false;
                }
            });
        }
        for (int column = 0; column < 9; ++column) {
            this.func_75146_a((Slot)new SlotItemHandler(this.liquidFilterHandler(), column, 8 + column * 18, 94) {
                public boolean func_82869_a(final EntityPlayer playerIn) {
                    return false;
                }
            });
        }
    }
    
    public ItemStack func_184996_a(final int slotId, final int dragType, final ClickType clickTypeIn, final EntityPlayer player) {
        if (slotId >= 3 && slotId <= 11) {
            final TrashCanTile tile = this.getObjectOrClose();
            if (tile != null) {
                if (player.field_71071_by.func_70445_o().func_190926_b()) {
                    tile.itemFilter.set(slotId - 3, ItemStack.field_190927_a);
                }
                else {
                    final ItemStack stack = player.field_71071_by.func_70445_o().func_77946_l();
                    stack.func_190920_e(1);
                    tile.itemFilter.set(slotId - 3, stack);
                }
                tile.dataChanged();
            }
            return ItemStack.field_190927_a;
        }
        if (slotId >= 12 && slotId <= 20) {
            final TrashCanTile tile = this.getObjectOrClose();
            if (tile != null) {
                if (player.field_71071_by.func_70445_o().func_190926_b()) {
                    tile.liquidFilter.set(slotId - 12, null);
                }
                else {
                    final ItemFilter filter = LiquidTrashCanFilters.createFilter(player.field_71071_by.func_70445_o());
                    if (filter != null) {
                        tile.liquidFilter.set(slotId - 12, filter);
                    }
                }
                tile.dataChanged();
            }
            return ItemStack.field_190927_a;
        }
        return super.func_184996_a(slotId, dragType, clickTypeIn, player);
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        if (index == 1 || index == 2) {
            if (this.func_75135_a(this.func_75139_a(index).func_75211_c(), 21, this.field_75151_b.size(), true)) {
                this.func_75139_a(index).func_75215_d(ItemStack.field_190927_a);
            }
        }
        else if (index >= 3 && index <= 11) {
            final TrashCanTile tile = this.getObjectOrClose();
            if (tile != null) {
                if (this.player.field_71071_by.func_70445_o().func_190926_b()) {
                    tile.itemFilter.set(index - 3, ItemStack.field_190927_a);
                }
                else {
                    final ItemStack stack = this.player.field_71071_by.func_70445_o().func_77946_l();
                    stack.func_190920_e(1);
                    tile.itemFilter.set(index - 3, stack);
                }
                tile.dataChanged();
            }
        }
        else if (index >= 12 && index <= 20) {
            final TrashCanTile tile = this.getObjectOrClose();
            if (tile != null) {
                if (this.player.field_71071_by.func_70445_o().func_190926_b()) {
                    tile.liquidFilter.set(index - 12, null);
                }
                else {
                    final ItemFilter filter = LiquidTrashCanFilters.createFilter(this.player.field_71071_by.func_70445_o());
                    if (filter != null) {
                        tile.liquidFilter.set(index - 12, filter);
                    }
                }
                tile.dataChanged();
            }
        }
        else if (index >= 21 && !this.func_75139_a(index).func_75211_c().func_190926_b()) {
            final ItemStack stack2 = this.func_75139_a(index).func_75211_c();
            if (this.func_75139_a(1).func_75211_c().func_190926_b() && this.func_75139_a(1).func_75214_a(stack2)) {
                final TrashCanTile tile2 = this.getObjectOrClose();
                if (tile2 != null) {
                    this.func_75139_a(1).func_75215_d(stack2);
                    this.func_75139_a(index).func_75215_d(ItemStack.field_190927_a);
                    tile2.dataChanged();
                }
            }
            else if (this.func_75139_a(2).func_75211_c().func_190926_b() && this.func_75139_a(2).func_75214_a(stack2)) {
                final TrashCanTile tile2 = this.getObjectOrClose();
                if (tile2 != null) {
                    this.func_75139_a(2).func_75215_d(stack2);
                    this.func_75139_a(index).func_75215_d(ItemStack.field_190927_a);
                    tile2.dataChanged();
                }
            }
            else if (this.func_75139_a(0).func_75214_a(stack2)) {
                this.func_75139_a(index).func_75215_d(ItemStack.field_190927_a);
            }
        }
        return ItemStack.field_190927_a;
    }
    
    private IItemHandlerModifiable liquidFilterHandler() {
        return (IItemHandlerModifiable)new ItemStackHandler(9) {
            @Nonnull
            public ItemStack getStackInSlot(final int slot) {
                final TrashCanTile tile = UltimateTrashCanContainer.this.getObjectOrClose();
                return (tile == null || tile.liquidFilter.get(slot) == null) ? ItemStack.field_190927_a : tile.liquidFilter.get(slot).getRepresentingItem();
            }
        };
    }
    
    private IItemHandlerModifiable itemFilterHandler() {
        return (IItemHandlerModifiable)new ItemStackHandler(9) {
            @Nonnull
            public ItemStack getStackInSlot(final int slot) {
                final TrashCanTile tile = UltimateTrashCanContainer.this.getObjectOrClose();
                return (tile == null) ? ItemStack.field_190927_a : tile.itemFilter.get(slot);
            }
        };
    }
}
