// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate;

import com.google.common.base.Objects;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.base.Preconditions;
import slimeknights.mantle.configurate.objectmapping.DefaultObjectMapperFactory;
import slimeknights.mantle.configurate.objectmapping.serialize.TypeSerializers;
import slimeknights.mantle.configurate.util.MapFactories;
import java.util.Collection;
import java.util.Set;
import slimeknights.mantle.configurate.objectmapping.ObjectMapperFactory;
import com.google.common.collect.ImmutableSet;
import slimeknights.mantle.configurate.objectmapping.serialize.TypeSerializerCollection;
import slimeknights.mantle.configurate.util.MapFactory;

public class ConfigurationOptions
{
    private final MapFactory mapSupplier;
    private final String header;
    private final TypeSerializerCollection serializers;
    private final ImmutableSet<Class<?>> acceptedTypes;
    private final ObjectMapperFactory objectMapperFactory;
    private final boolean shouldCopyDefaults;
    
    private ConfigurationOptions(final MapFactory mapSupplier, final String header, final TypeSerializerCollection serializers, final Set<Class<?>> acceptedTypes, final ObjectMapperFactory objectMapperFactory, final boolean shouldCopyDefaults) {
        this.mapSupplier = mapSupplier;
        this.header = header;
        this.serializers = serializers;
        this.acceptedTypes = (ImmutableSet<Class<?>>)((acceptedTypes == null) ? null : ImmutableSet.copyOf((Collection)acceptedTypes));
        this.objectMapperFactory = objectMapperFactory;
        this.shouldCopyDefaults = shouldCopyDefaults;
    }
    
    public static ConfigurationOptions defaults() {
        return new ConfigurationOptions(MapFactories.insertionOrdered(), null, TypeSerializers.getDefaultSerializers(), null, DefaultObjectMapperFactory.getInstance(), false);
    }
    
    public MapFactory getMapFactory() {
        return this.mapSupplier;
    }
    
    public ConfigurationOptions setMapFactory(final MapFactory factory) {
        Preconditions.checkNotNull((Object)factory, (Object)"factory");
        return new ConfigurationOptions(factory, this.header, this.serializers, (Set<Class<?>>)this.acceptedTypes, this.objectMapperFactory, this.shouldCopyDefaults);
    }
    
    public String getHeader() {
        return this.header;
    }
    
    public ConfigurationOptions setHeader(final String header) {
        return new ConfigurationOptions(this.mapSupplier, header, this.serializers, (Set<Class<?>>)this.acceptedTypes, this.objectMapperFactory, this.shouldCopyDefaults);
    }
    
    public TypeSerializerCollection getSerializers() {
        return this.serializers;
    }
    
    public ConfigurationOptions setSerializers(final TypeSerializerCollection serializers) {
        return new ConfigurationOptions(this.mapSupplier, this.header, serializers, (Set<Class<?>>)this.acceptedTypes, this.objectMapperFactory, this.shouldCopyDefaults);
    }
    
    public ObjectMapperFactory getObjectMapperFactory() {
        return this.objectMapperFactory;
    }
    
    public ConfigurationOptions setObjectMapperFactory(final ObjectMapperFactory factory) {
        Preconditions.checkNotNull((Object)factory, (Object)"factory");
        return new ConfigurationOptions(this.mapSupplier, this.header, this.serializers, (Set<Class<?>>)this.acceptedTypes, factory, this.shouldCopyDefaults);
    }
    
    public boolean acceptsType(final Class<?> type) {
        if (this.acceptedTypes == null) {
            return true;
        }
        if (this.acceptedTypes.contains((Object)type)) {
            return true;
        }
        for (final Class<?> clazz : this.acceptedTypes) {
            if (clazz.isAssignableFrom(type)) {
                return true;
            }
        }
        return false;
    }
    
    public ConfigurationOptions setAcceptedTypes(final Set<Class<?>> acceptedTypes) {
        return new ConfigurationOptions(this.mapSupplier, this.header, this.serializers, acceptedTypes, this.objectMapperFactory, this.shouldCopyDefaults);
    }
    
    public boolean shouldCopyDefaults() {
        return this.shouldCopyDefaults;
    }
    
    public ConfigurationOptions setShouldCopyDefaults(final boolean shouldCopyDefaults) {
        return new ConfigurationOptions(this.mapSupplier, this.header, this.serializers, (Set<Class<?>>)this.acceptedTypes, this.objectMapperFactory, shouldCopyDefaults);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ConfigurationOptions)) {
            return false;
        }
        final ConfigurationOptions that = (ConfigurationOptions)o;
        return Objects.equal((Object)this.shouldCopyDefaults, (Object)that.shouldCopyDefaults) && Objects.equal((Object)this.mapSupplier, (Object)that.mapSupplier) && Objects.equal((Object)this.header, (Object)that.header) && Objects.equal((Object)this.serializers, (Object)that.serializers) && Objects.equal((Object)this.acceptedTypes, (Object)that.acceptedTypes) && Objects.equal((Object)this.objectMapperFactory, (Object)that.objectMapperFactory);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { this.mapSupplier, this.header, this.serializers, this.acceptedTypes, this.objectMapperFactory, this.shouldCopyDefaults });
    }
}
