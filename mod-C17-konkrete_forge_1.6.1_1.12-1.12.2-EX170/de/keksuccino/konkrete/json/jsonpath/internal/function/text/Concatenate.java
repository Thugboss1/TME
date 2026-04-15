// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.function.text;

import java.util.Iterator;
import de.keksuccino.konkrete.json.jsonpath.internal.function.Parameter;
import java.util.List;
import de.keksuccino.konkrete.json.jsonpath.internal.EvaluationContext;
import de.keksuccino.konkrete.json.jsonpath.internal.PathRef;
import de.keksuccino.konkrete.json.jsonpath.internal.function.PathFunction;

public class Concatenate implements PathFunction
{
    @Override
    public Object invoke(final String currentPath, final PathRef parent, final Object model, final EvaluationContext ctx, final List<Parameter> parameters) {
        final StringBuilder result = new StringBuilder();
        if (ctx.configuration().jsonProvider().isArray(model)) {
            final Iterable<?> objects = ctx.configuration().jsonProvider().toIterable(model);
            for (final Object obj : objects) {
                if (obj instanceof String) {
                    result.append(obj.toString());
                }
            }
        }
        if (parameters != null) {
            for (final String value : Parameter.toList(String.class, ctx, parameters)) {
                result.append(value);
            }
        }
        return result.toString();
    }
}
