// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.network;

import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.function.Function;
import java.util.Comparator;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import java.lang.reflect.Field;
import org.apache.commons.lang3.tuple.Pair;
import java.util.HashMap;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import java.io.Serializable;

public abstract class NetworkMessage<REQ extends NetworkMessage> implements Serializable, IMessage, IMessageHandler<REQ, IMessage>
{
    private static final HashMap<Class, Pair<Reader, Writer>> handlers;
    private static final HashMap<Class, Field[]> fieldCache;
    
    public IMessage handleMessage(final MessageContext context) {
        return null;
    }
    
    public final IMessage onMessage(final REQ message, final MessageContext context) {
        return message.handleMessage(context);
    }
    
    public final void fromBytes(final ByteBuf buf) {
        try {
            final Class<?> clazz = this.getClass();
            final Field[] classFields;
            final Field[] clFields = classFields = getClassFields(clazz);
            for (final Field f : classFields) {
                final Class<?> type = f.getType();
                if (acceptField(f, type)) {
                    this.readField(f, type, buf);
                }
            }
        }
        catch (final Exception e) {
            throw new RuntimeException("Error at reading packet " + this, e);
        }
    }
    
    public final void toBytes(final ByteBuf buf) {
        try {
            final Class<?> clazz = this.getClass();
            final Field[] classFields;
            final Field[] clFields = classFields = getClassFields(clazz);
            for (final Field f : classFields) {
                final Class<?> type = f.getType();
                if (acceptField(f, type)) {
                    this.writeField(f, type, buf);
                }
            }
        }
        catch (final Exception e) {
            throw new RuntimeException("Error at writing packet " + this, e);
        }
    }
    
    private static Field[] getClassFields(final Class<?> clazz) {
        if (NetworkMessage.fieldCache.containsKey(clazz)) {
            return NetworkMessage.fieldCache.get(clazz);
        }
        final Field[] fields = clazz.getFields();
        Arrays.sort(fields, Comparator.comparing((Function<? super Field, ? extends Comparable>)Field::getName));
        NetworkMessage.fieldCache.put(clazz, fields);
        return fields;
    }
    
    private void writeField(final Field f, final Class clazz, final ByteBuf buf) throws IllegalArgumentException, IllegalAccessException {
        final Pair<Reader, Writer> handler = getHandler(clazz);
        ((Writer)handler.getRight()).write(f.get(this), buf);
    }
    
    private void readField(final Field f, final Class clazz, final ByteBuf buf) throws IllegalArgumentException, IllegalAccessException {
        final Pair<Reader, Writer> handler = getHandler(clazz);
        f.set(this, ((Reader)handler.getLeft()).read(buf));
    }
    
    private static Pair<Reader, Writer> getHandler(final Class<?> clazz) {
        final Pair<Reader, Writer> pair = NetworkMessage.handlers.get(clazz);
        if (pair == null) {
            throw new RuntimeException("No R/W handler for  " + clazz);
        }
        return pair;
    }
    
    private static boolean acceptField(final Field f, final Class<?> type) {
        final int mods = f.getModifiers();
        return !Modifier.isFinal(mods) && !Modifier.isStatic(mods) && !Modifier.isTransient(mods) && NetworkMessage.handlers.containsKey(type);
    }
    
    public static <T> void mapHandler(final Class<T> type, final Reader<T> reader, final Writer<T> writer) {
        NetworkMessage.handlers.put(type, (Pair<Reader, Writer>)Pair.of((Object)reader, (Object)writer));
    }
    
    private static byte readByte(final ByteBuf buf) {
        return buf.readByte();
    }
    
    private static void writeByte(final byte b, final ByteBuf buf) {
        buf.writeByte((int)b);
    }
    
    private static short readShort(final ByteBuf buf) {
        return buf.readShort();
    }
    
    private static void writeShort(final short s, final ByteBuf buf) {
        buf.writeShort((int)s);
    }
    
    private static int readInt(final ByteBuf buf) {
        return buf.readInt();
    }
    
    private static void writeInt(final int i, final ByteBuf buf) {
        buf.writeInt(i);
    }
    
    private static long readLong(final ByteBuf buf) {
        return buf.readLong();
    }
    
    private static void writeLong(final long l, final ByteBuf buf) {
        buf.writeLong(l);
    }
    
    private static float readFloat(final ByteBuf buf) {
        return buf.readFloat();
    }
    
    private static void writeFloat(final float f, final ByteBuf buf) {
        buf.writeFloat(f);
    }
    
    private static double readDouble(final ByteBuf buf) {
        return buf.readDouble();
    }
    
    private static void writeDouble(final double d, final ByteBuf buf) {
        buf.writeDouble(d);
    }
    
    private static boolean readBoolean(final ByteBuf buf) {
        return buf.readBoolean();
    }
    
    private static void writeBoolean(final boolean b, final ByteBuf buf) {
        buf.writeBoolean(b);
    }
    
    private static char readChar(final ByteBuf buf) {
        return buf.readChar();
    }
    
    private static void writeChar(final char c, final ByteBuf buf) {
        buf.writeChar((int)c);
    }
    
    private static String readString(final ByteBuf buf) {
        return ByteBufUtils.readUTF8String(buf);
    }
    
    private static void writeString(final String s, final ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, s);
    }
    
    private static NBTTagCompound readNBT(final ByteBuf buf) {
        return ByteBufUtils.readTag(buf);
    }
    
    private static void writeNBT(final NBTTagCompound cmp, final ByteBuf buf) {
        ByteBufUtils.writeTag(buf, cmp);
    }
    
    private static ItemStack readItemStack(final ByteBuf buf) {
        return new ItemStack(readNBT(buf));
    }
    
    private static void writeItemStack(final ItemStack stack, final ByteBuf buf) {
        writeNBT(stack.serializeNBT(), buf);
    }
    
    private static BlockPos readBlockPos(final ByteBuf buf) {
        return BlockPos.func_177969_a(buf.readLong());
    }
    
    private static void writeBlockPos(final BlockPos pos, final ByteBuf buf) {
        buf.writeLong(pos.func_177986_g());
    }
    
    static {
        handlers = new HashMap<Class, Pair<Reader, Writer>>();
        fieldCache = new HashMap<Class, Field[]>();
        mapHandler(Byte.TYPE, NetworkMessage::readByte, NetworkMessage::writeByte);
        mapHandler(Short.TYPE, NetworkMessage::readShort, NetworkMessage::writeShort);
        mapHandler(Integer.TYPE, NetworkMessage::readInt, NetworkMessage::writeInt);
        mapHandler(Long.TYPE, NetworkMessage::readLong, NetworkMessage::writeLong);
        mapHandler(Float.TYPE, NetworkMessage::readFloat, NetworkMessage::writeFloat);
        mapHandler(Double.TYPE, NetworkMessage::readDouble, NetworkMessage::writeDouble);
        mapHandler(Boolean.TYPE, NetworkMessage::readBoolean, NetworkMessage::writeBoolean);
        mapHandler(Character.TYPE, NetworkMessage::readChar, NetworkMessage::writeChar);
        mapHandler(String.class, NetworkMessage::readString, NetworkMessage::writeString);
        mapHandler(NBTTagCompound.class, NetworkMessage::readNBT, NetworkMessage::writeNBT);
        mapHandler(ItemStack.class, NetworkMessage::readItemStack, NetworkMessage::writeItemStack);
        mapHandler(BlockPos.class, NetworkMessage::readBlockPos, NetworkMessage::writeBlockPos);
    }
    
    public interface Reader<T>
    {
        T read(final ByteBuf p0);
    }
    
    public interface Writer<T>
    {
        void write(final T p0, final ByteBuf p1);
    }
}
