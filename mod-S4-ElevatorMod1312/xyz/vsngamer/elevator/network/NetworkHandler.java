// 
// Decompiled by Procyon v0.6.0
// 

package xyz.vsngamer.elevator.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class NetworkHandler
{
    public static SimpleNetworkWrapper networkWrapper;
    
    public static void init() {
        int i = 0;
        NetworkHandler.networkWrapper.registerMessage((Class)TeleportHandler.class, (Class)TeleportRequest.class, i++, Side.SERVER);
        NetworkHandler.networkWrapper.registerMessage((Class)SyncConfigHandler.class, (Class)SyncConfig.class, i++, Side.CLIENT);
    }
    
    static {
        NetworkHandler.networkWrapper = new SimpleNetworkWrapper("elevatorid");
    }
}
