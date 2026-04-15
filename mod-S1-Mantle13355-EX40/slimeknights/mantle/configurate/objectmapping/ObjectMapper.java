// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.objectmapping;

import java.util.Iterator;
import slimeknights.mantle.configurate.commented.CommentedConfigurationNode;
import slimeknights.mantle.configurate.objectmapping.serialize.TypeSerializer;
import slimeknights.mantle.configurate.ConfigurationNode;
import com.google.common.reflect.TypeToken;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Field;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import com.google.common.base.Preconditions;
import java.util.Map;
import java.lang.reflect.Constructor;

public class ObjectMapper<T>
{
    private final Class<T> clazz;
    private final Constructor<T> constructor;
    private final Map<String, FieldData> cachedFields;
    
    public static <T> ObjectMapper<T> forClass(final Class<T> clazz) throws ObjectMappingException {
        return DefaultObjectMapperFactory.getInstance().getMapper(clazz);
    }
    
    public static <T> BoundInstance forObject(final T obj) throws ObjectMappingException {
        Preconditions.checkNotNull((Object)obj);
        return forClass(obj.getClass()).bind(obj);
    }
    
    protected ObjectMapper(final Class<T> clazz) throws ObjectMappingException {
        this.cachedFields = new HashMap<String, FieldData>();
        this.clazz = clazz;
        Constructor<T> constructor = null;
        try {
            constructor = clazz.getDeclaredConstructor((Class<?>[])new Class[0]);
            constructor.setAccessible(true);
        }
        catch (final NoSuchMethodException ex) {}
        this.constructor = constructor;
        Class<? super T> collectClass = clazz;
        do {
            this.collectFields(this.cachedFields, collectClass);
        } while (!(collectClass = collectClass.getSuperclass()).equals(Object.class));
    }
    
    protected void collectFields(final Map<String, FieldData> cachedFields, final Class<? super T> clazz) throws ObjectMappingException {
        for (final Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(Setting.class)) {
                final Setting setting = field.getAnnotation(Setting.class);
                String path = setting.value();
                if (path.isEmpty()) {
                    path = field.getName();
                }
                final FieldData data = new FieldData(field, setting.comment());
                field.setAccessible(true);
                if (!cachedFields.containsKey(path)) {
                    cachedFields.put(path, data);
                }
            }
        }
    }
    
    protected T constructObject() throws ObjectMappingException {
        if (this.constructor == null) {
            throw new ObjectMappingException("No zero-arg constructor is available for class " + this.clazz + " but is required to construct new instances!");
        }
        try {
            return this.constructor.newInstance(new Object[0]);
        }
        catch (final InstantiationException e) {
            throw new ObjectMappingException("Unable to create instance of target class " + this.clazz, e);
        }
        catch (final IllegalAccessException e2) {
            throw new ObjectMappingException("Unable to create instance of target class " + this.clazz, e2);
        }
        catch (final InvocationTargetException e3) {
            throw new ObjectMappingException("Unable to create instance of target class " + this.clazz, e3);
        }
    }
    
    public boolean canCreateInstances() {
        return this.constructor != null;
    }
    
    public BoundInstance bind(final T instance) {
        return new BoundInstance(instance);
    }
    
    public BoundInstance bindToNew() throws ObjectMappingException {
        return new BoundInstance(this.constructObject());
    }
    
    public Class<T> getMappedType() {
        return this.clazz;
    }
    
    protected static class FieldData
    {
        private final Field field;
        private final TypeToken<?> fieldType;
        private final String comment;
        
        public FieldData(final Field field, final String comment) throws ObjectMappingException {
            this.field = field;
            this.comment = comment;
            this.fieldType = (TypeToken<?>)TypeToken.of(field.getGenericType());
        }
        
        public void deserializeFrom(final Object instance, final ConfigurationNode node) throws ObjectMappingException {
            final TypeSerializer<?> serial = node.getOptions().getSerializers().get(this.fieldType);
            if (serial == null) {
                throw new ObjectMappingException("No TypeSerializer found for field " + this.field.getName() + " of type " + this.fieldType);
            }
            final Object newVal = node.isVirtual() ? null : serial.deserialize(this.fieldType, node);
            try {
                if (newVal == null) {
                    final Object existingVal = this.field.get(instance);
                    if (existingVal != null) {
                        this.serializeTo(instance, node);
                    }
                }
                else {
                    this.field.set(instance, newVal);
                }
            }
            catch (final IllegalAccessException e) {
                throw new ObjectMappingException("Unable to deserialize field " + this.field.getName(), e);
            }
        }
        
        public void serializeTo(final Object instance, final ConfigurationNode node) throws ObjectMappingException {
            try {
                final Object fieldVal = this.field.get(instance);
                if (fieldVal == null) {
                    node.setValue(null);
                }
                else {
                    final TypeSerializer serial = node.getOptions().getSerializers().get(this.fieldType);
                    if (serial == null) {
                        throw new ObjectMappingException("No TypeSerializer found for field " + this.field.getName() + " of type " + this.fieldType);
                    }
                    serial.serialize(this.fieldType, fieldVal, node);
                }
                if (node instanceof CommentedConfigurationNode && this.comment != null && !this.comment.isEmpty()) {
                    final CommentedConfigurationNode commentNode = (CommentedConfigurationNode)node;
                    if (!commentNode.getComment().isPresent()) {
                        commentNode.setComment(this.comment);
                    }
                }
            }
            catch (final IllegalAccessException e) {
                throw new ObjectMappingException("Unable to serialize field " + this.field.getName(), e);
            }
        }
    }
    
    public class BoundInstance
    {
        private final T boundInstance;
        
        protected BoundInstance(final T boundInstance) {
            this.boundInstance = boundInstance;
        }
        
        public T populate(final ConfigurationNode source) throws ObjectMappingException {
            for (final Map.Entry<String, FieldData> ent : ObjectMapper.this.cachedFields.entrySet()) {
                final ConfigurationNode node = source.getNode(ent.getKey());
                ent.getValue().deserializeFrom(this.boundInstance, node);
            }
            return this.boundInstance;
        }
        
        public void serialize(final ConfigurationNode target) throws ObjectMappingException {
            for (final Map.Entry<String, FieldData> ent : ObjectMapper.this.cachedFields.entrySet()) {
                final ConfigurationNode node = target.getNode(ent.getKey());
                ent.getValue().serializeTo(this.boundInstance, node);
            }
        }
        
        public T getInstance() {
            return this.boundInstance;
        }
    }
}
