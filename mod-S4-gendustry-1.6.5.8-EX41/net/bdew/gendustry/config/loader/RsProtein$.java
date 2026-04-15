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

public final class RsProtein$ extends AbstractFunction2<StackRef, Object, RsProtein> implements Serializable
{
    public static final RsProtein$ MODULE$;
    
    static {
        new RsProtein$();
    }
    
    public final String toString() {
        return "RsProtein";
    }
    
    public RsProtein apply(final StackRef st, final int mb) {
        return new RsProtein(st, mb);
    }
    
    public Option<Tuple2<StackRef, Object>> unapply(final RsProtein x$0) {
        return (Option<Tuple2<StackRef, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.st(), (Object)BoxesRunTime.boxToInteger(x$0.mb()))));
    }
    
    private Object readResolve() {
        return RsProtein$.MODULE$;
    }
    
    private RsProtein$() {
        MODULE$ = this;
    }
}
