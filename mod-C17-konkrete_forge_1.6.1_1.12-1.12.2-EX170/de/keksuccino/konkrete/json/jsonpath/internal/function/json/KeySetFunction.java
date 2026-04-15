// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.function.json;

import de.keksuccino.konkrete.json.jsonpath.internal.function.Parameter;
import java.util.List;
import de.keksuccino.konkrete.json.jsonpath.internal.EvaluationContext;
import de.keksuccino.konkrete.json.jsonpath.internal.PathRef;
import de.keksuccino.konkrete.json.jsonpath.internal.function.PathFunction;

public class KeySetFunction implements PathFunction
{
    @Override
    public Object invoke(final String currentPath, final PathRef parent, final Object model, final EvaluationContext ctx, final List<Parameter> parameters) {
        if (ctx.configuration().jsonProvider().isMap(model)) {
            return ctx.configuration().jsonProvider().getPropertyKeys(model);
        }
        return null;
    }
}
