// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.network;

import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketAvatarZapFx;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketStructureDivinerAction;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketMeatyOrbAction;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketMeteorbFx;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketDimensionalRipperFx;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketOreDivinerStop;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketOreDivinerSearch;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketMeteorbAction;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketLocalizedMessage;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketTileToClient;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketTileToServer;
import net.minecraftforge.fml.relauncher.Side;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketTimewinderAction;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class PacketHandler
{
    public static final SimpleNetworkWrapper INSTANCE;
    private static int packetId;
    
    private static int nextId() {
        return PacketHandler.packetId++;
    }
    
    public static void registerMessages() {
        PacketHandler.INSTANCE.registerMessage((Class)PacketTimewinderAction.Handler.class, (Class)PacketTimewinderAction.class, nextId(), Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((Class)PacketTileToServer.Handler.class, (Class)PacketTileToServer.class, nextId(), Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((Class)PacketTileToClient.Handler.class, (Class)PacketTileToClient.class, nextId(), Side.CLIENT);
        PacketHandler.INSTANCE.registerMessage((Class)PacketLocalizedMessage.Handler.class, (Class)PacketLocalizedMessage.class, nextId(), Side.CLIENT);
        PacketHandler.INSTANCE.registerMessage((Class)PacketMeteorbAction.Handler.class, (Class)PacketMeteorbAction.class, nextId(), Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((Class)PacketOreDivinerSearch.Handler.class, (Class)PacketOreDivinerSearch.class, nextId(), Side.CLIENT);
        PacketHandler.INSTANCE.registerMessage((Class)PacketOreDivinerStop.Handler.class, (Class)PacketOreDivinerStop.class, nextId(), Side.CLIENT);
        PacketHandler.INSTANCE.registerMessage((Class)PacketDimensionalRipperFx.Handler.class, (Class)PacketDimensionalRipperFx.class, nextId(), Side.CLIENT);
        PacketHandler.INSTANCE.registerMessage((Class)PacketMeteorbFx.Handler.class, (Class)PacketMeteorbFx.class, nextId(), Side.CLIENT);
        PacketHandler.INSTANCE.registerMessage((Class)PacketMeatyOrbAction.Handler.class, (Class)PacketMeatyOrbAction.class, nextId(), Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((Class)PacketStructureDivinerAction.Handler.class, (Class)PacketStructureDivinerAction.class, nextId(), Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((Class)PacketAvatarZapFx.Handler.class, (Class)PacketAvatarZapFx.class, nextId(), Side.CLIENT);
    }
    
    static {
        INSTANCE = NetworkRegistry.INSTANCE.newSimpleChannel("thaumicwonders");
        PacketHandler.packetId = 0;
    }
}
