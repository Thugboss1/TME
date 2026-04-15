// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.network;

import net.minecraft.entity.player.EntityPlayer;
import cofh.core.network.PacketHandler;
import cofh.core.network.PacketBase;

public class PacketTDBase extends PacketBase
{
    public static void initialize() {
        PacketHandler.INSTANCE.registerPacket((Class)PacketTDBase.class);
    }
    
    public void handlePacket(final EntityPlayer player, final boolean isServer) {
    }
}
