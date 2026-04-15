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

public final class RsMutagen$ extends AbstractFunction2<StackRef, Object, RsMutagen> implements Serializable
{
    public static final RsMutagen$ MODULE$;
    
    static {
        new RsMutagen$();
    }
    
    public final String toString() {
        return "RsMutagen";
    }
    
    public RsMutagen apply(final StackRef st, final int mb) {
        return new RsMutagen(st, mb);
    }
    
    public Option<Tuple2<StackRef, Object>> unapply(final RsMutagen x$0) {
        return (Option<Tuple2<StackRef, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.st(), (Object)BoxesRunTime.boxToInteger(x$0.mb()))));
    }
    
    private Object readResolve() {
        return RsMutagen$.MODULE$;
    }
    
    private RsMutagen$() {
        MODULE$ = this;
    }
}
