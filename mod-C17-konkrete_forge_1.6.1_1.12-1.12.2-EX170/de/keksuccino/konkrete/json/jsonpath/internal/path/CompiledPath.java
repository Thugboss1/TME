// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.path;

import de.keksuccino.konkrete.json.jsonpath.internal.EvaluationAbortException;
import de.keksuccino.konkrete.json.jsonpath.internal.PathRef;
import de.keksuccino.konkrete.json.jsonpath.internal.EvaluationContext;
import de.keksuccino.konkrete.json.jsonpath.Configuration;
import java.util.Arrays;
import de.keksuccino.konkrete.json.jsonpath.internal.function.ParamType;
import de.keksuccino.konkrete.json.jsonpath.internal.function.Parameter;
import de.keksuccino.konkrete.json.jsonpath.internal.Path;

public class CompiledPath implements Path
{
    private final RootPathToken root;
    private final boolean isRootPath;
    
    public CompiledPath(final RootPathToken root, final boolean isRootPath) {
        this.root = this.invertScannerFunctionRelationship(root);
        this.isRootPath = isRootPath;
    }
    
    @Override
    public boolean isRootPath() {
        return this.isRootPath;
    }
    
    private RootPathToken invertScannerFunctionRelationship(final RootPathToken path) {
        if (path.isFunctionPath() && path.next() instanceof ScanPathToken) {
            PathToken token = path;
            PathToken prior = null;
            while (null != (token = token.next()) && !(token instanceof FunctionPathToken)) {
                prior = token;
            }
            if (token instanceof FunctionPathToken) {
                prior.setNext(null);
                path.setTail(prior);
                final Parameter parameter = new Parameter();
                parameter.setPath(new CompiledPath(path, true));
                parameter.setType(ParamType.PATH);
                ((FunctionPathToken)token).setParameters(Arrays.asList(parameter));
                final RootPathToken functionRoot = new RootPathToken('$');
                functionRoot.setTail(token);
                functionRoot.setNext(token);
                return functionRoot;
            }
        }
        return path;
    }
    
    @Override
    public EvaluationContext evaluate(final Object document, final Object rootDocument, final Configuration configuration, final boolean forUpdate) {
        final EvaluationContextImpl ctx = new EvaluationContextImpl(this, rootDocument, configuration, forUpdate);
        try {
            final PathRef op = ctx.forUpdate() ? PathRef.createRoot(rootDocument) : PathRef.NO_OP;
            this.root.evaluate("", op, document, ctx);
        }
        catch (final EvaluationAbortException ex) {}
        return ctx;
    }
    
    @Override
    public EvaluationContext evaluate(final Object document, final Object rootDocument, final Configuration configuration) {
        return this.evaluate(document, rootDocument, configuration, false);
    }
    
    @Override
    public boolean isDefinite() {
        return this.root.isPathDefinite();
    }
    
    @Override
    public boolean isFunctionPath() {
        return this.root.isFunctionPath();
    }
    
    @Override
    public String toString() {
        return this.root.toString();
    }
    
    public RootPathToken getRoot() {
        return this.root;
    }
}
