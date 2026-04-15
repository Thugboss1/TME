// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config.impl;

import cofh.shade.com.typesafe.config.ConfigRenderOptions;
import cofh.shade.com.typesafe.config.ConfigMergeable;
import cofh.shade.com.typesafe.config.ConfigObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import cofh.shade.com.typesafe.config.ConfigValueType;
import java.util.Iterator;
import cofh.shade.com.typesafe.config.ConfigException;
import cofh.shade.com.typesafe.config.ConfigOrigin;
import java.util.List;

final class ConfigConcatenation extends AbstractConfigValue implements Unmergeable
{
    private final List<AbstractConfigValue> pieces;
    
    ConfigConcatenation(final ConfigOrigin origin, final List<AbstractConfigValue> pieces) {
        super(origin);
        this.pieces = pieces;
        if (pieces.size() < 2) {
            throw new ConfigException.BugOrBroken("Created concatenation with less than 2 items: " + this);
        }
        boolean hadUnmergeable = false;
        for (final AbstractConfigValue p : pieces) {
            if (p instanceof ConfigConcatenation) {
                throw new ConfigException.BugOrBroken("ConfigConcatenation should never be nested: " + this);
            }
            if (!(p instanceof Unmergeable)) {
                continue;
            }
            hadUnmergeable = true;
        }
        if (!hadUnmergeable) {
            throw new ConfigException.BugOrBroken("Created concatenation without an unmergeable in it: " + this);
        }
    }
    
    private ConfigException.NotResolved notResolved() {
        return new ConfigException.NotResolved("need to Config#resolve(), see the API docs for Config#resolve(); substitution not resolved: " + this);
    }
    
    @Override
    public ConfigValueType valueType() {
        throw this.notResolved();
    }
    
    @Override
    public Object unwrapped() {
        throw this.notResolved();
    }
    
    @Override
    protected ConfigConcatenation newCopy(final ConfigOrigin newOrigin) {
        return new ConfigConcatenation(newOrigin, this.pieces);
    }
    
    @Override
    protected boolean ignoresFallbacks() {
        return false;
    }
    
    @Override
    public Collection<ConfigConcatenation> unmergedValues() {
        return Collections.singleton(this);
    }
    
    private static void join(final ArrayList<AbstractConfigValue> builder, final AbstractConfigValue origRight) {
        AbstractConfigValue left = builder.get(builder.size() - 1);
        AbstractConfigValue right = origRight;
        if (left instanceof ConfigObject && right instanceof SimpleConfigList) {
            left = DefaultTransformer.transform(left, ConfigValueType.LIST);
        }
        else if (left instanceof SimpleConfigList && right instanceof ConfigObject) {
            right = DefaultTransformer.transform(right, ConfigValueType.LIST);
        }
        AbstractConfigValue joined = null;
        if (left instanceof ConfigObject && right instanceof ConfigObject) {
            joined = right.withFallback((ConfigMergeable)left);
        }
        else if (left instanceof SimpleConfigList && right instanceof SimpleConfigList) {
            joined = ((SimpleConfigList)left).concatenate((SimpleConfigList)right);
        }
        else {
            if (left instanceof ConfigConcatenation || right instanceof ConfigConcatenation) {
                throw new ConfigException.BugOrBroken("unflattened ConfigConcatenation");
            }
            if (!(left instanceof Unmergeable)) {
                if (!(right instanceof Unmergeable)) {
                    final String s1 = left.transformToString();
                    final String s2 = right.transformToString();
                    if (s1 == null || s2 == null) {
                        throw new ConfigException.WrongType(left.origin(), "Cannot concatenate object or list with a non-object-or-list, " + left + " and " + right + " are not compatible");
                    }
                    final ConfigOrigin joinedOrigin = SimpleConfigOrigin.mergeOrigins(left.origin(), right.origin());
                    joined = new ConfigString(joinedOrigin, s1 + s2);
                }
            }
        }
        if (joined == null) {
            builder.add(right);
        }
        else {
            builder.remove(builder.size() - 1);
            builder.add(joined);
        }
    }
    
    static List<AbstractConfigValue> consolidate(final List<AbstractConfigValue> pieces) {
        if (pieces.size() < 2) {
            return pieces;
        }
        final List<AbstractConfigValue> flattened = new ArrayList<AbstractConfigValue>(pieces.size());
        for (final AbstractConfigValue v : pieces) {
            if (v instanceof ConfigConcatenation) {
                flattened.addAll(((ConfigConcatenation)v).pieces);
            }
            else {
                flattened.add(v);
            }
        }
        final ArrayList<AbstractConfigValue> consolidated = new ArrayList<AbstractConfigValue>(flattened.size());
        for (final AbstractConfigValue v2 : flattened) {
            if (consolidated.isEmpty()) {
                consolidated.add(v2);
            }
            else {
                join(consolidated, v2);
            }
        }
        return consolidated;
    }
    
    static AbstractConfigValue concatenate(final List<AbstractConfigValue> pieces) {
        final List<AbstractConfigValue> consolidated = consolidate(pieces);
        if (consolidated.isEmpty()) {
            return null;
        }
        if (consolidated.size() == 1) {
            return consolidated.get(0);
        }
        final ConfigOrigin mergedOrigin = SimpleConfigOrigin.mergeOrigins(consolidated);
        return new ConfigConcatenation(mergedOrigin, consolidated);
    }
    
    @Override
    AbstractConfigValue resolveSubstitutions(final ResolveContext context) throws NotPossibleToResolve {
        final List<AbstractConfigValue> resolved = new ArrayList<AbstractConfigValue>(this.pieces.size());
        for (final AbstractConfigValue p : this.pieces) {
            final AbstractConfigValue r = context.unrestricted().resolve(p);
            if (r == null) {
                continue;
            }
            resolved.add(r);
        }
        final List<AbstractConfigValue> joined = consolidate(resolved);
        if (joined.size() > 1 && context.options().getAllowUnresolved()) {
            return new ConfigConcatenation(this.origin(), joined);
        }
        if (joined.size() != 1) {
            throw new ConfigException.BugOrBroken("Resolved list should always join to exactly one value, not " + joined);
        }
        return joined.get(0);
    }
    
    @Override
    ResolveStatus resolveStatus() {
        return ResolveStatus.UNRESOLVED;
    }
    
    @Override
    ConfigConcatenation relativized(final Path prefix) {
        final List<AbstractConfigValue> newPieces = new ArrayList<AbstractConfigValue>();
        for (final AbstractConfigValue p : this.pieces) {
            newPieces.add(p.relativized(prefix));
        }
        return new ConfigConcatenation(this.origin(), newPieces);
    }
    
    @Override
    protected boolean canEqual(final Object other) {
        return other instanceof ConfigConcatenation;
    }
    
    @Override
    public boolean equals(final Object other) {
        return other instanceof ConfigConcatenation && this.canEqual(other) && this.pieces.equals(((ConfigConcatenation)other).pieces);
    }
    
    @Override
    public int hashCode() {
        return this.pieces.hashCode();
    }
    
    @Override
    protected void render(final StringBuilder sb, final int indent, final boolean atRoot, final ConfigRenderOptions options) {
        for (final AbstractConfigValue p : this.pieces) {
            p.render(sb, indent, atRoot, options);
        }
    }
    
    static List<AbstractConfigValue> valuesFromPieces(final ConfigOrigin origin, final List<Object> pieces) {
        final List<AbstractConfigValue> values = new ArrayList<AbstractConfigValue>(pieces.size());
        for (final Object p : pieces) {
            if (p instanceof SubstitutionExpression) {
                values.add(new ConfigReference(origin, (SubstitutionExpression)p));
            }
            else {
                if (!(p instanceof String)) {
                    throw new ConfigException.BugOrBroken("Unexpected piece " + p);
                }
                values.add(new ConfigString(origin, (String)p));
            }
        }
        return values;
    }
}
