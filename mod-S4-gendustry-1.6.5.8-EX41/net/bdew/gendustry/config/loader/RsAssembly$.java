// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple5;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.recipes.StackRef;
import scala.Tuple2;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction5;

public final class RsAssembly$ extends AbstractFunction5<List<Tuple2<Object, Object>>, String, Object, StackRef, Object, RsAssembly> implements Serializable
{
    public static final RsAssembly$ MODULE$;
    
    static {
        new RsAssembly$();
    }
    
    public final String toString() {
        return "RsAssembly";
    }
    
    public RsAssembly apply(final List<Tuple2<Object, Object>> rec, final String id, final int power, final StackRef result, final int cnt) {
        return new RsAssembly(rec, id, power, result, cnt);
    }
    
    public Option<Tuple5<List<Tuple2<Object, Object>>, String, Object, StackRef, Object>> unapply(final RsAssembly x$0) {
        return (Option<Tuple5<List<Tuple2<Object, Object>>, String, Object, StackRef, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple5((Object)x$0.rec(), (Object)x$0.id(), (Object)BoxesRunTime.boxToInteger(x$0.power()), (Object)x$0.result(), (Object)BoxesRunTime.boxToInteger(x$0.cnt()))));
    }
    
    private Object readResolve() {
        return RsAssembly$.MODULE$;
    }
    
    private RsAssembly$() {
        MODULE$ = this;
    }
}
