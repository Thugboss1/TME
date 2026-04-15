// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.container;

import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;
import hellfirepvp.modularmachinery.common.block.prop.ItemBusSize;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import hellfirepvp.modularmachinery.common.tiles.base.TileItemBus;

public class ContainerItemBus extends ContainerBase<TileItemBus>
{
    public ContainerItemBus(final TileItemBus owner, final EntityPlayer opening) {
        super(owner, opening);
        this.addInventorySlots(owner.getInventory().asGUIAccess(), owner.getSize());
    }
    
    @Override
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            boolean changed = false;
            if (index >= 0 && index < 36 && this.func_75135_a(itemstack2, 36, this.field_75151_b.size(), false)) {
                changed = true;
            }
            if (!changed) {
                if (index >= 0 && index < 27) {
                    if (!this.func_75135_a(itemstack2, 27, 36, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (index >= 27 && index < 36) {
                    if (!this.func_75135_a(itemstack2, 0, 27, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(itemstack2, 0, 36, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            if (itemstack2.func_190916_E() == 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            if (itemstack2.func_190916_E() == itemstack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slot.func_190901_a(playerIn, itemstack2);
        }
        return itemstack;
    }
    
    private void addInventorySlots(final IItemHandlerModifiable itemHandler, final ItemBusSize size) {
        switch (size) {
            case TINY: {
                this.func_75146_a((Slot)new SlotItemHandler((IItemHandler)itemHandler, 0, 81, 30));
                break;
            }
            case SMALL: {
                this.func_75146_a((Slot)new SlotItemHandler((IItemHandler)itemHandler, 0, 70, 18));
                this.func_75146_a((Slot)new SlotItemHandler((IItemHandler)itemHandler, 1, 88, 18));
                this.func_75146_a((Slot)new SlotItemHandler((IItemHandler)itemHandler, 2, 70, 36));
                this.func_75146_a((Slot)new SlotItemHandler((IItemHandler)itemHandler, 3, 88, 36));
                break;
            }
            case NORMAL: {
                for (int zz = 0; zz < 2; ++zz) {
                    for (int xx = 0; xx < 3; ++xx) {
                        final int index = zz * 3 + xx;
                        this.func_75146_a((Slot)new SlotItemHandler((IItemHandler)itemHandler, index, 61 + xx * 18, 18 + zz * 18));
                    }
                }
                break;
            }
            case REINFORCED: {
                for (int zz = 0; zz < 3; ++zz) {
                    for (int xx = 0; xx < 3; ++xx) {
                        final int index = zz * 3 + xx;
                        this.func_75146_a((Slot)new SlotItemHandler((IItemHandler)itemHandler, index, 61 + xx * 18, 13 + zz * 18));
                    }
                }
                break;
            }
            case BIG: {
                for (int zz = 0; zz < 3; ++zz) {
                    for (int xx = 0; xx < 4; ++xx) {
                        final int index = zz * 4 + xx;
                        this.func_75146_a((Slot)new SlotItemHandler((IItemHandler)itemHandler, index, 52 + xx * 18, 18 + zz * 18));
                    }
                }
                break;
            }
            case HUGE: {
                for (int zz = 0; zz < 4; ++zz) {
                    for (int xx = 0; xx < 4; ++xx) {
                        final int index = zz * 4 + xx;
                        this.func_75146_a((Slot)new SlotItemHandler((IItemHandler)itemHandler, index, 53 + xx * 18, 8 + zz * 18));
                    }
                }
                break;
            }
            case LUDICROUS: {
                for (int zz = 0; zz < 4; ++zz) {
                    for (int xx = 0; xx < 8; ++xx) {
                        final int index = zz * 8 + xx;
                        this.func_75146_a((Slot)new SlotItemHandler((IItemHandler)itemHandler, index, 17 + xx * 18, 8 + zz * 18));
                    }
                }
                break;
            }
        }
    }
}
