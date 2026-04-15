// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.network;

import net.minecraft.network.Packet;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.FMLCommonHandler;
import com.bloodnbonesgaming.lib.exception.MessageAlreadyRegisteredException;
import com.google.common.collect.Sets;
import gnu.trove.map.hash.TByteObjectHashMap;
import gnu.trove.map.hash.TObjectByteHashMap;
import com.google.common.collect.Maps;
import java.util.Set;
import java.util.BitSet;
import gnu.trove.map.TByteObjectMap;
import gnu.trove.map.TObjectByteMap;
import net.minecraftforge.fml.relauncher.Side;
import java.util.Map;

public class NetworkManager
{
    public static final NetworkManager INSTANCE;
    final Map<Side, TObjectByteMap<Class<? extends ConsumableMessage>>> discriminators;
    final Map<Side, TByteObjectMap<Class<? extends ConsumableMessage>>> discriminatorsR;
    private final BNBSimpleNetworkWrapper serverToClient;
    private final BNBSimpleNetworkWrapper clientToServer;
    private final Map<Side, BitSet> indicesMap;
    final Map<Side, Set<MessageConsumer>> consumers;
    
    private NetworkManager() {
        this.discriminators = Maps.newEnumMap((Class)Side.class);
        this.discriminatorsR = Maps.newEnumMap((Class)Side.class);
        this.serverToClient = new BNBSimpleNetworkWrapper("BNBServerToClient", Side.CLIENT);
        this.clientToServer = new BNBSimpleNetworkWrapper("BNBClientToServer", Side.SERVER);
        this.indicesMap = Maps.newEnumMap((Class)Side.class);
        this.consumers = Maps.newEnumMap((Class)Side.class);
        this.indicesMap.put(Side.CLIENT, new BitSet(256));
        this.indicesMap.put(Side.SERVER, new BitSet(256));
        this.discriminators.put(Side.SERVER, (TObjectByteMap<Class<? extends ConsumableMessage>>)new TObjectByteHashMap());
        this.discriminators.put(Side.CLIENT, (TObjectByteMap<Class<? extends ConsumableMessage>>)new TObjectByteHashMap());
        this.discriminatorsR.put(Side.SERVER, (TByteObjectMap<Class<? extends ConsumableMessage>>)new TByteObjectHashMap());
        this.discriminatorsR.put(Side.CLIENT, (TByteObjectMap<Class<? extends ConsumableMessage>>)new TByteObjectHashMap());
        this.consumers.put(Side.SERVER, Sets.newHashSet());
        this.consumers.put(Side.CLIENT, Sets.newHashSet());
    }
    
    public byte registerMessage(final Side side, final Class<? extends ConsumableMessage> messageClass) throws MessageAlreadyRegisteredException {
        final byte disc = (byte)this.indicesMap.get(side).nextClearBit(0);
        if (disc < 0 || disc > 127) {
            throw new RuntimeException(String.format("No more discriminator bytes left on side %s!", side));
        }
        if (side == Side.SERVER) {
            this.clientToServer.registerMessage(messageClass, disc, side);
        }
        else {
            this.serverToClient.registerMessage(messageClass, disc, side);
        }
        this.indicesMap.get(side).set(disc);
        this.discriminators.get(side).put((Object)messageClass, disc);
        return disc;
    }
    
    public byte registerMessage(final Class<? extends ConsumableMessage> messageClass) throws MessageAlreadyRegisteredException {
        return this.registerMessage(FMLCommonHandler.instance().getEffectiveSide(), messageClass);
    }
    
    public byte findDiscriminator(final Side side, final Class<? extends ConsumableMessage> messageClass) {
        final TObjectByteMap map = this.discriminators.get(side);
        final byte disc = map.get((Object)messageClass);
        return (byte)((disc == map.getNoEntryValue()) ? -1 : disc);
    }
    
    public byte findDiscriminator(final Class<? extends ConsumableMessage> messageClass) {
        return this.findDiscriminator(FMLCommonHandler.instance().getEffectiveSide(), messageClass);
    }
    
    public Class<?> findClass(final Side side, final byte discriminator) {
        if (!this.isDiscriminatorInUse(side, discriminator)) {
            return null;
        }
        return (Class)this.discriminatorsR.get(side).get(discriminator);
    }
    
    public Class<?> findClass(final byte discriminator) {
        return this.findClass(FMLCommonHandler.instance().getEffectiveSide(), discriminator);
    }
    
    public boolean isDiscriminatorInUse(final Side side, final byte discriminator) {
        return this.indicesMap.get(side).get(discriminator);
    }
    
    public void registerConsumer(final Side side, final MessageConsumer consumer) {
        this.consumers.get(side).add(consumer);
    }
    
    public void sendToClient(final IMessage message, final EntityPlayerMP player) {
        this.serverToClient.sendTo(message, player);
    }
    
    public void sendToAllClientsAround(final IMessage message, final NetworkRegistry.TargetPoint point) {
        this.serverToClient.sendToAllAround(message, point);
    }
    
    public void sendToAllClients(final IMessage message) {
        this.serverToClient.sendToAll(message);
    }
    
    public void sendToDimension(final IMessage message, final int dimensionId) {
        this.serverToClient.sendToDimension(message, dimensionId);
    }
    
    public void sendToServer(final IMessage message) {
        this.clientToServer.sendToServer(message);
    }
    
    public Packet toPacket(final IMessage message) {
        return this.serverToClient.getPacketFrom(message);
    }
    
    static {
        INSTANCE = new NetworkManager();
    }
}
