// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.packet;

import codechicken.lib.data.MCDataInput;
import codechicken.lib.data.MCDataOutput;

public interface ICustomPacketTile
{
    void writeToPacket(final MCDataOutput p0);
    
    void readFromPacket(final MCDataInput p0);
}
