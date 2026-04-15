// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.path;

import de.keksuccino.konkrete.json.jsonpath.InvalidPathException;

public class ArraySliceOperation
{
    private final Integer from;
    private final Integer to;
    private final Operation operation;
    
    private ArraySliceOperation(final Integer from, final Integer to, final Operation operation) {
        this.from = from;
        this.to = to;
        this.operation = operation;
    }
    
    public Integer from() {
        return this.from;
    }
    
    public Integer to() {
        return this.to;
    }
    
    public Operation operation() {
        return this.operation;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append((this.from == null) ? "" : this.from.toString());
        sb.append(":");
        sb.append((this.to == null) ? "" : this.to.toString());
        sb.append("]");
        return sb.toString();
    }
    
    public static ArraySliceOperation parse(final String operation) {
        for (int i = 0; i < operation.length(); ++i) {
            final char c = operation.charAt(i);
            if (!Character.isDigit(c) && c != '-' && c != ':') {
                throw new InvalidPathException("Failed to parse SliceOperation: " + operation);
            }
        }
        final String[] tokens = operation.split(":");
        final Integer tempFrom = tryRead(tokens, 0);
        final Integer tempTo = tryRead(tokens, 1);
        Operation tempOperation;
        if (tempFrom != null && tempTo == null) {
            tempOperation = Operation.SLICE_FROM;
        }
        else if (tempFrom != null) {
            tempOperation = Operation.SLICE_BETWEEN;
        }
        else {
            if (tempTo == null) {
                throw new InvalidPathException("Failed to parse SliceOperation: " + operation);
            }
            tempOperation = Operation.SLICE_TO;
        }
        return new ArraySliceOperation(tempFrom, tempTo, tempOperation);
    }
    
    private static Integer tryRead(final String[] tokens, final int idx) {
        if (tokens.length <= idx) {
            return null;
        }
        if (tokens[idx].equals("")) {
            return null;
        }
        return Integer.parseInt(tokens[idx]);
    }
    
    public enum Operation
    {
        SLICE_FROM, 
        SLICE_TO, 
        SLICE_BETWEEN;
    }
}
