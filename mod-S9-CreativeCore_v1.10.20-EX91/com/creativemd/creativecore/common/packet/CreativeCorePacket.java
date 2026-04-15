// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.packet;

import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayerMP;
import com.google.gson.JsonObject;
import java.io.IOException;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.Packet;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import com.creativemd.creativecore.common.utils.stack.InfoStack;
import net.minecraft.util.math.Vec3d;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import io.netty.buffer.ByteBuf;
import java.util.List;
import com.google.gson.Gson;

public abstract class CreativeCorePacket
{
    private static Gson gson;
    private static final List<Class<? extends CreativeCorePacket>> packetTypes;
    public static int maxPacketSize;
    
    public static void registerPacket(final Class<? extends CreativeCorePacket> clazz) {
        CreativeCorePacket.packetTypes.add(clazz);
    }
    
    public static Class<? extends CreativeCorePacket> getClass(final int id) {
        return CreativeCorePacket.packetTypes.get(id);
    }
    
    public static int getId(final Class<? extends CreativeCorePacket> clazz) {
        return CreativeCorePacket.packetTypes.indexOf(clazz);
    }
    
    public static int getId(final CreativeCorePacket packet) {
        return getId(packet.getClass());
    }
    
    public abstract void writeBytes(final ByteBuf p0);
    
    public abstract void readBytes(final ByteBuf p0);
    
    @SideOnly(Side.CLIENT)
    public abstract void executeClient(final EntityPlayer p0);
    
    public abstract void executeServer(final EntityPlayer p0);
    
    public static void writeString(final ByteBuf buf, final String input) {
        ByteBufUtils.writeUTF8String(buf, input);
    }
    
    public static String readString(final ByteBuf buf) {
        return ByteBufUtils.readUTF8String(buf);
    }
    
    public static void writePos(final ByteBuf buf, final BlockPos pos) {
        buf.writeInt(pos.func_177958_n());
        buf.writeInt(pos.func_177956_o());
        buf.writeInt(pos.func_177952_p());
    }
    
    public static BlockPos readPos(final ByteBuf buf) {
        return new BlockPos(buf.readInt(), buf.readInt(), buf.readInt());
    }
    
    public static void writeState(final ByteBuf buf, final IBlockState state) {
        buf.writeInt(Block.func_176210_f(state));
    }
    
    public static IBlockState readState(final ByteBuf buf) {
        return Block.func_176220_d(buf.readInt());
    }
    
    public static void writeNBT(final ByteBuf buf, final NBTTagCompound nbt) {
        ByteBufUtils.writeTag(buf, nbt);
    }
    
    public static NBTTagCompound readNBT(final ByteBuf buf) {
        return ByteBufUtils.readTag(buf);
    }
    
    public static void writeVec3d(final Vec3d vec, final ByteBuf buf) {
        buf.writeDouble(vec.field_72450_a);
        buf.writeDouble(vec.field_72448_b);
        buf.writeDouble(vec.field_72449_c);
    }
    
    public static Vec3d readVec3d(final ByteBuf buf) {
        final double x = buf.readDouble();
        final double y = buf.readDouble();
        final double z = buf.readDouble();
        return new Vec3d(x, y, z);
    }
    
    public static void writeInfoStack(final ByteBuf buf, final InfoStack info) {
        writeNBT(buf, info.writeToNBT(new NBTTagCompound()));
    }
    
    public static InfoStack readInfoStack(final ByteBuf buf) {
        return InfoStack.parseNBT(readNBT(buf));
    }
    
    public void writeInfoStacks(final ByteBuf buf, final ArrayList<InfoStack> infos) {
        buf.writeInt(infos.size());
        for (int i = 0; i < infos.size(); ++i) {
            writeInfoStack(buf, infos.get(i));
        }
    }
    
    public ArrayList<InfoStack> readInfoStacks(final ByteBuf buf) {
        final int count = buf.readInt();
        final ArrayList<InfoStack> infos = new ArrayList<InfoStack>();
        for (int i = 0; i < count; ++i) {
            final InfoStack info = readInfoStack(buf);
            if (info != null) {
                infos.add(info);
            }
        }
        return infos;
    }
    
    public static void writeItemStack(final ByteBuf buf, final ItemStack stack) {
        ByteBufUtils.writeItemStack(buf, stack);
    }
    
    public static ItemStack readItemStack(final ByteBuf buf) {
        return ByteBufUtils.readItemStack(buf);
    }
    
    public static EnumFacing readFacing(final ByteBuf buf) {
        return EnumFacing.func_82600_a(buf.readInt());
    }
    
    public static void writeFacing(final ByteBuf buf, final EnumFacing facing) {
        buf.writeInt(facing.func_176745_a());
    }
    
    public static void writePacket(final ByteBuf buf, final Packet<?> packet) {
        final EnumConnectionState state = EnumConnectionState.func_150752_a((Packet)packet);
        buf.writeInt(state.func_150759_c());
        try {
            buf.writeInt((int)state.func_179246_a(EnumPacketDirection.CLIENTBOUND, (Packet)packet));
            packet.func_148840_b(new PacketBuffer(buf));
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static Packet<?> readPacket(final ByteBuf buf) {
        final EnumConnectionState state = EnumConnectionState.func_150760_a(buf.readInt());
        Packet<?> packet;
        try {
            packet = (Packet<?>)state.func_179244_a(EnumPacketDirection.CLIENTBOUND, buf.readInt());
            packet.func_148837_a(new PacketBuffer(buf));
        }
        catch (final InstantiationException | IllegalAccessException | IOException e) {
            throw new RuntimeException(e);
        }
        return packet;
    }
    
    public static void writeJson(final ByteBuf buf, final JsonObject json) {
        writeString(buf, json.toString());
    }
    
    public static JsonObject readJson(final ByteBuf buf) {
        return (JsonObject)CreativeCorePacket.gson.fromJson(readString(buf), (Class)JsonObject.class);
    }
    
    public static void openContainerOnServer(final EntityPlayerMP entityPlayerMP, final Container container) {
        entityPlayerMP.func_71117_bO();
        entityPlayerMP.func_71128_l();
        final int windowId = entityPlayerMP.field_71139_cq;
        entityPlayerMP.field_71070_bA = container;
        entityPlayerMP.field_71070_bA.field_75152_c = windowId;
        entityPlayerMP.field_71070_bA.func_75132_a((IContainerListener)entityPlayerMP);
    }
    
    static {
        CreativeCorePacket.gson = new Gson();
        packetTypes = new ArrayList<Class<? extends CreativeCorePacket>>();
        CreativeCorePacket.maxPacketSize = 1047576;
    }
}
