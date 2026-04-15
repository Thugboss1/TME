// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.function;

import java.util.List;
import de.keksuccino.konkrete.json.jsonpath.internal.EvaluationContext;
import de.keksuccino.konkrete.json.jsonpath.internal.PathRef;

public interface PathFunction
{
    Object invoke(final String p0, final PathRef p1, final Object p2, final EvaluationContext p3, final List<Parameter> p4);
}
