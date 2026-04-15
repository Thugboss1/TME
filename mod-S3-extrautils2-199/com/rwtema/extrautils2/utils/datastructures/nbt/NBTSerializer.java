// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures.nbt;

import net.minecraft.util.EnumFacing;
import java.util.function.Predicate;
import net.minecraft.nbt.NBTTagList;
import java.util.Collection;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagDouble;
import java.util.function.ObjDoubleConsumer;
import java.util.function.ToDoubleFunction;
import net.minecraft.nbt.NBTTagLong;
import java.util.function.ObjLongConsumer;
import java.util.function.ToLongFunction;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagInt;
import java.util.function.ObjIntConsumer;
import java.util.function.ToIntFunction;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagByte;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.tile.XUTile;
import javax.annotation.Nonnull;
import java.util.function.BiConsumer;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.common.util.INBTSerializable;
import java.util.function.Function;
import com.google.common.collect.Iterables;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

public class NBTSerializer<T>
{
    private static HashMap<Class<?>, NBTSerializer<?>> clazzMap;
    public final List<NBTSerializerEntry<? super T>> serializers;
    public final Iterable<NBTSerializerEntry<? super T>> iterable;
    
    public NBTSerializer(final NBTSerializer<? super T> parent) {
        this.serializers = new ArrayList<NBTSerializerEntry<? super T>>();
        if (parent != null) {
            this.iterable = Iterables.concat((Iterable)parent.iterable, (Iterable)this.serializers);
        }
        else {
            this.iterable = this.serializers;
        }
    }
    
    @Nonnull
    public static <T, K extends NBTBase> BiConsumer<T, NBTBase> convertSetterSerializable(final Function<T, INBTSerializable<K>> nbtSerializable) {
        return (t, nbtBase) -> nbtSerializable.apply(t).deserializeNBT(nbtBase);
    }
    
    @Nonnull
    public static <T, K extends NBTBase> Function<T, NBTBase> convertGetterSerializable(final Function<T, INBTSerializable<K>> nbtSerializable) {
        return (Function<T, NBTBase>)(t -> nbtSerializable.apply(t).serializeNBT());
    }
    
    public static <T extends XUTile> NBTSerializer<T> getXUTileNBT(final Class<T> clazz) {
        return getClassSerializer(clazz, XUTile.class);
    }
    
    public static <T> NBTSerializer<T> getClassSerializer(final Class<T> clazz, final Class<?> baseParentClass) {
        NBTSerializer<?> nbtSerializer = NBTSerializer.clazzMap.get(clazz);
        if (nbtSerializer == null) {
            if (clazz == baseParentClass) {
                nbtSerializer = new NBTSerializer<Object>(null);
            }
            else {
                nbtSerializer = new NBTSerializer<Object>(getClassSerializer(clazz.getSuperclass(), baseParentClass));
            }
            NBTSerializer.clazzMap.put(clazz, nbtSerializer);
        }
        return (NBTSerializer<T>)nbtSerializer;
    }
    
    public void readFromNBT(final T t, final NBTTagCompound tag) {
        for (final NBTSerializerEntry<? super T> serializerEntry : this.iterable) {
            if (serializerEntry.expectedType == -1) {
                if (!tag.func_74764_b(serializerEntry.key)) {
                    continue;
                }
            }
            else if (!tag.func_150297_b(serializerEntry.key, serializerEntry.expectedType)) {
                continue;
            }
            final NBTBase base = tag.func_74781_a(serializerEntry.key);
            serializerEntry.setter.accept(t, base);
        }
    }
    
    public NBTTagCompound writeToNBT(final T t, final NBTTagCompound tag) {
        for (final NBTSerializerEntry<? super T> serializerEntry : this.iterable) {
            NBTBase apply;
            try {
                apply = serializerEntry.getter.apply(t);
            }
            catch (final Exception err) {
                err.printStackTrace();
                continue;
            }
            tag.func_74782_a(serializerEntry.key, apply);
        }
        return tag;
    }
    
    private NBTSerializer<T> registerEntry(final NBTSerializerEntry<T> entry) {
        for (final NBTSerializerEntry<? super T> serializer : this.iterable) {
            if (serializer.key.equals(entry.key)) {
                throw new IllegalStateException("Duplicate key: " + serializer.key);
            }
        }
        this.serializers.add(entry);
        return this;
    }
    
    public <K extends NBTBase> NBTSerializer<T> registerNBTSerializable(final String key, final Function<T, INBTSerializable<K>> nbtSerializable) {
        return this.registerEntry(new NBTSerializerEntry<T>(key, (Function)convertGetterSerializable(nbtSerializable), (BiConsumer)convertSetterSerializable(nbtSerializable), -1));
    }
    
    public NBTSerializer<T> registerByte(final String key, final ToByteFunction<T> getter, final ObjByteConsumer<T> setter) {
        return this.registerEntry(new NBTSerializerEntry<T>(key, obj -> new NBTTagByte(getter.applyAsByte(obj)), (t, nbtBase) -> setter.accept(t, ((NBTTagByte)nbtBase).func_150290_f()), 1));
    }
    
    public NBTSerializer<T> registerShort(final String key, final ToShortFunction<T> getter, final ObjShortConsumer<T> setter) {
        return this.registerEntry(new NBTSerializerEntry<T>(key, obj -> new NBTTagShort(getter.applyAsShort(obj)), (t, nbtBase) -> setter.accept(t, ((NBTTagShort)nbtBase).func_150289_e()), 2));
    }
    
    public NBTSerializer<T> registerInt(final String key, final ToIntFunction<T> getter, final ObjIntConsumer<T> setter) {
        return this.registerEntry(new NBTSerializerEntry<T>(key, obj -> new NBTTagInt(getter.applyAsInt(obj)), (t, nbtBase) -> setter.accept(t, ((NBTTagInt)nbtBase).func_150287_d()), 3));
    }
    
    public NBTSerializer<T> registerFloat(final String key, final ToFloatFunction<T> getter, final ObjFloatConsumer<T> setter) {
        return this.registerEntry(new NBTSerializerEntry<T>(key, obj -> new NBTTagFloat(getter.applyAsFloat(obj)), (t, nbtBase) -> setter.accept(t, ((NBTTagFloat)nbtBase).func_150288_h()), 5));
    }
    
    public NBTSerializer<T> registerLong(final String key, final ToLongFunction<T> getter, final ObjLongConsumer<T> setter) {
        return this.registerEntry(new NBTSerializerEntry<T>(key, obj -> new NBTTagLong(getter.applyAsLong(obj)), (t, nbtBase) -> setter.accept(t, ((NBTTagLong)nbtBase).func_150291_c()), 4));
    }
    
    public NBTSerializer<T> registerDouble(final String key, final ToDoubleFunction<T> getter, final ObjDoubleConsumer<T> setter) {
        return this.registerEntry(new NBTSerializerEntry<T>(key, obj -> new NBTTagDouble(getter.applyAsDouble(obj)), (t, nbtBase) -> setter.accept(t, ((NBTTagDouble)nbtBase).func_150286_g()), 6));
    }
    
    public NBTSerializer<T> registerByteArray(final String key, final Function<T, byte[]> getter, final BiConsumer<T, byte[]> setter) {
        return this.registerEntry(new NBTSerializerEntry<T>(key, obj -> new NBTTagByteArray((byte[])getter.apply(obj)), (t, nbtBase) -> setter.accept(t, ((NBTTagByteArray)nbtBase).func_150292_c()), 7));
    }
    
    public NBTSerializer<T> registerIntArray(final String key, final Function<T, int[]> getter, final BiConsumer<T, int[]> setter) {
        return this.registerEntry(new NBTSerializerEntry<T>(key, obj -> new NBTTagIntArray((int[])getter.apply(obj)), (t, nbtBase) -> setter.accept(t, ((NBTTagIntArray)nbtBase).func_150302_c()), 11));
    }
    
    public NBTSerializer<T> registerString(final String key, final Function<T, String> getter, final BiConsumer<T, String> setter) {
        return this.registerEntry(new NBTSerializerEntry<T>(key, obj -> new NBTTagString((String)getter.apply(obj)), (t, nbtBase) -> setter.accept(t, ((NBTTagString)nbtBase).func_150285_a_()), 8));
    }
    
    public NBTSerializer<T> registerNBTTagCompound(final String key, final Function<T, NBTTagCompound> getter, final BiConsumer<T, NBTTagCompound> setter) {
        return this.registerEntry(new NBTSerializerEntry<T>(key, (Function)getter::apply, (t, nbtBase) -> setter.accept(t, nbtBase), 10));
    }
    
    public NBTSerializer<T> registerBlockPos(final String key, final Function<T, BlockPos> getter, final BiConsumer<T, BlockPos> setter) {
        return this.registerLong(key, value -> getter.apply(value).func_177986_g(), (t, value) -> setter.accept(t, BlockPos.func_177969_a(value)));
    }
    
    public NBTSerializer<T> registerItemStack(final String key, final Function<T, ItemStack> getter, final BiConsumer<T, ItemStack> setter) {
        return (NBTSerializer<T>)this.registerNBTTagCompound(key, t -> getter.apply(t).func_77955_b(new NBTTagCompound()), (t, nbtTagCompound) -> setter.accept(t, StackHelper.loadFromNBT(nbtTagCompound)));
    }
    
    public <E, K extends NBTBase> NBTSerializer<T> registerCollection(final String key, final Function<T, Collection<E>> getter, final Function<E, K> writer, final Function<K, E> reader, final int expectedID) {
        return this.registerEntry(new NBTSerializerEntry<T>(key, t -> {
            final Collection<Object> collection = getter.apply(t);
            final NBTTagList list = new NBTTagList();
            collection.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Object e = iterator.next();
                list.func_74742_a((NBTBase)writer.apply(e));
            }
            return list;
        }, (t, nbtBase) -> {
            final Collection<Object> collection2 = getter.apply(t);
            collection2.clear();
            final NBTTagList list2 = (NBTTagList)nbtBase;
            for (int i = 0; i < list2.func_74745_c(); ++i) {
                final NBTBase base = list2.func_179238_g(i);
                final Object e2 = reader.apply(base);
                collection2.add(e2);
            }
        }, 9));
    }
    
    public NBTSerializer<T> registerBoolean(final String key, final Predicate<T> getter, final BiConsumer<T, Boolean> setter) {
        return this.registerByte(key, o -> (byte)(getter.test(o) ? 1 : 0), (t, value) -> setter.accept(t, value != 0));
    }
    
    public NBTSerializer<T> registerSide(final String key, final Function<T, EnumFacing> getter, final BiConsumer<T, EnumFacing> setter) {
        return this.registerInt(key, t -> getter.apply(t).ordinal(), (t, value) -> setter.accept(t, EnumFacing.values()[value]));
    }
    
    public <E extends Enum<E>> NBTSerializer<T> registerEnum(final String key, final Class<E> clazz, final Function<T, E> getter, final BiConsumer<T, E> setter) {
        return this.registerInt(key, t -> getter.apply(t).ordinal(), (t, value) -> setter.accept(t, ((Enum[])clazz.getEnumConstants())[value]));
    }
    
    public NBTTagCompound serialize(final T t) {
        return this.writeToNBT(t, new NBTTagCompound());
    }
    
    public void deserialize(final T t, final NBTTagCompound nbt) {
        this.readFromNBT(t, nbt);
    }
    
    static {
        NBTSerializer.clazzMap = new HashMap<Class<?>, NBTSerializer<?>>();
    }
    
    private static class NBTSerializerEntry<T>
    {
        public final Function<? super T, NBTBase> getter;
        public final BiConsumer<? super T, NBTBase> setter;
        public final int expectedType;
        public final String key;
        
        private NBTSerializerEntry(final String key, final Function<T, NBTBase> getter, final BiConsumer<T, NBTBase> setter, final int expectedType) {
            this.key = key;
            this.getter = getter;
            this.setter = setter;
            this.expectedType = expectedType;
        }
        
        private NBTSerializerEntry(final NBTSerializerEntry<? super T> toCopy) {
            this.key = toCopy.key;
            this.getter = toCopy.getter;
            this.setter = toCopy.setter;
            this.expectedType = toCopy.expectedType;
        }
    }
    
    public interface ObjFloatConsumer<T>
    {
        void accept(final T p0, final float p1);
    }
    
    public interface ObjShortConsumer<T>
    {
        void accept(final T p0, final short p1);
    }
    
    public interface ObjByteConsumer<T>
    {
        void accept(final T p0, final byte p1);
    }
    
    public interface ToFloatFunction<T>
    {
        float applyAsFloat(final T p0);
    }
    
    public interface ToShortFunction<T>
    {
        short applyAsShort(final T p0);
    }
    
    public interface ToByteFunction<T>
    {
        byte applyAsByte(final T p0);
    }
}
