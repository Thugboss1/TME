// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal;

import java.util.Iterator;
import java.util.Collection;
import de.keksuccino.konkrete.json.jsonpath.PathNotFoundException;
import de.keksuccino.konkrete.json.jsonpath.spi.json.JsonProvider;
import de.keksuccino.konkrete.json.jsonpath.InvalidModificationException;
import de.keksuccino.konkrete.json.jsonpath.MapFunction;
import de.keksuccino.konkrete.json.jsonpath.Configuration;

public abstract class PathRef implements Comparable<PathRef>
{
    public static final PathRef NO_OP;
    protected Object parent;
    
    private PathRef(final Object parent) {
        this.parent = parent;
    }
    
    abstract Object getAccessor();
    
    public abstract void set(final Object p0, final Configuration p1);
    
    public abstract void convert(final MapFunction p0, final Configuration p1);
    
    public abstract void delete(final Configuration p0);
    
    public abstract void add(final Object p0, final Configuration p1);
    
    public abstract void put(final String p0, final Object p1, final Configuration p2);
    
    public abstract void renameKey(final String p0, final String p1, final Configuration p2);
    
    protected void renameInMap(final Object targetMap, final String oldKeyName, final String newKeyName, final Configuration configuration) {
        if (!configuration.jsonProvider().isMap(targetMap)) {
            throw new InvalidModificationException("Can only rename properties in a map");
        }
        if (configuration.jsonProvider().getMapValue(targetMap, oldKeyName) == JsonProvider.UNDEFINED) {
            throw new PathNotFoundException("No results for Key " + oldKeyName + " found in map!");
        }
        configuration.jsonProvider().setProperty(targetMap, newKeyName, configuration.jsonProvider().getMapValue(targetMap, oldKeyName));
        configuration.jsonProvider().removeProperty(targetMap, oldKeyName);
    }
    
    protected boolean targetInvalid(final Object target) {
        return target == JsonProvider.UNDEFINED || target == null;
    }
    
    @Override
    public int compareTo(final PathRef o) {
        return this.getAccessor().toString().compareTo(o.getAccessor().toString()) * -1;
    }
    
    public static PathRef create(final Object obj, final String property) {
        return new ObjectPropertyPathRef(obj, property);
    }
    
    public static PathRef create(final Object obj, final Collection<String> properties) {
        return new ObjectMultiPropertyPathRef(obj, (Collection)properties);
    }
    
    public static PathRef create(final Object array, final int index) {
        return new ArrayIndexPathRef(array, index);
    }
    
    public static PathRef createRoot(final Object root) {
        return new RootPathRef(root);
    }
    
    static {
        NO_OP = new PathRef(null) {
            public Object getAccessor() {
                return null;
            }
            
            @Override
            public void set(final Object newVal, final Configuration configuration) {
            }
            
            @Override
            public void convert(final MapFunction mapFunction, final Configuration configuration) {
            }
            
            @Override
            public void delete(final Configuration configuration) {
            }
            
            @Override
            public void add(final Object newVal, final Configuration configuration) {
            }
            
            @Override
            public void put(final String key, final Object newVal, final Configuration configuration) {
            }
            
            @Override
            public void renameKey(final String oldKeyName, final String newKeyName, final Configuration configuration) {
            }
        };
    }
    
    private static class RootPathRef extends PathRef
    {
        private RootPathRef(final Object parent) {
            super(parent, null);
        }
        
        @Override
        Object getAccessor() {
            return "$";
        }
        
        @Override
        public void set(final Object newVal, final Configuration configuration) {
            throw new InvalidModificationException("Invalid set operation");
        }
        
        @Override
        public void convert(final MapFunction mapFunction, final Configuration configuration) {
            throw new InvalidModificationException("Invalid map operation");
        }
        
        @Override
        public void delete(final Configuration configuration) {
            throw new InvalidModificationException("Invalid delete operation");
        }
        
        @Override
        public void add(final Object newVal, final Configuration configuration) {
            if (configuration.jsonProvider().isArray(this.parent)) {
                configuration.jsonProvider().setArrayIndex(this.parent, configuration.jsonProvider().length(this.parent), newVal);
                return;
            }
            throw new InvalidModificationException("Invalid add operation. $ is not an array");
        }
        
        @Override
        public void put(final String key, final Object newVal, final Configuration configuration) {
            if (configuration.jsonProvider().isMap(this.parent)) {
                configuration.jsonProvider().setProperty(this.parent, key, newVal);
                return;
            }
            throw new InvalidModificationException("Invalid put operation. $ is not a map");
        }
        
        @Override
        public void renameKey(final String oldKeyName, final String newKeyName, final Configuration configuration) {
            final Object target = this.parent;
            if (this.targetInvalid(target)) {
                return;
            }
            this.renameInMap(target, oldKeyName, newKeyName, configuration);
        }
    }
    
    private static class ArrayIndexPathRef extends PathRef
    {
        private int index;
        
        private ArrayIndexPathRef(final Object parent, final int index) {
            super(parent, null);
            this.index = index;
        }
        
        @Override
        public void set(final Object newVal, final Configuration configuration) {
            configuration.jsonProvider().setArrayIndex(this.parent, this.index, newVal);
        }
        
        @Override
        public void convert(final MapFunction mapFunction, final Configuration configuration) {
            final Object currentValue = configuration.jsonProvider().getArrayIndex(this.parent, this.index);
            configuration.jsonProvider().setArrayIndex(this.parent, this.index, mapFunction.map(currentValue, configuration));
        }
        
        @Override
        public void delete(final Configuration configuration) {
            configuration.jsonProvider().removeProperty(this.parent, this.index);
        }
        
        @Override
        public void add(final Object value, final Configuration configuration) {
            final Object target = configuration.jsonProvider().getArrayIndex(this.parent, this.index);
            if (this.targetInvalid(target)) {
                return;
            }
            if (configuration.jsonProvider().isArray(target)) {
                configuration.jsonProvider().setProperty(target, null, value);
                return;
            }
            throw new InvalidModificationException("Can only add to an array");
        }
        
        @Override
        public void put(final String key, final Object value, final Configuration configuration) {
            final Object target = configuration.jsonProvider().getArrayIndex(this.parent, this.index);
            if (this.targetInvalid(target)) {
                return;
            }
            if (configuration.jsonProvider().isMap(target)) {
                configuration.jsonProvider().setProperty(target, key, value);
                return;
            }
            throw new InvalidModificationException("Can only add properties to a map");
        }
        
        @Override
        public void renameKey(final String oldKeyName, final String newKeyName, final Configuration configuration) {
            final Object target = configuration.jsonProvider().getArrayIndex(this.parent, this.index);
            if (this.targetInvalid(target)) {
                return;
            }
            this.renameInMap(target, oldKeyName, newKeyName, configuration);
        }
        
        public Object getAccessor() {
            return this.index;
        }
        
        @Override
        public int compareTo(final PathRef o) {
            if (o instanceof ArrayIndexPathRef) {
                final ArrayIndexPathRef pf = (ArrayIndexPathRef)o;
                return Integer.compare(pf.index, this.index);
            }
            return super.compareTo(o);
        }
    }
    
    private static class ObjectPropertyPathRef extends PathRef
    {
        private String property;
        
        private ObjectPropertyPathRef(final Object parent, final String property) {
            super(parent, null);
            this.property = property;
        }
        
        @Override
        public void set(final Object newVal, final Configuration configuration) {
            configuration.jsonProvider().setProperty(this.parent, this.property, newVal);
        }
        
        @Override
        public void convert(final MapFunction mapFunction, final Configuration configuration) {
            final Object currentValue = configuration.jsonProvider().getMapValue(this.parent, this.property);
            configuration.jsonProvider().setProperty(this.parent, this.property, mapFunction.map(currentValue, configuration));
        }
        
        @Override
        public void delete(final Configuration configuration) {
            configuration.jsonProvider().removeProperty(this.parent, this.property);
        }
        
        @Override
        public void add(final Object value, final Configuration configuration) {
            final Object target = configuration.jsonProvider().getMapValue(this.parent, this.property);
            if (this.targetInvalid(target)) {
                return;
            }
            if (configuration.jsonProvider().isArray(target)) {
                configuration.jsonProvider().setArrayIndex(target, configuration.jsonProvider().length(target), value);
                return;
            }
            throw new InvalidModificationException("Can only add to an array");
        }
        
        @Override
        public void put(final String key, final Object value, final Configuration configuration) {
            final Object target = configuration.jsonProvider().getMapValue(this.parent, this.property);
            if (this.targetInvalid(target)) {
                return;
            }
            if (configuration.jsonProvider().isMap(target)) {
                configuration.jsonProvider().setProperty(target, key, value);
                return;
            }
            throw new InvalidModificationException("Can only add properties to a map");
        }
        
        @Override
        public void renameKey(final String oldKeyName, final String newKeyName, final Configuration configuration) {
            final Object target = configuration.jsonProvider().getMapValue(this.parent, this.property);
            if (this.targetInvalid(target)) {
                return;
            }
            this.renameInMap(target, oldKeyName, newKeyName, configuration);
        }
        
        public Object getAccessor() {
            return this.property;
        }
    }
    
    private static class ObjectMultiPropertyPathRef extends PathRef
    {
        private Collection<String> properties;
        
        private ObjectMultiPropertyPathRef(final Object parent, final Collection<String> properties) {
            super(parent, null);
            this.properties = properties;
        }
        
        @Override
        public void set(final Object newVal, final Configuration configuration) {
            for (final String property : this.properties) {
                configuration.jsonProvider().setProperty(this.parent, property, newVal);
            }
        }
        
        @Override
        public void convert(final MapFunction mapFunction, final Configuration configuration) {
            for (final String property : this.properties) {
                final Object currentValue = configuration.jsonProvider().getMapValue(this.parent, property);
                if (currentValue != JsonProvider.UNDEFINED) {
                    configuration.jsonProvider().setProperty(this.parent, property, mapFunction.map(currentValue, configuration));
                }
            }
        }
        
        @Override
        public void delete(final Configuration configuration) {
            for (final String property : this.properties) {
                configuration.jsonProvider().removeProperty(this.parent, property);
            }
        }
        
        @Override
        public void add(final Object newVal, final Configuration configuration) {
            throw new InvalidModificationException("Add can not be performed to multiple properties");
        }
        
        @Override
        public void put(final String key, final Object newVal, final Configuration configuration) {
            throw new InvalidModificationException("Put can not be performed to multiple properties");
        }
        
        @Override
        public void renameKey(final String oldKeyName, final String newKeyName, final Configuration configuration) {
            throw new InvalidModificationException("Rename can not be performed to multiple properties");
        }
        
        public Object getAccessor() {
            return Utils.join("&&", this.properties);
        }
    }
}
