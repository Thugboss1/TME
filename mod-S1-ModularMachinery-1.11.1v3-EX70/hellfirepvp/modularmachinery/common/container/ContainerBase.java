// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.container;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.tileentity.TileEntity;

public abstract class ContainerBase<T extends TileEntity> extends Container
{
    protected final T owner;
    
    public ContainerBase(final T owner, final EntityPlayer opening) {
        this.owner = owner;
        this.addPlayerSlots(opening);
    }
    
    public T getOwner() {
        return this.owner;
    }
    
    private void addPlayerSlots(final EntityPlayer opening) {
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)opening.field_71071_by, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)opening.field_71071_by, i, 8 + i * 18, 142));
        }
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (index < 27) {
                if (!this.func_75135_a(itemstack2, 27, 36, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (index < 36) {
                if (!this.func_75135_a(itemstack2, 0, 27, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack2, 0, 36, false)) {
                return ItemStack.field_190927_a;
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
    
    public boolean isValid() {
        return !this.owner.func_145837_r();
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return true;
    }
}
