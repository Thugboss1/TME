// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.transporter;

import mekanism.common.util.StackUtils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import mekanism.common.util.InventoryUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;

public class StackSearcher
{
    private int slotCount;
    private TileEntity tileEntity;
    private EnumFacing side;
    
    public StackSearcher(final TileEntity tile, final EnumFacing direction) {
        this.slotCount = -1;
        this.tileEntity = tile;
        this.side = direction;
        if (InventoryUtils.isItemHandler(tile, direction.func_176734_d())) {
            this.slotCount = InventoryUtils.getItemHandler(tile, direction.func_176734_d()).getSlots();
        }
    }
    
    public InvStack takeTopStack(final Finder id, final int amount) {
        if (!InventoryUtils.assertItemHandler("StackSearcher", this.tileEntity, this.side.func_176734_d())) {
            return null;
        }
        final IItemHandler inventory = InventoryUtils.getItemHandler(this.tileEntity, this.side.func_176734_d());
        --this.slotCount;
        while (this.slotCount >= 0) {
            final ItemStack stack = inventory.extractItem(this.slotCount, amount, true);
            if (!stack.func_190926_b() && id.modifies(stack)) {
                return new InvStack(this.tileEntity, this.slotCount, stack, this.side.func_176734_d());
            }
            --this.slotCount;
        }
        return null;
    }
    
    public InvStack takeDefinedItem(final ItemStack type, final int min, final int max) {
        final InvStack ret = new InvStack(this.tileEntity, this.side.func_176734_d());
        if (!InventoryUtils.assertItemHandler("StackSearcher", this.tileEntity, this.side.func_176734_d())) {
            return null;
        }
        final IItemHandler inventory = InventoryUtils.getItemHandler(this.tileEntity, this.side.func_176734_d());
        --this.slotCount;
        while (this.slotCount >= 0) {
            final ItemStack stack = inventory.extractItem(this.slotCount, max, true);
            if (!stack.func_190926_b() && StackUtils.equalsWildcardWithNBT(stack, type)) {
                final int current = ret.getStack().func_190916_E();
                if (current + stack.func_190916_E() <= max) {
                    ret.appendStack(this.slotCount, stack.func_77946_l());
                }
                else {
                    final ItemStack copy = stack.func_77946_l();
                    copy.func_190920_e(max - current);
                    ret.appendStack(this.slotCount, copy);
                }
                if (!ret.getStack().func_190926_b() && ret.getStack().func_190916_E() == max) {
                    return ret;
                }
            }
            --this.slotCount;
        }
        if (!ret.getStack().func_190926_b() && ret.getStack().func_190916_E() >= min) {
            return ret;
        }
        return null;
    }
    
    public int getSlotCount() {
        return this.slotCount;
    }
}
