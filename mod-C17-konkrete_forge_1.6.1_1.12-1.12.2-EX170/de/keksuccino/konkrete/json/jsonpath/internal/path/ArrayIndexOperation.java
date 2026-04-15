// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.path;

import java.util.ArrayList;
import de.keksuccino.konkrete.json.jsonpath.InvalidPathException;
import de.keksuccino.konkrete.json.jsonpath.internal.Utils;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

public class ArrayIndexOperation
{
    private static final Pattern COMMA;
    private final List<Integer> indexes;
    
    private ArrayIndexOperation(final List<Integer> indexes) {
        this.indexes = Collections.unmodifiableList((List<? extends Integer>)indexes);
    }
    
    public List<Integer> indexes() {
        return this.indexes;
    }
    
    public boolean isSingleIndexOperation() {
        return this.indexes.size() == 1;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append(Utils.join(",", this.indexes));
        sb.append("]");
        return sb.toString();
    }
    
    public static ArrayIndexOperation parse(final String operation) {
        for (int i = 0; i < operation.length(); ++i) {
            final char c = operation.charAt(i);
            if (!Character.isDigit(c) && c != ',' && c != ' ' && c != '-') {
                throw new InvalidPathException("Failed to parse ArrayIndexOperation: " + operation);
            }
        }
        final String[] tokens = ArrayIndexOperation.COMMA.split(operation, -1);
        final List<Integer> tempIndexes = new ArrayList<Integer>(tokens.length);
        for (final String token : tokens) {
            tempIndexes.add(parseInteger(token));
        }
        return new ArrayIndexOperation(tempIndexes);
    }
    
    private static Integer parseInteger(final String token) {
        try {
            return Integer.parseInt(token);
        }
        catch (final Exception e) {
            throw new InvalidPathException("Failed to parse token in ArrayIndexOperation: " + token, e);
        }
    }
    
    static {
        COMMA = Pattern.compile("\\s*,\\s*");
    }
}
