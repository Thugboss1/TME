// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class PacketHandler
{
    public static SimpleNetworkWrapper INSTANCE;
    
    public static void registerPackets() {
        PacketHandler.INSTANCE.registerMessage((Class)PacketSyncHome.class, (Class)PacketSyncHome.class, 0, Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((Class)PacketSyncCategory.class, (Class)PacketSyncCategory.class, 1, Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((Class)PacketSyncEntry.class, (Class)PacketSyncEntry.class, 2, Side.SERVER);
    }
    
    static {
        PacketHandler.INSTANCE = new SimpleNetworkWrapper("GuideAPI");
    }
}
