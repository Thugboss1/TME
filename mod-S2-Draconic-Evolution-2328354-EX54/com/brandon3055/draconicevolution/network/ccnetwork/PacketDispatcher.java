// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.network.ccnetwork;

import codechicken.lib.packet.PacketCustom;

public class PacketDispatcher
{
    public static final String NET_CHANNEL = "DEPCChannel";
    
    public static void dispatchToggleDislocators() {
        final PacketCustom packet = new PacketCustom((Object)"DEPCChannel", 1);
        packet.sendToServer();
    }
    
    public static void dispatchToolProfileChange(final boolean armor) {
        final PacketCustom packet = new PacketCustom((Object)"DEPCChannel", 2);
        packet.writeBoolean(armor);
        packet.sendToServer();
    }
    
    public static void dispatchCycleDigAOE(final boolean depth) {
        final PacketCustom packet = new PacketCustom((Object)"DEPCChannel", 3);
        packet.writeBoolean(depth);
        packet.sendToServer();
    }
    
    public static void dispatchCycleAttackAOE(final boolean reverse) {
        final PacketCustom packet = new PacketCustom((Object)"DEPCChannel", 4);
        packet.writeBoolean(reverse);
        packet.sendToServer();
    }
    
    public static void dispatchToggleShields() {
        final PacketCustom packet = new PacketCustom((Object)"DEPCChannel", 5);
        packet.sendToServer();
    }
}
