// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction2;

public final class FluidSpec$ extends AbstractFunction2<String, Object, FluidSpec> implements Serializable
{
    public static final FluidSpec$ MODULE$;
    
    static {
        new FluidSpec$();
    }
    
    public final String toString() {
        return "FluidSpec";
    }
    
    public FluidSpec apply(final String id, final int amount) {
        return new FluidSpec(id, amount);
    }
    
    public Option<Tuple2<String, Object>> unapply(final FluidSpec x$0) {
        return (Option<Tuple2<String, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.id(), (Object)BoxesRunTime.boxToInteger(x$0.amount()))));
    }
    
    private Object readResolve() {
        return FluidSpec$.MODULE$;
    }
    
    private FluidSpec$() {
        MODULE$ = this;
    }
}
