// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.key;

import cofh.CoFHCore;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.network.PacketHandler;
import cofh.core.network.PacketBase;

public class PacketKey extends PacketBase
{
    public static void initialize() {
        PacketHandler.INSTANCE.registerPacket(PacketKey.class);
    }
    
    public static void sendToServer(final String uuid) {
        PacketHandler.sendToServer(new PacketKey(uuid));
    }
    
    public PacketKey() {
    }
    
    protected PacketKey(final String uuid) {
        this.addString(uuid);
    }
    
    @Override
    public void handlePacket(final EntityPlayer player, final boolean isServer) {
        final String bindUUID = this.getString();
        if (KeyHandlerCore.serverBinds.containsKey(bindUUID)) {
            KeyHandlerCore.serverBinds.get(bindUUID).keyPressServer(player);
        }
        else {
            CoFHCore.LOG.error("Invalid Key Packet! Unregistered Server Key! UUID: " + bindUUID);
        }
    }
}
