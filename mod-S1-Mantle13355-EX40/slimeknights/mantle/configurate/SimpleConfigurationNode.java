// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate;

import java.util.LinkedList;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.Collection;
import slimeknights.mantle.configurate.objectmapping.serialize.TypeSerializer;
import java.util.Map;
import slimeknights.mantle.configurate.objectmapping.ObjectMappingException;
import com.google.common.reflect.TypeParameter;
import com.google.common.reflect.TypeToken;
import java.util.Iterator;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import com.google.common.base.Preconditions;

public class SimpleConfigurationNode implements ConfigurationNode
{
    private final ConfigurationOptions options;
    volatile boolean attached;
    volatile Object key;
    private SimpleConfigurationNode parent;
    private volatile ConfigValue value;
    
    public static SimpleConfigurationNode root() {
        return root(ConfigurationOptions.defaults());
    }
    
    public static SimpleConfigurationNode root(final ConfigurationOptions options) {
        return new SimpleConfigurationNode(null, null, options);
    }
    
    protected SimpleConfigurationNode(final Object key, final SimpleConfigurationNode parent, final ConfigurationOptions options) {
        Preconditions.checkNotNull((Object)options, (Object)"options");
        this.key = key;
        if (parent == null) {
            this.attached = true;
        }
        this.options = options;
        this.parent = ((parent == null) ? null : parent);
        this.value = new NullConfigValue(this);
    }
    
    @Override
    public Object getValue(final Object def) {
        final Object ret = this.value.getValue();
        return (ret == null) ? this.calculateDef(def) : ret;
    }
    
    @Override
    public Object getValue(final Supplier<Object> defSupplier) {
        final Object ret = this.value.getValue();
        return (ret == null) ? this.calculateDef(defSupplier.get()) : ret;
    }
    
    @Override
    public <T> T getValue(final Function<Object, T> transformer, final T def) {
        final T ret = transformer.apply(this.getValue());
        return (ret == null) ? this.calculateDef(def) : ret;
    }
    
    @Override
    public <T> T getValue(final Function<Object, T> transformer, final Supplier<T> defSupplier) {
        final T ret = transformer.apply(this.getValue());
        return (ret == null) ? this.calculateDef(defSupplier.get()) : ret;
    }
    
    private <T> T calculateDef(final T defValue) {
        if (defValue != null && this.getOptions().shouldCopyDefaults()) {
            this.setValue((Object)defValue);
        }
        return defValue;
    }
    
    @Override
    public <T> List<T> getList(final Function<Object, T> transformer) {
        final ImmutableList.Builder<T> build = (ImmutableList.Builder<T>)ImmutableList.builder();
        final ConfigValue value = this.value;
        if (value instanceof ListConfigValue) {
            for (final SimpleConfigurationNode o : value.iterateChildren()) {
                final T transformed = transformer.apply(o.getValue());
                if (transformed != null) {
                    build.add((Object)transformed);
                }
            }
        }
        else {
            final T transformed2 = transformer.apply(value.getValue());
            if (transformed2 != null) {
                build.add((Object)transformed2);
            }
        }
        return (List<T>)build.build();
    }
    
    @Override
    public <T> List<T> getList(final Function<Object, T> transformer, final List<T> def) {
        final List<T> ret = this.getList(transformer);
        return ret.isEmpty() ? this.calculateDef(def) : ret;
    }
    
    @Override
    public <T> List<T> getList(final Function<Object, T> transformer, final Supplier<List<T>> defSupplier) {
        final List<T> ret = this.getList(transformer);
        return ret.isEmpty() ? this.calculateDef(defSupplier.get()) : ret;
    }
    
    @Override
    public <T> List<T> getList(final TypeToken<T> type, final List<T> def) throws ObjectMappingException {
        final List<T> ret = this.getValue((com.google.common.reflect.TypeToken<List<T>>)new TypeToken<List<T>>() {}.where((TypeParameter)new TypeParameter<T>() {}, (TypeToken)type), def);
        return ret.isEmpty() ? this.calculateDef(def) : ret;
    }
    
    @Override
    public <T> List<T> getList(final TypeToken<T> type, final Supplier<List<T>> defSupplier) throws ObjectMappingException {
        final List<T> ret = this.getValue((com.google.common.reflect.TypeToken<List<T>>)new TypeToken<List<T>>() {}.where((TypeParameter)new TypeParameter<T>() {}, (TypeToken)type), defSupplier);
        return ret.isEmpty() ? this.calculateDef(defSupplier.get()) : ret;
    }
    
    @Override
    public SimpleConfigurationNode setValue(Object newValue) {
        if (newValue instanceof ConfigurationNode) {
            final ConfigurationNode newNode = (ConfigurationNode)newValue;
            if (newNode.hasListChildren()) {
                this.attachIfNecessary();
                final ListConfigValue newList = new ListConfigValue(this);
                synchronized (newNode) {
                    final List<? extends ConfigurationNode> children = newNode.getChildrenList();
                    for (int i = 0; i < children.size(); ++i) {
                        final SimpleConfigurationNode child = this.createNode(i);
                        child.attached = true;
                        newList.putChild(i, child);
                        child.setValue((Object)children.get(i));
                    }
                }
                this.value = newList;
                return this;
            }
            if (newNode.hasMapChildren()) {
                this.attachIfNecessary();
                final MapConfigValue newMap = new MapConfigValue(this);
                synchronized (newNode) {
                    final Map<Object, ? extends ConfigurationNode> children2 = newNode.getChildrenMap();
                    for (final Map.Entry<Object, ? extends ConfigurationNode> ent : children2.entrySet()) {
                        final SimpleConfigurationNode child2 = this.createNode(ent.getKey());
                        child2.attached = true;
                        newMap.putChild(ent.getKey(), child2);
                        child2.setValue((Object)ent.getValue());
                    }
                }
                this.value = newMap;
                return this;
            }
            newValue = newNode.getValue();
        }
        if (newValue == null) {
            if (this.parent == null) {
                this.clear();
            }
            else {
                this.parent.removeChild(this.key);
            }
            return this;
        }
        this.insertNewValue(newValue, false);
        return this;
    }
    
    @Override
    public <T> T getValue(final TypeToken<T> type, final T def) throws ObjectMappingException {
        final Object value = this.getValue();
        if (value == null) {
            if (def != null && this.getOptions().shouldCopyDefaults()) {
                this.setValue(type, def);
            }
            return def;
        }
        final TypeSerializer serial = this.getOptions().getSerializers().get(type);
        if (serial != null) {
            return serial.deserialize(type, this);
        }
        if (type.getRawType().isInstance(value)) {
            return type.getRawType().cast(value);
        }
        if (def != null && this.getOptions().shouldCopyDefaults()) {
            this.setValue(type, def);
        }
        return def;
    }
    
    @Override
    public <T> T getValue(final TypeToken<T> type, final Supplier<T> defSupplier) throws ObjectMappingException {
        final Object value = this.getValue();
        if (value == null) {
            final T def = defSupplier.get();
            if (def != null && this.getOptions().shouldCopyDefaults()) {
                this.setValue(type, def);
            }
            return def;
        }
        final TypeSerializer serial = this.getOptions().getSerializers().get(type);
        if (serial != null) {
            return serial.deserialize(type, this);
        }
        if (type.getRawType().isInstance(value)) {
            return type.getRawType().cast(value);
        }
        final T def2 = defSupplier.get();
        if (def2 != null && this.getOptions().shouldCopyDefaults()) {
            this.setValue(type, def2);
        }
        return def2;
    }
    
    private void insertNewValue(final Object newValue, final boolean onlyIfNull) {
        this.attachIfNecessary();
        synchronized (this) {
            final ConfigValue oldValue;
            ConfigValue value = oldValue = this.value;
            if (onlyIfNull && !(oldValue instanceof NullConfigValue)) {
                return;
            }
            if (newValue instanceof Collection) {
                if (!(value instanceof ListConfigValue)) {
                    value = new ListConfigValue(this);
                }
            }
            else if (newValue instanceof Map) {
                if (!(value instanceof MapConfigValue)) {
                    value = new MapConfigValue(this);
                }
            }
            else if (!(value instanceof ScalarConfigValue)) {
                value = new ScalarConfigValue(this);
            }
            value.setValue(newValue);
            this.value = value;
        }
    }
    
    @Override
    public ConfigurationNode mergeValuesFrom(final ConfigurationNode other) {
        if (other.hasMapChildren()) {
            synchronized (this) {
                final ConfigValue oldValue;
                ConfigValue newValue = oldValue = this.value;
                if (!(oldValue instanceof MapConfigValue)) {
                    if (!(oldValue instanceof NullConfigValue)) {
                        return this;
                    }
                    newValue = new MapConfigValue(this);
                }
                for (final Map.Entry<Object, ? extends ConfigurationNode> ent : other.getChildrenMap().entrySet()) {
                    final SimpleConfigurationNode newChild = this.createNode(ent.getKey());
                    newChild.attached = true;
                    newChild.setValue((Object)ent.getValue());
                    final SimpleConfigurationNode existing = newValue.putChildIfAbsent(ent.getKey(), newChild);
                    if (existing != null) {
                        existing.mergeValuesFrom(newChild);
                    }
                }
                this.value = newValue;
            }
        }
        else if (other.getValue() != null) {
            this.insertNewValue(other.getValue(), true);
        }
        return this;
    }
    
    @Override
    public SimpleConfigurationNode getNode(final Object... path) {
        SimpleConfigurationNode ret = this;
        for (final Object el : path) {
            ret = ret.getChild(el, false);
        }
        return ret;
    }
    
    @Override
    public boolean isVirtual() {
        return !this.attached;
    }
    
    @Override
    public boolean hasListChildren() {
        return this.value instanceof ListConfigValue;
    }
    
    @Override
    public boolean hasMapChildren() {
        return this.value instanceof MapConfigValue;
    }
    
    @Override
    public List<? extends SimpleConfigurationNode> getChildrenList() {
        final ConfigValue value = this.value;
        return (List<? extends SimpleConfigurationNode>)((value instanceof ListConfigValue) ? ImmutableList.copyOf((Collection)((ListConfigValue)value).values.get()) : Collections.emptyList());
    }
    
    @Override
    public Map<Object, ? extends SimpleConfigurationNode> getChildrenMap() {
        final ConfigValue value = this.value;
        return (Map<Object, ? extends SimpleConfigurationNode>)((value instanceof MapConfigValue) ? ImmutableMap.copyOf((Map)((MapConfigValue)value).values) : Collections.emptyMap());
    }
    
    protected SimpleConfigurationNode getChild(final Object key, final boolean attach) {
        SimpleConfigurationNode child = this.value.getChild(key);
        if (child == null) {
            if (attach) {
                this.attachIfNecessary();
                final SimpleConfigurationNode existingChild = this.value.putChildIfAbsent(key, child = this.createNode(key));
                if (existingChild != null) {
                    child = existingChild;
                }
                else {
                    this.attachChild(child);
                }
            }
            else {
                child = this.createNode(key);
            }
        }
        return child;
    }
    
    @Override
    public boolean removeChild(final Object key) {
        return this.possiblyDetach(this.value.putChild(key, null)) != null;
    }
    
    private SimpleConfigurationNode possiblyDetach(final SimpleConfigurationNode node) {
        if (node != null) {
            node.attached = false;
            node.clear();
        }
        return node;
    }
    
    @Override
    public SimpleConfigurationNode getAppendedNode() {
        return this.getChild(-1, false);
    }
    
    @Override
    public Object getKey() {
        return this.key;
    }
    
    @Override
    public Object[] getPath() {
        final LinkedList<Object> pathElements = new LinkedList<Object>();
        ConfigurationNode ptr = this;
        if (ptr.getParent() == null) {
            return new Object[] { this.getKey() };
        }
        do {
            pathElements.addFirst(ptr.getKey());
        } while ((ptr = ptr.getParent()).getParent() != null);
        return pathElements.toArray();
    }
    
    @Override
    public SimpleConfigurationNode getParent() {
        return this.parent;
    }
    
    @Override
    public ConfigurationOptions getOptions() {
        return this.options;
    }
    
    SimpleConfigurationNode getParentAttached() {
        SimpleConfigurationNode parent = this.parent;
        if (parent.isVirtual()) {
            parent = parent.getParentAttached().attachChildIfAbsent(parent);
        }
        return this.parent = parent;
    }
    
    private SimpleConfigurationNode attachChildIfAbsent(final SimpleConfigurationNode child) {
        if (this.isVirtual()) {
            throw new IllegalStateException("This parent is not currently attached. This is an internal state violation.");
        }
        if (!child.getParentAttached().equals(this)) {
            throw new IllegalStateException("Child " + child + " path is not a direct parent of me (" + this + "), cannot attach");
        }
        ConfigValue newValue;
        final ConfigValue oldValue;
        synchronized (this) {
            oldValue = (newValue = this.value);
            if (!(oldValue instanceof MapConfigValue)) {
                if (child.key instanceof Integer) {
                    if (oldValue instanceof NullConfigValue) {
                        newValue = new ListConfigValue(this);
                    }
                    else if (!(oldValue instanceof ListConfigValue)) {
                        newValue = new ListConfigValue(this, oldValue.getValue());
                    }
                }
                else {
                    newValue = new MapConfigValue(this);
                }
            }
            final SimpleConfigurationNode oldChild = newValue.putChildIfAbsent(child.key, child);
            if (oldChild != null) {
                return oldChild;
            }
            this.value = newValue;
        }
        if (newValue != oldValue) {
            oldValue.clear();
        }
        child.attached = true;
        return child;
    }
    
    protected SimpleConfigurationNode createNode(final Object path) {
        return new SimpleConfigurationNode(path, this, this.options);
    }
    
    protected void attachIfNecessary() {
        if (!this.attached) {
            this.getParentAttached().attachChild(this);
        }
    }
    
    protected void attachChild(final SimpleConfigurationNode child) {
        if (this.isVirtual()) {
            throw new IllegalStateException("This parent is not currently attached. This is an internal state violation.");
        }
        if (!child.getParentAttached().equals(this)) {
            throw new IllegalStateException("Child " + child + " path is not a direct parent of me (" + this + "), cannot attach");
        }
        ConfigValue newValue;
        final ConfigValue oldValue;
        synchronized (this) {
            oldValue = (newValue = this.value);
            if (!(oldValue instanceof MapConfigValue)) {
                if (child.key instanceof Integer) {
                    if (oldValue instanceof NullConfigValue) {
                        newValue = new ListConfigValue(this);
                    }
                    else if (!(oldValue instanceof ListConfigValue)) {
                        newValue = new ListConfigValue(this, oldValue.getValue());
                    }
                }
                else {
                    newValue = new MapConfigValue(this);
                }
            }
            this.possiblyDetach(newValue.putChild(child.key, child));
            this.value = newValue;
        }
        if (newValue != oldValue) {
            oldValue.clear();
        }
        child.attached = true;
    }
    
    protected void clear() {
        synchronized (this) {
            final ConfigValue oldValue = this.value;
            this.value = new NullConfigValue(this);
            oldValue.clear();
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SimpleConfigurationNode)) {
            return false;
        }
        final SimpleConfigurationNode that = (SimpleConfigurationNode)o;
        if (this.attached != that.attached) {
            return false;
        }
        Label_0067: {
            if (this.key != null) {
                if (this.key.equals(that.key)) {
                    break Label_0067;
                }
            }
            else if (that.key == null) {
                break Label_0067;
            }
            return false;
        }
        if (!this.options.equals(that.options)) {
            return false;
        }
        if (this.parent != null) {
            if (this.parent.equals(that.parent)) {
                return this.value.equals(that.value);
            }
        }
        else if (that.parent == null) {
            return this.value.equals(that.value);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = this.options.hashCode();
        result = 31 * result + (this.attached ? 1 : 0);
        result = 31 * result + ((this.key != null) ? this.key.hashCode() : 0);
        result = 31 * result + ((this.parent != null) ? this.parent.hashCode() : 0);
        result = 31 * result + this.value.hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return "SimpleConfigurationNode{options=" + this.options + ", attached=" + this.attached + ", key=" + this.key + ", parent=" + this.parent + ", value=" + this.value + '}';
    }
}
