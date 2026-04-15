// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.computer;

import net.minecraft.inventory.IInventory;

public interface IComputerIntegration extends IInventory
{
    String[] getMethods();
    
    Object[] invoke(final int p0, final Object[] p1) throws NoSuchMethodException;
}
