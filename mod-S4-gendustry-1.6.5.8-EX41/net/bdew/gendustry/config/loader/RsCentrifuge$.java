// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple4;
import scala.Option;
import scala.Serializable;
import scala.Tuple2;
import scala.collection.immutable.List;
import net.bdew.lib.recipes.StackRef;
import scala.runtime.AbstractFunction4;

public final class RsCentrifuge$ extends AbstractFunction4<StackRef, List<Tuple2<Object, StackRef>>, Object, RecipeMode, RsCentrifuge> implements Serializable
{
    public static final RsCentrifuge$ MODULE$;
    
    static {
        new RsCentrifuge$();
    }
    
    public final String toString() {
        return "RsCentrifuge";
    }
    
    public RsCentrifuge apply(final StackRef st, final List<Tuple2<Object, StackRef>> out, final int time, final RecipeMode mode) {
        return new RsCentrifuge(st, out, time, mode);
    }
    
    public Option<Tuple4<StackRef, List<Tuple2<Object, StackRef>>, Object, RecipeMode>> unapply(final RsCentrifuge x$0) {
        return (Option<Tuple4<StackRef, List<Tuple2<Object, StackRef>>, Object, RecipeMode>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple4((Object)x$0.st(), (Object)x$0.out(), (Object)BoxesRunTime.boxToInteger(x$0.time()), (Object)x$0.mode())));
    }
    
    private Object readResolve() {
        return RsCentrifuge$.MODULE$;
    }
    
    private RsCentrifuge$() {
        MODULE$ = this;
    }
}
