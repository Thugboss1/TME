// 
// Decompiled by Procyon v0.6.0
// 

package appeng.helpers;

import appeng.core.sync.GuiBridge;
import net.minecraft.item.ItemStack;

public interface IPriorityHost
{
    int getPriority();
    
    void setPriority(final int p0);
    
    ItemStack getItemStackRepresentation();
    
    GuiBridge getGuiBridge();
}
