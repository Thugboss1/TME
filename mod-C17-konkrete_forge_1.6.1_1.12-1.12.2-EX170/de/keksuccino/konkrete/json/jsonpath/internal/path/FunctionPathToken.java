// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.path;

import java.util.Iterator;
import de.keksuccino.konkrete.json.jsonpath.internal.function.latebinding.JsonLateBindingValue;
import de.keksuccino.konkrete.json.jsonpath.internal.function.latebinding.ILateBindingValue;
import de.keksuccino.konkrete.json.jsonpath.internal.function.latebinding.PathLateBindingValue;
import de.keksuccino.konkrete.json.jsonpath.internal.Path;
import de.keksuccino.konkrete.json.jsonpath.internal.function.PathFunction;
import de.keksuccino.konkrete.json.jsonpath.internal.EvaluationContext;
import de.keksuccino.konkrete.json.jsonpath.internal.function.PathFunctionFactory;
import de.keksuccino.konkrete.json.jsonpath.internal.PathRef;
import de.keksuccino.konkrete.json.jsonpath.internal.function.Parameter;
import java.util.List;

public class FunctionPathToken extends PathToken
{
    private final String functionName;
    private final String pathFragment;
    private List<Parameter> functionParams;
    
    public FunctionPathToken(final String pathFragment, final List<Parameter> parameters) {
        this.pathFragment = pathFragment + ((parameters != null && parameters.size() > 0) ? "(...)" : "()");
        if (null != pathFragment) {
            this.functionName = pathFragment;
            this.functionParams = parameters;
        }
        else {
            this.functionName = null;
            this.functionParams = null;
        }
    }
    
    @Override
    public void evaluate(final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx) {
        final PathFunction pathFunction = PathFunctionFactory.newFunction(this.functionName);
        this.evaluateParameters(currentPath, parent, model, ctx);
        final Object result = pathFunction.invoke(currentPath, parent, model, ctx, this.functionParams);
        ctx.addResult(currentPath + "." + this.functionName, parent, result);
        this.cleanWildcardPathToken();
        if (!this.isLeaf()) {
            this.next().evaluate(currentPath, parent, result, ctx);
        }
    }
    
    private void cleanWildcardPathToken() {
        if (null != this.functionParams && this.functionParams.size() > 0) {
            final Path path = this.functionParams.get(0).getPath();
            if (null != path && !path.isFunctionPath() && path instanceof CompiledPath) {
                final RootPathToken root = ((CompiledPath)path).getRoot();
                for (PathToken tail = root.getNext(); null != tail && null != tail.getNext(); tail = tail.getNext()) {
                    if (tail.getNext() instanceof WildcardPathToken) {
                        tail.setNext(tail.getNext().getNext());
                        break;
                    }
                }
            }
        }
    }
    
    private void evaluateParameters(final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx) {
        if (null != this.functionParams) {
            for (final Parameter param : this.functionParams) {
                switch (param.getType()) {
                    case PATH: {
                        final PathLateBindingValue pathLateBindingValue = new PathLateBindingValue(param.getPath(), ctx.rootDocument(), ctx.configuration());
                        if (!param.hasEvaluated() || !pathLateBindingValue.equals(param.getILateBingValue())) {
                            param.setLateBinding(pathLateBindingValue);
                            param.setEvaluated(true);
                            continue;
                        }
                        continue;
                    }
                    case JSON: {
                        if (!param.hasEvaluated()) {
                            param.setLateBinding(new JsonLateBindingValue(ctx.configuration().jsonProvider(), param));
                            param.setEvaluated(true);
                            continue;
                        }
                        continue;
                    }
                }
            }
        }
    }
    
    @Override
    public boolean isTokenDefinite() {
        return true;
    }
    
    public String getPathFragment() {
        return "." + this.pathFragment;
    }
    
    public void setParameters(final List<Parameter> parameters) {
        this.functionParams = parameters;
    }
    
    public List<Parameter> getParameters() {
        return this.functionParams;
    }
    
    public String getFunctionName() {
        return this.functionName;
    }
}
