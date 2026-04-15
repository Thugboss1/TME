// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.mixin.injection.selectors;

import java.util.Iterator;
import java.util.ArrayList;
import org.spongepowered.asm.util.asm.ElementNode;
import java.util.List;
import org.spongepowered.asm.mixin.injection.struct.MemberInfo;
import org.spongepowered.asm.mixin.refmap.IMixinContext;
import org.spongepowered.asm.mixin.injection.struct.InvalidMemberDescriptorException;
import org.spongepowered.asm.mixin.refmap.IReferenceMapper;

public final class TargetSelector
{
    private TargetSelector() {
    }
    
    public static ITargetSelector parseAndValidate(final String string) throws InvalidMemberDescriptorException {
        return parse(string, null, null).validate();
    }
    
    public static ITargetSelector parseAndValidate(final String string, final IMixinContext context) throws InvalidMemberDescriptorException {
        return parse(string, context.getReferenceMapper(), context.getClassRef()).validate();
    }
    
    public static ITargetSelector parse(final String string) {
        return parse(string, null, null);
    }
    
    public static ITargetSelector parse(final String string, final IMixinContext context) {
        return parse(string, context.getReferenceMapper(), context.getClassRef());
    }
    
    public static String parseName(final String name, final IMixinContext context) {
        final ITargetSelector selector = parse(name, context);
        if (!(selector instanceof ITargetSelectorByName)) {
            return name;
        }
        final String mappedName = ((ITargetSelectorByName)selector).getName();
        return (mappedName != null) ? mappedName : name;
    }
    
    private static ITargetSelector parse(final String input, final IReferenceMapper refMapper, final String mixinClass) {
        return MemberInfo.parse(input, refMapper, mixinClass);
    }
    
    public static <TNode> Result<TNode> run(final ITargetSelector target, final List<ElementNode<TNode>> nodes) {
        final List<TNode> candidates = new ArrayList<TNode>();
        final TNode exactMatch = runSelector(target, nodes, candidates);
        return new Result<TNode>(exactMatch, candidates);
    }
    
    public static <TNode> Result<TNode> run(final Iterable<ITargetSelector> targets, final List<ElementNode<TNode>> nodes) {
        TNode exactMatch = null;
        final List<TNode> candidates = new ArrayList<TNode>();
        for (final ITargetSelector target : targets) {
            final TNode selectorExactMatch = runSelector(target, nodes, candidates);
            if (exactMatch == null) {
                exactMatch = selectorExactMatch;
            }
        }
        return new Result<TNode>(exactMatch, candidates);
    }
    
    private static <TNode> TNode runSelector(final ITargetSelector target, final List<ElementNode<TNode>> nodes, final List<TNode> candidates) {
        TNode exactMatch = null;
        for (final ElementNode<TNode> element : nodes) {
            final MatchResult match = target.match(element);
            if (match.isMatch()) {
                final TNode node = element.get();
                if (!candidates.contains(node)) {
                    candidates.add(node);
                }
                if (exactMatch != null || !match.isExactMatch()) {
                    continue;
                }
                exactMatch = node;
            }
        }
        return exactMatch;
    }
    
    public static class Result<TNode>
    {
        public final TNode exactMatch;
        public final List<TNode> candidates;
        
        Result(final TNode exactMatch, final List<TNode> candidates) {
            this.exactMatch = exactMatch;
            this.candidates = candidates;
        }
        
        public TNode getSingleResult(final boolean strict) {
            final int resultCount = this.candidates.size();
            if (this.exactMatch != null) {
                return this.exactMatch;
            }
            if (resultCount == 1 || !strict) {
                return this.candidates.get(0);
            }
            throw new IllegalStateException(((resultCount == 0) ? "No" : "Multiple") + " candidates were found");
        }
    }
}
