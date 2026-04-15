// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import com.google.common.base.Charsets;
import java.io.DataInput;
import net.minecraft.nbt.NBTSizeTracker;
import java.io.DataInputStream;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataOutput;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.ByteArrayOutputStream;
import net.minecraft.nbt.NBTTagCompound;
import java.util.UUID;
import net.minecraft.village.MerchantRecipeList;
import java.util.Map;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.FMLEventChannel;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import noppes.npcs.util.CustomNPCsScheduler;
import java.io.IOException;
import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.Unpooled;
import noppes.npcs.constants.EnumPacketClient;
import net.minecraft.entity.player.EntityPlayerMP;

public class Server
{
    public static void sendData(final EntityPlayerMP player, final EnumPacketClient enu, final Object... obs) {
        sendDataDelayed(player, enu, 0, obs);
    }
    
    public static void sendDataDelayed(final EntityPlayerMP player, final EnumPacketClient type, final int delay, final Object... obs) {
        CustomNPCsScheduler.runTack(() -> {
            final PacketBuffer buffer = new PacketBuffer(Unpooled.buffer());
            try {
                if (!(!fillBuffer((ByteBuf)buffer, type, obs))) {
                    LogWriter.debug("Send: " + type);
                    CustomNpcs.Channel.sendTo(new FMLProxyPacket(buffer, "CustomNPCs"), player);
                }
            }
            catch (final IOException e) {
                LogWriter.error(type + " Errored", e);
            }
        }, delay);
    }
    
    public static boolean sendDataChecked(final EntityPlayerMP player, final EnumPacketClient type, final Object... obs) {
        final PacketBuffer buffer = new PacketBuffer(Unpooled.buffer());
        try {
            if (!fillBuffer((ByteBuf)buffer, type, obs)) {
                return false;
            }
            LogWriter.debug("SendDataChecked: " + type);
            CustomNpcs.Channel.sendTo(new FMLProxyPacket(buffer, "CustomNPCs"), player);
        }
        catch (final IOException e) {
            LogWriter.error(type + " Errored", e);
        }
        return true;
    }
    
    public static void sendAssociatedData(final Entity entity, final EnumPacketClient type, final Object... obs) {
        final List<EntityPlayerMP> list = entity.field_70170_p.func_72872_a((Class)EntityPlayerMP.class, entity.func_174813_aQ().func_72314_b(160.0, 160.0, 160.0));
        if (list.isEmpty()) {
            return;
        }
        CustomNPCsScheduler.runTack(() -> {
            final ByteBuf buffer = Unpooled.buffer();
            try {
                if (!(!fillBuffer(buffer, type, obs))) {
                    LogWriter.debug("SendAssociatedData: " + type);
                    list.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final EntityPlayerMP player = iterator.next();
                        final FMLEventChannel channel = CustomNpcs.Channel;
                        new FMLProxyPacket(new PacketBuffer(buffer.copy()), "CustomNPCs");
                        final FMLProxyPacket fmlProxyPacket;
                        channel.sendTo(fmlProxyPacket, player);
                    }
                }
            }
            catch (final IOException e) {
                LogWriter.error(type + " Errored", e);
            }
            finally {
                buffer.release();
            }
        });
    }
    
    public static void sendRangedData(final Entity entity, final int range, final EnumPacketClient type, final Object... obs) {
        final List<EntityPlayerMP> list = entity.field_70170_p.func_72872_a((Class)EntityPlayerMP.class, entity.func_174813_aQ().func_72314_b((double)range, (double)range, (double)range));
        if (list.isEmpty()) {
            return;
        }
        CustomNPCsScheduler.runTack(() -> {
            final ByteBuf buffer = Unpooled.buffer();
            try {
                if (!(!fillBuffer(buffer, type, obs))) {
                    LogWriter.debug("sendRangedData: " + type);
                    list.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final EntityPlayerMP player = iterator.next();
                        final FMLEventChannel channel = CustomNpcs.Channel;
                        new FMLProxyPacket(new PacketBuffer(buffer.copy()), "CustomNPCs");
                        final FMLProxyPacket fmlProxyPacket;
                        channel.sendTo(fmlProxyPacket, player);
                    }
                }
            }
            catch (final IOException e) {
                LogWriter.error(type + " Errored", e);
            }
            finally {
                buffer.release();
            }
        });
    }
    
    public static void sendRangedData(final World world, final BlockPos pos, final int range, final EnumPacketClient type, final Object... obs) {
        final List<EntityPlayerMP> list = world.func_72872_a((Class)EntityPlayerMP.class, new AxisAlignedBB(pos).func_72314_b((double)range, (double)range, (double)range));
        if (list.isEmpty()) {
            return;
        }
        CustomNPCsScheduler.runTack(() -> {
            final ByteBuf buffer = Unpooled.buffer();
            try {
                if (!(!fillBuffer(buffer, type, obs))) {
                    LogWriter.debug("sendRangedData: " + type);
                    list.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final EntityPlayerMP player = iterator.next();
                        final FMLEventChannel channel = CustomNpcs.Channel;
                        new FMLProxyPacket(new PacketBuffer(buffer.copy()), "CustomNPCs");
                        final FMLProxyPacket fmlProxyPacket;
                        channel.sendTo(fmlProxyPacket, player);
                    }
                }
            }
            catch (final IOException e) {
                LogWriter.error(type + " Errored", e);
            }
            finally {
                buffer.release();
            }
        });
    }
    
    public static void sendToAll(final MinecraftServer server, final EnumPacketClient type, final Object... obs) {
        final List<EntityPlayerMP> list = new ArrayList<EntityPlayerMP>(server.func_184103_al().func_181057_v());
        CustomNPCsScheduler.runTack(() -> {
            final ByteBuf buffer = Unpooled.buffer();
            try {
                if (!(!fillBuffer(buffer, type, obs))) {
                    LogWriter.debug("SendToAll: " + type);
                    list.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final EntityPlayerMP player = iterator.next();
                        final FMLEventChannel channel = CustomNpcs.Channel;
                        new FMLProxyPacket(new PacketBuffer(buffer.copy()), "CustomNPCs");
                        final FMLProxyPacket fmlProxyPacket;
                        channel.sendTo(fmlProxyPacket, player);
                    }
                }
            }
            catch (final IOException e) {
                LogWriter.error(type + " Errored", e);
            }
            finally {
                buffer.release();
            }
        });
    }
    
    public static boolean fillBuffer(final ByteBuf buffer, final Enum enu, final Object... obs) throws IOException {
        buffer.writeInt(enu.ordinal());
        for (final Object ob : obs) {
            if (ob != null) {
                if (ob instanceof Map) {
                    final Map<String, Integer> map = (Map<String, Integer>)ob;
                    buffer.writeInt(map.size());
                    for (final String key : map.keySet()) {
                        final int value = map.get(key);
                        buffer.writeInt(value);
                        writeString(buffer, key);
                    }
                }
                else if (ob instanceof MerchantRecipeList) {
                    ((MerchantRecipeList)ob).func_151391_a(new PacketBuffer(buffer));
                }
                else if (ob instanceof List) {
                    final List<String> list = (List<String>)ob;
                    buffer.writeInt(list.size());
                    for (final String s : list) {
                        writeString(buffer, s);
                    }
                }
                else if (ob instanceof UUID) {
                    writeString(buffer, ob.toString());
                }
                else if (ob instanceof Enum) {
                    buffer.writeInt(((Enum)ob).ordinal());
                }
                else if (ob instanceof Integer) {
                    buffer.writeInt((int)ob);
                }
                else if (ob instanceof Boolean) {
                    buffer.writeBoolean((boolean)ob);
                }
                else if (ob instanceof String) {
                    writeString(buffer, (String)ob);
                }
                else if (ob instanceof Float) {
                    buffer.writeFloat((float)ob);
                }
                else if (ob instanceof Long) {
                    buffer.writeLong((long)ob);
                }
                else if (ob instanceof Double) {
                    buffer.writeDouble((double)ob);
                }
                else if (ob instanceof NBTTagCompound) {
                    writeNBT(buffer, (NBTTagCompound)ob);
                }
            }
        }
        if (buffer.array().length >= 65534) {
            LogWriter.error("Packet " + enu + " was too big to be send");
            return false;
        }
        return true;
    }
    
    public static UUID readUUID(final ByteBuf buffer) {
        return UUID.fromString(readString(buffer));
    }
    
    public static void writeNBT(final ByteBuf buffer, final NBTTagCompound compound) throws IOException {
        final ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        final DataOutputStream dataoutputstream = new DataOutputStream(new GZIPOutputStream(bytearrayoutputstream));
        try {
            CompressedStreamTools.func_74800_a(compound, (DataOutput)dataoutputstream);
        }
        finally {
            dataoutputstream.close();
        }
        final byte[] bytes = bytearrayoutputstream.toByteArray();
        buffer.writeInt(bytes.length);
        buffer.writeBytes(bytes);
    }
    
    public static NBTTagCompound readNBT(final ByteBuf buffer) throws IOException {
        final byte[] bytes = new byte[buffer.readInt()];
        buffer.readBytes(bytes);
        final DataInputStream datainputstream = new DataInputStream(new BufferedInputStream(new GZIPInputStream(new ByteArrayInputStream(bytes))));
        try {
            return CompressedStreamTools.func_152456_a((DataInput)datainputstream, NBTSizeTracker.field_152451_a);
        }
        finally {
            datainputstream.close();
        }
    }
    
    public static void writeString(final ByteBuf buffer, final String s) {
        final byte[] bytes = s.getBytes(Charsets.UTF_8);
        buffer.writeInt(bytes.length);
        buffer.writeBytes(bytes);
    }
    
    public static String readString(final ByteBuf buffer) {
        try {
            final byte[] bytes = new byte[buffer.readInt()];
            buffer.readBytes(bytes);
            return new String(bytes, Charsets.UTF_8);
        }
        catch (final IndexOutOfBoundsException ex) {
            return null;
        }
    }
}
