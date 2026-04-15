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
import net.bdew.lib.recipes.StackRef;
import scala.runtime.AbstractFunction2;

public final class RsLiquidDNA$ extends AbstractFunction2<StackRef, Object, RsLiquidDNA> implements Serializable
{
    public static final RsLiquidDNA$ MODULE$;
    
    static {
        new RsLiquidDNA$();
    }
    
    public final String toString() {
        return "RsLiquidDNA";
    }
    
    public RsLiquidDNA apply(final StackRef st, final int mb) {
        return new RsLiquidDNA(st, mb);
    }
    
    public Option<Tuple2<StackRef, Object>> unapply(final RsLiquidDNA x$0) {
        return (Option<Tuple2<StackRef, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.st(), (Object)BoxesRunTime.boxToInteger(x$0.mb()))));
    }
    
    private Object readResolve() {
        return RsLiquidDNA$.MODULE$;
    }
    
    private RsLiquidDNA$() {
        MODULE$ = this;
    }
}
