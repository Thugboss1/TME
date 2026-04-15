// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.network;

import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class BOPPacketHandler
{
    public static final SimpleNetworkWrapper instance;
    
    public static void init() {
    }
    
    static {
        instance = NetworkRegistry.INSTANCE.newSimpleChannel("biomesoplenty");
    }
}
