// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config.impl;

import java.util.Collections;
import cofh.shade.com.typesafe.config.ConfigRenderOptions;
import java.util.Collection;
import java.util.ArrayList;
import cofh.shade.com.typesafe.config.ConfigMergeable;
import cofh.shade.com.typesafe.config.ConfigValueType;
import java.util.Iterator;
import cofh.shade.com.typesafe.config.ConfigException;
import cofh.shade.com.typesafe.config.ConfigOrigin;
import java.util.List;

final class ConfigDelayedMerge extends AbstractConfigValue implements Unmergeable, ReplaceableMergeStack
{
    private final List<AbstractConfigValue> stack;
    
    ConfigDelayedMerge(final ConfigOrigin origin, final List<AbstractConfigValue> stack) {
        super(origin);
        this.stack = stack;
        if (stack.isEmpty()) {
            throw new ConfigException.BugOrBroken("creating empty delayed merge value");
        }
        for (final AbstractConfigValue v : stack) {
            if (v instanceof ConfigDelayedMerge || v instanceof ConfigDelayedMergeObject) {
                throw new ConfigException.BugOrBroken("placed nested DelayedMerge in a ConfigDelayedMerge, should have consolidated stack");
            }
        }
    }
    
    @Override
    public ConfigValueType valueType() {
        throw new ConfigException.NotResolved("called valueType() on value with unresolved substitutions, need to Config#resolve() first, see API docs");
    }
    
    @Override
    public Object unwrapped() {
        throw new ConfigException.NotResolved("called unwrapped() on value with unresolved substitutions, need to Config#resolve() first, see API docs");
    }
    
    @Override
    AbstractConfigValue resolveSubstitutions(final ResolveContext context) throws NotPossibleToResolve {
        return resolveSubstitutions(this, this.stack, context);
    }
    
    static AbstractConfigValue resolveSubstitutions(final ReplaceableMergeStack replaceable, final List<AbstractConfigValue> stack, final ResolveContext context) throws NotPossibleToResolve {
        int count = 0;
        AbstractConfigValue merged = null;
        for (final AbstractConfigValue v : stack) {
            if (v instanceof ReplaceableMergeStack) {
                throw new ConfigException.BugOrBroken("A delayed merge should not contain another one: " + replaceable);
            }
            boolean replaced = false;
            if (v instanceof Unmergeable) {
                context.source().replace((AbstractConfigValue)replaceable, replaceable.makeReplacer(count + 1));
                replaced = true;
            }
            AbstractConfigValue resolved;
            try {
                resolved = context.resolve(v);
            }
            finally {
                if (replaced) {
                    context.source().unreplace((AbstractConfigValue)replaceable);
                }
            }
            if (resolved != null) {
                if (merged == null) {
                    merged = resolved;
                }
                else {
                    merged = merged.withFallback((ConfigMergeable)resolved);
                }
            }
            ++count;
        }
        return merged;
    }
    
    @Override
    public ResolveReplacer makeReplacer(final int skipping) {
        return new ResolveReplacer() {
            @Override
            protected AbstractConfigValue makeReplacement(final ResolveContext context) throws NotPossibleToResolve {
                return ConfigDelayedMerge.makeReplacement(context, ConfigDelayedMerge.this.stack, skipping);
            }
        };
    }
    
    static AbstractConfigValue makeReplacement(final ResolveContext context, final List<AbstractConfigValue> stack, final int skipping) throws NotPossibleToResolve {
        final List<AbstractConfigValue> subStack = stack.subList(skipping, stack.size());
        if (subStack.isEmpty()) {
            throw new NotPossibleToResolve(context);
        }
        AbstractConfigValue merged = null;
        for (final AbstractConfigValue v : subStack) {
            if (merged == null) {
                merged = v;
            }
            else {
                merged = merged.withFallback((ConfigMergeable)v);
            }
        }
        return merged;
    }
    
    @Override
    ResolveStatus resolveStatus() {
        return ResolveStatus.UNRESOLVED;
    }
    
    @Override
    ConfigDelayedMerge relativized(final Path prefix) {
        final List<AbstractConfigValue> newStack = new ArrayList<AbstractConfigValue>();
        for (final AbstractConfigValue o : this.stack) {
            newStack.add(o.relativized(prefix));
        }
        return new ConfigDelayedMerge(this.origin(), newStack);
    }
    
    static boolean stackIgnoresFallbacks(final List<AbstractConfigValue> stack) {
        final AbstractConfigValue last = stack.get(stack.size() - 1);
        return last.ignoresFallbacks();
    }
    
    @Override
    protected boolean ignoresFallbacks() {
        return stackIgnoresFallbacks(this.stack);
    }
    
    @Override
    protected AbstractConfigValue newCopy(final ConfigOrigin newOrigin) {
        return new ConfigDelayedMerge(newOrigin, this.stack);
    }
    
    @Override
    protected final ConfigDelayedMerge mergedWithTheUnmergeable(final Unmergeable fallback) {
        return (ConfigDelayedMerge)this.mergedWithTheUnmergeable(this.stack, fallback);
    }
    
    @Override
    protected final ConfigDelayedMerge mergedWithObject(final AbstractConfigObject fallback) {
        return (ConfigDelayedMerge)this.mergedWithObject(this.stack, fallback);
    }
    
    @Override
    protected ConfigDelayedMerge mergedWithNonObject(final AbstractConfigValue fallback) {
        return (ConfigDelayedMerge)this.mergedWithNonObject(this.stack, fallback);
    }
    
    @Override
    public Collection<AbstractConfigValue> unmergedValues() {
        return this.stack;
    }
    
    @Override
    protected boolean canEqual(final Object other) {
        return other instanceof ConfigDelayedMerge;
    }
    
    @Override
    public boolean equals(final Object other) {
        return other instanceof ConfigDelayedMerge && this.canEqual(other) && this.stack.equals(((ConfigDelayedMerge)other).stack);
    }
    
    @Override
    public int hashCode() {
        return this.stack.hashCode();
    }
    
    @Override
    protected void render(final StringBuilder sb, final int indent, final boolean atRoot, final String atKey, final ConfigRenderOptions options) {
        render(this.stack, sb, indent, atRoot, atKey, options);
    }
    
    static void render(final List<AbstractConfigValue> stack, final StringBuilder sb, final int indent, final boolean atRoot, final String atKey, final ConfigRenderOptions options) {
        final boolean commentMerge = options.getComments();
        if (commentMerge) {
            sb.append("# unresolved merge of " + stack.size() + " values follows (\n");
            if (atKey == null) {
                AbstractConfigValue.indent(sb, indent, options);
                sb.append("# this unresolved merge will not be parseable because it's at the root of the object\n");
                AbstractConfigValue.indent(sb, indent, options);
                sb.append("# the HOCON format has no way to list multiple root objects in a single file\n");
            }
        }
        final List<AbstractConfigValue> reversed = new ArrayList<AbstractConfigValue>();
        reversed.addAll(stack);
        Collections.reverse(reversed);
        int i = 0;
        for (final AbstractConfigValue v : reversed) {
            if (commentMerge) {
                AbstractConfigValue.indent(sb, indent, options);
                if (atKey != null) {
                    sb.append("#     unmerged value " + i + " for key " + ConfigImplUtil.renderJsonString(atKey) + " from ");
                }
                else {
                    sb.append("#     unmerged value " + i + " from ");
                }
                ++i;
                sb.append(v.origin().description());
                sb.append("\n");
                for (final String comment : v.origin().comments()) {
                    AbstractConfigValue.indent(sb, indent, options);
                    sb.append("# ");
                    sb.append(comment);
                    sb.append("\n");
                }
            }
            AbstractConfigValue.indent(sb, indent, options);
            if (atKey != null) {
                sb.append(ConfigImplUtil.renderJsonString(atKey));
                if (options.getFormatted()) {
                    sb.append(" : ");
                }
                else {
                    sb.append(":");
                }
            }
            v.render(sb, indent, atRoot, options);
            sb.append(",");
            if (options.getFormatted()) {
                sb.append('\n');
            }
        }
        sb.setLength(sb.length() - 1);
        if (options.getFormatted()) {
            sb.setLength(sb.length() - 1);
            sb.append("\n");
        }
        if (commentMerge) {
            AbstractConfigValue.indent(sb, indent, options);
            sb.append("# ) end of unresolved merge\n");
        }
    }
}
