// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.network;

import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class IPPacketHandler
{
    public static final SimpleNetworkWrapper INSTANCE;
    
    public static void preInit() {
        IPPacketHandler.INSTANCE.registerMessage((Class)CloseBookPacket.Handler.class, (Class)CloseBookPacket.class, 0, Side.SERVER);
        IPPacketHandler.INSTANCE.registerMessage((Class)RotateSchematicPacket.Handler.class, (Class)RotateSchematicPacket.class, 1, Side.SERVER);
        IPPacketHandler.INSTANCE.registerMessage((Class)MessageReservoirListSync.Handler.class, (Class)MessageReservoirListSync.class, 2, Side.CLIENT);
        IPPacketHandler.INSTANCE.registerMessage((Class)ConsumeBoatFuelPacket.Handler.class, (Class)ConsumeBoatFuelPacket.class, 3, Side.SERVER);
    }
    
    static {
        INSTANCE = NetworkRegistry.INSTANCE.newSimpleChannel("immersivepetroleum");
    }
}
