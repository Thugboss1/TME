// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.gas;

import net.minecraft.item.ItemStack;

public interface IGasItem
{
    int getRate(final ItemStack p0);
    
    int addGas(final ItemStack p0, final GasStack p1);
    
    GasStack removeGas(final ItemStack p0, final int p1);
    
    boolean canReceiveGas(final ItemStack p0, final Gas p1);
    
    boolean canProvideGas(final ItemStack p0, final Gas p1);
    
    GasStack getGas(final ItemStack p0);
    
    void setGas(final ItemStack p0, final GasStack p1);
    
    int getMaxGas(final ItemStack p0);
}
