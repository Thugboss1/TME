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

public class LiquidTrashCanContainer extends TrashCanContainer
{
    public LiquidTrashCanContainer(final EntityPlayer player, final BlockPos pos) {
        super(player, pos, 202, 180);
    }
    
    protected void addSlots(final EntityPlayer player, final TrashCanTile tile) {
        this.func_75146_a((Slot)new SlotItemHandler(tile.LIQUID_ITEM_HANDLER, 0, 93, 25));
        for (int column = 0; column < 9; ++column) {
            this.func_75146_a((Slot)new SlotItemHandler(this.itemHandler(), column, 8 + column * 18, 64) {
                public boolean func_82869_a(final EntityPlayer playerIn) {
                    return false;
                }
            });
        }
    }
    
    public ItemStack func_184996_a(final int slotId, final int dragType, final ClickType clickTypeIn, final EntityPlayer player) {
        if (slotId >= 1 && slotId <= 9) {
            final TrashCanTile tile = this.getObjectOrClose();
            if (tile != null) {
                if (player.field_71071_by.func_70445_o().func_190926_b()) {
                    tile.liquidFilter.set(slotId - 1, null);
                }
                else {
                    final ItemFilter filter = LiquidTrashCanFilters.createFilter(player.field_71071_by.func_70445_o());
                    if (filter != null) {
                        tile.liquidFilter.set(slotId - 1, filter);
                    }
                }
                tile.dataChanged();
            }
            return ItemStack.field_190927_a;
        }
        return super.func_184996_a(slotId, dragType, clickTypeIn, player);
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        if (index == 0) {
            if (this.func_75135_a(this.func_75139_a(index).func_75211_c(), 10, this.field_75151_b.size(), true)) {
                this.func_75139_a(index).func_75215_d(ItemStack.field_190927_a);
            }
        }
        else if (index >= 1 && index <= 9) {
            final TrashCanTile tile = this.getObjectOrClose();
            if (tile != null) {
                if (this.player.field_71071_by.func_70445_o().func_190926_b()) {
                    tile.liquidFilter.set(index - 1, null);
                }
                else {
                    final ItemFilter filter = LiquidTrashCanFilters.createFilter(this.player.field_71071_by.func_70445_o());
                    if (filter != null) {
                        tile.liquidFilter.set(index - 1, filter);
                    }
                }
                tile.dataChanged();
            }
        }
        else if (index >= 10 && !this.func_75139_a(index).func_75211_c().func_190926_b() && this.func_75139_a(0).func_75211_c().func_190926_b() && this.func_75139_a(0).func_75214_a(this.func_75139_a(index).func_75211_c())) {
            final TrashCanTile tile = this.getObjectOrClose();
            if (tile != null) {
                this.func_75139_a(0).func_75215_d(this.func_75139_a(index).func_75211_c());
                this.func_75139_a(index).func_75215_d(ItemStack.field_190927_a);
                tile.dataChanged();
            }
        }
        return ItemStack.field_190927_a;
    }
    
    private IItemHandlerModifiable itemHandler() {
        return (IItemHandlerModifiable)new ItemStackHandler(9) {
            @Nonnull
            public ItemStack getStackInSlot(final int slot) {
                final TrashCanTile tile = LiquidTrashCanContainer.this.getObjectOrClose();
                return (tile == null || tile.liquidFilter.get(slot) == null) ? ItemStack.field_190927_a : tile.liquidFilter.get(slot).getRepresentingItem();
            }
        };
    }
}
