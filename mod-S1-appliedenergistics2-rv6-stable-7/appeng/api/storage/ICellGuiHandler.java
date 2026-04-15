// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage;

import appeng.api.implementations.tiles.IChestOrDrive;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import appeng.api.storage.data.IAEStack;

public interface ICellGuiHandler
{
     <T extends IAEStack<T>> boolean isHandlerFor(final IStorageChannel<T> p0);
    
    default boolean isSpecializedFor(final ItemStack is) {
        return false;
    }
    
     <T extends IAEStack<T>> void openChestGui(final EntityPlayer p0, final IChestOrDrive p1, final ICellHandler p2, final IMEInventoryHandler<T> p3, final ItemStack p4, final IStorageChannel<T> p5);
}
