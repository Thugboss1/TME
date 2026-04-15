// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.path;

import de.keksuccino.konkrete.json.jsonpath.internal.PathRef;

public class ArraySliceToken extends ArrayPathToken
{
    private final ArraySliceOperation operation;
    
    ArraySliceToken(final ArraySliceOperation operation) {
        this.operation = operation;
    }
    
    @Override
    public void evaluate(final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx) {
        if (!this.checkArrayModel(currentPath, model, ctx)) {
            return;
        }
        switch (this.operation.operation()) {
            case SLICE_FROM: {
                this.sliceFrom(currentPath, parent, model, ctx);
                break;
            }
            case SLICE_BETWEEN: {
                this.sliceBetween(currentPath, parent, model, ctx);
                break;
            }
            case SLICE_TO: {
                this.sliceTo(currentPath, parent, model, ctx);
                break;
            }
        }
    }
    
    private void sliceFrom(final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx) {
        final int length = ctx.jsonProvider().length(model);
        int from = this.operation.from();
        if (from < 0) {
            from += length;
        }
        from = Math.max(0, from);
        if (length == 0 || from >= length) {
            return;
        }
        for (int i = from; i < length; ++i) {
            this.handleArrayIndex(i, currentPath, model, ctx);
        }
    }
    
    private void sliceBetween(final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx) {
        final int length = ctx.jsonProvider().length(model);
        final int from = this.operation.from();
        int to = this.operation.to();
        to = Math.min(length, to);
        if (from >= to || length == 0) {
            return;
        }
        for (int i = from; i < to; ++i) {
            this.handleArrayIndex(i, currentPath, model, ctx);
        }
    }
    
    private void sliceTo(final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx) {
        final int length = ctx.jsonProvider().length(model);
        if (length == 0) {
            return;
        }
        int to = this.operation.to();
        if (to < 0) {
            to += length;
        }
        to = Math.min(length, to);
        for (int i = 0; i < to; ++i) {
            this.handleArrayIndex(i, currentPath, model, ctx);
        }
    }
    
    public String getPathFragment() {
        return this.operation.toString();
    }
    
    @Override
    public boolean isTokenDefinite() {
        return false;
    }
}
