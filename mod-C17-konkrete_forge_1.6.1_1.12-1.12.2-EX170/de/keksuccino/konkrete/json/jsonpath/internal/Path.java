// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal;

import de.keksuccino.konkrete.json.jsonpath.Configuration;

public interface Path
{
    EvaluationContext evaluate(final Object p0, final Object p1, final Configuration p2);
    
    EvaluationContext evaluate(final Object p0, final Object p1, final Configuration p2, final boolean p3);
    
    boolean isDefinite();
    
    boolean isFunctionPath();
    
    boolean isRootPath();
}
