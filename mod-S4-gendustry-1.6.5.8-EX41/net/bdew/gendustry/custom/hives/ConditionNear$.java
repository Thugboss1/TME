// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class ConditionNear$ extends AbstractFunction1<BlockFilter, ConditionNear> implements Serializable
{
    public static final ConditionNear$ MODULE$;
    
    static {
        new ConditionNear$();
    }
    
    public final String toString() {
        return "ConditionNear";
    }
    
    public ConditionNear apply(final BlockFilter blocks) {
        return new ConditionNear(blocks);
    }
    
    public Option<BlockFilter> unapply(final ConditionNear x$0) {
        return (Option<BlockFilter>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.blocks()));
    }
    
    private Object readResolve() {
        return ConditionNear$.MODULE$;
    }
    
    private ConditionNear$() {
        MODULE$ = this;
    }
}
