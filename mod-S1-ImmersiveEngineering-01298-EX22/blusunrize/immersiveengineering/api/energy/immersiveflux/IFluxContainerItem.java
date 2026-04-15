// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.energy.immersiveflux;

import net.minecraft.item.ItemStack;

public interface IFluxContainerItem
{
    int receiveEnergy(final ItemStack p0, final int p1, final boolean p2);
    
    int extractEnergy(final ItemStack p0, final int p1, final boolean p2);
    
    int getEnergyStored(final ItemStack p0);
    
    int getMaxEnergyStored(final ItemStack p0);
}
