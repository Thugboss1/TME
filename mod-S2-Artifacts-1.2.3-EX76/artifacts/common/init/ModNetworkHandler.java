// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.init;

import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.relauncher.Side;
import artifacts.common.network.PacketBottledCloudJump;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class ModNetworkHandler
{
    public static final SimpleNetworkWrapper NETWORK_HANDLER_INSTANCE;
    
    public static void init() {
        ModNetworkHandler.NETWORK_HANDLER_INSTANCE.registerMessage((Class)PacketBottledCloudJump.PacketHandler.class, (Class)PacketBottledCloudJump.class, 0, Side.SERVER);
    }
    
    static {
        NETWORK_HANDLER_INSTANCE = NetworkRegistry.INSTANCE.newSimpleChannel("artifacts");
    }
}
