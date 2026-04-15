// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config.impl;

import cofh.shade.com.typesafe.config.ConfigValueType;
import java.io.ObjectStreamException;
import java.util.AbstractMap;
import cofh.shade.com.typesafe.config.ConfigObject;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import cofh.shade.com.typesafe.config.ConfigRenderOptions;
import java.util.Set;
import cofh.shade.com.typesafe.config.ConfigMergeable;
import java.util.LinkedHashSet;
import cofh.shade.com.typesafe.config.ConfigValue;
import java.util.Iterator;
import java.util.LinkedHashMap;
import javax.annotation.Nullable;
import java.util.Collections;
import java.util.Collection;
import cofh.shade.com.typesafe.config.ConfigException;
import cofh.shade.com.typesafe.config.ConfigOrigin;
import java.util.Map;
import java.io.Serializable;

public class CoFHConfigObject extends AbstractConfigObject implements Serializable
{
    private static final long serialVersionUID = 2L;
    private final Map<String, AbstractConfigValue> value;
    private final boolean resolved;
    private final boolean ignoresFallbacks;
    private static final String EMPTY_NAME = "empty config";
    private static final CoFHConfigObject emptyInstance;
    
    CoFHConfigObject(final ConfigOrigin origin, final Map<String, AbstractConfigValue> value, final ResolveStatus status, final boolean ignoresFallbacks) {
        super(origin);
        if (value == null) {
            throw new ConfigException.BugOrBroken("creating config object with null map");
        }
        this.value = value;
        this.resolved = (status == ResolveStatus.RESOLVED);
        this.ignoresFallbacks = ignoresFallbacks;
        if (status != ResolveStatus.fromValues(value.values())) {
            throw new ConfigException.BugOrBroken("Wrong resolved status on " + this);
        }
    }
    
    CoFHConfigObject(final ConfigOrigin origin, final Map<String, AbstractConfigValue> value) {
        this(origin, value, ResolveStatus.fromValues(value.values()), false);
    }
    
    @Override
    public CoFHConfigObject withOnlyKey(final String key) {
        return this.withOnlyPath(Path.newKey(key));
    }
    
    @Override
    public CoFHConfigObject withoutKey(final String key) {
        return this.withoutPath(Path.newKey(key));
    }
    
    @Nullable
    @Override
    protected CoFHConfigObject withOnlyPathOrNull(final Path path) {
        final String key = path.first();
        final Path next = path.remainder();
        AbstractConfigValue v = this.value.get(key);
        if (next != null) {
            if (v instanceof AbstractConfigObject) {
                v = ((AbstractConfigObject)v).withOnlyPathOrNull(next);
            }
            else {
                v = null;
            }
        }
        if (v == null) {
            return null;
        }
        return new CoFHConfigObject(this.origin(), Collections.singletonMap(key, v), v.resolveStatus(), this.ignoresFallbacks);
    }
    
    @Override
    CoFHConfigObject withOnlyPath(final Path path) {
        final CoFHConfigObject o = this.withOnlyPathOrNull(path);
        if (o == null) {
            return new CoFHConfigObject(this.origin(), Collections.emptyMap(), ResolveStatus.RESOLVED, this.ignoresFallbacks);
        }
        return o;
    }
    
    @Override
    CoFHConfigObject withoutPath(final Path path) {
        final String key = path.first();
        final Path next = path.remainder();
        AbstractConfigValue v = this.value.get(key);
        if (next != null && v instanceof AbstractConfigObject) {
            v = ((AbstractConfigObject)v).withoutPath(next);
            final Map<String, AbstractConfigValue> updated = new LinkedHashMap<String, AbstractConfigValue>(this.value);
            updated.put(key, v);
            return new CoFHConfigObject(this.origin(), updated, ResolveStatus.fromValues(updated.values()), this.ignoresFallbacks);
        }
        if (next != null || v == null) {
            return this;
        }
        final Map<String, AbstractConfigValue> smaller = new LinkedHashMap<String, AbstractConfigValue>(this.value.size() - 1);
        for (final Map.Entry<String, AbstractConfigValue> old : this.value.entrySet()) {
            if (!old.getKey().equals(key)) {
                smaller.put(old.getKey(), old.getValue());
            }
        }
        return new CoFHConfigObject(this.origin(), smaller, ResolveStatus.fromValues(smaller.values()), this.ignoresFallbacks);
    }
    
    @Override
    public CoFHConfigObject withValue(final String key, final ConfigValue v) {
        if (v == null) {
            throw new ConfigException.BugOrBroken("Trying to store null ConfigValue in a ConfigObject");
        }
        Map<String, AbstractConfigValue> newMap;
        if (this.value.isEmpty()) {
            newMap = Collections.singletonMap(key, v);
        }
        else {
            newMap = new LinkedHashMap<String, AbstractConfigValue>(this.value);
            newMap.put(key, (AbstractConfigValue)v);
        }
        return new CoFHConfigObject(this.origin(), newMap, ResolveStatus.fromValues(newMap.values()), this.ignoresFallbacks);
    }
    
    @Override
    CoFHConfigObject withValue(final Path path, final ConfigValue v) {
        final String key = path.first();
        final Path next = path.remainder();
        if (next == null) {
            return this.withValue(key, v);
        }
        final AbstractConfigValue child = this.value.get(key);
        if (child instanceof AbstractConfigObject) {
            return this.withValue(key, ((AbstractConfigObject)child).withValue(next, v));
        }
        final SimpleConfig subtree = ((AbstractConfigValue)v).atPath(SimpleConfigOrigin.newSimple("withValue(" + next.render() + ")"), next);
        return this.withValue(key, subtree.root());
    }
    
    @Override
    protected AbstractConfigValue attemptPeekWithPartialResolve(final String key) {
        return this.value.get(key);
    }
    
    private CoFHConfigObject newCopy(final ResolveStatus newStatus, final ConfigOrigin newOrigin, final boolean newIgnoresFallbacks) {
        return new CoFHConfigObject(newOrigin, this.value, newStatus, newIgnoresFallbacks);
    }
    
    @Override
    protected CoFHConfigObject newCopy(final ResolveStatus newStatus, final ConfigOrigin newOrigin) {
        return this.newCopy(newStatus, newOrigin, this.ignoresFallbacks);
    }
    
    @Override
    protected CoFHConfigObject withFallbacksIgnored() {
        if (this.ignoresFallbacks) {
            return this;
        }
        return this.newCopy(this.resolveStatus(), this.origin(), true);
    }
    
    @Override
    ResolveStatus resolveStatus() {
        return ResolveStatus.fromBoolean(this.resolved);
    }
    
    @Override
    protected boolean ignoresFallbacks() {
        return this.ignoresFallbacks;
    }
    
    @Override
    public Map<String, Object> unwrapped() {
        final Map<String, Object> m = new LinkedHashMap<String, Object>();
        for (final Map.Entry<String, AbstractConfigValue> e : this.value.entrySet()) {
            m.put(e.getKey(), e.getValue().unwrapped());
        }
        return m;
    }
    
    @Override
    protected CoFHConfigObject mergedWithObject(final AbstractConfigObject abstractFallback) {
        this.requireNotIgnoringFallbacks();
        if (!(abstractFallback instanceof CoFHConfigObject)) {
            throw new ConfigException.BugOrBroken("should not be reached (merging non-CoFHConfigObject)");
        }
        final CoFHConfigObject fallback = (CoFHConfigObject)abstractFallback;
        boolean changed = false;
        boolean allResolved = true;
        final Map<String, AbstractConfigValue> merged = new LinkedHashMap<String, AbstractConfigValue>();
        final Set<String> allKeys = new LinkedHashSet<String>();
        allKeys.addAll(this.keySet());
        allKeys.addAll(fallback.keySet());
        for (final String key : allKeys) {
            final AbstractConfigValue first = this.value.get(key);
            final AbstractConfigValue second = fallback.value.get(key);
            AbstractConfigValue kept;
            if (first == null) {
                kept = second;
            }
            else if (second == null) {
                kept = first;
            }
            else {
                kept = first.withFallback((ConfigMergeable)second);
            }
            merged.put(key, kept);
            if (first != kept) {
                changed = true;
            }
            if (kept.resolveStatus() == ResolveStatus.UNRESOLVED) {
                allResolved = false;
            }
        }
        final ResolveStatus newResolveStatus = ResolveStatus.fromBoolean(allResolved);
        final boolean newIgnoresFallbacks = fallback.ignoresFallbacks();
        if (changed) {
            return new CoFHConfigObject(AbstractConfigObject.mergeOrigins(this, fallback), merged, newResolveStatus, newIgnoresFallbacks);
        }
        if (newResolveStatus != this.resolveStatus() || newIgnoresFallbacks != this.ignoresFallbacks()) {
            return this.newCopy(newResolveStatus, this.origin(), newIgnoresFallbacks);
        }
        return this;
    }
    
    private CoFHConfigObject modify(final NoExceptionsModifier modifier) {
        try {
            return this.modifyMayThrow(modifier);
        }
        catch (final RuntimeException e) {
            throw e;
        }
        catch (final Exception e2) {
            throw new ConfigException.BugOrBroken("unexpected checked exception", e2);
        }
    }
    
    private CoFHConfigObject modifyMayThrow(final Modifier modifier) throws Exception {
        Map<String, AbstractConfigValue> changes = null;
        for (final String k : this.keySet()) {
            final AbstractConfigValue v = this.value.get(k);
            final AbstractConfigValue modified = modifier.modifyChildMayThrow(k, v);
            if (modified != v) {
                if (changes == null) {
                    changes = new LinkedHashMap<String, AbstractConfigValue>();
                }
                changes.put(k, modified);
            }
        }
        if (changes == null) {
            return this;
        }
        final Map<String, AbstractConfigValue> modified2 = new LinkedHashMap<String, AbstractConfigValue>();
        boolean sawUnresolved = false;
        for (final String i : this.keySet()) {
            final boolean old = !changes.containsKey(i);
            final AbstractConfigValue newValue = (old ? this.value : changes).get(i);
            if (old || newValue != null) {
                modified2.put(i, newValue);
                sawUnresolved |= (newValue.resolveStatus() == ResolveStatus.UNRESOLVED);
            }
        }
        return new CoFHConfigObject(this.origin(), modified2, sawUnresolved ? ResolveStatus.UNRESOLVED : ResolveStatus.RESOLVED, this.ignoresFallbacks());
    }
    
    @Override
    AbstractConfigObject resolveSubstitutions(final ResolveContext context) throws NotPossibleToResolve {
        if (this.resolveStatus() == ResolveStatus.RESOLVED) {
            return this;
        }
        try {
            return this.modifyMayThrow((key, v) -> {
                if (context.isRestrictedToChild()) {
                    if (key.equals(context.restrictToChild().first())) {
                        final Path remainder = context.restrictToChild().remainder();
                        if (remainder != null) {
                            return context.restrict(remainder).resolve(v);
                        }
                        else {
                            return v;
                        }
                    }
                    else {
                        return v;
                    }
                }
                else {
                    return context.unrestricted().resolve(v);
                }
            });
        }
        catch (final NotPossibleToResolve | RuntimeException e) {
            throw e;
        }
        catch (final Exception e) {
            throw new ConfigException.BugOrBroken("unexpected checked exception", e);
        }
    }
    
    @Override
    CoFHConfigObject relativized(final Path prefix) {
        return this.modify(new NoExceptionsModifier() {
            public AbstractConfigValue modifyChild(final String key, final AbstractConfigValue v) {
                return v.relativized(prefix);
            }
        });
    }
    
    @Override
    protected void render(final StringBuilder sb, final int indent, final boolean atRoot, final ConfigRenderOptions options) {
        if (this.isEmpty()) {
            sb.append("{}");
        }
        else {
            final boolean outerBraces = options.getJson() || !atRoot;
            int innerIndent;
            if (outerBraces) {
                innerIndent = indent + 1;
                sb.append("{");
                if (options.getFormatted()) {
                    sb.append('\n');
                }
            }
            else {
                innerIndent = indent;
            }
            int separatorCount = 0;
            final String[] keys = this.keySet().toArray(new String[this.size()]);
            Arrays.sort(keys);
            for (final String k : keys) {
                final AbstractConfigValue v = this.value.get(k);
                if (options.getOriginComments()) {
                    AbstractConfigValue.indent(sb, innerIndent, options);
                    sb.append("# ");
                    sb.append(v.origin().description());
                    sb.append("\n");
                }
                if (options.getComments()) {
                    for (final String comment : v.origin().comments()) {
                        AbstractConfigValue.indent(sb, innerIndent, options);
                        sb.append("#");
                        if (!comment.startsWith(" ")) {
                            sb.append(' ');
                        }
                        sb.append(comment);
                        sb.append("\n");
                    }
                }
                AbstractConfigValue.indent(sb, innerIndent, options);
                v.render(sb, innerIndent, false, k, options);
                if (options.getFormatted()) {
                    if (options.getJson()) {
                        sb.append(",");
                        separatorCount = 2;
                    }
                    else {
                        separatorCount = 1;
                    }
                    sb.append('\n');
                }
                else {
                    sb.append(",");
                    separatorCount = 1;
                }
            }
            sb.setLength(sb.length() - separatorCount);
            if (outerBraces) {
                if (options.getFormatted()) {
                    sb.append('\n');
                    AbstractConfigValue.indent(sb, indent, options);
                }
                sb.append("}");
            }
        }
        if (atRoot && options.getFormatted()) {
            sb.append('\n');
        }
    }
    
    @Override
    public AbstractConfigValue get(final Object key) {
        return this.value.get(key);
    }
    
    private static boolean mapEquals(final Map<String, ConfigValue> a, final Map<String, ConfigValue> b) {
        final Set<String> aKeys = a.keySet();
        final Set<String> bKeys = b.keySet();
        if (!aKeys.equals(bKeys)) {
            return false;
        }
        for (final String key : aKeys) {
            if (!a.get(key).equals(b.get(key))) {
                return false;
            }
        }
        return true;
    }
    
    private static int mapHash(final Map<String, ConfigValue> m) {
        final List<String> keys = new ArrayList<String>(m.keySet());
        Collections.sort(keys);
        int valuesHash = 0;
        for (final String k : keys) {
            valuesHash += m.get(k).hashCode();
        }
        return 41 * (41 + keys.hashCode()) + valuesHash;
    }
    
    @Override
    protected boolean canEqual(final Object other) {
        return other instanceof ConfigObject;
    }
    
    @Override
    public boolean equals(final Object other) {
        return other instanceof ConfigObject && this.canEqual(other) && mapEquals(this, (Map<String, ConfigValue>)other);
    }
    
    @Override
    public int hashCode() {
        return mapHash(this);
    }
    
    @Override
    public boolean containsKey(final Object key) {
        return this.value.containsKey(key);
    }
    
    @Override
    public Set<String> keySet() {
        return this.value.keySet();
    }
    
    @Override
    public boolean containsValue(final Object v) {
        return this.value.containsValue(v);
    }
    
    @Override
    public Set<Map.Entry<String, ConfigValue>> entrySet() {
        final LinkedHashSet<Map.Entry<String, ConfigValue>> entries = new LinkedHashSet<Map.Entry<String, ConfigValue>>();
        for (final Map.Entry<String, AbstractConfigValue> e : this.value.entrySet()) {
            entries.add(new AbstractMap.SimpleImmutableEntry<String, ConfigValue>(e.getKey(), e.getValue()));
        }
        return entries;
    }
    
    @Override
    public boolean isEmpty() {
        return this.value.isEmpty();
    }
    
    @Override
    public int size() {
        return this.value.size();
    }
    
    @Override
    public Collection<ConfigValue> values() {
        return new LinkedHashSet<ConfigValue>(this.value.values());
    }
    
    static CoFHConfigObject empty() {
        return CoFHConfigObject.emptyInstance;
    }
    
    static CoFHConfigObject empty(final ConfigOrigin origin) {
        if (origin == null) {
            return empty();
        }
        return new CoFHConfigObject(origin, Collections.emptyMap());
    }
    
    private Object writeReplace() throws ObjectStreamException {
        return new SerializedConfigValue(this);
    }
    
    static {
        emptyInstance = empty(SimpleConfigOrigin.newSimple("empty config"));
    }
}
