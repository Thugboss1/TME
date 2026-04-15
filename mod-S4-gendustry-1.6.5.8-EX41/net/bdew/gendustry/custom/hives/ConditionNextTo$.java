// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class ConditionNextTo$ extends AbstractFunction1<BlockFilter, ConditionNextTo> implements Serializable
{
    public static final ConditionNextTo$ MODULE$;
    
    static {
        new ConditionNextTo$();
    }
    
    public final String toString() {
        return "ConditionNextTo";
    }
    
    public ConditionNextTo apply(final BlockFilter blocks) {
        return new ConditionNextTo(blocks);
    }
    
    public Option<BlockFilter> unapply(final ConditionNextTo x$0) {
        return (Option<BlockFilter>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.blocks()));
    }
    
    private Object readResolve() {
        return ConditionNextTo$.MODULE$;
    }
    
    private ConditionNextTo$() {
        MODULE$ = this;
    }
}
