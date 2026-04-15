// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class CndNOT$ extends AbstractFunction1<Condition, CndNOT> implements Serializable
{
    public static final CndNOT$ MODULE$;
    
    static {
        new CndNOT$();
    }
    
    public final String toString() {
        return "CndNOT";
    }
    
    public CndNOT apply(final Condition cnd) {
        return new CndNOT(cnd);
    }
    
    public Option<Condition> unapply(final CndNOT x$0) {
        return (Option<Condition>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.cnd()));
    }
    
    private Object readResolve() {
        return CndNOT$.MODULE$;
    }
    
    private CndNOT$() {
        MODULE$ = this;
    }
}
