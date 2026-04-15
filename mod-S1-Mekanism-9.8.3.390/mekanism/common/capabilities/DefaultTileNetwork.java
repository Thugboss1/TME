// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import mekanism.api.TileNetworkList;
import io.netty.buffer.ByteBuf;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import mekanism.common.base.ITileNetwork;

public class DefaultTileNetwork implements ITileNetwork
{
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)ITileNetwork.class, (Capability.IStorage)new DefaultStorageHelper.NullStorage(), (Callable)DefaultTileNetwork::new);
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        return data;
    }
}
