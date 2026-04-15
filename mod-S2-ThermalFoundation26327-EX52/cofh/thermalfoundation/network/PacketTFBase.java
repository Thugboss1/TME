// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.network;

import cofh.thermalfoundation.ThermalFoundation;
import cofh.thermalfoundation.gui.container.ContainerLexiconTransmute;
import cofh.thermalfoundation.gui.container.ContainerLexiconStudy;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.network.PacketHandler;
import cofh.core.network.PacketBase;

public class PacketTFBase extends PacketBase
{
    public static void initialize() {
        PacketHandler.INSTANCE.registerPacket((Class)PacketTFBase.class);
    }
    
    public void handlePacket(final EntityPlayer player, final boolean isServer) {
        try {
            final int type = this.getByte();
            switch (PacketTypes.values()[type]) {
                case CONFIG_SYNC: {
                    return;
                }
                case LEXICON_STUDY: {
                    if (player.field_71070_bA instanceof ContainerLexiconStudy) {
                        ((ContainerLexiconStudy)player.field_71070_bA).handlePacket(this);
                    }
                    return;
                }
                case LEXICON_TRANSMUTE: {
                    if (player.field_71070_bA instanceof ContainerLexiconTransmute) {
                        ((ContainerLexiconTransmute)player.field_71070_bA).handlePacket(this);
                    }
                    return;
                }
                default: {
                    ThermalFoundation.LOG.error("Unknown Packet! Internal: thermalfoundation; " + type);
                    break;
                }
            }
        }
        catch (final Exception e) {
            ThermalFoundation.LOG.error("Packet payload failure! Please check your config files!", (Throwable)e);
        }
    }
    
    public static void sendLexiconStudyPacketToServer(final int command) {
        PacketHandler.sendToServer(getPacket(PacketTypes.LEXICON_STUDY).addByte(command));
    }
    
    public static void sendLexiconStudySelectPacketToServer(final int command, final String oreName) {
        PacketHandler.sendToServer(getPacket(PacketTypes.LEXICON_STUDY).addByte(command).addString(oreName));
    }
    
    public static void sendLexiconTransmutePacketToServer(final int command) {
        PacketHandler.sendToServer(getPacket(PacketTypes.LEXICON_TRANSMUTE).addByte(command));
    }
    
    public static PacketBase getPacket(final PacketTypes type) {
        return new PacketTFBase().addByte(type.ordinal());
    }
    
    public enum PacketTypes
    {
        CONFIG_SYNC, 
        LEXICON_STUDY, 
        LEXICON_TRANSMUTE;
    }
}
