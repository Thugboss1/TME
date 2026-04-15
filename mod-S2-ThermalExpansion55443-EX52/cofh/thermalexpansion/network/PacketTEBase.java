// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.network;

import cofh.thermalexpansion.ThermalExpansion;
import cofh.thermalexpansion.init.TEProps;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.network.PacketHandler;
import cofh.core.network.PacketBase;

public class PacketTEBase extends PacketBase
{
    public static void initialize() {
        PacketHandler.INSTANCE.registerPacket((Class)PacketTEBase.class);
    }
    
    public void handlePacket(final EntityPlayer player, final boolean isServer) {
        try {
            final int type = this.getByte();
            switch (PacketTypes.values()[type]) {
                case CONFIG_SYNC: {
                    TEProps.handleConfigSync(this);
                    return;
                }
                default: {
                    ThermalExpansion.LOG.error("Unknown Packet! Internal: thermalexpansion; " + type);
                    break;
                }
            }
        }
        catch (final Exception e) {
            ThermalExpansion.LOG.error("Packet payload failure! Please check your config files!", (Throwable)e);
        }
    }
    
    public static void sendConfigSyncPacketToClient(final EntityPlayer player) {
        PacketHandler.sendTo(TEProps.getConfigSync(), player);
    }
    
    public static PacketBase getPacket(final PacketTypes type) {
        return new PacketTEBase().addByte(type.ordinal());
    }
    
    public enum PacketTypes
    {
        CONFIG_SYNC;
    }
}
