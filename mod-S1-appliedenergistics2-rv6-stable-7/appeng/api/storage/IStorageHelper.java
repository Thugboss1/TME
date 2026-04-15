// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage;

import net.minecraft.item.ItemStack;
import appeng.api.networking.storage.IStorageGrid;
import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.energy.IEnergySource;
import appeng.api.networking.crafting.ICraftingLink;
import appeng.api.networking.crafting.ICraftingRequester;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Collection;
import appeng.api.storage.data.IAEStack;
import javax.annotation.Nonnull;

public interface IStorageHelper
{
    @Nonnull
     <T extends IAEStack<T>, C extends IStorageChannel<T>> void registerStorageChannel(@Nonnull final Class<C> p0, @Nonnull final C p1);
    
    @Nonnull
     <T extends IAEStack<T>, C extends IStorageChannel<T>> C getStorageChannel(@Nonnull final Class<C> p0);
    
    @Nonnull
    Collection<IStorageChannel<? extends IAEStack<?>>> storageChannels();
    
    ICraftingLink loadCraftingLink(final NBTTagCompound p0, final ICraftingRequester p1);
    
     <T extends IAEStack<T>> T poweredExtraction(final IEnergySource p0, final IMEInventory<T> p1, final T p2, final IActionSource p3, final Actionable p4);
    
     <T extends IAEStack<T>> T poweredInsert(final IEnergySource p0, final IMEInventory<T> p1, final T p2, final IActionSource p3, final Actionable p4);
    
    void postChanges(@Nonnull final IStorageGrid p0, @Nonnull final ItemStack p1, @Nonnull final ItemStack p2, @Nonnull final IActionSource p3);
}
