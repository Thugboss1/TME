// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate;

import java.util.Map;
import slimeknights.mantle.configurate.objectmapping.serialize.TypeSerializer;
import slimeknights.mantle.configurate.objectmapping.ObjectMappingException;
import com.google.common.collect.ImmutableList;
import com.google.common.reflect.TypeToken;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

public interface ConfigurationNode
{
    public static final int NUMBER_DEF = 0;
    
    Object getKey();
    
    Object[] getPath();
    
    ConfigurationNode getParent();
    
    ConfigurationOptions getOptions();
    
    default Object getValue() {
        return this.getValue((Object)null);
    }
    
    Object getValue(final Object p0);
    
    Object getValue(final Supplier<Object> p0);
    
    default <T> T getValue(final Function<Object, T> transformer) {
        return this.getValue(transformer, (T)null);
    }
    
     <T> T getValue(final Function<Object, T> p0, final T p1);
    
     <T> T getValue(final Function<Object, T> p0, final Supplier<T> p1);
    
     <T> List<T> getList(final Function<Object, T> p0);
    
     <T> List<T> getList(final Function<Object, T> p0, final List<T> p1);
    
     <T> List<T> getList(final Function<Object, T> p0, final Supplier<List<T>> p1);
    
    default <T> List<T> getList(final TypeToken<T> type) throws ObjectMappingException {
        return this.getList(type, (List<T>)ImmutableList.of());
    }
    
     <T> List<T> getList(final TypeToken<T> p0, final List<T> p1) throws ObjectMappingException;
    
     <T> List<T> getList(final TypeToken<T> p0, final Supplier<List<T>> p1) throws ObjectMappingException;
    
    default String getString() {
        return this.getString(null);
    }
    
    default String getString(final String def) {
        return this.getValue(Types::asString, def);
    }
    
    default float getFloat() {
        return this.getFloat(0.0f);
    }
    
    default float getFloat(final float def) {
        return this.getValue(Types::asFloat, def);
    }
    
    default double getDouble() {
        return this.getDouble(0.0);
    }
    
    default double getDouble(final double def) {
        return this.getValue(Types::asDouble, def);
    }
    
    default int getInt() {
        return this.getInt(0);
    }
    
    default int getInt(final int def) {
        return this.getValue(Types::asInt, def);
    }
    
    default long getLong() {
        return this.getLong(0L);
    }
    
    default long getLong(final long def) {
        return this.getValue(Types::asLong, def);
    }
    
    default boolean getBoolean() {
        return this.getBoolean(false);
    }
    
    default boolean getBoolean(final boolean def) {
        return this.getValue(Types::asBoolean, def);
    }
    
    ConfigurationNode setValue(final Object p0);
    
    default <T> T getValue(final TypeToken<T> type) throws ObjectMappingException {
        return this.getValue(type, (T)null);
    }
    
     <T> T getValue(final TypeToken<T> p0, final T p1) throws ObjectMappingException;
    
     <T> T getValue(final TypeToken<T> p0, final Supplier<T> p1) throws ObjectMappingException;
    
    default <T> ConfigurationNode setValue(final TypeToken<T> type, final T value) throws ObjectMappingException {
        if (value == null) {
            this.setValue(null);
            return this;
        }
        final TypeSerializer serial = this.getOptions().getSerializers().get(type);
        if (serial != null) {
            serial.serialize(type, value, this);
        }
        else {
            if (!this.getOptions().acceptsType(value.getClass())) {
                throw new ObjectMappingException("No serializer available for type " + type);
            }
            this.setValue(value);
        }
        return this;
    }
    
    ConfigurationNode mergeValuesFrom(final ConfigurationNode p0);
    
    boolean hasListChildren();
    
    boolean hasMapChildren();
    
    List<? extends ConfigurationNode> getChildrenList();
    
    Map<Object, ? extends ConfigurationNode> getChildrenMap();
    
    boolean removeChild(final Object p0);
    
    ConfigurationNode getAppendedNode();
    
    ConfigurationNode getNode(final Object... p0);
    
    boolean isVirtual();
}
