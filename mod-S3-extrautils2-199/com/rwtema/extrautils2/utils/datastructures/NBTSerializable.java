// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import java.util.UUID;
import gnu.trove.map.hash.TObjectIntHashMap;
import java.util.Locale;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import java.util.function.Supplier;
import java.util.Collection;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import java.util.ArrayList;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableList;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagByteArray;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import java.util.Iterator;
import java.util.function.Function;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.items.ItemHandlerHelper;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.common.util.INBTSerializable;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTPrimitive;

public class NBTSerializable
{
    public static NBTPrimitive getLowestNeeded(final int value) {
        final byte byteVal = (byte)value;
        if (value == byteVal) {
            return (NBTPrimitive)new NBTTagByte(byteVal);
        }
        final short shortVal = (short)value;
        if (value == shortVal) {
            return (NBTPrimitive)new NBTTagShort(shortVal);
        }
        return (NBTPrimitive)new NBTTagInt(value);
    }
    
    public static NBTPrimitive getLowestNeeded(final long value) {
        final byte byteVal = (byte)value;
        if (value == byteVal) {
            return (NBTPrimitive)new NBTTagByte(byteVal);
        }
        final short shortVal = (short)value;
        if (value == shortVal) {
            return (NBTPrimitive)new NBTTagShort(shortVal);
        }
        final int intVal = (int)value;
        if (value == intVal) {
            return (NBTPrimitive)new NBTTagInt(intVal);
        }
        return (NBTPrimitive)new NBTTagLong(value);
    }
    
    public static NBTTagCompound saveData(final NBTTagCompound compound, final Map<String, INBTSerializable> nbtHandlers) {
        nbtHandlers.forEach((key, value) -> compound.func_74782_a(key, value.serializeNBT()));
        return compound;
    }
    
    public static void loadData(final NBTTagCompound compound, final Map<String, INBTSerializable> nbtHandlers) {
        nbtHandlers.forEach((key, value) -> {
            if (compound.func_74764_b(key)) {
                final NBTBase tag = compound.func_74781_a(key);
                if (tag != null) {
                    value.deserializeNBT(tag);
                }
            }
        });
    }
    
    public static class Text implements INBTSerializable<NBTTagString>, IPacketSerializable
    {
        @Nonnull
        String s;
        
        public Text(@Nonnull final String s) {
            this.s = s;
        }
        
        @Nonnull
        public static NBTTagString serialize(final String s) {
            return new NBTTagString(s);
        }
        
        public NBTTagString serializeNBT() {
            return serialize(this.s);
        }
        
        public void deserializeNBT(final NBTTagString nbt) {
            this.s = this.deserialize(nbt);
        }
        
        @Nonnull
        public String deserialize(final NBTTagString nbt) {
            return nbt.func_150285_a_();
        }
        
        public void writeToPacket(final XUPacketBuffer t) {
            t.writeString(this.s);
        }
        
        public void readFromPacket(final XUPacketBuffer t) {
            this.s = t.readString();
        }
    }
    
    public static class Long implements INBTSerializable<NBTTagLong>, IPacketSerializable
    {
        public long value;
        
        public NBTTagLong serializeNBT() {
            return new NBTTagLong(this.value);
        }
        
        public void deserializeNBT(final NBTTagLong nbt) {
            this.value = nbt.func_150291_c();
        }
        
        public void writeToPacket(final XUPacketBuffer t) {
            t.writeLong(this.value);
        }
        
        public void readFromPacket(final XUPacketBuffer t) {
            this.value = t.readLong();
        }
    }
    
    public static class BitsSmall implements INBTSerializable<NBTTagByte>, ISimpleBitSet, IPacketSerializable
    {
        byte bitSet;
        
        public BitsSmall(final byte b) {
            this.bitSet = b;
        }
        
        public NBTTagByte serializeNBT() {
            return new NBTTagByte(this.bitSet);
        }
        
        public void deserializeNBT(final NBTTagByte nbt) {
            this.bitSet = nbt.func_150290_f();
        }
        
        public boolean get(final int bitIndex) {
            return ((long)this.bitSet & 1L << bitIndex) != 0x0L;
        }
        
        public void flip(final int bitIndex) {
            this.bitSet = (byte)((long)this.bitSet ^ 1L << bitIndex);
        }
        
        public void set(final int bitIndex) {
            this.bitSet = (byte)((long)this.bitSet | 1L << bitIndex);
        }
        
        public void set(final int bitIndex, final boolean value) {
            if (value) {
                this.set(bitIndex);
            }
            else {
                this.clear(bitIndex);
            }
        }
        
        public void clear(final int bitIndex) {
            this.bitSet = (byte)((long)this.bitSet & ~(1L << bitIndex));
        }
        
        public boolean isEmpty() {
            return this.bitSet != 0;
        }
        
        public void writeToPacket(final XUPacketBuffer t) {
            t.writeByte(this.bitSet);
        }
        
        public void readFromPacket(final XUPacketBuffer t) {
            this.bitSet = t.readByte();
        }
    }
    
    public static class BitsLong implements INBTSerializable<NBTPrimitive>, ISimpleBitSet, IPacketSerializable
    {
        long bitSet;
        
        public NBTPrimitive serializeNBT() {
            return NBTSerializable.getLowestNeeded(this.bitSet);
        }
        
        public void deserializeNBT(final NBTPrimitive nbt) {
            this.bitSet = nbt.func_150291_c();
        }
        
        public boolean get(final int bitIndex) {
            return (this.bitSet & 1L << bitIndex) != 0x0L;
        }
        
        public void flip(final int bitIndex) {
            this.bitSet ^= 1L << bitIndex;
        }
        
        public void set(final int bitIndex) {
            this.bitSet |= 1L << bitIndex;
        }
        
        public void set(final int bitIndex, final boolean value) {
            if (value) {
                this.set(bitIndex);
            }
            else {
                this.clear(bitIndex);
            }
        }
        
        public void clear(final int bitIndex) {
            this.bitSet &= ~(1L << bitIndex);
        }
        
        public boolean isEmpty() {
            return this.bitSet != 0L;
        }
        
        public void writeToPacket(final XUPacketBuffer t) {
            t.writeLong(this.bitSet);
        }
        
        public void readFromPacket(final XUPacketBuffer t) {
            this.bitSet = t.readLong();
        }
    }
    
    public static class Int implements INBTSerializable<NBTTagInt>, IPacketSerializable
    {
        public int value;
        
        public Int(final int value) {
            this.value = value;
        }
        
        public Int() {
        }
        
        @Nonnull
        public static NBTTagInt serialize(final int value) {
            return new NBTTagInt(value);
        }
        
        public static int deserialize(final NBTTagInt nbt) {
            return nbt.func_150287_d();
        }
        
        public NBTTagInt serializeNBT() {
            return serialize(this.value);
        }
        
        public void deserializeNBT(final NBTTagInt nbt) {
            this.value = deserialize(nbt);
        }
        
        public void writeToPacket(final XUPacketBuffer t) {
            t.writeInt(this.value);
        }
        
        public void readFromPacket(final XUPacketBuffer t) {
            this.value = t.readInt();
        }
    }
    
    public static class Float implements INBTSerializable<NBTTagFloat>, IPacketSerializable
    {
        public float value;
        
        public Float() {
        }
        
        public Float(final float value) {
            this.value = value;
        }
        
        public NBTTagFloat serializeNBT() {
            return new NBTTagFloat(this.value);
        }
        
        public void deserializeNBT(final NBTTagFloat nbt) {
            this.value = nbt.func_150288_h();
        }
        
        public void writeToPacket(final XUPacketBuffer t) {
            t.writeFloat(this.value);
        }
        
        public void readFromPacket(final XUPacketBuffer t) {
            this.value = t.readFloat();
        }
    }
    
    public static class NBTDouble implements INBTSerializable<NBTTagDouble>, IPacketSerializable
    {
        public double value;
        
        public NBTDouble(final double value) {
            this.value = value;
        }
        
        public NBTTagDouble serializeNBT() {
            return new NBTTagDouble(this.value);
        }
        
        public void deserializeNBT(final NBTTagDouble nbt) {
            this.value = nbt.func_150286_g();
        }
        
        public void writeToPacket(final XUPacketBuffer t) {
            t.writeDouble(this.value);
        }
        
        public void readFromPacket(final XUPacketBuffer t) {
            this.value = t.readDouble();
        }
    }
    
    public static class NBTBoolean implements INBTSerializable<NBTTagByte>, IPacketSerializable
    {
        public boolean value;
        
        public NBTBoolean() {
            this(false);
        }
        
        public NBTBoolean(final boolean value) {
            this.value = value;
        }
        
        public NBTTagByte serializeNBT() {
            return new NBTTagByte((byte)(this.value ? 1 : 0));
        }
        
        public void deserializeNBT(final NBTTagByte nbt) {
            this.value = (nbt.func_150290_f() != 0);
        }
        
        public void writeToPacket(final XUPacketBuffer t) {
            t.writeBoolean(this.value);
        }
        
        public void readFromPacket(final XUPacketBuffer t) {
            this.value = t.readBoolean();
        }
    }
    
    public static class NBTEnumNullable<T extends Enum<T>> implements INBTSerializable<NBTTagShort>, IPacketSerializable
    {
        private final Class<T> clazz;
        public T value;
        
        public NBTEnumNullable(final Class<T> clazz) {
            this.value = null;
            this.clazz = clazz;
        }
        
        public NBTTagShort serializeNBT() {
            return new NBTTagShort((short)((this.value == null) ? -1 : ((short)this.value.ordinal())));
        }
        
        public void deserializeNBT(final NBTTagShort nbt) {
            final short i = nbt.func_150289_e();
            this.value = (T)((i != -1) ? this.clazz.getEnumConstants()[i] : null);
        }
        
        public void writeToPacket(final XUPacketBuffer t) {
            t.writeShort((this.value == null) ? -1 : ((short)this.value.ordinal()));
        }
        
        public void readFromPacket(final XUPacketBuffer t) {
            final short i = t.readShort();
            this.value = (T)((i != -1) ? this.clazz.getEnumConstants()[i] : null);
        }
    }
    
    public static class NBTEnum<T extends Enum<T>> implements INBTSerializable<NBTTagShort>, IPacketSerializable
    {
        @Nonnull
        public T value;
        
        public NBTEnum(@Nonnull final T value) {
            this.value = value;
        }
        
        public NBTTagShort serializeNBT() {
            return new NBTTagShort((short)this.value.ordinal());
        }
        
        public void deserializeNBT(final NBTTagShort nbt) {
            final Class<T> aClass = this.value.getDeclaringClass();
            final T[] enumConstants = aClass.getEnumConstants();
            final short i = nbt.func_150289_e();
            if (enumConstants == null) {
                throw new NullPointerException();
            }
            this.value = enumConstants[i];
        }
        
        public void writeToPacket(final XUPacketBuffer t) {
            t.writeShort(this.value.ordinal());
        }
        
        public void readFromPacket(final XUPacketBuffer t) {
            this.value = this.value.getDeclaringClass().getEnumConstants()[t.readShort()];
        }
    }
    
    public static class NBTStack implements INBTSerializable<NBTBase>, IPacketSerializable
    {
        ItemStack value;
        
        public NBTStack() {
            this.value = StackHelper.empty();
        }
        
        public void setStackRaw(final ItemStack other) {
            this.value = other;
        }
        
        public void setStackCopy(final ItemStack other) {
            this.value = StackHelper.safeCopy(other);
        }
        
        public NBTBase serializeNBT() {
            if (StackHelper.isNull(this.value)) {
                return (NBTBase)new NBTTagByte((byte)0);
            }
            return (NBTBase)this.value.serializeNBT();
        }
        
        public void deserializeNBT(final NBTBase nbt) {
            this.value = ((nbt.func_74732_a() == 10) ? StackHelper.loadFromNBT((NBTTagCompound)nbt) : StackHelper.empty());
        }
        
        public ItemStack getRaw() {
            return this.value;
        }
        
        public ItemStack getCopy() {
            return StackHelper.safeCopy(this.value);
        }
        
        public ItemStack getCopy(final int amount) {
            return ItemHandlerHelper.copyStackWithSize(this.value, amount);
        }
        
        public boolean isNull() {
            return StackHelper.isNull(this.value);
        }
        
        public void writeToPacket(final XUPacketBuffer t) {
            t.writeItemStack(this.value);
        }
        
        public void readFromPacket(final XUPacketBuffer t) {
            this.value = t.readItemStack();
        }
    }
    
    public abstract static class NBTNullable<T extends INBTSerializable<K> & IPacketSerializable, K extends NBTBase> implements INBTSerializable<NBTBase>, IPacketSerializable
    {
        T value;
        
        public NBTBase serializeNBT() {
            if (this.value == null) {
                return (NBTBase)new NBTTagByte((byte)0);
            }
            return this.value.serializeNBT();
        }
        
        public void deserializeNBT(final NBTBase nbt) {
            if (nbt.func_74732_a() == 1) {
                this.value = null;
            }
            else {
                (this.value = this.newBlankValue()).deserializeNBT(nbt);
            }
        }
        
        public abstract T newBlankValue();
        
        public void writeToPacket(final XUPacketBuffer t) {
            if (this.value == null) {
                t.writeBoolean(false);
            }
            else {
                t.writeBoolean(true);
                this.value.writeToPacket(t);
            }
        }
        
        public void readFromPacket(final XUPacketBuffer t) {
            if (t.readBoolean()) {
                this.value = this.newBlankValue();
                this.value.readFromPacket(t);
            }
        }
    }
    
    public static class MapSerializable<K, V, K_NBT extends NBTBase, V_NBT extends NBTBase> implements INBTSerializable<NBTTagList>
    {
        private final Function<V, V_NBT> val_serializer;
        private final Function<V_NBT, V> val_deserializer;
        private final Function<K, K_NBT> key_serializer;
        private final Function<K_NBT, K> key_deserializer;
        public Map<K, V> map;
        
        public MapSerializable(final Map<K, V> map, final Function<K, K_NBT> key_serializer, final Function<K_NBT, K> key_deserializer, final Function<V, V_NBT> val_serializer, final Function<V_NBT, V> val_deserializer) {
            this.map = map;
            this.val_serializer = val_serializer;
            this.val_deserializer = val_deserializer;
            this.key_serializer = key_serializer;
            this.key_deserializer = key_deserializer;
        }
        
        public NBTTagList serializeNBT() {
            final NBTTagList list = new NBTTagList();
            for (final Map.Entry<K, V> entry : this.map.entrySet()) {
                if (entry.getKey() != null) {
                    if (entry.getValue() == null) {
                        continue;
                    }
                    final K_NBT k = this.key_serializer.apply(entry.getKey());
                    final V_NBT v = this.val_serializer.apply(entry.getValue());
                    if (k == null) {
                        continue;
                    }
                    if (v == null) {
                        continue;
                    }
                    final NBTTagCompound nbt = new NBTTagCompound();
                    nbt.func_74782_a("k", (NBTBase)k);
                    nbt.func_74782_a("v", (NBTBase)v);
                    list.func_74742_a((NBTBase)nbt);
                }
            }
            return list;
        }
        
        public void deserializeNBT(final NBTTagList nbt) {
            this.map.clear();
            for (final NBTTagCompound compound : NBTHelper.iterateNBTTagList(nbt)) {
                final K k = this.key_deserializer.apply((K_NBT)compound.func_74781_a("k"));
                final V v = this.val_deserializer.apply((V_NBT)compound.func_74781_a("v"));
                if (v != null) {
                    this.map.put(k, v);
                }
            }
        }
    }
    
    public static class HashMapSerializable<K, V, V_NBT extends NBTBase> implements INBTSerializable<NBTTagCompound>
    {
        public final HashMap<K, V> map;
        private final Function<V, V_NBT> val_serializer;
        private final Function<V_NBT, V> val_deserializer;
        private final Function<K, String> key_serializer;
        private final Function<String, K> key_deserializer;
        
        public HashMapSerializable(final Function<K, String> key_serializer, final Function<String, K> key_deserializer, final Function<V, V_NBT> val_serializer, final Function<V_NBT, V> val_deserializer) {
            this.map = new HashMap<K, V>();
            this.val_serializer = val_serializer;
            this.val_deserializer = val_deserializer;
            this.key_serializer = key_serializer;
            this.key_deserializer = key_deserializer;
        }
        
        public NBTTagCompound serializeNBT() {
            final NBTTagCompound nbt = new NBTTagCompound();
            for (final Map.Entry<K, V> entry : this.map.entrySet()) {
                nbt.func_74782_a((String)this.key_serializer.apply(entry.getKey()), (NBTBase)this.val_serializer.apply(entry.getValue()));
            }
            return nbt;
        }
        
        public void deserializeNBT(final NBTTagCompound nbt) {
            this.map.clear();
            for (final String s : nbt.func_150296_c()) {
                this.map.put(this.key_deserializer.apply(s), this.val_deserializer.apply((V_NBT)nbt.func_74781_a(s)));
            }
        }
    }
    
    public static class NBTResourceLocationSerializable implements INBTSerializable<NBTTagString>, IPacketSerializable
    {
        ResourceLocation location;
        
        public NBTResourceLocationSerializable(final ResourceLocation location) {
            this.location = location;
        }
        
        @Nonnull
        public static NBTTagString serialize(final ResourceLocation location) {
            return (location != null) ? new NBTTagString(location.toString()) : new NBTTagString();
        }
        
        @Nullable
        public static ResourceLocation deserialize(final NBTTagString nbt) {
            final String s = nbt.func_150285_a_();
            return s.isEmpty() ? null : new ResourceLocation(s);
        }
        
        public NBTTagString serializeNBT() {
            return serialize(this.location);
        }
        
        public void deserializeNBT(final NBTTagString nbt) {
            this.location = deserialize(nbt);
        }
        
        public void writeToPacket(final XUPacketBuffer t) {
            t.writeString(this.location.toString());
        }
        
        public void readFromPacket(final XUPacketBuffer t) {
            this.location = new ResourceLocation(t.readString());
        }
    }
    
    public static class NBTByteArray implements INBTSerializable<NBTTagByteArray>
    {
        @Nonnull
        public byte[] array;
        
        public NBTByteArray(@Nonnull final byte[] array) {
            this.array = array;
        }
        
        public NBTTagByteArray serializeNBT() {
            return new NBTTagByteArray(this.array);
        }
        
        public void deserializeNBT(final NBTTagByteArray nbt) {
            this.array = nbt.func_150292_c();
        }
    }
    
    public static class NBTIntArray implements INBTSerializable<NBTTagIntArray>
    {
        @Nonnull
        public int[] array;
        
        public NBTIntArray(@Nonnull final int[] array) {
            this.array = array;
        }
        
        public NBTTagIntArray serializeNBT() {
            return new NBTTagIntArray(this.array);
        }
        
        public void deserializeNBT(final NBTTagIntArray nbt) {
            this.array = nbt.func_150302_c();
        }
    }
    
    public static class NBTImmutableListSerializable<V extends INBTSerializable<V_NBT>, V_NBT extends NBTBase> implements INBTSerializable<NBTTagList>
    {
        final ImmutableList<V> list;
        
        public NBTImmutableListSerializable(final ImmutableList<V> list) {
            this.list = list;
        }
        
        public NBTTagList serializeNBT() {
            final NBTTagList nbtTagList = new NBTTagList();
            for (final V v : this.list) {
                nbtTagList.func_74742_a(v.serializeNBT());
            }
            return null;
        }
        
        public void deserializeNBT(final NBTTagList nbt) {
            for (int i = 0; i < this.list.size(); ++i) {
                ((INBTSerializable)this.list.get(i)).deserializeNBT(nbt.func_179238_g(i));
            }
        }
    }
    
    public static class NBTArrayListSerializable<V, V_NBT extends NBTBase> implements INBTSerializable<NBTTagList>
    {
        public final ArrayList<V> list;
        private final Function<V, V_NBT> serializer;
        private final Function<V_NBT, V> deserializer;
        
        public NBTArrayListSerializable(final Function<V, V_NBT> serializer, final Function<V_NBT, V> deserializer) {
            this.list = new ArrayList<V>();
            this.serializer = serializer;
            this.deserializer = deserializer;
        }
        
        public NBTTagList serializeNBT() {
            final NBTTagList nbtTagList = new NBTTagList();
            for (final V v : this.list) {
                nbtTagList.func_74742_a((NBTBase)this.serializer.apply(v));
            }
            return nbtTagList;
        }
        
        public void deserializeNBT(final NBTTagList nbt) {
            this.list.clear();
            for (int i = 0; i < nbt.func_74745_c(); ++i) {
                this.list.add(this.deserializer.apply((V_NBT)nbt.func_179238_g(i)));
            }
        }
    }
    
    public static class Vec implements INBTSerializable<NBTTagCompound>, IPacketSerializable
    {
        public double x;
        public double y;
        public double z;
        
        public void set(final Vec3d vec) {
            this.x = vec.field_72450_a;
            this.y = vec.field_72448_b;
            this.z = vec.field_72449_c;
        }
        
        public NBTTagCompound serializeNBT() {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74780_a("x", this.x);
            tag.func_74780_a("y", this.y);
            tag.func_74780_a("z", this.z);
            return tag;
        }
        
        public void deserializeNBT(final NBTTagCompound nbt) {
            this.x = nbt.func_74769_h("x");
            this.y = nbt.func_74769_h("y");
            this.z = nbt.func_74769_h("z");
        }
        
        public void writeToPacket(final XUPacketBuffer buffer) {
            buffer.writeDouble(this.x);
            buffer.writeDouble(this.y);
            buffer.writeDouble(this.z);
        }
        
        public void readFromPacket(final XUPacketBuffer buffer) {
            this.x = buffer.readDouble();
            this.y = buffer.readDouble();
            this.z = buffer.readDouble();
        }
    }
    
    public abstract static class NBTObject<V, V_NBT extends NBTBase> implements INBTSerializable<V_NBT>
    {
        public V value;
        
        public NBTObject(final V value) {
            this.value = value;
        }
        
        public V_NBT serializeNBT() {
            return this.serialize(this.value);
        }
        
        protected abstract V_NBT serialize(final V p0);
        
        public void deserializeNBT(final V_NBT nbt) {
            this.value = this.deserialize(nbt);
        }
        
        protected abstract V deserialize(final V_NBT p0);
    }
    
    public static class NBTMutableBlockPos extends BlockPos.MutableBlockPos implements INBTSerializable<NBTTagLong>, IPacketSerializable
    {
        public NBTMutableBlockPos() {
        }
        
        public NBTMutableBlockPos(final BlockPos pos) {
            super(pos);
        }
        
        public NBTMutableBlockPos(final int x_, final int y_, final int z_) {
            super(x_, y_, z_);
        }
        
        public NBTTagLong serializeNBT() {
            return new NBTTagLong(this.func_177986_g());
        }
        
        public void deserializeNBT(final NBTTagLong nbt) {
            this.func_189533_g((Vec3i)BlockPos.func_177969_a(nbt.func_150291_c()));
        }
        
        public void setPosX(final int x) {
            this.field_177997_b = x;
        }
        
        public void setPosY(final int y) {
            this.field_177998_c = y;
        }
        
        public void setPosZ(final int z) {
            this.field_177996_d = z;
        }
        
        public void writeToPacket(final XUPacketBuffer t) {
            t.writeBlockPos((BlockPos)this);
        }
        
        public void readFromPacket(final XUPacketBuffer t) {
            this.func_189533_g((Vec3i)t.readBlockPos());
        }
    }
    
    public static class NBTCollection<E, C extends Collection<E>, T extends NBTBase> implements INBTSerializable<NBTTagList>
    {
        public final C collection;
        public final Function<E, T> serializer;
        public final Function<T, E> deserializer;
        
        public NBTCollection(final C collection, final Function<E, T> serializer, final Function<T, E> deserializer) {
            this.collection = collection;
            this.serializer = serializer;
            this.deserializer = deserializer;
        }
        
        public NBTTagList serializeNBT() {
            final NBTTagList list = new NBTTagList();
            for (final E e : this.collection) {
                list.func_74742_a((NBTBase)this.serializer.apply(e));
            }
            return list;
        }
        
        public void deserializeNBT(final NBTTagList nbt) {
            this.collection.clear();
            for (int i = 0; i < nbt.func_74745_c(); ++i) {
                final T base = (T)nbt.func_179238_g(i);
                final E e = this.deserializer.apply(base);
                this.collection.add(e);
            }
        }
    }
    
    public static class NBTCollectionSerializable<E extends INBTSerializable<? extends NBTBase>, C extends Collection<E>> implements INBTSerializable<NBTTagList>
    {
        public final C collection;
        private final Supplier<E> blankVersionSupplier;
        
        public NBTCollectionSerializable(final C collection, final Supplier<E> blankVersionSupplier) {
            this.collection = collection;
            this.blankVersionSupplier = blankVersionSupplier;
        }
        
        public NBTTagList serializeNBT() {
            final NBTTagList list = new NBTTagList();
            for (final E e : this.collection) {
                final NBTBase t = e.serializeNBT();
                list.func_74742_a(t);
            }
            return list;
        }
        
        public void deserializeNBT(final NBTTagList nbt) {
            this.collection.clear();
            for (int n = nbt.func_74745_c(), i = 0; i < n; ++i) {
                final E e = this.blankVersionSupplier.get();
                final NBTBase base = nbt.func_179238_g(i);
                e.deserializeNBT(base);
                this.collection.add(e);
            }
        }
    }
    
    public static final class NBTBlockState implements INBTSerializable<NBTTagCompound>, IPacketSerializable
    {
        @Nullable
        public IBlockState value;
        
        @Nullable
        public static IBlockState getBlockState(ResourceLocation location, final int meta) {
            Block block;
            if (Block.field_149771_c.func_148742_b().contains(location)) {
                block = (Block)Block.field_149771_c.func_82594_a((Object)location);
            }
            else {
                location = new ResourceLocation(location.func_110624_b().toLowerCase(Locale.ENGLISH), location.func_110623_a().toLowerCase(Locale.ENGLISH));
                if (!Block.field_149771_c.func_148742_b().contains(location)) {
                    return null;
                }
                block = (Block)Block.field_149771_c.func_82594_a((Object)location);
            }
            return block.func_176203_a(meta);
        }
        
        public NBTTagCompound serializeNBT() {
            final NBTTagCompound nbt = new NBTTagCompound();
            if (this.value != null) {
                final ResourceLocation nameForObject = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)this.value.func_177230_c());
                nbt.func_74778_a("block", nameForObject.toString());
                nbt.func_74768_a("meta", this.value.func_177230_c().func_176201_c(this.value));
            }
            return nbt;
        }
        
        public void deserializeNBT(final NBTTagCompound nbt) {
            if (!nbt.func_150297_b("block", 8)) {
                this.value = null;
            }
            else {
                final ResourceLocation location = new ResourceLocation(nbt.func_74779_i("block"));
                final int meta = nbt.func_74762_e("meta");
                this.value = getBlockState(location, meta);
            }
        }
        
        public void writeToPacket(final XUPacketBuffer t) {
            t.writeNBT(this.serializeNBT());
        }
        
        public void readFromPacket(final XUPacketBuffer t) {
            final NBTTagCompound nbt = t.readNBT();
            if (nbt == null) {
                this.value = null;
            }
            else {
                this.deserializeNBT(nbt);
            }
        }
    }
    
    public static final class NBTChunkPos implements INBTSerializable<NBTTagLong>, IPacketSerializable
    {
        public int x;
        public int z;
        
        public NBTChunkPos() {
        }
        
        public NBTChunkPos(final int x, final int z) {
            this.x = x;
            this.z = z;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final NBTChunkPos that = (NBTChunkPos)o;
            return this.x == that.x && this.z == that.z;
        }
        
        @Override
        public int hashCode() {
            int result = this.x;
            result = 31 * result + this.z;
            return result;
        }
        
        public NBTTagLong serializeNBT() {
            final long c = (long)this.x << 32 | ((long)this.z & 0xFFFFFFFFL);
            return new NBTTagLong(c);
        }
        
        public void deserializeNBT(final NBTTagLong nbt) {
            final long c = nbt.func_150291_c();
            this.x = (int)(c >> 32);
            this.z = (int)c;
        }
        
        public void writeToPacket(final XUPacketBuffer t) {
            final long c = (long)this.x << 32 | ((long)this.z & 0xFFFFFFFFL);
            t.writeLong(c);
        }
        
        public void readFromPacket(final XUPacketBuffer t) {
            final long c = t.readLong();
            this.x = (int)(c >> 32);
            this.z = (int)c;
        }
    }
    
    public static class NBTEnumIntMap<T extends Enum<T>> implements INBTSerializable<NBTTagList>
    {
        public final TObjectIntHashMap<T> map;
        private final Class<T> clazz;
        
        public NBTEnumIntMap(final Class<T> clazz) {
            this.map = (TObjectIntHashMap<T>)new TObjectIntHashMap(10, 0.5f, 0);
            this.clazz = clazz;
        }
        
        public NBTTagList serializeNBT() {
            final NBTTagList list = new NBTTagList();
            this.map.forEachEntry((a, b) -> {
                final NBTTagCompound compound = new NBTTagCompound();
                compound.func_74778_a("value", a.name());
                compound.func_74768_a("amount", b);
                list.func_74742_a((NBTBase)compound);
                return true;
            });
            return list;
        }
        
        public void deserializeNBT(final NBTTagList list) {
            this.map.clear();
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final NBTTagCompound compound = list.func_150305_b(i);
                final T value = Enum.valueOf(this.clazz, compound.func_74779_i("value"));
                final int amount = compound.func_74762_e("amount");
                this.map.put((Object)value, amount);
            }
        }
    }
    
    public static class NBTUUID implements INBTSerializable<NBTTagString>, IPacketSerializable
    {
        public UUID value;
        
        public NBTUUID() {
            this.value = null;
        }
        
        public NBTTagString serializeNBT() {
            return new NBTTagString(this.value.toString());
        }
        
        public void deserializeNBT(final NBTTagString nbt) {
            this.value = UUID.fromString(nbt.func_150285_a_());
        }
        
        public void writeToPacket(final XUPacketBuffer t) {
            t.writeString(this.value.toString());
        }
        
        public void readFromPacket(final XUPacketBuffer t) {
            this.value = UUID.fromString(t.readString());
        }
    }
}
