// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.path;

import java.util.Iterator;
import de.keksuccino.konkrete.json.jsonpath.PathNotFoundException;
import de.keksuccino.konkrete.json.jsonpath.Option;
import java.util.Collections;
import de.keksuccino.konkrete.json.jsonpath.internal.PathRef;

public class WildcardPathToken extends PathToken
{
    @Override
    public void evaluate(final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx) {
        if (ctx.jsonProvider().isMap(model)) {
            for (final String property : ctx.jsonProvider().getPropertyKeys(model)) {
                this.handleObjectProperty(currentPath, model, ctx, Collections.singletonList(property));
            }
        }
        else if (ctx.jsonProvider().isArray(model)) {
            for (int idx = 0; idx < ctx.jsonProvider().length(model); ++idx) {
                try {
                    this.handleArrayIndex(idx, currentPath, model, ctx);
                }
                catch (final PathNotFoundException p) {
                    if (ctx.options().contains(Option.REQUIRE_PROPERTIES)) {
                        throw p;
                    }
                }
            }
        }
    }
    
    @Override
    public boolean isTokenDefinite() {
        return false;
    }
    
    public String getPathFragment() {
        return "[*]";
    }
}
