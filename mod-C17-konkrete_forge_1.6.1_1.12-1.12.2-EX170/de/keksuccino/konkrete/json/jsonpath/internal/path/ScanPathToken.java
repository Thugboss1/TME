// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.path;

import de.keksuccino.konkrete.json.jsonpath.Option;
import java.util.Collection;
import de.keksuccino.konkrete.json.jsonpath.spi.json.JsonProvider;
import java.util.Iterator;
import de.keksuccino.konkrete.json.jsonpath.internal.PathRef;

public class ScanPathToken extends PathToken
{
    private static final Predicate FALSE_PREDICATE;
    
    ScanPathToken() {
    }
    
    @Override
    public void evaluate(final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx) {
        final PathToken pt = this.next();
        walk(pt, currentPath, parent, model, ctx, createScanPredicate(pt, ctx));
    }
    
    public static void walk(final PathToken pt, final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx, final Predicate predicate) {
        if (ctx.jsonProvider().isMap(model)) {
            walkObject(pt, currentPath, parent, model, ctx, predicate);
        }
        else if (ctx.jsonProvider().isArray(model)) {
            walkArray(pt, currentPath, parent, model, ctx, predicate);
        }
    }
    
    public static void walkArray(final PathToken pt, final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx, final Predicate predicate) {
        if (predicate.matches(model)) {
            if (pt.isLeaf()) {
                pt.evaluate(currentPath, parent, model, ctx);
            }
            else {
                final PathToken next = pt.next();
                final Iterable<?> models = ctx.jsonProvider().toIterable(model);
                int idx = 0;
                for (final Object evalModel : models) {
                    final String evalPath = currentPath + "[" + idx + "]";
                    next.setUpstreamArrayIndex(idx);
                    next.evaluate(evalPath, parent, evalModel, ctx);
                    ++idx;
                }
            }
        }
        final Iterable<?> models2 = ctx.jsonProvider().toIterable(model);
        int idx2 = 0;
        for (final Object evalModel2 : models2) {
            final String evalPath2 = currentPath + "[" + idx2 + "]";
            walk(pt, evalPath2, PathRef.create(model, idx2), evalModel2, ctx, predicate);
            ++idx2;
        }
    }
    
    public static void walkObject(final PathToken pt, final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx, final Predicate predicate) {
        if (predicate.matches(model)) {
            pt.evaluate(currentPath, parent, model, ctx);
        }
        final Collection<String> properties = ctx.jsonProvider().getPropertyKeys(model);
        for (final String property : properties) {
            final String evalPath = currentPath + "['" + property + "']";
            final Object propertyModel = ctx.jsonProvider().getMapValue(model, property);
            if (propertyModel != JsonProvider.UNDEFINED) {
                walk(pt, evalPath, PathRef.create(model, property), propertyModel, ctx, predicate);
            }
        }
    }
    
    private static Predicate createScanPredicate(final PathToken target, final EvaluationContextImpl ctx) {
        if (target instanceof PropertyPathToken) {
            return new PropertyPathTokenPredicate(target, ctx);
        }
        if (target instanceof ArrayPathToken) {
            return new ArrayPathTokenPredicate(ctx);
        }
        if (target instanceof WildcardPathToken) {
            return new WildcardPathTokenPredicate();
        }
        if (target instanceof PredicatePathToken) {
            return new FilterPathTokenPredicate(target, ctx);
        }
        return ScanPathToken.FALSE_PREDICATE;
    }
    
    @Override
    public boolean isTokenDefinite() {
        return false;
    }
    
    public String getPathFragment() {
        return "..";
    }
    
    static {
        FALSE_PREDICATE = new Predicate() {
            @Override
            public boolean matches(final Object model) {
                return false;
            }
        };
    }
    
    private static final class FilterPathTokenPredicate implements Predicate
    {
        private final EvaluationContextImpl ctx;
        private PredicatePathToken predicatePathToken;
        
        private FilterPathTokenPredicate(final PathToken target, final EvaluationContextImpl ctx) {
            this.ctx = ctx;
            this.predicatePathToken = (PredicatePathToken)target;
        }
        
        @Override
        public boolean matches(final Object model) {
            return this.predicatePathToken.accept(model, this.ctx.rootDocument(), this.ctx.configuration(), this.ctx);
        }
    }
    
    private static final class WildcardPathTokenPredicate implements Predicate
    {
        @Override
        public boolean matches(final Object model) {
            return true;
        }
    }
    
    private static final class ArrayPathTokenPredicate implements Predicate
    {
        private final EvaluationContextImpl ctx;
        
        private ArrayPathTokenPredicate(final EvaluationContextImpl ctx) {
            this.ctx = ctx;
        }
        
        @Override
        public boolean matches(final Object model) {
            return this.ctx.jsonProvider().isArray(model);
        }
    }
    
    private static final class PropertyPathTokenPredicate implements Predicate
    {
        private final EvaluationContextImpl ctx;
        private PropertyPathToken propertyPathToken;
        
        private PropertyPathTokenPredicate(final PathToken target, final EvaluationContextImpl ctx) {
            this.ctx = ctx;
            this.propertyPathToken = (PropertyPathToken)target;
        }
        
        @Override
        public boolean matches(final Object model) {
            if (!this.ctx.jsonProvider().isMap(model)) {
                return false;
            }
            if (!this.propertyPathToken.isTokenDefinite()) {
                return true;
            }
            if (this.propertyPathToken.isLeaf() && this.ctx.options().contains(Option.DEFAULT_PATH_LEAF_TO_NULL)) {
                return true;
            }
            final Collection<String> keys = this.ctx.jsonProvider().getPropertyKeys(model);
            return keys.containsAll(this.propertyPathToken.getProperties());
        }
    }
    
    private interface Predicate
    {
        boolean matches(final Object p0);
    }
}
