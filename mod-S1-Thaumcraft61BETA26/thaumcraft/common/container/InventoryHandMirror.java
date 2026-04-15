// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.container;

import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventoryChangedListener;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryBasic;

public class InventoryHandMirror extends InventoryBasic
{
    Container container;
    
    public InventoryHandMirror(final IInventoryChangedListener listener) {
        super("container.handmirror", false, 1);
        this.func_110134_a(listener);
        this.container = (Container)listener;
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        super.func_70299_a(index, stack);
        if (!stack.func_190926_b()) {
            this.container.func_75130_a((IInventory)this);
        }
    }
}
