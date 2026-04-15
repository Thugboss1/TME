// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.data.serialization;

import javax.annotation.Nullable;
import io.github.phantamanta44.libnine.util.format.FormatUtils;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import io.github.phantamanta44.libnine.util.function.ITriConsumer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.BlockPos;
import io.github.phantamanta44.libnine.util.world.WorldBlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.nbt.NBTBase;
import io.github.phantamanta44.libnine.util.nbt.NBTUtils;
import io.github.phantamanta44.libnine.util.math.Vec2i;
import java.util.UUID;
import io.github.phantamanta44.libnine.util.data.ByteUtils;
import net.minecraft.nbt.NBTTagCompound;
import java.util.stream.Stream;
import java.util.Iterator;
import io.github.phantamanta44.libnine.util.LazyConstant;
import io.github.phantamanta44.libnine.util.data.ISerializable;
import java.util.IdentityHashMap;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Comparator;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import io.github.phantamanta44.libnine.util.helper.MirrorUtils;
import io.github.phantamanta44.libnine.LibNine;
import java.util.function.Supplier;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Collection;

public class DataSerialization
{
    private static final Collection<ISerializationProvider<?>> DEFAULT_SERIALIZATION_PROVIDERS;
    private static final Map<Class<?>, List<Field>> classMappings;
    private final Object target;
    private final Map<Class<?>, ISerializationProvider<?>> serializers;
    private final List<Supplier<DataProperty>> properties;
    
    private static List<Field> getOrComputeClassMappings(final Class<?> src) {
        List<Field> mappings = DataSerialization.classMappings.get(src);
        if (mappings == null) {
            LibNine.LOGGER.info("Calculating serialization mappings for class: {}", (Object)src.getName());
            mappings = MirrorUtils.getHierarchy(src).stream().flatMap(c -> Arrays.stream(c.getDeclaredFields())).filter(f -> f.isAnnotationPresent(AutoSerialize.class)).sorted(Comparator.comparing((Function<? super Object, ? extends Comparable>)Field::getName)).peek(f -> f.setAccessible(true)).collect((Collector<? super Object, ?, List<Field>>)Collectors.toList());
            DataSerialization.classMappings.put(src, mappings);
        }
        return mappings;
    }
    
    public DataSerialization(final Object target, final Collection<ISerializationProvider<?>> serializationProviders) {
        this.target = target;
        this.serializers = new IdentityHashMap<Class<?>, ISerializationProvider<?>>();
        for (final ISerializationProvider<?> provider : serializationProviders) {
            this.serializers.put(provider.getSerializationType(), provider);
        }
        this.properties = getOrComputeClassMappings(target.getClass()).stream().map(f -> new LazyConstant(() -> {
            final Class<?> type = f.getType();
            if (IDatum.class.isAssignableFrom(type)) {
                try {
                    return new DataPropertyDatum(f.getAnnotation(AutoSerialize.class), f.getName(), (IDatum<Object>)f.get(target));
                }
                catch (final Exception e) {
                    new IllegalStateException("Could not read field: " + f.toString(), e);
                    throw;
                }
            }
            if (ISerializable.class.isAssignableFrom(type)) {
                try {
                    return new DataPropertySerializable(f.getAnnotation(AutoSerialize.class), f.getName(), (ISerializable)f.get(target));
                }
                catch (final Exception e2) {
                    new IllegalStateException("Could not read field: " + f.toString(), e2);
                    throw;
                }
            }
            return new DataPropertyMutableField(f.getAnnotation(AutoSerialize.class), f.getName(), f);
        })).collect((Collector<? super Object, ?, List<Supplier<DataProperty>>>)Collectors.toList());
    }
    
    public DataSerialization(final Object target) {
        this(target, DataSerialization.DEFAULT_SERIALIZATION_PROVIDERS);
    }
    
    private Stream<DataProperty> resolveProperties() {
        return this.properties.stream().map((Function<? super Object, ? extends DataProperty>)Supplier::get);
    }
    
    public void serializeNBT(final NBTTagCompound tag) {
        this.resolveProperties().forEach(prop -> prop.serializeNBT(tag));
    }
    
    public void deserializeNBT(final NBTTagCompound tag) {
        this.resolveProperties().forEach(prop -> prop.deserializeNBT(tag));
    }
    
    public void serializeBytes(final ByteUtils.Writer data) {
        this.serializeBytes(data, true);
    }
    
    public void serializeBytes(final ByteUtils.Writer data, final boolean sync) {
        final Stream<DataProperty> props = this.resolveProperties();
        (sync ? props.filter(prop -> prop.sync) : props).forEach(prop -> prop.serializeBytes(data));
    }
    
    public void deserializeBytes(final ByteUtils.Reader data) {
        this.deserializeBytes(data, true);
    }
    
    public void deserializeBytes(final ByteUtils.Reader data, final boolean sync) {
        final Stream<DataProperty> props = this.resolveProperties();
        (sync ? props.filter(prop -> prop.sync) : props).forEach(prop -> prop.deserializeBytes(data));
    }
    
    private <T> ISerializationProvider<T> getSerializationProvider(final Class<T> clazz) {
        final ISerializationProvider<T> serializer = (ISerializationProvider<T>)this.serializers.get(clazz);
        if (serializer == null) {
            throw new UnsupportedOperationException("No serializer for type: " + clazz.getName());
        }
        return serializer;
    }
    
    static {
        DEFAULT_SERIALIZATION_PROVIDERS = Arrays.asList(new LambdaSerializer(Integer.class, NBTTagCompound::func_74768_a, NBTTagCompound::func_74762_e, ByteUtils.Writer::writeInt, ByteUtils.Reader::readInt), new LambdaSerializer(Float.class, NBTTagCompound::func_74776_a, NBTTagCompound::func_74760_g, ByteUtils.Writer::writeFloat, ByteUtils.Reader::readFloat), new LambdaSerializer(Double.class, NBTTagCompound::func_74780_a, NBTTagCompound::func_74769_h, ByteUtils.Writer::writeDouble, ByteUtils.Reader::readDouble), new LambdaSerializer(Byte.class, NBTTagCompound::func_74774_a, NBTTagCompound::func_74771_c, ByteUtils.Writer::writeByte, ByteUtils.Reader::readByte), new LambdaSerializer(Short.class, NBTTagCompound::func_74777_a, NBTTagCompound::func_74765_d, ByteUtils.Writer::writeShort, ByteUtils.Reader::readShort), new LambdaSerializer(Long.class, NBTTagCompound::func_74772_a, NBTTagCompound::func_74763_f, ByteUtils.Writer::writeLong, ByteUtils.Reader::readLong), new LambdaSerializer(Boolean.class, NBTTagCompound::func_74757_a, NBTTagCompound::func_74767_n, ByteUtils.Writer::writeBool, ByteUtils.Reader::readBool), new LambdaSerializer(String.class, NBTTagCompound::func_74778_a, NBTTagCompound::func_74779_i, ByteUtils.Writer::writeString, ByteUtils.Reader::readString), new LambdaSerializer(NBTTagCompound.class, NBTTagCompound::func_74782_a, NBTTagCompound::func_74775_l, ByteUtils.Writer::writeTagCompound, ByteUtils.Reader::readTagCompound), new LambdaSerializer(ItemStack.class, (t, k, s) -> {
            final NBTTagCompound i = new NBTTagCompound();
            s.func_77955_b(i);
            t.func_74782_a(k, (NBTBase)i);
            return;
        }, (t, k) -> new ItemStack(t.func_74775_l(k)), ByteUtils.Writer::writeItemStack, ByteUtils.Reader::readItemStack), new LambdaSerializer(Fluid.class, (t, k, f) -> t.func_74778_a(k, f.getName()), (t, k) -> FluidRegistry.getFluid(t.func_74779_i(k)), ByteUtils.Writer::writeFluid, ByteUtils.Reader::readFluid), new LambdaSerializer(FluidStack.class, (t, k, s) -> {
            final NBTTagCompound f2 = new NBTTagCompound();
            s.writeToNBT(f2);
            t.func_74782_a(k, (NBTBase)f2);
            return;
        }, (t, k) -> FluidStack.loadFluidStackFromNBT(t.func_74775_l(k)), ByteUtils.Writer::writeFluidStack, ByteUtils.Reader::readFluidStack), new LambdaSerializer(BlockPos.class, (t, k, p) -> t.func_74782_a(k, (NBTBase)NBTUtils.serializeBlockPos(p)), (t, k) -> NBTUtils.deserializeBlockPos(t.func_74775_l(k)), ByteUtils.Writer::writeBlockPos, ByteUtils.Reader::readBlockPos), new LambdaSerializer(WorldBlockPos.class, (t, k, p) -> t.func_74782_a(k, (NBTBase)NBTUtils.serializeWorldBlockPos(p)), (t, k) -> NBTUtils.deserializeWorldBlockPos(t.func_74775_l(k)), ByteUtils.Writer::writeWorldBlockPos, ByteUtils.Reader::readWorldBlockPos), new LambdaSerializer(Vec3d.class, (t, k, v) -> t.func_74782_a(k, (NBTBase)NBTUtils.serializeVec3d(v)), (t, k) -> NBTUtils.deserializeVec3d(t.func_74775_l(k)), ByteUtils.Writer::writeVec3d, ByteUtils.Reader::readVec3d), new LambdaSerializer(Vec2i.class, (t, k, v) -> t.func_74782_a(k, (NBTBase)NBTUtils.serializeVec2i(v)), (t, k) -> NBTUtils.deserializeVec2i(t.func_74775_l(k)), ByteUtils.Writer::writeVec2i, ByteUtils.Reader::readVec2i), new LambdaSerializer(UUID.class, (t, k, i) -> t.func_74778_a(k, i.toString()), (t, k) -> UUID.fromString(t.func_74779_i(k)), ByteUtils.Writer::writeUuid, ByteUtils.Reader::readUuid));
        classMappings = new IdentityHashMap<Class<?>, List<Field>>();
    }
    
    private abstract static class DataProperty
    {
        final String key;
        final boolean sync;
        
        DataProperty(final AutoSerialize annot, final String fallbackName) {
            final String name = annot.value();
            this.key = FormatUtils.toTitleCase(name.isEmpty() ? fallbackName : name);
            this.sync = annot.sync();
        }
        
        abstract void serializeNBT(final NBTTagCompound p0);
        
        abstract void deserializeNBT(final NBTTagCompound p0);
        
        abstract void serializeBytes(final ByteUtils.Writer p0);
        
        abstract void deserializeBytes(final ByteUtils.Reader p0);
    }
    
    private static class DataPropertySerializable extends DataProperty
    {
        private final ISerializable datum;
        
        DataPropertySerializable(final AutoSerialize annot, final String fallbackName, final ISerializable datum) {
            super(annot, fallbackName);
            this.datum = datum;
        }
        
        public void serializeNBT(final NBTTagCompound tag) {
            final NBTTagCompound serTag = new NBTTagCompound();
            this.datum.serNBT(serTag);
            tag.func_74782_a(this.key, (NBTBase)serTag);
        }
        
        public void deserializeNBT(final NBTTagCompound tag) {
            this.datum.deserNBT(tag.func_74775_l(this.key));
        }
        
        public void serializeBytes(final ByteUtils.Writer data) {
            this.datum.serBytes(data);
        }
        
        public void deserializeBytes(final ByteUtils.Reader data) {
            this.datum.deserBytes(data);
        }
    }
    
    private class DataPropertyDatum<T> extends DataProperty
    {
        private final IDatum<T> datum;
        @Nullable
        private Class<T> dataClass;
        
        DataPropertyDatum(final AutoSerialize annot, final String fallbackName, final IDatum<T> datum) {
            super(annot, fallbackName);
            this.dataClass = null;
            this.datum = datum;
        }
        
        private Class<T> getDataClass() {
            if (this.dataClass == null) {
                this.dataClass = (Class<T>)this.datum.get().getClass();
            }
            return this.dataClass;
        }
        
        public void serializeNBT(final NBTTagCompound tag) {
            if (this.getDataClass().isEnum()) {
                tag.func_74777_a(this.key, (short)((Enum)this.datum.get()).ordinal());
            }
            else {
                DataSerialization.this.getSerializationProvider((Class<Object>)this.getDataClass()).serializeNBT(this.datum.get(), this.key, tag);
            }
        }
        
        public void deserializeNBT(final NBTTagCompound tag) {
            if (this.getDataClass().isEnum()) {
                this.datum.set(this.getDataClass().getEnumConstants()[tag.func_74765_d(this.key)]);
            }
            else {
                this.datum.set(DataSerialization.this.getSerializationProvider((Class<Object>)this.getDataClass()).deserializeNBT(this.key, tag));
            }
        }
        
        public void serializeBytes(final ByteUtils.Writer data) {
            if (this.getDataClass().isEnum()) {
                data.writeShort((short)((Enum)this.datum.get()).ordinal());
            }
            else {
                DataSerialization.this.getSerializationProvider((Class<Object>)this.getDataClass()).serializeBytes(this.datum.get(), data);
            }
        }
        
        public void deserializeBytes(final ByteUtils.Reader data) {
            if (this.getDataClass().isEnum()) {
                this.datum.set(this.getDataClass().getEnumConstants()[data.readShort()]);
            }
            else {
                this.datum.set(DataSerialization.this.getSerializationProvider((Class<Object>)this.getDataClass()).deserializeBytes(data));
            }
        }
    }
    
    private class DataPropertyMutableField<T> extends DataProperty
    {
        private final Field field;
        private final Class<T> dataClass;
        
        DataPropertyMutableField(final AutoSerialize annot, final String fallbackName, final Field field) {
            super(annot, fallbackName);
            this.field = field;
            this.dataClass = (Class<T>)field.getType();
        }
        
        private T fieldGet() {
            try {
                return (T)this.field.get(DataSerialization.this.target);
            }
            catch (final Exception e) {
                throw new IllegalStateException("Could not read field: " + this.field.toString(), e);
            }
        }
        
        private void fieldSet(final T value) {
            try {
                this.field.set(DataSerialization.this.target, value);
            }
            catch (final Exception e) {
                throw new IllegalStateException("Could not write field: " + this.field.toString(), e);
            }
        }
        
        @Override
        void serializeNBT(final NBTTagCompound tag) {
            if (this.dataClass.isEnum()) {
                tag.func_74777_a(this.key, (short)this.fieldGet().ordinal());
            }
            else {
                DataSerialization.this.getSerializationProvider((Class<Object>)this.dataClass).serializeNBT(this.fieldGet(), this.key, tag);
            }
        }
        
        @Override
        void deserializeNBT(final NBTTagCompound tag) {
            if (this.dataClass.isEnum()) {
                this.fieldSet(this.dataClass.getEnumConstants()[tag.func_74765_d(this.key)]);
            }
            else {
                this.fieldSet(DataSerialization.this.getSerializationProvider((Class<Object>)this.dataClass).deserializeNBT(this.key, tag));
            }
        }
        
        @Override
        void serializeBytes(final ByteUtils.Writer data) {
            if (this.dataClass.isEnum()) {
                data.writeShort((short)this.fieldGet().ordinal());
            }
            else {
                DataSerialization.this.getSerializationProvider((Class<Object>)this.dataClass).serializeBytes(this.fieldGet(), data);
            }
        }
        
        @Override
        void deserializeBytes(final ByteUtils.Reader data) {
            if (this.dataClass.isEnum()) {
                this.fieldSet(this.dataClass.getEnumConstants()[data.readShort()]);
            }
            else {
                this.fieldSet(DataSerialization.this.getSerializationProvider((Class<Object>)this.dataClass).deserializeBytes(data));
            }
        }
    }
}
