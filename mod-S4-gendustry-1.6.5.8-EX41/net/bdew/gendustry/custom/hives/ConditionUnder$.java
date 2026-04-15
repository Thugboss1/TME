// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class ConditionUnder$ extends AbstractFunction1<BlockFilter, ConditionUnder> implements Serializable
{
    public static final ConditionUnder$ MODULE$;
    
    static {
        new ConditionUnder$();
    }
    
    public final String toString() {
        return "ConditionUnder";
    }
    
    public ConditionUnder apply(final BlockFilter blocks) {
        return new ConditionUnder(blocks);
    }
    
    public Option<BlockFilter> unapply(final ConditionUnder x$0) {
        return (Option<BlockFilter>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.blocks()));
    }
    
    private Object readResolve() {
        return ConditionUnder$.MODULE$;
    }
    
    private ConditionUnder$() {
        MODULE$ = this;
    }
}
