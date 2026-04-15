// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.data.serialization;

import java.util.function.Function;
import io.github.phantamanta44.libnine.util.data.ByteUtils;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import net.minecraft.nbt.NBTTagCompound;
import io.github.phantamanta44.libnine.util.function.ITriConsumer;

public class LambdaSerializer<T> implements ISerializationProvider<T>
{
    private final Class<T> type;
    private final ITriConsumer<NBTTagCompound, String, T> writerNbt;
    private final BiFunction<NBTTagCompound, String, T> readerNbt;
    private final BiConsumer<ByteUtils.Writer, T> writerBytes;
    private final Function<ByteUtils.Reader, T> readerBytes;
    
    public LambdaSerializer(final Class<T> type, final ITriConsumer<NBTTagCompound, String, T> writerNbt, final BiFunction<NBTTagCompound, String, T> readerNbt, final BiConsumer<ByteUtils.Writer, T> writerBytes, final Function<ByteUtils.Reader, T> readerBytes) {
        this.type = type;
        this.writerNbt = writerNbt;
        this.readerNbt = readerNbt;
        this.writerBytes = writerBytes;
        this.readerBytes = readerBytes;
    }
    
    @Override
    public Class<T> getSerializationType() {
        return this.type;
    }
    
    @Override
    public void serializeNBT(final T obj, final String key, final NBTTagCompound tag) {
        this.writerNbt.accept(tag, key, obj);
    }
    
    @Override
    public T deserializeNBT(final String key, final NBTTagCompound tag) {
        return this.readerNbt.apply(tag, key);
    }
    
    @Override
    public void serializeBytes(final T obj, final ByteUtils.Writer data) {
        this.writerBytes.accept(data, obj);
    }
    
    @Override
    public T deserializeBytes(final ByteUtils.Reader data) {
        return this.readerBytes.apply(data);
    }
}
