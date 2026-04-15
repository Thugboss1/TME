// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.network;

import net.minecraftforge.fml.common.network.NetworkRegistry;
import vazkii.arl.network.message.MessageDropIn;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class NetworkHandler
{
    public static final SimpleNetworkWrapper INSTANCE;
    private static int i;
    
    public static <T extends NetworkMessage<T>> void register(final Class<T> clazz, final Side handlerSide) {
        NetworkHandler.INSTANCE.registerMessage((Class)clazz, (Class)clazz, NetworkHandler.i++, handlerSide);
    }
    
    public static void initARLMessages() {
        register(MessageDropIn.class, Side.SERVER);
    }
    
    static {
        INSTANCE = NetworkRegistry.INSTANCE.newSimpleChannel("autoreglib");
        NetworkHandler.i = 0;
    }
}
