// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

import net.minecraft.network.PacketBuffer;

public interface IErrorLogic extends IErrorSource
{
    boolean setCondition(final boolean p0, final IErrorState p1);
    
    boolean contains(final IErrorState p0);
    
    boolean hasErrors();
    
    void clearErrors();
    
    void writeData(final PacketBuffer p0);
    
    void readData(final PacketBuffer p0);
}
