// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.packet;

import net.minecraftforge.fml.common.network.FMLOutboundHandler;
import net.minecraftforge.fml.common.network.handshake.NetworkDispatcher;
import net.minecraftforge.fml.common.network.NetworkHandshakeEstablished;
import io.netty.channel.ChannelInboundHandlerAdapter;
import net.minecraft.server.MinecraftServer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.network.INetHandler;
import io.netty.channel.ChannelHandlerContext;
import com.google.common.collect.Maps;
import java.util.EnumMap;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.util.ReferenceCounted;
import io.netty.util.ByteProcessor;
import java.nio.channels.ScatteringByteChannel;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import io.netty.buffer.ByteBufAllocator;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import codechicken.lib.vec.Vector3;
import net.minecraft.util.ResourceLocation;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.world.WorldServer;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.Packet;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;
import java.util.zip.Deflater;
import io.netty.handler.codec.EncoderException;
import java.util.zip.Inflater;
import io.netty.buffer.Unpooled;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.ModContainer;
import io.netty.channel.ChannelHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.FMLEmbeddedChannel;
import net.minecraftforge.fml.relauncher.Side;
import io.netty.util.AttributeKey;
import codechicken.lib.data.MCDataOutput;
import codechicken.lib.data.MCDataInput;
import io.netty.buffer.ByteBuf;

public final class PacketCustom extends ByteBuf implements MCDataInput, MCDataOutput
{
    public static AttributeKey<CustomInboundHandler> cclHandler;
    private final ByteBuf buf;
    private String channel;
    private int type;
    
    public static FMLEmbeddedChannel getOrCreateChannel(final String channelName, final Side side) {
        if (!NetworkRegistry.INSTANCE.hasChannel(channelName, side)) {
            NetworkRegistry.INSTANCE.newChannel(channelName, new ChannelHandler[] { (ChannelHandler)new CustomInboundHandler() });
        }
        return NetworkRegistry.INSTANCE.getChannel(channelName, side);
    }
    
    public static String channelName(final Object channelKey) {
        if (channelKey instanceof String) {
            return (String)channelKey;
        }
        if (channelKey instanceof ModContainer) {
            final String s = ((ModContainer)channelKey).getModId();
            if (s.length() > 20) {
                throw new IllegalArgumentException("Mod ID (" + s + ") too long for use as channel (20 chars). Use a string identifier");
            }
            return s;
        }
        else {
            final ModContainer mc = FMLCommonHandler.instance().findContainerFor(channelKey);
            if (mc != null) {
                return mc.getModId();
            }
            throw new IllegalArgumentException("Invalid channel: " + channelKey);
        }
    }
    
    public static void assignHandler(final Object channelKey, final ICustomPacketHandler handler) {
        final String channelName = channelName(channelKey);
        final Side side = (handler instanceof ICustomPacketHandler.IServerPacketHandler) ? Side.SERVER : Side.CLIENT;
        final FMLEmbeddedChannel channel = getOrCreateChannel(channelName, side);
        ((CustomInboundHandler)channel.attr((AttributeKey)PacketCustom.cclHandler).get()).handlers.put(side, (side == Side.SERVER) ? new ServerInboundHandler(handler) : new ClientInboundHandler(handler));
    }
    
    public static void assignHandshakeHandler(final Object channelKey, final IHandshakeHandler handler) {
        final FMLEmbeddedChannel channel = getOrCreateChannel(channelName(channelKey), Side.SERVER);
        channel.pipeline().addLast(new ChannelHandler[] { (ChannelHandler)new HandshakeInboundHandler(handler) });
    }
    
    public PacketCustom(final ByteBuf payload) {
        final byte[] bytes = new byte[payload.readableBytes()];
        payload.readBytes(bytes);
        this.buf = Unpooled.wrappedBuffer(bytes);
        this.type = this.readUnsignedByte();
        if (this.type > 128) {
            this.decompress();
        }
        this.type &= 0x7F;
    }
    
    public PacketCustom(final Object channelKey, final int type) {
        this.buf = Unpooled.buffer();
        if (type <= 0 || type >= 128) {
            throw new IllegalArgumentException("Packet type: " + type + " is not within required 0 < t < 0x80");
        }
        this.channel = channelName(channelKey);
        this.writeByte(this.type = type);
    }
    
    private void decompress() {
        final Inflater inflater = new Inflater();
        try {
            final int len = this.readVarInt();
            final byte[] out = new byte[len];
            inflater.setInput(this.array(), this.readerIndex(), this.readableBytes());
            inflater.inflate(out);
            this.clear();
            this.writeArray(out);
        }
        catch (final Exception e) {
            throw new EncoderException((Throwable)e);
        }
        finally {
            inflater.end();
        }
    }
    
    private void do_compress() {
        final Deflater deflater = new Deflater();
        try {
            this.readerIndex(1);
            final int len = this.readableBytes();
            deflater.setInput(this.array(), this.readerIndex(), len);
            deflater.finish();
            final byte[] out = new byte[len];
            final int clen = deflater.deflate(out);
            if (clen >= len - 5 || !deflater.finished()) {
                return;
            }
            this.clear();
            this.writeByte(this.type | 0x80);
            this.writeVarInt(len);
            this.writeArray(out);
        }
        catch (final Exception e) {
            throw new EncoderException((Throwable)e);
        }
        finally {
            this.readerIndex(0);
            deflater.end();
        }
    }
    
    public boolean incoming() {
        return this.channel == null;
    }
    
    public int getType() {
        return this.type & 0x7F;
    }
    
    public PacketCustom compress() {
        if (this.incoming()) {
            throw new IllegalStateException("Tried to compress an incoming packet");
        }
        if ((this.type & 0x80) != 0x0) {
            throw new IllegalStateException("Packet already compressed");
        }
        this.type |= 0x80;
        return this;
    }
    
    public FMLProxyPacket toPacket() {
        if (this.incoming()) {
            throw new IllegalStateException("Tried to write an incoming packet");
        }
        if (this.readableBytes() > 32000 || (this.type & 0x80) != 0x0) {
            this.do_compress();
        }
        return new FMLProxyPacket(new PacketBuffer(this.copy()), this.channel);
    }
    
    public PacketBuffer toPacketBuffer() {
        return new PacketBuffer((ByteBuf)this);
    }
    
    public NBTTagCompound toNBTTag(final NBTTagCompound tagCompound) {
        tagCompound.func_74773_a("CCL:data", this.array());
        return tagCompound;
    }
    
    public NBTTagCompound toNBTTag() {
        final NBTTagCompound tagCompound = new NBTTagCompound();
        tagCompound.func_74773_a("CCL:data", this.array());
        return tagCompound;
    }
    
    public static PacketCustom fromNBTTag(final NBTTagCompound tagCompound) {
        return new PacketCustom(Unpooled.copiedBuffer(tagCompound.func_74770_j("CCL:data")));
    }
    
    public SPacketUpdateTileEntity toTilePacket(final BlockPos pos) {
        return new SPacketUpdateTileEntity(pos, 0, this.toNBTTag());
    }
    
    @SideOnly(Side.CLIENT)
    public static PacketCustom fromTilePacket(final SPacketUpdateTileEntity tilePacket) {
        return fromNBTTag(tilePacket.func_148857_g());
    }
    
    public void sendToPlayer(final EntityPlayer player) {
        sendToPlayer((Packet)this.toPacket(), player);
    }
    
    public static void sendToPlayer(final Packet packet, final EntityPlayer player) {
        if (player == null) {
            sendToClients(packet);
        }
        else {
            ((EntityPlayerMP)player).field_71135_a.func_147359_a(packet);
        }
    }
    
    public void sendToClients() {
        sendToClients((Packet)this.toPacket());
    }
    
    public static void sendToClients(final Packet packet) {
        FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_148540_a(packet);
    }
    
    public void sendPacketToAllAround(final BlockPos pos, final double range, final int dim) {
        this.sendPacketToAllAround(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), range, dim);
    }
    
    public void sendPacketToAllAround(final double x, final double y, final double z, final double range, final int dim) {
        sendToAllAround((Packet)this.toPacket(), x, y, z, range, dim);
    }
    
    public static void sendToAllAround(final Packet packet, final double x, final double y, final double z, final double range, final int dim) {
        FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_148543_a((EntityPlayer)null, x, y, z, range, dim, packet);
    }
    
    public void sendToDimension(final int dim) {
        sendToDimension((Packet)this.toPacket(), dim);
    }
    
    public static void sendToDimension(final Packet packet, final int dim) {
        FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_148537_a(packet, dim);
    }
    
    public void sendToChunk(final TileEntity tile) {
        this.sendToChunk(tile.func_145831_w(), tile.func_174877_v().func_177958_n() >> 4, tile.func_174877_v().func_177952_p() >> 4);
    }
    
    public void sendToChunk(final World world, final int chunkX, final int chunkZ) {
        sendToChunk((Packet)this.toPacket(), world, chunkX, chunkZ);
    }
    
    public static void sendToChunk(final Packet packet, final World world, final int chunkX, final int chunkZ) {
        final PlayerChunkMapEntry playerInstance = ((WorldServer)world).func_184164_w().func_187301_b(chunkX, chunkZ);
        if (playerInstance != null) {
            playerInstance.func_187267_a(packet);
        }
    }
    
    public void sendToOps() {
        sendToOps((Packet)this.toPacket());
    }
    
    public static void sendToOps(final Packet packet) {
        for (final EntityPlayerMP player : FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_181057_v()) {
            if (FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_152596_g(player.func_146103_bH())) {
                sendToPlayer(packet, (EntityPlayer)player);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void sendToServer() {
        sendToServer((Packet)this.toPacket());
    }
    
    @SideOnly(Side.CLIENT)
    public static void sendToServer(final Packet packet) {
        Minecraft.func_71410_x().func_147114_u().func_147297_a(packet);
    }
    
    public PacketCustom writeBoolean(final boolean b) {
        this.buf.writeBoolean(b);
        return this;
    }
    
    public PacketCustom writeByte(final int b) {
        this.buf.writeByte(b);
        return this;
    }
    
    public PacketCustom writeShort(final int s) {
        this.buf.writeShort(s);
        return this;
    }
    
    public PacketCustom writeInt(final int i) {
        this.buf.writeInt(i);
        return this;
    }
    
    public PacketCustom writeFloat(final float f) {
        this.buf.writeFloat(f);
        return this;
    }
    
    public PacketCustom writeDouble(final double d) {
        this.buf.writeDouble(d);
        return this;
    }
    
    public PacketCustom writeLong(final long l) {
        this.buf.writeLong(l);
        return this;
    }
    
    public PacketCustom writeChar(final char c) {
        this.buf.writeChar((int)c);
        return this;
    }
    
    public PacketCustom writeVarInt(final int i) {
        super.writeVarInt(i);
        return this;
    }
    
    public PacketCustom writeVarShort(final int s) {
        super.writeVarShort(s);
        return this;
    }
    
    public PacketCustom writeVarLong(final long l) {
        super.writeVarLong(l);
        return this;
    }
    
    public PacketCustom writeArray(final byte[] barray) {
        this.buf.writeBytes(barray);
        return this;
    }
    
    public PacketCustom writeString(final String s) {
        super.writeString(s);
        return this;
    }
    
    public PacketCustom writeUUID(final UUID uuid) {
        super.writeUUID(uuid);
        return this;
    }
    
    public PacketCustom writeEnum(final Enum<?> value) {
        super.writeEnum(value);
        return this;
    }
    
    public PacketCustom writeResourceLocation(final ResourceLocation location) {
        super.writeResourceLocation(location);
        return this;
    }
    
    public PacketCustom writePos(final BlockPos pos) {
        super.writePos(pos);
        return this;
    }
    
    public PacketCustom writeVector(final Vector3 vec) {
        super.writeVector(vec);
        return null;
    }
    
    public PacketCustom writeNBTTagCompound(final NBTTagCompound tag) {
        super.writeNBTTagCompound(tag);
        return this;
    }
    
    public PacketCustom writeItemStack(final ItemStack stack) {
        super.writeItemStack(stack);
        return this;
    }
    
    public PacketCustom writeFluidStack(final FluidStack liquid) {
        super.writeFluidStack(liquid);
        return this;
    }
    
    public short readUByte() {
        return this.buf.readUnsignedByte();
    }
    
    public double readDouble() {
        return this.buf.readDouble();
    }
    
    public float readFloat() {
        return this.buf.readFloat();
    }
    
    public boolean readBoolean() {
        return this.buf.readBoolean();
    }
    
    public char readChar() {
        return this.buf.readChar();
    }
    
    public long readLong() {
        return this.buf.readLong();
    }
    
    public int readInt() {
        return this.buf.readInt();
    }
    
    public short readShort() {
        return this.buf.readShort();
    }
    
    public int readUShort() {
        return this.buf.readUnsignedShort();
    }
    
    public byte readByte() {
        return this.buf.readByte();
    }
    
    public byte[] readArray(final int length) {
        final byte[] bytes = new byte[length];
        this.readBytes(bytes);
        return bytes;
    }
    
    public boolean hasMemoryAddress() {
        return this.buf.hasMemoryAddress();
    }
    
    public long memoryAddress() {
        return this.buf.memoryAddress();
    }
    
    public int capacity() {
        return this.buf.capacity();
    }
    
    public PacketCustom capacity(final int newCapacity) {
        this.buf.capacity(newCapacity);
        return this;
    }
    
    public int maxCapacity() {
        return this.buf.maxCapacity();
    }
    
    public ByteBufAllocator alloc() {
        return this.buf.alloc();
    }
    
    public ByteOrder order() {
        return this.buf.order();
    }
    
    public ByteBuf order(final ByteOrder endianness) {
        return this.buf.order(endianness);
    }
    
    public ByteBuf unwrap() {
        return this.buf;
    }
    
    public boolean isDirect() {
        return this.buf.isDirect();
    }
    
    public boolean isReadOnly() {
        return this.toPacketBuffer().isReadOnly();
    }
    
    public ByteBuf asReadOnly() {
        return this.buf.asReadOnly();
    }
    
    public int readerIndex() {
        return this.buf.readerIndex();
    }
    
    public ByteBuf readerIndex(final int readerIndex) {
        this.buf.readerIndex(readerIndex);
        return this;
    }
    
    public int writerIndex() {
        return this.buf.writerIndex();
    }
    
    public PacketCustom writerIndex(final int writerIndex) {
        this.buf.writerIndex(writerIndex);
        return this;
    }
    
    public PacketCustom setIndex(final int readerIndex, final int writerIndex) {
        this.buf.setIndex(readerIndex, writerIndex);
        return this;
    }
    
    public int readableBytes() {
        return this.buf.readableBytes();
    }
    
    public int writableBytes() {
        return this.buf.writableBytes();
    }
    
    public int maxWritableBytes() {
        return this.buf.maxWritableBytes();
    }
    
    public boolean isReadable() {
        return this.buf.isReadable();
    }
    
    public boolean isWritable() {
        return this.buf.isWritable();
    }
    
    public PacketCustom clear() {
        this.buf.clear();
        return this;
    }
    
    public PacketCustom markReaderIndex() {
        this.buf.markReaderIndex();
        return this;
    }
    
    public PacketCustom resetReaderIndex() {
        this.buf.resetReaderIndex();
        return this;
    }
    
    public PacketCustom markWriterIndex() {
        this.buf.markWriterIndex();
        return this;
    }
    
    public PacketCustom resetWriterIndex() {
        this.buf.resetWriterIndex();
        return this;
    }
    
    public PacketCustom discardReadBytes() {
        this.buf.discardReadBytes();
        return this;
    }
    
    public PacketCustom discardSomeReadBytes() {
        this.buf.discardSomeReadBytes();
        return this;
    }
    
    public PacketCustom ensureWritable(final int minWritableBytes) {
        this.buf.ensureWritable(minWritableBytes);
        return this;
    }
    
    public int ensureWritable(final int minWritableBytes, final boolean force) {
        return this.buf.ensureWritable(minWritableBytes, force);
    }
    
    public boolean getBoolean(final int index) {
        return this.buf.getBoolean(index);
    }
    
    public byte getByte(final int index) {
        return this.buf.getByte(index);
    }
    
    public short getUnsignedByte(final int index) {
        return this.buf.getUnsignedByte(index);
    }
    
    public short getShort(final int index) {
        return this.buf.getShort(index);
    }
    
    public short getShortLE(final int index) {
        return this.buf.getShortLE(index);
    }
    
    public int getUnsignedShort(final int index) {
        return this.buf.getUnsignedShort(index);
    }
    
    public int getUnsignedShortLE(final int index) {
        return this.buf.getUnsignedShortLE(index);
    }
    
    public int getMedium(final int index) {
        return this.buf.getMedium(index);
    }
    
    public int getMediumLE(final int index) {
        return this.buf.getMediumLE(index);
    }
    
    public int getUnsignedMedium(final int index) {
        return this.buf.getUnsignedMedium(index);
    }
    
    public int getUnsignedMediumLE(final int index) {
        return this.buf.getUnsignedShortLE(index);
    }
    
    public int getInt(final int index) {
        return this.buf.getInt(index);
    }
    
    public int getIntLE(final int index) {
        return this.buf.getIntLE(index);
    }
    
    public long getUnsignedInt(final int index) {
        return this.buf.getUnsignedInt(index);
    }
    
    public long getUnsignedIntLE(final int index) {
        return this.buf.getUnsignedIntLE(index);
    }
    
    public long getLong(final int index) {
        return this.buf.getLong(index);
    }
    
    public long getLongLE(final int index) {
        return this.buf.getLongLE(index);
    }
    
    public char getChar(final int index) {
        return this.buf.getChar(index);
    }
    
    public float getFloat(final int index) {
        return this.buf.getFloat(index);
    }
    
    public double getDouble(final int index) {
        return this.buf.getDouble(index);
    }
    
    public PacketCustom getBytes(final int index, final ByteBuf dst) {
        this.buf.getBytes(index, dst);
        return this;
    }
    
    public PacketCustom getBytes(final int index, final ByteBuf dst, final int length) {
        this.buf.getBytes(index, dst, length);
        return this;
    }
    
    public PacketCustom getBytes(final int index, final ByteBuf dst, final int dstIndex, final int length) {
        this.buf.getBytes(index, dst, dstIndex, length);
        return this;
    }
    
    public PacketCustom getBytes(final int index, final byte[] dst) {
        this.buf.getBytes(index, dst);
        return this;
    }
    
    public PacketCustom getBytes(final int index, final byte[] dst, final int dstIndex, final int length) {
        this.buf.getBytes(index, dst, dstIndex, length);
        return this;
    }
    
    public PacketCustom getBytes(final int index, final ByteBuffer dst) {
        this.buf.getBytes(index, dst);
        return this;
    }
    
    public PacketCustom getBytes(final int index, final OutputStream out, final int length) throws IOException {
        this.buf.getBytes(index, out, length);
        return this;
    }
    
    public int getBytes(final int index, final GatheringByteChannel out, final int length) throws IOException {
        return this.buf.getBytes(index, out, length);
    }
    
    public int getBytes(final int index, final FileChannel out, final long position, final int length) throws IOException {
        return this.buf.getBytes(index, out, position, length);
    }
    
    public CharSequence getCharSequence(final int index, final int length, final Charset charset) {
        return this.buf.getCharSequence(index, length, charset);
    }
    
    public PacketCustom setBoolean(final int index, final boolean value) {
        this.buf.setBoolean(index, value);
        return this;
    }
    
    public PacketCustom setByte(final int index, final int value) {
        this.buf.setByte(index, value);
        return this;
    }
    
    public PacketCustom setShort(final int index, final int value) {
        this.buf.setShort(index, value);
        return this;
    }
    
    public ByteBuf setShortLE(final int index, final int value) {
        return this.buf.setShortLE(index, value);
    }
    
    public PacketCustom setMedium(final int index, final int value) {
        this.buf.setMedium(index, value);
        return this;
    }
    
    public ByteBuf setMediumLE(final int index, final int value) {
        return this.buf.setMediumLE(index, value);
    }
    
    public PacketCustom setInt(final int index, final int value) {
        this.buf.setInt(index, value);
        return this;
    }
    
    public ByteBuf setIntLE(final int index, final int value) {
        return this.buf.setIntLE(index, value);
    }
    
    public PacketCustom setLong(final int index, final long value) {
        this.buf.setLong(index, value);
        return this;
    }
    
    public ByteBuf setLongLE(final int index, final long value) {
        return this.buf.setLong(index, value);
    }
    
    public PacketCustom setChar(final int index, final int value) {
        this.buf.setChar(index, value);
        return this;
    }
    
    public PacketCustom setFloat(final int index, final float value) {
        this.buf.setFloat(index, value);
        return this;
    }
    
    public PacketCustom setDouble(final int index, final double value) {
        this.buf.setDouble(index, value);
        return this;
    }
    
    public PacketCustom setBytes(final int index, final ByteBuf src) {
        this.buf.setBytes(index, src);
        return this;
    }
    
    public PacketCustom setBytes(final int index, final ByteBuf src, final int length) {
        this.buf.setBytes(index, src, length);
        return this;
    }
    
    public PacketCustom setBytes(final int index, final ByteBuf src, final int srcIndex, final int length) {
        this.buf.setBytes(index, src, srcIndex, length);
        return this;
    }
    
    public PacketCustom setBytes(final int index, final byte[] src) {
        this.buf.setBytes(index, src);
        return this;
    }
    
    public PacketCustom setBytes(final int index, final byte[] src, final int srcIndex, final int length) {
        this.buf.setBytes(index, src, srcIndex, length);
        return this;
    }
    
    public PacketCustom setBytes(final int index, final ByteBuffer src) {
        this.buf.setBytes(index, src);
        return this;
    }
    
    public int setBytes(final int index, final InputStream in, final int length) throws IOException {
        return this.buf.setBytes(index, in, length);
    }
    
    public int setBytes(final int index, final ScatteringByteChannel in, final int length) throws IOException {
        return this.buf.setBytes(index, in, length);
    }
    
    public int setBytes(final int index, final FileChannel in, final long position, final int length) throws IOException {
        return this.buf.setBytes(index, in, position, length);
    }
    
    public PacketCustom setZero(final int index, final int length) {
        this.buf.setZero(index, length);
        return this;
    }
    
    public int setCharSequence(final int index, final CharSequence sequence, final Charset charset) {
        return this.buf.setCharSequence(index, sequence, charset);
    }
    
    public short readUnsignedByte() {
        return this.buf.readUnsignedByte();
    }
    
    public int readUnsignedShort() {
        return this.buf.readUnsignedShort();
    }
    
    public int readUnsignedShortLE() {
        return this.buf.readUnsignedShortLE();
    }
    
    public int readMedium() {
        return this.buf.readMedium();
    }
    
    public int readMediumLE() {
        return this.buf.readMediumLE();
    }
    
    public int readUnsignedMedium() {
        return this.buf.readUnsignedMedium();
    }
    
    public int readUnsignedMediumLE() {
        return this.buf.readUnsignedMediumLE();
    }
    
    public long readUnsignedInt() {
        return this.buf.readUnsignedInt();
    }
    
    public long readUnsignedIntLE() {
        return this.buf.readUnsignedIntLE();
    }
    
    public ByteBuf readBytes(final int length) {
        return this.buf.readBytes(length);
    }
    
    public ByteBuf readSlice(final int length) {
        return this.buf.readSlice(length);
    }
    
    public ByteBuf readRetainedSlice(final int length) {
        return this.buf.readRetainedSlice(length);
    }
    
    public PacketCustom readBytes(final ByteBuf dst) {
        this.buf.readBytes(dst);
        return this;
    }
    
    public PacketCustom readBytes(final ByteBuf dst, final int length) {
        this.buf.readBytes(dst, length);
        return this;
    }
    
    public PacketCustom readBytes(final ByteBuf dst, final int dstIndex, final int length) {
        this.buf.readBytes(dst, dstIndex, length);
        return this;
    }
    
    public PacketCustom readBytes(final byte[] dst) {
        this.buf.readBytes(dst);
        return this;
    }
    
    public PacketCustom readBytes(final byte[] dst, final int dstIndex, final int length) {
        this.buf.readBytes(dst, dstIndex, length);
        return this;
    }
    
    public PacketCustom readBytes(final ByteBuffer dst) {
        this.buf.readBytes(dst);
        return this;
    }
    
    public PacketCustom readBytes(final OutputStream out, final int length) throws IOException {
        this.buf.readBytes(out, length);
        return this;
    }
    
    public int readBytes(final GatheringByteChannel out, final int length) throws IOException {
        return this.buf.readBytes(out, length);
    }
    
    public CharSequence readCharSequence(final int length, final Charset charset) {
        return this.buf.readCharSequence(length, charset);
    }
    
    public int readBytes(final FileChannel out, final long position, final int length) throws IOException {
        return this.buf.readBytes(out, position, length);
    }
    
    public PacketCustom skipBytes(final int length) {
        this.buf.skipBytes(length);
        return this;
    }
    
    public PacketCustom writeMedium(final int value) {
        this.buf.writeMedium(value);
        return this;
    }
    
    public ByteBuf writeMediumLE(final int value) {
        return this.buf.writeMediumLE(value);
    }
    
    public PacketCustom writeChar(final int value) {
        this.buf.writeChar(value);
        return this;
    }
    
    public PacketCustom writeBytes(final ByteBuf src) {
        this.buf.writeBytes(src);
        return this;
    }
    
    public PacketCustom writeBytes(final ByteBuf src, final int length) {
        this.buf.writeBytes(src, length);
        return this;
    }
    
    public PacketCustom writeBytes(final ByteBuf src, final int srcIndex, final int length) {
        this.buf.writeBytes(src, srcIndex, length);
        return this;
    }
    
    public PacketCustom writeBytes(final byte[] src) {
        this.buf.writeBytes(src);
        return this;
    }
    
    public PacketCustom writeBytes(final byte[] src, final int srcIndex, final int length) {
        this.buf.writeBytes(src, srcIndex, length);
        return this;
    }
    
    public PacketCustom writeBytes(final ByteBuffer src) {
        this.buf.writeBytes(src);
        return this;
    }
    
    public ByteBuf writeShortLE(final int value) {
        return this.buf.writeShortLE(value);
    }
    
    public ByteBuf writeLongLE(final long value) {
        return this.buf.writeLongLE(value);
    }
    
    public ByteBuf writeIntLE(final int value) {
        return this.buf.writeIntLE(value);
    }
    
    public short readShortLE() {
        return this.buf.readShortLE();
    }
    
    public int readIntLE() {
        return this.buf.readIntLE();
    }
    
    public long readLongLE() {
        return this.buf.readLong();
    }
    
    public int writeBytes(final InputStream in, final int length) throws IOException {
        return this.buf.writeBytes(in, length);
    }
    
    public int writeBytes(final ScatteringByteChannel in, final int length) throws IOException {
        return this.buf.writeBytes(in, length);
    }
    
    public int writeBytes(final FileChannel in, final long position, final int length) throws IOException {
        return this.buf.writeBytes(in, position, length);
    }
    
    public PacketCustom writeZero(final int length) {
        this.buf.writeZero(length);
        return this;
    }
    
    public int writeCharSequence(final CharSequence sequence, final Charset charset) {
        return this.buf.writeCharSequence(sequence, charset);
    }
    
    public int indexOf(final int fromIndex, final int toIndex, final byte value) {
        return this.buf.indexOf(fromIndex, toIndex, value);
    }
    
    public int bytesBefore(final byte value) {
        return this.buf.bytesBefore(value);
    }
    
    public int bytesBefore(final int length, final byte value) {
        return this.buf.bytesBefore(length, value);
    }
    
    public int bytesBefore(final int index, final int length, final byte value) {
        return this.buf.bytesBefore(index, length, value);
    }
    
    public int forEachByte(final ByteProcessor processor) {
        return this.buf.forEachByte(processor);
    }
    
    public int forEachByte(final int index, final int length, final ByteProcessor processor) {
        return this.buf.forEachByte(index, length, processor);
    }
    
    public int forEachByteDesc(final ByteProcessor processor) {
        return this.buf.forEachByteDesc(processor);
    }
    
    public int forEachByteDesc(final int index, final int length, final ByteProcessor processor) {
        return this.buf.forEachByteDesc(index, length, processor);
    }
    
    public ByteBuf copy() {
        return this.buf.copy();
    }
    
    public ByteBuf copy(final int index, final int length) {
        return this.buf.copy(index, length);
    }
    
    public ByteBuf slice() {
        return this.buf.slice();
    }
    
    public ByteBuf retainedSlice() {
        return this.buf.retainedSlice();
    }
    
    public ByteBuf slice(final int index, final int length) {
        return this.buf.slice(index, length);
    }
    
    public ByteBuf retainedSlice(final int index, final int length) {
        return this.buf.retainedSlice(index, length);
    }
    
    public ByteBuf duplicate() {
        return this.buf.duplicate();
    }
    
    public ByteBuf retainedDuplicate() {
        return this.buf.retainedDuplicate();
    }
    
    public int nioBufferCount() {
        return this.buf.nioBufferCount();
    }
    
    public ByteBuffer nioBuffer() {
        return this.buf.nioBuffer();
    }
    
    public ByteBuffer nioBuffer(final int index, final int length) {
        return this.buf.nioBuffer(index, length);
    }
    
    public ByteBuffer[] nioBuffers() {
        return this.buf.nioBuffers();
    }
    
    public ByteBuffer[] nioBuffers(final int index, final int length) {
        return this.buf.nioBuffers(index, length);
    }
    
    public ByteBuffer internalNioBuffer(final int index, final int length) {
        return this.buf.internalNioBuffer(index, length);
    }
    
    public boolean hasArray() {
        return this.buf.hasArray();
    }
    
    public byte[] array() {
        return this.buf.array();
    }
    
    public int arrayOffset() {
        return this.buf.arrayOffset();
    }
    
    public String toString(final Charset charset) {
        return this.buf.toString(charset);
    }
    
    public String toString(final int index, final int length, final Charset charset) {
        return this.buf.toString(index, length, charset);
    }
    
    public int hashCode() {
        return this.buf.hashCode();
    }
    
    public boolean equals(final Object obj) {
        return this.buf.equals(obj);
    }
    
    public int compareTo(final ByteBuf buffer) {
        return this.buf.compareTo(buffer);
    }
    
    public String toString() {
        return String.format("%s{ %s }", this.getClass().getName(), this.buf.toString());
    }
    
    public PacketCustom retain(final int increment) {
        this.buf.retain(increment);
        return this;
    }
    
    public PacketCustom retain() {
        this.buf.retain();
        return this;
    }
    
    public ByteBuf touch() {
        return this.buf.touch();
    }
    
    public ByteBuf touch(final Object hint) {
        return this.buf.touch();
    }
    
    public boolean isReadable(final int size) {
        return this.buf.isReadable(size);
    }
    
    public boolean isWritable(final int size) {
        return this.buf.isWritable(size);
    }
    
    public int refCnt() {
        return this.buf.refCnt();
    }
    
    public boolean release() {
        return this.buf.release();
    }
    
    public boolean release(final int decrement) {
        return this.buf.release(decrement);
    }
    
    static {
        PacketCustom.cclHandler = (AttributeKey<CustomInboundHandler>)AttributeKey.valueOf("ccl:handler");
    }
    
    @ChannelHandler.Sharable
    public static class CustomInboundHandler extends SimpleChannelInboundHandler<FMLProxyPacket>
    {
        public EnumMap<Side, CustomHandler> handlers;
        
        public CustomInboundHandler() {
            this.handlers = Maps.newEnumMap((Class)Side.class);
        }
        
        public void handlerAdded(final ChannelHandlerContext ctx) throws Exception {
            super.handlerAdded(ctx);
            ctx.channel().attr((AttributeKey)PacketCustom.cclHandler).set((Object)this);
        }
        
        protected void channelRead0(final ChannelHandlerContext ctx, final FMLProxyPacket msg) throws Exception {
            this.handlers.get(ctx.channel().attr(NetworkRegistry.CHANNEL_SOURCE).get()).handle((INetHandler)ctx.channel().attr(NetworkRegistry.NET_HANDLER).get(), (String)ctx.channel().attr(NetworkRegistry.FML_CHANNEL).get(), new PacketCustom(msg.payload()));
        }
    }
    
    public static class ClientInboundHandler implements CustomHandler
    {
        private ICustomPacketHandler.IClientPacketHandler handler;
        
        public ClientInboundHandler(final ICustomPacketHandler handler) {
            this.handler = (ICustomPacketHandler.IClientPacketHandler)handler;
        }
        
        @Override
        public void handle(final INetHandler netHandler, final String channel, final PacketCustom packet) {
            if (netHandler instanceof INetHandlerPlayClient) {
                final Minecraft mc = Minecraft.func_71410_x();
                if (!mc.func_152345_ab()) {
                    mc.func_152344_a(() -> this.handle(netHandler, channel, packet));
                }
                else {
                    this.handler.handlePacket(packet, mc, (INetHandlerPlayClient)netHandler);
                }
            }
            else {
                System.err.println("Invalid INetHandler for PacketCustom on channel: " + channel);
            }
        }
    }
    
    public static class ServerInboundHandler implements CustomHandler
    {
        private ICustomPacketHandler.IServerPacketHandler handler;
        
        public ServerInboundHandler(final ICustomPacketHandler handler) {
            this.handler = (ICustomPacketHandler.IServerPacketHandler)handler;
        }
        
        @Override
        public void handle(final INetHandler netHandler, final String channel, final PacketCustom packet) {
            if (netHandler instanceof NetHandlerPlayServer) {
                final MinecraftServer mc = FMLCommonHandler.instance().getMinecraftServerInstance();
                if (!mc.func_152345_ab()) {
                    mc.func_152344_a(() -> this.handle(netHandler, channel, packet));
                }
                else {
                    this.handler.handlePacket(packet, ((NetHandlerPlayServer)netHandler).field_147369_b, (INetHandlerPlayServer)netHandler);
                }
            }
            else {
                System.err.println("Invalid INetHandler for PacketCustom on channel: " + channel);
            }
        }
    }
    
    public static class HandshakeInboundHandler extends ChannelInboundHandlerAdapter
    {
        public IHandshakeHandler handler;
        
        public HandshakeInboundHandler(final IHandshakeHandler handler) {
            this.handler = handler;
        }
        
        public void userEventTriggered(final ChannelHandlerContext ctx, final Object evt) throws Exception {
            if (evt instanceof NetworkHandshakeEstablished) {
                final INetHandler netHandler = ((NetworkDispatcher)ctx.channel().attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).get()).getNetHandler();
                if (netHandler instanceof NetHandlerPlayServer) {
                    this.handler.handshakeReceived((NetHandlerPlayServer)netHandler);
                }
            }
            else {
                ctx.fireUserEventTriggered(evt);
            }
        }
    }
    
    public interface CustomHandler
    {
        void handle(final INetHandler p0, final String p1, final PacketCustom p2);
    }
}
