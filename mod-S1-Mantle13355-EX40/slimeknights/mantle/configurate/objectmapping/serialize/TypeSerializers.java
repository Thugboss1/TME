// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.objectmapping.serialize;

import java.util.regex.PatternSyntaxException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.lang.reflect.Modifier;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import slimeknights.mantle.configurate.SimpleConfigurationNode;
import java.lang.reflect.Type;
import java.lang.reflect.ParameterizedType;
import java.util.LinkedHashMap;
import java.util.Optional;
import slimeknights.mantle.configurate.util.EnumLookup;
import slimeknights.mantle.configurate.Types;
import slimeknights.mantle.configurate.objectmapping.ObjectMappingException;
import slimeknights.mantle.configurate.objectmapping.InvalidTypeException;
import slimeknights.mantle.configurate.ConfigurationNode;
import java.util.regex.Pattern;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.net.URL;
import java.net.URI;
import com.google.common.reflect.TypeToken;

public class TypeSerializers
{
    private static final TypeSerializerCollection DEFAULT_SERIALIZERS;
    
    public static TypeSerializerCollection getDefaultSerializers() {
        return TypeSerializers.DEFAULT_SERIALIZERS;
    }
    
    static {
        (DEFAULT_SERIALIZERS = new TypeSerializerCollection(null)).registerType((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)URI.class), (TypeSerializer<? super Object>)new URISerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.registerType((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)URL.class), (TypeSerializer<? super Object>)new URLSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.registerType((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)UUID.class), (TypeSerializer<? super Object>)new UUIDSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.registerPredicate(input -> input.getRawType().isAnnotationPresent(ConfigSerializable.class), new AnnotatedObjectSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.registerType((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)Number.class), (TypeSerializer<? super Object>)new NumberSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.registerType((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)String.class), (TypeSerializer<? super Object>)new StringSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.registerType((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)Boolean.class), (TypeSerializer<? super Object>)new BooleanSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.registerType((com.google.common.reflect.TypeToken<Object>)new TypeToken<Map<?, ?>>() {}, (TypeSerializer<? super Object>)new MapSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.registerType((com.google.common.reflect.TypeToken<Object>)new TypeToken<List<?>>() {}, (TypeSerializer<? super Object>)new ListSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.registerType((com.google.common.reflect.TypeToken<Object>)new TypeToken<Enum<?>>() {}, (TypeSerializer<? super Object>)new EnumValueSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.registerType((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)Pattern.class), (TypeSerializer<? super Object>)new PatternSerializer());
    }
    
    private static class StringSerializer implements TypeSerializer<String>
    {
        @Override
        public String deserialize(final TypeToken<?> type, final ConfigurationNode value) throws InvalidTypeException {
            return value.getString();
        }
        
        @Override
        public void serialize(final TypeToken<?> type, final String obj, final ConfigurationNode value) {
            value.setValue(obj);
        }
    }
    
    private static class NumberSerializer implements TypeSerializer<Number>
    {
        @Override
        public Number deserialize(TypeToken<?> type, final ConfigurationNode value) throws InvalidTypeException {
            type = (TypeToken<?>)type.wrap();
            final Class<?> clazz = type.getRawType();
            if (Integer.class.equals(clazz)) {
                return value.getInt();
            }
            if (Long.class.equals(clazz)) {
                return value.getLong();
            }
            if (Short.class.equals(clazz)) {
                return (short)value.getInt();
            }
            if (Byte.class.equals(clazz)) {
                return (byte)value.getInt();
            }
            if (Float.class.equals(clazz)) {
                return value.getFloat();
            }
            if (Double.class.equals(clazz)) {
                return value.getDouble();
            }
            return null;
        }
        
        @Override
        public void serialize(final TypeToken<?> type, final Number obj, final ConfigurationNode value) {
            value.setValue(obj);
        }
    }
    
    private static class BooleanSerializer implements TypeSerializer<Boolean>
    {
        @Override
        public Boolean deserialize(final TypeToken<?> type, final ConfigurationNode value) throws InvalidTypeException {
            return value.getBoolean();
        }
        
        @Override
        public void serialize(final TypeToken<?> type, final Boolean obj, final ConfigurationNode value) {
            value.setValue(Types.asBoolean(obj));
        }
    }
    
    private static class EnumValueSerializer implements TypeSerializer<Enum>
    {
        @Override
        public Enum deserialize(final TypeToken<?> type, final ConfigurationNode value) throws ObjectMappingException {
            final String enumConstant = value.getString();
            if (enumConstant == null) {
                throw new ObjectMappingException("No value present in node " + value);
            }
            final Optional<Enum> ret = (Optional<Enum>)EnumLookup.lookupEnum(type.getRawType().asSubclass(Enum.class), enumConstant);
            if (!ret.isPresent()) {
                throw new ObjectMappingException("Invalid enum constant provided for " + value.getKey() + ": Expected a value of enum " + type + ", got " + enumConstant);
            }
            return ret.get();
        }
        
        @Override
        public void serialize(final TypeToken<?> type, final Enum obj, final ConfigurationNode value) throws ObjectMappingException {
            value.setValue(obj.name());
        }
    }
    
    private static class MapSerializer implements TypeSerializer<Map<?, ?>>
    {
        @Override
        public Map<?, ?> deserialize(final TypeToken<?> type, final ConfigurationNode node) throws ObjectMappingException {
            final Map<Object, Object> ret = new LinkedHashMap<Object, Object>();
            if (node.hasMapChildren()) {
                if (!(type.getType() instanceof ParameterizedType)) {
                    throw new ObjectMappingException("Raw types are not supported for collections");
                }
                final TypeToken<?> key = (TypeToken<?>)type.resolveType((Type)Map.class.getTypeParameters()[0]);
                final TypeToken<?> value = (TypeToken<?>)type.resolveType((Type)Map.class.getTypeParameters()[1]);
                final TypeSerializer keySerial = node.getOptions().getSerializers().get(key);
                final TypeSerializer valueSerial = node.getOptions().getSerializers().get(value);
                if (keySerial == null) {
                    throw new ObjectMappingException("No type serializer available for type " + key);
                }
                if (valueSerial == null) {
                    throw new ObjectMappingException("No type serializer available for type " + value);
                }
                for (final Map.Entry<Object, ? extends ConfigurationNode> ent : node.getChildrenMap().entrySet()) {
                    final Object keyValue = keySerial.deserialize(key, SimpleConfigurationNode.root().setValue(ent.getKey()));
                    final Object valueValue = valueSerial.deserialize(value, (ConfigurationNode)ent.getValue());
                    if (keyValue != null) {
                        if (valueValue == null) {
                            continue;
                        }
                        ret.put(keyValue, valueValue);
                    }
                }
            }
            return ret;
        }
        
        @Override
        public void serialize(final TypeToken<?> type, final Map<?, ?> obj, final ConfigurationNode node) throws ObjectMappingException {
            if (!(type.getType() instanceof ParameterizedType)) {
                throw new ObjectMappingException("Raw types are not supported for collections");
            }
            final TypeToken<?> key = (TypeToken<?>)type.resolveType((Type)Map.class.getTypeParameters()[0]);
            final TypeToken<?> value = (TypeToken<?>)type.resolveType((Type)Map.class.getTypeParameters()[1]);
            final TypeSerializer keySerial = node.getOptions().getSerializers().get(key);
            final TypeSerializer valueSerial = node.getOptions().getSerializers().get(value);
            if (keySerial == null) {
                throw new ObjectMappingException("No type serializer available for type " + key);
            }
            if (valueSerial == null) {
                throw new ObjectMappingException("No type serializer available for type " + value);
            }
            node.setValue(ImmutableMap.of());
            for (final Map.Entry<?, ?> ent : obj.entrySet()) {
                final SimpleConfigurationNode keyNode = SimpleConfigurationNode.root();
                keySerial.serialize(key, ent.getKey(), keyNode);
                valueSerial.serialize(value, ent.getValue(), node.getNode(keyNode.getValue()));
            }
        }
    }
    
    private static class ListSerializer implements TypeSerializer<List<?>>
    {
        @Override
        public List<?> deserialize(final TypeToken<?> type, final ConfigurationNode value) throws ObjectMappingException {
            if (!(type.getType() instanceof ParameterizedType)) {
                throw new ObjectMappingException("Raw types are not supported for collections");
            }
            final TypeToken<?> entryType = (TypeToken<?>)type.resolveType((Type)List.class.getTypeParameters()[0]);
            final TypeSerializer entrySerial = value.getOptions().getSerializers().get(entryType);
            if (entrySerial == null) {
                throw new ObjectMappingException("No applicable type serializer for type " + entryType);
            }
            if (value.hasListChildren()) {
                final List<? extends ConfigurationNode> values = value.getChildrenList();
                final List<Object> ret = new ArrayList<Object>(values.size());
                for (final ConfigurationNode ent : values) {
                    ret.add(entrySerial.deserialize(entryType, ent));
                }
                return ret;
            }
            final Object unwrappedVal = value.getValue();
            if (unwrappedVal != null) {
                return Lists.newArrayList(new Object[] { entrySerial.deserialize(entryType, value) });
            }
            return new ArrayList<Object>();
        }
        
        @Override
        public void serialize(final TypeToken<?> type, final List<?> obj, final ConfigurationNode value) throws ObjectMappingException {
            if (!(type.getType() instanceof ParameterizedType)) {
                throw new ObjectMappingException("Raw types are not supported for collections");
            }
            final TypeToken<?> entryType = (TypeToken<?>)type.resolveType((Type)List.class.getTypeParameters()[0]);
            final TypeSerializer entrySerial = value.getOptions().getSerializers().get(entryType);
            if (entrySerial == null) {
                throw new ObjectMappingException("No applicable type serializer for type " + entryType);
            }
            value.setValue(ImmutableList.of());
            for (final Object ent : obj) {
                entrySerial.serialize(entryType, ent, value.getAppendedNode());
            }
        }
    }
    
    private static class AnnotatedObjectSerializer implements TypeSerializer<Object>
    {
        @Override
        public Object deserialize(final TypeToken<?> type, final ConfigurationNode value) throws ObjectMappingException {
            final Class<?> clazz = this.getInstantiableType(type, value.getNode("__class__").getString());
            return value.getOptions().getObjectMapperFactory().getMapper(clazz).bindToNew().populate(value);
        }
        
        private Class<?> getInstantiableType(final TypeToken<?> type, final String configuredName) throws ObjectMappingException {
            if (type.getRawType().isInterface() || Modifier.isAbstract(type.getRawType().getModifiers())) {
                if (configuredName == null) {
                    throw new ObjectMappingException("No available configured type for instances of " + type);
                }
                try {
                    final Class<?> retClass = Class.forName(configuredName);
                    return retClass;
                }
                catch (final ClassNotFoundException e) {
                    throw new ObjectMappingException("Unknown class of object " + configuredName, e);
                }
            }
            final Class<?> retClass = type.getRawType();
            return retClass;
        }
        
        @Override
        public void serialize(final TypeToken<?> type, final Object obj, final ConfigurationNode value) throws ObjectMappingException {
            if (type.getRawType().isInterface() || Modifier.isAbstract(type.getRawType().getModifiers())) {
                value.getNode("__class__").setValue(type.getRawType().getCanonicalName());
            }
            value.getOptions().getObjectMapperFactory().getMapper(obj.getClass()).bind(obj).serialize(value);
        }
    }
    
    private static class URISerializer implements TypeSerializer<URI>
    {
        @Override
        public URI deserialize(final TypeToken<?> type, final ConfigurationNode value) throws ObjectMappingException {
            final String plainUri = value.getString();
            if (plainUri == null) {
                throw new ObjectMappingException("No value present in node " + value);
            }
            URI uri;
            try {
                uri = new URI(plainUri);
            }
            catch (final URISyntaxException e) {
                throw new ObjectMappingException("Invalid URI string provided for " + value.getKey() + ": got " + plainUri);
            }
            return uri;
        }
        
        @Override
        public void serialize(final TypeToken<?> type, final URI obj, final ConfigurationNode value) throws ObjectMappingException {
            value.setValue(obj.toString());
        }
    }
    
    private static class URLSerializer implements TypeSerializer<URL>
    {
        @Override
        public URL deserialize(final TypeToken<?> type, final ConfigurationNode value) throws ObjectMappingException {
            final String plainUrl = value.getString();
            if (plainUrl == null) {
                throw new ObjectMappingException("No value present in node " + value);
            }
            URL url;
            try {
                url = new URL(plainUrl);
            }
            catch (final MalformedURLException e) {
                throw new ObjectMappingException("Invalid URL string provided for " + value.getKey() + ": got " + plainUrl);
            }
            return url;
        }
        
        @Override
        public void serialize(final TypeToken<?> type, final URL obj, final ConfigurationNode value) throws ObjectMappingException {
            value.setValue(obj.toString());
        }
    }
    
    private static class UUIDSerializer implements TypeSerializer<UUID>
    {
        @Override
        public UUID deserialize(final TypeToken<?> type, final ConfigurationNode value) throws ObjectMappingException {
            try {
                return UUID.fromString(value.getString());
            }
            catch (final IllegalArgumentException ex) {
                throw new ObjectMappingException("Value not a UUID", ex);
            }
        }
        
        @Override
        public void serialize(final TypeToken<?> type, final UUID obj, final ConfigurationNode value) throws ObjectMappingException {
            value.setValue(obj.toString());
        }
    }
    
    private static class PatternSerializer implements TypeSerializer<Pattern>
    {
        @Override
        public Pattern deserialize(final TypeToken<?> type, final ConfigurationNode value) throws ObjectMappingException {
            try {
                return Pattern.compile(value.getString());
            }
            catch (final PatternSyntaxException ex) {
                throw new ObjectMappingException(ex);
            }
        }
        
        @Override
        public void serialize(final TypeToken<?> type, final Pattern obj, final ConfigurationNode value) throws ObjectMappingException {
            value.setValue(obj.pattern());
        }
    }
}
