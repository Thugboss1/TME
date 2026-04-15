// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction2;

public final class CndAND$ extends AbstractFunction2<Condition, Condition, CndAND> implements Serializable
{
    public static final CndAND$ MODULE$;
    
    static {
        new CndAND$();
    }
    
    public final String toString() {
        return "CndAND";
    }
    
    public CndAND apply(final Condition c1, final Condition c2) {
        return new CndAND(c1, c2);
    }
    
    public Option<Tuple2<Condition, Condition>> unapply(final CndAND x$0) {
        return (Option<Tuple2<Condition, Condition>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.c1(), (Object)x$0.c2())));
    }
    
    private Object readResolve() {
        return CndAND$.MODULE$;
    }
    
    private CndAND$() {
        MODULE$ = this;
    }
}
