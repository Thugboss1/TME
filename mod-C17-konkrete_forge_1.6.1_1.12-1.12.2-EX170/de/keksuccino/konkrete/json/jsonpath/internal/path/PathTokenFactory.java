// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.path;

import de.keksuccino.konkrete.json.jsonpath.internal.function.Parameter;
import de.keksuccino.konkrete.json.jsonpath.Predicate;
import java.util.Collection;
import java.util.List;
import java.util.Collections;

public class PathTokenFactory
{
    public static RootPathToken createRootPathToken(final char token) {
        return new RootPathToken(token);
    }
    
    public static PathToken createSinglePropertyPathToken(final String property, final char stringDelimiter) {
        return new PropertyPathToken(Collections.singletonList(property), stringDelimiter);
    }
    
    public static PathToken createPropertyPathToken(final List<String> properties, final char stringDelimiter) {
        return new PropertyPathToken(properties, stringDelimiter);
    }
    
    public static PathToken createSliceArrayPathToken(final ArraySliceOperation arraySliceOperation) {
        return new ArraySliceToken(arraySliceOperation);
    }
    
    public static PathToken createIndexArrayPathToken(final ArrayIndexOperation arrayIndexOperation) {
        return new ArrayIndexToken(arrayIndexOperation);
    }
    
    public static PathToken createWildCardPathToken() {
        return new WildcardPathToken();
    }
    
    public static PathToken crateScanToken() {
        return new ScanPathToken();
    }
    
    public static PathToken createPredicatePathToken(final Collection<Predicate> predicates) {
        return new PredicatePathToken(predicates);
    }
    
    public static PathToken createPredicatePathToken(final Predicate predicate) {
        return new PredicatePathToken(predicate);
    }
    
    public static PathToken createFunctionPathToken(final String function, final List<Parameter> parameters) {
        return new FunctionPathToken(function, parameters);
    }
}
