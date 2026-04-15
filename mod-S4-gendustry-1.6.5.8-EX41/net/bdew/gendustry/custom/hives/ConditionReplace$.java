// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class ConditionReplace$ extends AbstractFunction1<BlockFilter, ConditionReplace> implements Serializable
{
    public static final ConditionReplace$ MODULE$;
    
    static {
        new ConditionReplace$();
    }
    
    public final String toString() {
        return "ConditionReplace";
    }
    
    public ConditionReplace apply(final BlockFilter blocks) {
        return new ConditionReplace(blocks);
    }
    
    public Option<BlockFilter> unapply(final ConditionReplace x$0) {
        return (Option<BlockFilter>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.blocks()));
    }
    
    private Object readResolve() {
        return ConditionReplace$.MODULE$;
    }
    
    private ConditionReplace$() {
        MODULE$ = this;
    }
}
