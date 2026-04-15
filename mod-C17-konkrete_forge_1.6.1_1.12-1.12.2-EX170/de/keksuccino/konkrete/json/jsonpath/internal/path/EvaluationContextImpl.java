// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.path;

import de.keksuccino.konkrete.json.jsonpath.PathNotFoundException;
import java.util.Collections;
import java.util.Collection;
import java.util.Set;
import de.keksuccino.konkrete.json.jsonpath.spi.json.JsonProvider;
import java.util.Iterator;
import de.keksuccino.konkrete.json.jsonpath.EvaluationListener;
import de.keksuccino.konkrete.json.jsonpath.Option;
import java.util.ArrayList;
import de.keksuccino.konkrete.json.jsonpath.internal.Utils;
import java.util.HashMap;
import de.keksuccino.konkrete.json.jsonpath.internal.PathRef;
import java.util.List;
import de.keksuccino.konkrete.json.jsonpath.internal.Path;
import de.keksuccino.konkrete.json.jsonpath.Configuration;
import de.keksuccino.konkrete.json.jsonpath.internal.EvaluationAbortException;
import de.keksuccino.konkrete.json.jsonpath.internal.EvaluationContext;

public class EvaluationContextImpl implements EvaluationContext
{
    private static final EvaluationAbortException ABORT_EVALUATION;
    private final Configuration configuration;
    private final Object valueResult;
    private final Object pathResult;
    private final Path path;
    private final Object rootDocument;
    private final List<PathRef> updateOperations;
    private final HashMap<Path, Object> documentEvalCache;
    private final boolean forUpdate;
    private final boolean suppressExceptions;
    private int resultIndex;
    
    public RootPathToken getRoot() {
        return ((CompiledPath)this.path).getRoot();
    }
    
    public EvaluationContextImpl(final Path path, final Object rootDocument, final Configuration configuration, final boolean forUpdate) {
        this.documentEvalCache = new HashMap<Path, Object>();
        this.resultIndex = 0;
        Utils.notNull(path, "path can not be null");
        Utils.notNull(rootDocument, "root can not be null");
        Utils.notNull(configuration, "configuration can not be null");
        this.forUpdate = forUpdate;
        this.path = path;
        this.rootDocument = rootDocument;
        this.configuration = configuration;
        this.valueResult = configuration.jsonProvider().createArray();
        this.pathResult = configuration.jsonProvider().createArray();
        this.updateOperations = new ArrayList<PathRef>();
        this.suppressExceptions = configuration.containsOption(Option.SUPPRESS_EXCEPTIONS);
    }
    
    public HashMap<Path, Object> documentEvalCache() {
        return this.documentEvalCache;
    }
    
    public boolean forUpdate() {
        return this.forUpdate;
    }
    
    public void addResult(final String path, final PathRef operation, final Object model) {
        if (this.forUpdate) {
            this.updateOperations.add(operation);
        }
        this.configuration.jsonProvider().setArrayIndex(this.valueResult, this.resultIndex, model);
        this.configuration.jsonProvider().setArrayIndex(this.pathResult, this.resultIndex, path);
        ++this.resultIndex;
        if (!this.configuration().getEvaluationListeners().isEmpty()) {
            final int idx = this.resultIndex - 1;
            for (final EvaluationListener listener : this.configuration().getEvaluationListeners()) {
                final EvaluationListener.EvaluationContinuation continuation = listener.resultFound(new FoundResultImpl(idx, path, model));
                if (EvaluationListener.EvaluationContinuation.ABORT == continuation) {
                    throw EvaluationContextImpl.ABORT_EVALUATION;
                }
            }
        }
    }
    
    public JsonProvider jsonProvider() {
        return this.configuration.jsonProvider();
    }
    
    public Set<Option> options() {
        return this.configuration.getOptions();
    }
    
    @Override
    public Configuration configuration() {
        return this.configuration;
    }
    
    @Override
    public Object rootDocument() {
        return this.rootDocument;
    }
    
    @Override
    public Collection<PathRef> updateOperations() {
        Collections.sort(this.updateOperations);
        return Collections.unmodifiableCollection((Collection<? extends PathRef>)this.updateOperations);
    }
    
    @Override
    public <T> T getValue() {
        return this.getValue(true);
    }
    
    @Override
    public <T> T getValue(final boolean unwrap) {
        if (!this.path.isDefinite()) {
            return (T)this.valueResult;
        }
        if (this.resultIndex != 0) {
            final int len = this.jsonProvider().length(this.valueResult);
            Object value = (len > 0) ? this.jsonProvider().getArrayIndex(this.valueResult, len - 1) : null;
            if (value != null && unwrap) {
                value = this.jsonProvider().unwrap(value);
            }
            return (T)value;
        }
        if (this.suppressExceptions) {
            return null;
        }
        throw new PathNotFoundException("No results for path: " + this.path.toString());
    }
    
    @Override
    public <T> T getPath() {
        if (this.resultIndex != 0) {
            return (T)this.pathResult;
        }
        if (this.suppressExceptions) {
            return null;
        }
        throw new PathNotFoundException("No results for path: " + this.path.toString());
    }
    
    @Override
    public List<String> getPathList() {
        final List<String> res = new ArrayList<String>();
        if (this.resultIndex > 0) {
            final Iterable<?> objects = this.configuration.jsonProvider().toIterable(this.pathResult);
            for (final Object o : objects) {
                res.add((String)o);
            }
        }
        return res;
    }
    
    static {
        ABORT_EVALUATION = new EvaluationAbortException();
    }
    
    private static class FoundResultImpl implements EvaluationListener.FoundResult
    {
        private final int index;
        private final String path;
        private final Object result;
        
        private FoundResultImpl(final int index, final String path, final Object result) {
            this.index = index;
            this.path = path;
            this.result = result;
        }
        
        @Override
        public int index() {
            return this.index;
        }
        
        @Override
        public String path() {
            return this.path;
        }
        
        @Override
        public Object result() {
            return this.result;
        }
    }
}
