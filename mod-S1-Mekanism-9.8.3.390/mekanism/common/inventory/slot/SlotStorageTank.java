// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.slot;

import mekanism.api.gas.IGasItem;
import net.minecraft.item.ItemStack;
import java.util.Collections;
import net.minecraft.inventory.IInventory;
import mekanism.api.gas.Gas;
import java.util.Collection;
import net.minecraft.inventory.Slot;

public class SlotStorageTank extends Slot
{
    public Collection<Gas> types;
    public boolean acceptsAllGasses;
    
    public SlotStorageTank(final IInventory inventory, final int index, final int x, final int y) {
        super(inventory, index, x, y);
        this.types = null;
        this.acceptsAllGasses = true;
    }
    
    public SlotStorageTank(final IInventory inventory, final Gas gas, final boolean all, final int index, final int x, final int y) {
        super(inventory, index, x, y);
        this.types = Collections.singletonList(gas);
        this.acceptsAllGasses = all;
    }
    
    public SlotStorageTank(final IInventory inventory, final Collection<Gas> gases, final boolean all, final int index, final int x, final int y) {
        super(inventory, index, x, y);
        this.types = gases;
        this.acceptsAllGasses = all;
    }
    
    public boolean func_75214_a(final ItemStack itemstack) {
        if (this.acceptsAllGasses) {
            return itemstack.func_77973_b() instanceof IGasItem;
        }
        if (itemstack.func_77973_b() instanceof IGasItem) {
            final IGasItem gasItem = (IGasItem)itemstack.func_77973_b();
            return gasItem.getGas(itemstack) == null || this.types.contains(gasItem.getGas(itemstack).getGas());
        }
        return false;
    }
}
