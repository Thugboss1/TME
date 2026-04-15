// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.mail;

import net.minecraft.inventory.IInventory;

public interface ITradeStation extends ILetterHandler, IInventory
{
    IMailAddress getAddress();
    
    boolean isValid();
    
    void invalidate();
    
    void setVirtual(final boolean p0);
    
    boolean isVirtual();
    
    ITradeStationInfo getTradeInfo();
}
