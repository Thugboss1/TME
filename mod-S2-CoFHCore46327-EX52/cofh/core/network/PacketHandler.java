// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.network;

import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.network.Packet;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.FMLOutboundHandler;
import net.minecraftforge.fml.common.FMLLog;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.IThreadListener;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.network.INetHandler;
import cofh.CoFHCore;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.Unpooled;
import java.util.List;
import io.netty.channel.ChannelHandlerContext;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import java.util.LinkedList;
import net.minecraftforge.fml.common.network.FMLEmbeddedChannel;
import net.minecraftforge.fml.relauncher.Side;
import java.util.EnumMap;
import io.netty.channel.ChannelHandler;
import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;
import io.netty.handler.codec.MessageToMessageCodec;

@ChannelHandler.Sharable
public class PacketHandler extends MessageToMessageCodec<FMLProxyPacket, PacketBase>
{
    public static final PacketHandler INSTANCE;
    private EnumMap<Side, FMLEmbeddedChannel> channels;
    private final LinkedList<Class<? extends PacketBase>> packets;
    private boolean isPostInitialised;
    
    public PacketHandler() {
        this.packets = new LinkedList<Class<? extends PacketBase>>();
        this.isPostInitialised = false;
    }
    
    public static void preInit() {
        PacketHandler.INSTANCE.channels = NetworkRegistry.INSTANCE.newChannel("CoFH", new ChannelHandler[] { (ChannelHandler)PacketHandler.INSTANCE });
    }
    
    public static void postInit() {
        if (PacketHandler.INSTANCE.isPostInitialised) {
            return;
        }
        PacketHandler.INSTANCE.isPostInitialised = true;
        PacketHandler.INSTANCE.packets.sort((packetClass1, packetClass2) -> {
            int com = String.CASE_INSENSITIVE_ORDER.compare(packetClass1.getCanonicalName(), packetClass2.getCanonicalName());
            if (com == 0) {
                com = packetClass1.getCanonicalName().compareTo(packetClass2.getCanonicalName());
            }
            return com;
        });
    }
    
    protected void encode(final ChannelHandlerContext ctx, final PacketBase msg, final List<Object> out) throws Exception {
        final ByteBuf buffer = Unpooled.buffer();
        final Class<? extends PacketBase> packetClass = msg.getClass();
        if (!this.packets.contains(msg.getClass())) {
            throw new NullPointerException("No Packet Registered for: " + msg.getClass().getCanonicalName());
        }
        final byte discriminator = (byte)this.packets.indexOf(packetClass);
        buffer.writeByte((int)discriminator);
        msg.encodeInto(ctx, buffer);
        final FMLProxyPacket proxyPacket = new FMLProxyPacket(new PacketBuffer(buffer.copy()), (String)ctx.channel().attr(NetworkRegistry.FML_CHANNEL).get());
        out.add(proxyPacket);
    }
    
    protected void decode(final ChannelHandlerContext ctx, final FMLProxyPacket msg, final List<Object> out) throws Exception {
        final ByteBuf payload = msg.payload();
        final byte discriminator = payload.readByte();
        final Class<? extends PacketBase> packetClass = this.packets.get(discriminator);
        if (packetClass == null) {
            throw new NullPointerException("No packet registered for discriminator: " + discriminator);
        }
        final PacketBase pkt = (PacketBase)packetClass.newInstance();
        pkt.decodeInto(ctx, payload.slice());
        switch ((Side)ctx.channel().attr(NetworkRegistry.CHANNEL_SOURCE).get()) {
            case CLIENT: {
                final EntityPlayer player = CoFHCore.proxy.getClientPlayer();
                this.handlePacketClient(pkt, player);
                break;
            }
            case SERVER: {
                final INetHandler netHandler = (INetHandler)ctx.channel().attr(NetworkRegistry.NET_HANDLER).get();
                final EntityPlayer player = (EntityPlayer)((NetHandlerPlayServer)netHandler).field_147369_b;
                this.handlePacketServer(pkt, player);
                break;
            }
        }
    }
    
    private void handlePacketClient(final PacketBase packet, final EntityPlayer player) {
        final IThreadListener threadListener = CoFHCore.proxy.getClientListener();
        if (!threadListener.func_152345_ab()) {
            threadListener.func_152344_a(() -> this.handlePacketClient(packet, player));
        }
        else {
            packet.handleClientSide(player);
        }
    }
    
    private void handlePacketServer(final PacketBase packet, final EntityPlayer player) {
        final IThreadListener threadListener = CoFHCore.proxy.getServerListener();
        if (!threadListener.func_152345_ab()) {
            threadListener.func_152344_a(() -> this.handlePacketServer(packet, player));
        }
        else {
            packet.handleServerSide(player);
        }
    }
    
    private void injectPacket(final byte[] data) throws Exception {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            throw new RuntimeException("Packet hack only works for the client end.");
        }
        final ByteBuf buf = Unpooled.copiedBuffer(data);
        final byte discriminator = buf.readByte();
        final Class<? extends PacketBase> packetClass = this.packets.get(discriminator);
        if (packetClass == null) {
            throw new NullPointerException("No packet registered for discriminator: " + discriminator);
        }
        final PacketBase pkt = (PacketBase)packetClass.newInstance();
        pkt.decodeInto(null, buf.slice());
        this.handlePacketClient(pkt, CoFHCore.proxy.getClientPlayer());
    }
    
    public boolean registerPacket(final Class<? extends PacketBase> packet) {
        if (this.packets.size() > 256) {
            return false;
        }
        if (this.packets.contains(packet)) {
            return false;
        }
        if (this.isPostInitialised) {
            return false;
        }
        this.packets.add(packet);
        return true;
    }
    
    public static void handleNBTPacket(final NBTTagCompound tagCompound) {
        try {
            PacketHandler.INSTANCE.injectPacket(tagCompound.func_74770_j("CoFH:data"));
        }
        catch (final Exception e) {
            FMLLog.severe("Unable to handle CoFH packet!", new Object[0]);
            e.printStackTrace();
        }
    }
    
    public static void sendToAll(final PacketBase message) {
        PacketHandler.INSTANCE.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.ALL);
        PacketHandler.INSTANCE.channels.get(Side.SERVER).writeAndFlush((Object)message);
    }
    
    public static void sendTo(final PacketBase message, final EntityPlayerMP player) {
        PacketHandler.INSTANCE.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.PLAYER);
        PacketHandler.INSTANCE.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)player);
        PacketHandler.INSTANCE.channels.get(Side.SERVER).writeAndFlush((Object)message);
    }
    
    public static void sendTo(final PacketBase message, final EntityPlayer player) {
        PacketHandler.INSTANCE.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.PLAYER);
        PacketHandler.INSTANCE.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)player);
        PacketHandler.INSTANCE.channels.get(Side.SERVER).writeAndFlush((Object)message);
    }
    
    public static void sendToAllAround(final PacketBase message, final NetworkRegistry.TargetPoint point) {
        PacketHandler.INSTANCE.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.ALLAROUNDPOINT);
        PacketHandler.INSTANCE.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)point);
        PacketHandler.INSTANCE.channels.get(Side.SERVER).writeAndFlush((Object)message);
    }
    
    public static void sendToAllAround(final PacketBase message, final TileEntity theTile) {
        PacketHandler.INSTANCE.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.ALLAROUNDPOINT);
        PacketHandler.INSTANCE.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)new NetworkRegistry.TargetPoint(theTile.func_145831_w().field_73011_w.getDimension(), (double)theTile.func_174877_v().func_177958_n(), (double)theTile.func_174877_v().func_177956_o(), (double)theTile.func_174877_v().func_177952_p(), 192.0));
        PacketHandler.INSTANCE.channels.get(Side.SERVER).writeAndFlush((Object)message);
    }
    
    public static void sendToAllAround(final PacketBase message, final World world, final int x, final int y, final int z) {
        PacketHandler.INSTANCE.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.ALLAROUNDPOINT);
        PacketHandler.INSTANCE.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), (double)x, (double)y, (double)z, 192.0));
        PacketHandler.INSTANCE.channels.get(Side.SERVER).writeAndFlush((Object)message);
    }
    
    public static void sendToDimension(final PacketBase message, final int dimensionId) {
        PacketHandler.INSTANCE.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.DIMENSION);
        PacketHandler.INSTANCE.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)dimensionId);
        PacketHandler.INSTANCE.channels.get(Side.SERVER).writeAndFlush((Object)message);
    }
    
    public static void sendToServer(final PacketBase message) {
        PacketHandler.INSTANCE.channels.get(Side.CLIENT).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.TOSERVER);
        PacketHandler.INSTANCE.channels.get(Side.CLIENT).writeAndFlush((Object)message);
    }
    
    public static Packet toMCPacket(final PacketBase packet) {
        return PacketHandler.INSTANCE.channels.get(FMLCommonHandler.instance().getEffectiveSide()).generatePacketFrom((Object)packet);
    }
    
    public static NBTTagCompound toNBTTag(final PacketBase packetBase, final NBTTagCompound inputTag) {
        final ByteBuf buf = Unpooled.buffer();
        final byte discriminator = (byte)PacketHandler.INSTANCE.packets.indexOf(packetBase.getClass());
        buf.writeByte((int)discriminator);
        packetBase.encodeInto(null, buf);
        inputTag.func_74773_a("CoFH:data", buf.array());
        return inputTag;
    }
    
    public static SPacketUpdateTileEntity toTilePacket(final PacketBase packet, final BlockPos pos) {
        return new SPacketUpdateTileEntity(pos, 0, toNBTTag(packet, new NBTTagCompound()));
    }
    
    static {
        INSTANCE = new PacketHandler();
    }
}
