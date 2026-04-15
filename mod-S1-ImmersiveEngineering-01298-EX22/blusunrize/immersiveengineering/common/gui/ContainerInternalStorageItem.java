// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import blusunrize.immersiveengineering.common.util.inventory.IEItemStackHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.items.IItemHandler;

public abstract class ContainerInternalStorageItem extends ContainerItem
{
    public IItemHandler inv;
    
    public ContainerInternalStorageItem(final InventoryPlayer iinventory, final World world, final EntityEquipmentSlot entityEquipmentSlot, final ItemStack heldItem) {
        super(iinventory, world, entityEquipmentSlot, heldItem);
        this.inv = (IItemHandler)heldItem.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        if (this.inv instanceof IEItemStackHandler) {
            ((IEItemStackHandler)this.inv).setInventoryForUpdate((IInventory)iinventory);
        }
        this.updateSlots();
    }
    
    @Override
    protected void updateSlots() {
        if (this.inv == null) {
            return;
        }
        super.updateSlots();
    }
    
    @Override
    public void func_75134_a(final EntityPlayer par1EntityPlayer) {
        super.func_75134_a(par1EntityPlayer);
        if (this.inv instanceof IEItemStackHandler) {
            ((IEItemStackHandler)this.inv).setInventoryForUpdate(null);
        }
    }
    
    @Override
    protected void updatePlayerItem() {
    }
}
