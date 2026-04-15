// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config.impl;

import cofh.shade.com.typesafe.config.ConfigException;
import java.util.IdentityHashMap;
import java.util.Map;

final class ResolveSource
{
    private final AbstractConfigObject root;
    private final Map<AbstractConfigValue, ResolveReplacer> replacements;
    
    ResolveSource(final AbstractConfigObject root) {
        this.root = root;
        this.replacements = new IdentityHashMap<AbstractConfigValue, ResolveReplacer>();
    }
    
    private static AbstractConfigValue findInObject(final AbstractConfigObject obj, final ResolveContext context, final SubstitutionExpression subst) throws AbstractConfigValue.NotPossibleToResolve {
        return obj.peekPath(subst.path(), context);
    }
    
    AbstractConfigValue lookupSubst(final ResolveContext context, final SubstitutionExpression subst, final int prefixLength) throws AbstractConfigValue.NotPossibleToResolve {
        context.trace(subst);
        try {
            AbstractConfigValue result = findInObject(this.root, context, subst);
            if (result == null) {
                final SubstitutionExpression unprefixed = subst.changePath(subst.path().subPath(prefixLength));
                context.untrace();
                context.trace(unprefixed);
                if (prefixLength > 0) {
                    result = findInObject(this.root, context, unprefixed);
                }
                if (result == null && context.options().getUseSystemEnvironment()) {
                    result = findInObject(ConfigImpl.envVariablesAsConfigObject(), context, unprefixed);
                }
            }
            if (result != null) {
                result = context.resolve(result);
            }
            return result;
        }
        finally {
            context.untrace();
        }
    }
    
    void replace(final AbstractConfigValue value, final ResolveReplacer replacer) {
        final ResolveReplacer old = this.replacements.put(value, replacer);
        if (old != null) {
            throw new ConfigException.BugOrBroken("should not have replaced the same value twice: " + value);
        }
    }
    
    void unreplace(final AbstractConfigValue value) {
        final ResolveReplacer replacer = this.replacements.remove(value);
        if (replacer == null) {
            throw new ConfigException.BugOrBroken("unreplace() without replace(): " + value);
        }
    }
    
    private AbstractConfigValue replacement(final ResolveContext context, final AbstractConfigValue value) throws AbstractConfigValue.NotPossibleToResolve {
        final ResolveReplacer replacer = this.replacements.get(value);
        if (replacer == null) {
            return value;
        }
        return replacer.replace(context);
    }
    
    AbstractConfigValue resolveCheckingReplacement(final ResolveContext context, final AbstractConfigValue original) throws AbstractConfigValue.NotPossibleToResolve {
        final AbstractConfigValue replacement = this.replacement(context, original);
        if (replacement != original) {
            return context.resolve(replacement);
        }
        final AbstractConfigValue resolved = original.resolveSubstitutions(context);
        return resolved;
    }
}
