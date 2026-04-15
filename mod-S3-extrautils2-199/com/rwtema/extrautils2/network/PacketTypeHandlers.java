// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.network;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import java.util.function.Function;
import java.util.function.BiConsumer;
import java.util.HashMap;

public class PacketTypeHandlers
{
    static HashMap<Class<?>, BiConsumer<XUPacketBuffer, Object>> writers;
    static HashMap<Class<?>, Function<XUPacketBuffer, Object>> readers;
    
    public static <T> Class<T> ensureValid(final Class<T> clazz) {
        if (PacketTypeHandlers.writers.containsKey(clazz) && PacketTypeHandlers.readers.containsKey(clazz)) {
            return clazz;
        }
        throw new IllegalArgumentException("Unsupported class: " + clazz);
    }
    
    public static <T> void register(final Class<T> clazz, final BiConsumer<XUPacketBuffer, T> writer, final Function<XUPacketBuffer, T> reader) {
        PacketTypeHandlers.writers.put(clazz, (BiConsumer<XUPacketBuffer, Object>)writer);
        PacketTypeHandlers.readers.put(clazz, (Function)writer);
    }
    
    static {
        PacketTypeHandlers.writers = new HashMap<Class<?>, BiConsumer<XUPacketBuffer, Object>>();
        PacketTypeHandlers.readers = new HashMap<Class<?>, Function<XUPacketBuffer, Object>>();
        register(Integer.class, XUPacketBuffer::writeInt, XUPacketBuffer::readInt);
        register(Boolean.class, XUPacketBuffer::writeBoolean, XUPacketBuffer::readBoolean);
        register(String.class, XUPacketBuffer::writeString, XUPacketBuffer::readString);
        register(Short.class, XUPacketBuffer::writeShort, XUPacketBuffer::readShort);
        register(String.class, XUPacketBuffer::writeString, XUPacketBuffer::readString);
        register(BlockPos.class, XUPacketBuffer::writeBlockPos, XUPacketBuffer::readBlockPos);
        register(Double.class, XUPacketBuffer::writeDouble, XUPacketBuffer::readDouble);
        register(Long.class, XUPacketBuffer::writeLong, XUPacketBuffer::readLong);
        register(NBTTagCompound.class, XUPacketBuffer::writeNBT, XUPacketBuffer::readNBT);
    }
}
