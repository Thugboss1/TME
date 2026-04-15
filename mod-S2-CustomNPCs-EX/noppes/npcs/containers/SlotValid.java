// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotValid extends Slot
{
    private boolean canPutIn;
    
    public SlotValid(final IInventory par1iInventory, final int par2, final int par3, final int par4) {
        super(par1iInventory, par2, par3, par4);
        this.canPutIn = true;
    }
    
    public SlotValid(final IInventory par1iInventory, final int par2, final int par3, final int par4, final boolean bo) {
        super(par1iInventory, par2, par3, par4);
        this.canPutIn = true;
        this.canPutIn = bo;
    }
    
    public boolean func_75214_a(final ItemStack par1ItemStack) {
        return this.canPutIn && this.field_75224_c.func_94041_b(0, par1ItemStack);
    }
}
