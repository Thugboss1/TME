// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class ConditionAbove$ extends AbstractFunction1<BlockFilter, ConditionAbove> implements Serializable
{
    public static final ConditionAbove$ MODULE$;
    
    static {
        new ConditionAbove$();
    }
    
    public final String toString() {
        return "ConditionAbove";
    }
    
    public ConditionAbove apply(final BlockFilter blocks) {
        return new ConditionAbove(blocks);
    }
    
    public Option<BlockFilter> unapply(final ConditionAbove x$0) {
        return (Option<BlockFilter>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.blocks()));
    }
    
    private Object readResolve() {
        return ConditionAbove$.MODULE$;
    }
    
    private ConditionAbove$() {
        MODULE$ = this;
    }
}
