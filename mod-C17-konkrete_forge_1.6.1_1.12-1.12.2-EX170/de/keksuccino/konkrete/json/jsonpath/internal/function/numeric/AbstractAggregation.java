// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.function.numeric;

import java.util.Iterator;
import de.keksuccino.konkrete.json.jsonpath.JsonPathException;
import de.keksuccino.konkrete.json.jsonpath.internal.function.Parameter;
import java.util.List;
import de.keksuccino.konkrete.json.jsonpath.internal.EvaluationContext;
import de.keksuccino.konkrete.json.jsonpath.internal.PathRef;
import de.keksuccino.konkrete.json.jsonpath.internal.function.PathFunction;

public abstract class AbstractAggregation implements PathFunction
{
    protected abstract void next(final Number p0);
    
    protected abstract Number getValue();
    
    @Override
    public Object invoke(final String currentPath, final PathRef parent, final Object model, final EvaluationContext ctx, final List<Parameter> parameters) {
        int count = 0;
        if (ctx.configuration().jsonProvider().isArray(model)) {
            final Iterable<?> objects = ctx.configuration().jsonProvider().toIterable(model);
            for (final Object obj : objects) {
                if (obj instanceof Number) {
                    final Number value = (Number)obj;
                    ++count;
                    this.next(value);
                }
            }
        }
        if (parameters != null) {
            for (final Number value2 : Parameter.toList(Number.class, ctx, parameters)) {
                ++count;
                this.next(value2);
            }
        }
        if (count != 0) {
            return this.getValue();
        }
        throw new JsonPathException("Aggregation function attempted to calculate value using empty array");
    }
}
