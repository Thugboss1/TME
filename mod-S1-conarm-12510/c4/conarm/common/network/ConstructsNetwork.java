// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.network;

import c4.conarm.integrations.tinkertoolleveling.ConfigSyncLevelingPacket;
import slimeknights.tconstruct.common.TinkerNetwork;

public class ConstructsNetwork
{
    public static void init() {
        TinkerNetwork.instance.registerPacket((Class)ArmorStationSelectionPacket.class);
        TinkerNetwork.instance.registerPacket((Class)ArmorStationTextPacket.class);
        TinkerNetwork.instance.registerPacketServer((Class)AccessoryTogglePacket.class);
        TinkerNetwork.instance.registerPacketClient((Class)SetStepHeightPacket.class);
        TinkerNetwork.instance.registerPacketClient((Class)ConfigSyncLevelingPacket.class);
        TinkerNetwork.instance.registerPacketServer((Class)ArmorBouncedPacket.class);
    }
}
