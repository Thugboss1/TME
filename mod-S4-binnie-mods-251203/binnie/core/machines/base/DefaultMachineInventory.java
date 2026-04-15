// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.base;

import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import binnie.core.machines.inventory.IInventoryMachine;

class DefaultMachineInventory implements IInventoryMachine
{
    private final DefaultInventory inventory;
    
    public DefaultMachineInventory() {
        this.inventory = new DefaultInventory();
    }
    
    @Override
    public IInventory getInventory() {
        return (IInventory)this.inventory;
    }
    
    public boolean func_70300_a(final EntityPlayer entityplayer) {
        return false;
    }
    
    public void func_70296_d() {
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return new int[0];
    }
    
    public boolean func_180462_a(final int index, final ItemStack itemStackIn, final EnumFacing direction) {
        return false;
    }
    
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        return false;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString("");
    }
}
