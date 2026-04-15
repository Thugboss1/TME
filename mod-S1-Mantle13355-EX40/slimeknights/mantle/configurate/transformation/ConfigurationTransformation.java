// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.transformation;

import java.util.Map;
import java.util.Comparator;
import java.util.TreeMap;
import java.util.SortedMap;
import com.google.common.collect.Iterators;
import java.util.Iterator;
import java.util.Arrays;
import slimeknights.mantle.configurate.ConfigurationNode;

public abstract class ConfigurationTransformation
{
    public static final Object WILDCARD_OBJECT;
    
    public abstract void apply(final ConfigurationNode p0);
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static VersionedBuilder versionedBuilder() {
        return new VersionedBuilder();
    }
    
    public static ConfigurationTransformation chain(final ConfigurationTransformation... transformations) {
        return new ChainedConfigurationTransformation(transformations);
    }
    
    static {
        WILDCARD_OBJECT = new Object();
    }
    
    public static class NodePath implements Iterable<Object>
    {
        Object[] arr;
        
        NodePath() {
        }
        
        public Object get(final int i) {
            return this.arr[i];
        }
        
        public int size() {
            return this.arr.length;
        }
        
        public Object[] getArray() {
            return Arrays.copyOf(this.arr, this.arr.length);
        }
        
        @Override
        public Iterator<Object> iterator() {
            return (Iterator<Object>)Iterators.forArray(this.arr);
        }
    }
    
    public static final class Builder
    {
        private MoveStrategy strategy;
        private final SortedMap<Object[], TransformAction> actions;
        
        protected Builder() {
            this.strategy = MoveStrategy.OVERWRITE;
            this.actions = new TreeMap<Object[], TransformAction>(new NodePathComparator());
        }
        
        public Builder addAction(final Object[] path, final TransformAction action) {
            this.actions.put(path, action);
            return this;
        }
        
        public MoveStrategy getMoveStrategy() {
            return this.strategy;
        }
        
        public Builder setMoveStrategy(final MoveStrategy strategy) {
            this.strategy = strategy;
            return this;
        }
        
        public ConfigurationTransformation build() {
            return new SingleConfigurationTransformation(this.actions, this.strategy);
        }
    }
    
    public static final class VersionedBuilder
    {
        private Object[] versionKey;
        private final SortedMap<Integer, ConfigurationTransformation> versions;
        
        protected VersionedBuilder() {
            this.versionKey = new Object[] { "version" };
            this.versions = new TreeMap<Integer, ConfigurationTransformation>();
        }
        
        public VersionedBuilder setVersionKey(final Object... versionKey) {
            this.versionKey = Arrays.copyOf(versionKey, versionKey.length, (Class<? extends Object[]>)Object[].class);
            return this;
        }
        
        public VersionedBuilder addVersion(final int version, final ConfigurationTransformation transformation) {
            this.versions.put(version, transformation);
            return this;
        }
        
        public ConfigurationTransformation build() {
            return new VersionedTransformation(this.versionKey, this.versions);
        }
    }
}
