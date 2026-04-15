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

public final class CndOR$ extends AbstractFunction2<Condition, Condition, CndOR> implements Serializable
{
    public static final CndOR$ MODULE$;
    
    static {
        new CndOR$();
    }
    
    public final String toString() {
        return "CndOR";
    }
    
    public CndOR apply(final Condition c1, final Condition c2) {
        return new CndOR(c1, c2);
    }
    
    public Option<Tuple2<Condition, Condition>> unapply(final CndOR x$0) {
        return (Option<Tuple2<Condition, Condition>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.c1(), (Object)x$0.c2())));
    }
    
    private Object readResolve() {
        return CndOR$.MODULE$;
    }
    
    private CndOR$() {
        MODULE$ = this;
    }
}
