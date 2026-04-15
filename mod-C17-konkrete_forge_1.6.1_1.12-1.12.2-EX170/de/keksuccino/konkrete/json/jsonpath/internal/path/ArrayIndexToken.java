// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.path;

import java.util.Iterator;
import de.keksuccino.konkrete.json.jsonpath.internal.PathRef;

public class ArrayIndexToken extends ArrayPathToken
{
    private final ArrayIndexOperation arrayIndexOperation;
    
    ArrayIndexToken(final ArrayIndexOperation arrayIndexOperation) {
        this.arrayIndexOperation = arrayIndexOperation;
    }
    
    @Override
    public void evaluate(final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx) {
        if (!this.checkArrayModel(currentPath, model, ctx)) {
            return;
        }
        if (this.arrayIndexOperation.isSingleIndexOperation()) {
            this.handleArrayIndex(this.arrayIndexOperation.indexes().get(0), currentPath, model, ctx);
        }
        else {
            for (final Integer index : this.arrayIndexOperation.indexes()) {
                this.handleArrayIndex(index, currentPath, model, ctx);
            }
        }
    }
    
    public String getPathFragment() {
        return this.arrayIndexOperation.toString();
    }
    
    @Override
    public boolean isTokenDefinite() {
        return this.arrayIndexOperation.isSingleIndexOperation();
    }
}
