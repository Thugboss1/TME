// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.filter;

import de.keksuccino.konkrete.json.jsonpath.Predicate;

public interface Evaluator
{
    boolean evaluate(final ValueNode p0, final ValueNode p1, final Predicate.PredicateContext p2);
}
