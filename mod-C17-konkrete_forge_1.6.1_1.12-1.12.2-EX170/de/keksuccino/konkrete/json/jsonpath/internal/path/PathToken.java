// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.path;

import de.keksuccino.konkrete.json.jsonpath.internal.function.Parameter;
import de.keksuccino.konkrete.json.jsonpath.internal.EvaluationContext;
import de.keksuccino.konkrete.json.jsonpath.internal.function.PathFunction;
import java.util.Iterator;
import java.util.Collection;
import de.keksuccino.konkrete.json.jsonpath.internal.PathRef;
import de.keksuccino.konkrete.json.jsonpath.PathNotFoundException;
import de.keksuccino.konkrete.json.jsonpath.Option;
import de.keksuccino.konkrete.json.jsonpath.spi.json.JsonProvider;
import de.keksuccino.konkrete.json.jsonpath.internal.Utils;
import java.util.List;

public abstract class PathToken
{
    private PathToken prev;
    private PathToken next;
    private Boolean definite;
    private Boolean upstreamDefinite;
    private int upstreamArrayIndex;
    
    public PathToken() {
        this.definite = null;
        this.upstreamDefinite = null;
        this.upstreamArrayIndex = -1;
    }
    
    public void setUpstreamArrayIndex(final int idx) {
        this.upstreamArrayIndex = idx;
    }
    
    PathToken appendTailToken(final PathToken next) {
        this.next = next;
        this.next.prev = this;
        return next;
    }
    
    void handleObjectProperty(final String currentPath, final Object model, final EvaluationContextImpl ctx, final List<String> properties) {
        if (properties.size() == 1) {
            final String property = properties.get(0);
            final String evalPath = Utils.concat(currentPath, "['", property, "']");
            Object propertyVal = readObjectProperty(property, model, ctx);
            if (propertyVal == JsonProvider.UNDEFINED) {
                assert this instanceof PropertyPathToken : "only PropertyPathToken is supported";
                if (this.isLeaf()) {
                    if (ctx.options().contains(Option.DEFAULT_PATH_LEAF_TO_NULL)) {
                        propertyVal = null;
                    }
                    else {
                        if (ctx.options().contains(Option.SUPPRESS_EXCEPTIONS) || !ctx.options().contains(Option.REQUIRE_PROPERTIES)) {
                            return;
                        }
                        throw new PathNotFoundException("No results for path: " + evalPath);
                    }
                }
                else {
                    if (((!this.isUpstreamDefinite() || !this.isTokenDefinite()) && !ctx.options().contains(Option.REQUIRE_PROPERTIES)) || ctx.options().contains(Option.SUPPRESS_EXCEPTIONS)) {
                        return;
                    }
                    throw new PathNotFoundException("Missing property in path " + evalPath);
                }
            }
            final PathRef pathRef = ctx.forUpdate() ? PathRef.create(model, property) : PathRef.NO_OP;
            if (this.isLeaf()) {
                final String idx = "[" + String.valueOf(this.upstreamArrayIndex) + "]";
                if (idx.equals("[-1]") || ctx.getRoot().getTail().prev().getPathFragment().equals(idx)) {
                    ctx.addResult(evalPath, pathRef, propertyVal);
                }
            }
            else {
                this.next().evaluate(evalPath, pathRef, propertyVal, ctx);
            }
        }
        else {
            final String evalPath2 = currentPath + "[" + Utils.join(", ", "'", properties) + "]";
            assert this.isLeaf() : "non-leaf multi props handled elsewhere";
            final Object merged = ctx.jsonProvider().createMap();
            for (final String property2 : properties) {
                Object propertyVal2;
                if (hasProperty(property2, model, ctx)) {
                    propertyVal2 = readObjectProperty(property2, model, ctx);
                    if (propertyVal2 == JsonProvider.UNDEFINED) {
                        if (!ctx.options().contains(Option.DEFAULT_PATH_LEAF_TO_NULL)) {
                            continue;
                        }
                        propertyVal2 = null;
                    }
                }
                else if (ctx.options().contains(Option.DEFAULT_PATH_LEAF_TO_NULL)) {
                    propertyVal2 = null;
                }
                else {
                    if (ctx.options().contains(Option.REQUIRE_PROPERTIES)) {
                        throw new PathNotFoundException("Missing property in path " + evalPath2);
                    }
                    continue;
                }
                ctx.jsonProvider().setProperty(merged, property2, propertyVal2);
            }
            final PathRef pathRef2 = ctx.forUpdate() ? PathRef.create(model, properties) : PathRef.NO_OP;
            ctx.addResult(evalPath2, pathRef2, merged);
        }
    }
    
    private static boolean hasProperty(final String property, final Object model, final EvaluationContextImpl ctx) {
        return ctx.jsonProvider().getPropertyKeys(model).contains(property);
    }
    
    private static Object readObjectProperty(final String property, final Object model, final EvaluationContextImpl ctx) {
        return ctx.jsonProvider().getMapValue(model, property);
    }
    
    protected void handleArrayIndex(final int index, final String currentPath, final Object model, final EvaluationContextImpl ctx) {
        final String evalPath = Utils.concat(currentPath, "[", String.valueOf(index), "]");
        final PathRef pathRef = ctx.forUpdate() ? PathRef.create(model, index) : PathRef.NO_OP;
        final int effectiveIndex = (index < 0) ? (ctx.jsonProvider().length(model) + index) : index;
        try {
            final Object evalHit = ctx.jsonProvider().getArrayIndex(model, effectiveIndex);
            if (this.isLeaf()) {
                ctx.addResult(evalPath, pathRef, evalHit);
            }
            else {
                this.next().evaluate(evalPath, pathRef, evalHit, ctx);
            }
        }
        catch (final IndexOutOfBoundsException ex) {}
    }
    
    PathToken prev() {
        return this.prev;
    }
    
    PathToken next() {
        if (this.isLeaf()) {
            throw new IllegalStateException("Current path token is a leaf");
        }
        return this.next;
    }
    
    boolean isLeaf() {
        return this.next == null;
    }
    
    boolean isRoot() {
        return this.prev == null;
    }
    
    boolean isUpstreamDefinite() {
        if (this.upstreamDefinite == null) {
            this.upstreamDefinite = (this.isRoot() || (this.prev.isTokenDefinite() && this.prev.isUpstreamDefinite()));
        }
        return this.upstreamDefinite;
    }
    
    public int getTokenCount() {
        int cnt = 1;
        for (PathToken token = this; !token.isLeaf(); token = token.next(), ++cnt) {}
        return cnt;
    }
    
    public boolean isPathDefinite() {
        if (this.definite != null) {
            return this.definite;
        }
        boolean isDefinite = this.isTokenDefinite();
        if (isDefinite && !this.isLeaf()) {
            isDefinite = this.next.isPathDefinite();
        }
        this.definite = isDefinite;
        return isDefinite;
    }
    
    @Override
    public String toString() {
        if (this.isLeaf()) {
            return this.getPathFragment();
        }
        return this.getPathFragment() + this.next().toString();
    }
    
    @Override
    public int hashCode() {
        return this.toString().hashCode();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return super.equals(obj);
    }
    
    public void invoke(final PathFunction pathFunction, final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx) {
        ctx.addResult(currentPath, parent, pathFunction.invoke(currentPath, parent, model, ctx, null));
    }
    
    public abstract void evaluate(final String p0, final PathRef p1, final Object p2, final EvaluationContextImpl p3);
    
    public abstract boolean isTokenDefinite();
    
    protected abstract String getPathFragment();
    
    public void setNext(final PathToken next) {
        this.next = next;
    }
    
    public PathToken getNext() {
        return this.next;
    }
}
