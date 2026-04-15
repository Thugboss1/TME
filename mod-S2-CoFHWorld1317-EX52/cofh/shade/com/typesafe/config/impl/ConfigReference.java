// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config.impl;

import cofh.shade.com.typesafe.config.ConfigRenderOptions;
import java.util.Collections;
import java.util.Collection;
import cofh.shade.com.typesafe.config.ConfigValueType;
import cofh.shade.com.typesafe.config.ConfigException;
import cofh.shade.com.typesafe.config.ConfigOrigin;

final class ConfigReference extends AbstractConfigValue implements Unmergeable
{
    private final SubstitutionExpression expr;
    private final int prefixLength;
    
    ConfigReference(final ConfigOrigin origin, final SubstitutionExpression expr) {
        this(origin, expr, 0);
    }
    
    private ConfigReference(final ConfigOrigin origin, final SubstitutionExpression expr, final int prefixLength) {
        super(origin);
        this.expr = expr;
        this.prefixLength = prefixLength;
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
    protected ConfigReference newCopy(final ConfigOrigin newOrigin) {
        return new ConfigReference(newOrigin, this.expr, this.prefixLength);
    }
    
    @Override
    protected boolean ignoresFallbacks() {
        return false;
    }
    
    @Override
    public Collection<ConfigReference> unmergedValues() {
        return Collections.singleton(this);
    }
    
    @Override
    AbstractConfigValue resolveSubstitutions(final ResolveContext context) {
        context.source().replace(this, ResolveReplacer.cycleResolveReplacer);
        try {
            AbstractConfigValue v;
            try {
                v = context.source().lookupSubst(context, this.expr, this.prefixLength);
            }
            catch (final NotPossibleToResolve e) {
                if (!this.expr.optional()) {
                    throw new ConfigException.UnresolvedSubstitution(this.origin(), this.expr + " was part of a cycle of substitutions involving " + e.traceString(), e);
                }
                v = null;
            }
            if (v != null || this.expr.optional()) {
                return v;
            }
            if (context.options().getAllowUnresolved()) {
                return this;
            }
            throw new ConfigException.UnresolvedSubstitution(this.origin(), this.expr.toString());
        }
        finally {
            context.source().unreplace(this);
        }
    }
    
    @Override
    ResolveStatus resolveStatus() {
        return ResolveStatus.UNRESOLVED;
    }
    
    @Override
    ConfigReference relativized(final Path prefix) {
        final SubstitutionExpression newExpr = this.expr.changePath(this.expr.path().prepend(prefix));
        return new ConfigReference(this.origin(), newExpr, this.prefixLength + prefix.length());
    }
    
    @Override
    protected boolean canEqual(final Object other) {
        return other instanceof ConfigReference;
    }
    
    @Override
    public boolean equals(final Object other) {
        return other instanceof ConfigReference && this.canEqual(other) && this.expr.equals(((ConfigReference)other).expr);
    }
    
    @Override
    public int hashCode() {
        return this.expr.hashCode();
    }
    
    @Override
    protected void render(final StringBuilder sb, final int indent, final boolean atRoot, final ConfigRenderOptions options) {
        sb.append(this.expr.toString());
    }
    
    SubstitutionExpression expression() {
        return this.expr;
    }
}
