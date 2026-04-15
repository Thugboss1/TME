// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.function.text;

import de.keksuccino.konkrete.json.jsonpath.internal.path.RootPathToken;
import de.keksuccino.konkrete.json.jsonpath.internal.Path;
import de.keksuccino.konkrete.json.jsonpath.internal.path.PathToken;
import de.keksuccino.konkrete.json.jsonpath.internal.path.WildcardPathToken;
import de.keksuccino.konkrete.json.jsonpath.internal.path.CompiledPath;
import de.keksuccino.konkrete.json.jsonpath.internal.function.Parameter;
import java.util.List;
import de.keksuccino.konkrete.json.jsonpath.internal.EvaluationContext;
import de.keksuccino.konkrete.json.jsonpath.internal.PathRef;
import de.keksuccino.konkrete.json.jsonpath.internal.function.PathFunction;

public class Length implements PathFunction
{
    public static final String TOKEN_NAME = "length";
    
    @Override
    public Object invoke(final String currentPath, final PathRef parent, final Object model, final EvaluationContext ctx, final List<Parameter> parameters) {
        if (null != parameters && parameters.size() > 0) {
            final Parameter lengthOfParameter = parameters.get(0);
            if (!lengthOfParameter.getPath().isFunctionPath()) {
                final Path path = lengthOfParameter.getPath();
                if (path instanceof CompiledPath) {
                    final RootPathToken root = ((CompiledPath)path).getRoot();
                    PathToken tail;
                    for (tail = root.getNext(); null != tail && null != tail.getNext(); tail = tail.getNext()) {}
                    if (null != tail) {
                        tail.setNext(new WildcardPathToken());
                    }
                }
            }
            final Object innerModel = parameters.get(0).getPath().evaluate(model, model, ctx.configuration()).getValue();
            if (ctx.configuration().jsonProvider().isArray(innerModel)) {
                return ctx.configuration().jsonProvider().length(innerModel);
            }
        }
        if (ctx.configuration().jsonProvider().isArray(model)) {
            return ctx.configuration().jsonProvider().length(model);
        }
        if (ctx.configuration().jsonProvider().isMap(model)) {
            return ctx.configuration().jsonProvider().length(model);
        }
        return null;
    }
}
