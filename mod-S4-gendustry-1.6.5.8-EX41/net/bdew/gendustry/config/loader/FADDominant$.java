// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class FADDominant$ extends AbstractFunction1<Object, FADDominant> implements Serializable
{
    public static final FADDominant$ MODULE$;
    
    static {
        new FADDominant$();
    }
    
    public final String toString() {
        return "FADDominant";
    }
    
    public FADDominant apply(final boolean dominant) {
        return new FADDominant(dominant);
    }
    
    public Option<Object> unapply(final FADDominant x$0) {
        return (Option<Object>)((x$0 == null) ? None$.MODULE$ : new Some((Object)BoxesRunTime.boxToBoolean(x$0.dominant())));
    }
    
    private Object readResolve() {
        return FADDominant$.MODULE$;
    }
    
    private FADDominant$() {
        MODULE$ = this;
    }
}
