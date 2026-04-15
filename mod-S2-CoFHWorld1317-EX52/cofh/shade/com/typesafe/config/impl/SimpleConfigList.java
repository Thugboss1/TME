// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config.impl;

import java.io.ObjectStreamException;
import java.util.ListIterator;
import cofh.shade.com.typesafe.config.ConfigValue;
import cofh.shade.com.typesafe.config.ConfigRenderOptions;
import java.util.Iterator;
import java.util.ArrayList;
import cofh.shade.com.typesafe.config.ConfigValueType;
import cofh.shade.com.typesafe.config.ConfigException;
import java.util.Collection;
import cofh.shade.com.typesafe.config.ConfigOrigin;
import java.util.List;
import java.io.Serializable;
import cofh.shade.com.typesafe.config.ConfigList;

final class SimpleConfigList extends AbstractConfigValue implements ConfigList, Serializable
{
    private static final long serialVersionUID = 2L;
    private final List<AbstractConfigValue> value;
    private final boolean resolved;
    
    SimpleConfigList(final ConfigOrigin origin, final List<AbstractConfigValue> value) {
        this(origin, value, ResolveStatus.fromValues(value));
    }
    
    SimpleConfigList(final ConfigOrigin origin, final List<AbstractConfigValue> value, final ResolveStatus status) {
        super(origin);
        this.value = value;
        this.resolved = (status == ResolveStatus.RESOLVED);
        if (status != ResolveStatus.fromValues(value)) {
            throw new ConfigException.BugOrBroken("SimpleConfigList created with wrong resolve status: " + this);
        }
    }
    
    @Override
    public ConfigValueType valueType() {
        return ConfigValueType.LIST;
    }
    
    @Override
    public List<Object> unwrapped() {
        final List<Object> list = new ArrayList<Object>();
        for (final AbstractConfigValue v : this.value) {
            list.add(v.unwrapped());
        }
        return list;
    }
    
    @Override
    ResolveStatus resolveStatus() {
        return ResolveStatus.fromBoolean(this.resolved);
    }
    
    private SimpleConfigList modify(final NoExceptionsModifier modifier, final ResolveStatus newResolveStatus) {
        try {
            return this.modifyMayThrow(modifier, newResolveStatus);
        }
        catch (final RuntimeException e) {
            throw e;
        }
        catch (final Exception e2) {
            throw new ConfigException.BugOrBroken("unexpected checked exception", e2);
        }
    }
    
    private SimpleConfigList modifyMayThrow(final Modifier modifier, final ResolveStatus newResolveStatus) throws Exception {
        List<AbstractConfigValue> changed = null;
        int i = 0;
        for (final AbstractConfigValue v : this.value) {
            final AbstractConfigValue modified = modifier.modifyChildMayThrow(null, v);
            if (changed == null && modified != v) {
                changed = new ArrayList<AbstractConfigValue>();
                for (int j = 0; j < i; ++j) {
                    changed.add(this.value.get(j));
                }
            }
            if (changed != null && modified != null) {
                changed.add(modified);
            }
            ++i;
        }
        if (changed != null) {
            return new SimpleConfigList(this.origin(), changed, newResolveStatus);
        }
        return this;
    }
    
    @Override
    SimpleConfigList resolveSubstitutions(final ResolveContext context) throws NotPossibleToResolve {
        if (this.resolved) {
            return this;
        }
        if (context.isRestrictedToChild()) {
            return this;
        }
        try {
            return this.modifyMayThrow(new Modifier() {
                @Override
                public AbstractConfigValue modifyChildMayThrow(final String key, final AbstractConfigValue v) throws NotPossibleToResolve {
                    return context.resolve(v);
                }
            }, ResolveStatus.RESOLVED);
        }
        catch (final NotPossibleToResolve e) {
            throw e;
        }
        catch (final RuntimeException e2) {
            throw e2;
        }
        catch (final Exception e3) {
            throw new ConfigException.BugOrBroken("unexpected checked exception", e3);
        }
    }
    
    @Override
    SimpleConfigList relativized(final Path prefix) {
        return this.modify(new NoExceptionsModifier() {
            public AbstractConfigValue modifyChild(final String key, final AbstractConfigValue v) {
                return v.relativized(prefix);
            }
        }, this.resolveStatus());
    }
    
    @Override
    protected boolean canEqual(final Object other) {
        return other instanceof SimpleConfigList;
    }
    
    @Override
    public boolean equals(final Object other) {
        return other instanceof SimpleConfigList && this.canEqual(other) && this.value.equals(((SimpleConfigList)other).value);
    }
    
    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
    
    @Override
    protected void render(final StringBuilder sb, final int indent, final boolean atRoot, final ConfigRenderOptions options) {
        if (this.value.isEmpty()) {
            sb.append("[]");
        }
        else {
            sb.append("[");
            if (options.getFormatted()) {
                sb.append('\n');
            }
            for (final AbstractConfigValue v : this.value) {
                if (options.getOriginComments()) {
                    AbstractConfigValue.indent(sb, indent + 1, options);
                    sb.append("# ");
                    sb.append(v.origin().description());
                    sb.append("\n");
                }
                if (options.getComments()) {
                    for (final String comment : v.origin().comments()) {
                        AbstractConfigValue.indent(sb, indent + 1, options);
                        sb.append("# ");
                        sb.append(comment);
                        sb.append("\n");
                    }
                }
                AbstractConfigValue.indent(sb, indent + 1, options);
                v.render(sb, indent + 1, atRoot, options);
                sb.append(",");
                if (options.getFormatted()) {
                    sb.append('\n');
                }
            }
            sb.setLength(sb.length() - 1);
            if (options.getFormatted()) {
                sb.setLength(sb.length() - 1);
                sb.append('\n');
                AbstractConfigValue.indent(sb, indent, options);
            }
            sb.append("]");
        }
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.value.contains(o);
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        return this.value.containsAll(c);
    }
    
    @Override
    public AbstractConfigValue get(final int index) {
        return this.value.get(index);
    }
    
    @Override
    public int indexOf(final Object o) {
        return this.value.indexOf(o);
    }
    
    @Override
    public boolean isEmpty() {
        return this.value.isEmpty();
    }
    
    @Override
    public Iterator<ConfigValue> iterator() {
        final Iterator<AbstractConfigValue> i = this.value.iterator();
        return new Iterator<ConfigValue>() {
            @Override
            public boolean hasNext() {
                return i.hasNext();
            }
            
            @Override
            public ConfigValue next() {
                return i.next();
            }
            
            @Override
            public void remove() {
                throw weAreImmutable("iterator().remove");
            }
        };
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        return this.value.lastIndexOf(o);
    }
    
    private static ListIterator<ConfigValue> wrapListIterator(final ListIterator<AbstractConfigValue> i) {
        return new ListIterator<ConfigValue>() {
            @Override
            public boolean hasNext() {
                return i.hasNext();
            }
            
            @Override
            public ConfigValue next() {
                return i.next();
            }
            
            @Override
            public void remove() {
                throw weAreImmutable("listIterator().remove");
            }
            
            @Override
            public void add(final ConfigValue arg0) {
                throw weAreImmutable("listIterator().add");
            }
            
            @Override
            public boolean hasPrevious() {
                return i.hasPrevious();
            }
            
            @Override
            public int nextIndex() {
                return i.nextIndex();
            }
            
            @Override
            public ConfigValue previous() {
                return i.previous();
            }
            
            @Override
            public int previousIndex() {
                return i.previousIndex();
            }
            
            @Override
            public void set(final ConfigValue arg0) {
                throw weAreImmutable("listIterator().set");
            }
        };
    }
    
    @Override
    public ListIterator<ConfigValue> listIterator() {
        return wrapListIterator(this.value.listIterator());
    }
    
    @Override
    public ListIterator<ConfigValue> listIterator(final int index) {
        return wrapListIterator(this.value.listIterator(index));
    }
    
    @Override
    public int size() {
        return this.value.size();
    }
    
    @Override
    public List<ConfigValue> subList(final int fromIndex, final int toIndex) {
        final List<ConfigValue> list = new ArrayList<ConfigValue>();
        for (final AbstractConfigValue v : this.value.subList(fromIndex, toIndex)) {
            list.add(v);
        }
        return list;
    }
    
    @Override
    public Object[] toArray() {
        return this.value.toArray();
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        return this.value.toArray(a);
    }
    
    private static UnsupportedOperationException weAreImmutable(final String method) {
        return new UnsupportedOperationException("ConfigList is immutable, you can't call List.'" + method + "'");
    }
    
    @Override
    public boolean add(final ConfigValue e) {
        throw weAreImmutable("add");
    }
    
    @Override
    public void add(final int index, final ConfigValue element) {
        throw weAreImmutable("add");
    }
    
    @Override
    public boolean addAll(final Collection<? extends ConfigValue> c) {
        throw weAreImmutable("addAll");
    }
    
    @Override
    public boolean addAll(final int index, final Collection<? extends ConfigValue> c) {
        throw weAreImmutable("addAll");
    }
    
    @Override
    public void clear() {
        throw weAreImmutable("clear");
    }
    
    @Override
    public boolean remove(final Object o) {
        throw weAreImmutable("remove");
    }
    
    @Override
    public ConfigValue remove(final int index) {
        throw weAreImmutable("remove");
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        throw weAreImmutable("removeAll");
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        throw weAreImmutable("retainAll");
    }
    
    @Override
    public ConfigValue set(final int index, final ConfigValue element) {
        throw weAreImmutable("set");
    }
    
    @Override
    protected SimpleConfigList newCopy(final ConfigOrigin newOrigin) {
        return new SimpleConfigList(newOrigin, this.value);
    }
    
    final SimpleConfigList concatenate(final SimpleConfigList other) {
        final ConfigOrigin combinedOrigin = SimpleConfigOrigin.mergeOrigins(this.origin(), other.origin());
        final List<AbstractConfigValue> combined = new ArrayList<AbstractConfigValue>(this.value.size() + other.value.size());
        combined.addAll(this.value);
        combined.addAll(other.value);
        return new SimpleConfigList(combinedOrigin, combined);
    }
    
    private Object writeReplace() throws ObjectStreamException {
        return new SerializedConfigValue(this);
    }
}
