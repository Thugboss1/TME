// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.circuits;

import forestry.api.circuits.ICircuitSocketType;
import net.minecraft.item.ItemStack;

public interface ISocketable
{
    int getSocketCount();
    
    ItemStack getSocket(final int p0);
    
    void setSocket(final int p0, final ItemStack p1);
    
    ICircuitSocketType getSocketType();
}
