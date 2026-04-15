// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import mekanism.api.TileNetworkList;
import io.netty.buffer.ByteBuf;

public interface ITileNetwork
{
    void handlePacketData(final ByteBuf p0) throws Exception;
    
    TileNetworkList getNetworkedData(final TileNetworkList p0);
    
    default TileNetworkList getNetworkedData() {
        return this.getNetworkedData(new TileNetworkList());
    }
}
