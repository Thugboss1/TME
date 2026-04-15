// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.path;

import de.keksuccino.konkrete.json.jsonpath.Configuration;
import java.util.Iterator;
import de.keksuccino.konkrete.json.jsonpath.InvalidPathException;
import de.keksuccino.konkrete.json.jsonpath.internal.PathRef;
import java.util.Collections;
import de.keksuccino.konkrete.json.jsonpath.Predicate;
import java.util.Collection;

public class PredicatePathToken extends PathToken
{
    private final Collection<Predicate> predicates;
    
    PredicatePathToken(final Predicate filter) {
        this.predicates = Collections.singletonList(filter);
    }
    
    PredicatePathToken(final Collection<Predicate> predicates) {
        this.predicates = predicates;
    }
    
    @Override
    public void evaluate(final String currentPath, final PathRef ref, final Object model, final EvaluationContextImpl ctx) {
        if (ctx.jsonProvider().isMap(model)) {
            if (this.accept(model, ctx.rootDocument(), ctx.configuration(), ctx)) {
                final PathRef op = ctx.forUpdate() ? ref : PathRef.NO_OP;
                if (this.isLeaf()) {
                    ctx.addResult(currentPath, op, model);
                }
                else {
                    this.next().evaluate(currentPath, op, model, ctx);
                }
            }
        }
        else if (ctx.jsonProvider().isArray(model)) {
            int idx = 0;
            final Iterable<?> objects = ctx.jsonProvider().toIterable(model);
            for (final Object idxModel : objects) {
                if (this.accept(idxModel, ctx.rootDocument(), ctx.configuration(), ctx)) {
                    this.handleArrayIndex(idx, currentPath, model, ctx);
                }
                ++idx;
            }
        }
        else if (this.isUpstreamDefinite()) {
            throw new InvalidPathException(String.format("Filter: %s can not be applied to primitives. Current context is: %s", this.toString(), model));
        }
    }
    
    public boolean accept(final Object obj, final Object root, final Configuration configuration, final EvaluationContextImpl evaluationContext) {
        final Predicate.PredicateContext ctx = new PredicateContextImpl(obj, root, configuration, evaluationContext.documentEvalCache());
        for (final Predicate predicate : this.predicates) {
            try {
                if (!predicate.apply(ctx)) {
                    return false;
                }
                continue;
            }
            catch (final InvalidPathException e) {
                return false;
            }
        }
        return true;
    }
    
    public String getPathFragment() {
        final StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < this.predicates.size(); ++i) {
            if (i != 0) {
                sb.append(",");
            }
            sb.append("?");
        }
        sb.append("]");
        return sb.toString();
    }
    
    @Override
    public boolean isTokenDefinite() {
        return false;
    }
}
