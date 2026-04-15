// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.world.DimensionType;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import java.util.function.Supplier;
import io.netty.util.collection.IntObjectHashMap;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import java.util.HashMap;

public class PacketChannel
{
    private static final HashMap<String, PacketChannel> NAME_TO_CHANNEL;
    private final SimpleNetworkWrapper channel;
    private final String name;
    private int index;
    private final HashMap<Class<? extends BasePacket>, Integer> packet_to_index;
    private final IntObjectHashMap<Supplier<? extends BasePacket>> index_to_packet;
    private final HashMap<Class<? extends BasePacket>, Boolean> packet_to_queued;
    
    public static PacketChannel create(final String modid, final String registryName) {
        if (modid == null || modid.isEmpty()) {
            throw new IllegalArgumentException("Modid must not be null!");
        }
        if (registryName == null) {
            throw new IllegalArgumentException("Registry name must not be null!");
        }
        return new PacketChannel(modid, registryName);
    }
    
    public static PacketChannel create(final String modid) {
        return create(modid, "main");
    }
    
    @Deprecated
    public static PacketChannel create() {
        final ModContainer modContainer = Loader.instance().activeModContainer();
        return create((modContainer == null) ? "unknown" : modContainer.getModId(), "main");
    }
    
    private PacketChannel(final String modid, final String name) {
        this.index = 0;
        this.packet_to_index = new HashMap<Class<? extends BasePacket>, Integer>();
        this.index_to_packet = (IntObjectHashMap<Supplier<? extends BasePacket>>)new IntObjectHashMap();
        this.packet_to_queued = new HashMap<Class<? extends BasePacket>, Boolean>();
        this.name = new ResourceLocation(modid, name).toString();
        (this.channel = NetworkRegistry.INSTANCE.newSimpleChannel(this.name)).registerMessage((IMessageHandler)new InternalPacket(this), (Class)InternalPacket.class, 0, Side.SERVER);
        this.channel.registerMessage((IMessageHandler)new InternalPacket(this), (Class)InternalPacket.class, 1, Side.CLIENT);
        PacketChannel.NAME_TO_CHANNEL.put(this.name, this);
    }
    
    public <T extends BasePacket> void registerMessage(final Class<T> packetClass, final Supplier<T> packetSupplier, final boolean shouldBeQueued) {
        if (this.packet_to_index.containsKey(packetClass)) {
            throw new IllegalArgumentException("Class '" + packetClass + "' has already been registered!");
        }
        final int index = this.index++;
        this.packet_to_index.put(packetClass, index);
        this.index_to_packet.put(index, (Object)packetSupplier);
        this.packet_to_queued.put(packetClass, shouldBeQueued);
    }
    
    public void sendToServer(final BasePacket packet) {
        this.checkRegistration(packet);
        this.channel.sendToServer((IMessage)new InternalPacket(this).setPacket(packet));
    }
    
    public void sendToPlayer(final EntityPlayer player, final BasePacket packet) {
        if (!(player instanceof EntityPlayerMP)) {
            throw new IllegalStateException("This must only be called server-side!");
        }
        this.checkRegistration(packet);
        this.channel.sendTo((IMessage)new InternalPacket(this).setPacket(packet), (EntityPlayerMP)player);
    }
    
    public void sendToAllPlayers(final BasePacket packet) {
        this.checkRegistration(packet);
        this.channel.sendToAll((IMessage)new InternalPacket(this).setPacket(packet));
    }
    
    public void sendToDimension(final DimensionType dimension, final BasePacket packet) {
        this.checkRegistration(packet);
        this.channel.sendToDimension((IMessage)new InternalPacket(this).setPacket(packet), dimension.func_186068_a());
    }
    
    public void sendToDimension(final World world, final BasePacket packet) {
        if (world.field_72995_K) {
            throw new IllegalStateException("This must only be called server-side!");
        }
        this.sendToDimension(world.field_73011_w.func_186058_p(), packet);
    }
    
    public void sendToAllTrackingEntity(final Entity entity, final BasePacket packet) {
        if (entity.field_70170_p.field_72995_K) {
            throw new IllegalStateException("This must only be called server-side!");
        }
        this.checkRegistration(packet);
        this.channel.sendToAllTracking((IMessage)new InternalPacket(this).setPacket(packet), entity);
    }
    
    public void sendToAllNear(final DimensionType world, final double x, final double y, final double z, final double radius, final BasePacket packet) {
        this.checkRegistration(packet);
        this.channel.sendToAllAround((IMessage)new InternalPacket(this).setPacket(packet), new NetworkRegistry.TargetPoint(world.func_186068_a(), x, y, z, radius));
    }
    
    public void sendToAllNear(final DimensionType world, final BlockPos pos, final double radius, final BasePacket packet) {
        this.sendToAllNear(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, radius, packet);
    }
    
    public void sendToAllNear(final World world, final double x, final double y, final double z, final double radius, final BasePacket packet) {
        if (world.field_72995_K) {
            throw new IllegalStateException("This must only be called server-side!");
        }
        this.sendToAllNear(world.field_73011_w.func_186058_p(), x, y, z, radius, packet);
    }
    
    public void sendToAllNear(final World world, final BlockPos pos, final double radius, final BasePacket packet) {
        if (world.field_72995_K) {
            throw new IllegalStateException("This must only be called server-side!");
        }
        this.sendToAllNear(world.field_73011_w.func_186058_p(), pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, radius, packet);
    }
    
    private void checkRegistration(final BasePacket packet) {
        if (!this.packet_to_index.containsKey(packet.getClass())) {
            throw new IllegalArgumentException("Tried to send unregistered packet '" + packet.getClass() + "'!");
        }
    }
    
    private void write(final BasePacket packet, final PacketBuffer buffer) {
        final int index = this.packet_to_index.get(packet.getClass());
        buffer.writeInt(index);
        packet.write(buffer);
    }
    
    private BasePacket read(final PacketBuffer buffer) {
        final int index = buffer.readInt();
        if (!this.index_to_packet.containsKey(index)) {
            throw new IllegalStateException("Received an unregistered packet with index '" + index + "'!");
        }
        final BasePacket packet = ((Supplier)this.index_to_packet.get(index)).get();
        packet.read(buffer);
        return packet;
    }
    
    private void handle(final BasePacket packet, final MessageContext messageContext) {
        final PacketContext context = new PacketContext(messageContext);
        if (packet.verify(context)) {
            if (this.packet_to_queued.get(packet.getClass())) {
                context.queueTask(() -> packet.handle(context));
            }
            else {
                packet.handle(context);
            }
        }
    }
    
    static {
        NAME_TO_CHANNEL = new HashMap<String, PacketChannel>();
    }
    
    @Deprecated
    public static class InternalPacket implements IMessage, IMessageHandler<InternalPacket, IMessage>
    {
        private PacketChannel channel;
        private BasePacket packet;
        
        public InternalPacket() {
        }
        
        public InternalPacket(final PacketChannel channel) {
            this.channel = channel;
        }
        
        private InternalPacket setPacket(final BasePacket packet) {
            this.packet = packet;
            return this;
        }
        
        public void fromBytes(final ByteBuf buffer) {
            final PacketBuffer packetBuffer = new PacketBuffer(buffer);
            this.channel = PacketChannel.NAME_TO_CHANNEL.get(packetBuffer.func_150789_c(32767));
            if (this.channel == null) {
                throw new IllegalStateException("Couldn't find received channel name!");
            }
            this.packet = this.channel.read(packetBuffer);
        }
        
        public void toBytes(final ByteBuf buffer) {
            final PacketBuffer packetBuffer = new PacketBuffer(buffer);
            packetBuffer.func_180714_a(this.channel.name);
            this.channel.write(this.packet, packetBuffer);
        }
        
        public IMessage onMessage(final InternalPacket message, final MessageContext context) {
            this.channel.handle(message.packet, context);
            return null;
        }
    }
}
