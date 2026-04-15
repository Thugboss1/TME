// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util;

import appeng.api.config.FuzzyMode;
import appeng.util.inv.IInventoryDestination;
import net.minecraft.item.ItemStack;
import appeng.util.inv.AdaptorItemHandlerPlayerInv;
import net.minecraft.entity.player.EntityPlayer;
import appeng.util.inv.AdaptorItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import appeng.util.inv.ItemSlot;

public abstract class InventoryAdaptor implements Iterable<ItemSlot>
{
    public static InventoryAdaptor getAdaptor(final TileEntity te, final EnumFacing d) {
        if (te != null && te.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, d)) {
            final IItemHandler itemHandler = (IItemHandler)te.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, d);
            if (itemHandler != null) {
                return new AdaptorItemHandler(itemHandler);
            }
        }
        return null;
    }
    
    public static InventoryAdaptor getAdaptor(final EntityPlayer te) {
        if (te != null) {
            return new AdaptorItemHandlerPlayerInv(te);
        }
        return null;
    }
    
    public abstract ItemStack removeItems(final int p0, final ItemStack p1, final IInventoryDestination p2);
    
    public abstract ItemStack simulateRemove(final int p0, final ItemStack p1, final IInventoryDestination p2);
    
    public abstract ItemStack removeSimilarItems(final int p0, final ItemStack p1, final FuzzyMode p2, final IInventoryDestination p3);
    
    public abstract ItemStack simulateSimilarRemove(final int p0, final ItemStack p1, final FuzzyMode p2, final IInventoryDestination p3);
    
    public abstract ItemStack addItems(final ItemStack p0);
    
    public abstract ItemStack simulateAdd(final ItemStack p0);
    
    public abstract boolean containsItems();
    
    public abstract boolean hasSlots();
}
