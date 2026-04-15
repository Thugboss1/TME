// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.collection.Seq;
import scala.runtime.AbstractFunction1;

public final class ParameterErrorException$ extends AbstractFunction1<Seq<CallParam<?>>, ParameterErrorException> implements Serializable
{
    public static final ParameterErrorException$ MODULE$;
    
    static {
        new ParameterErrorException$();
    }
    
    public final String toString() {
        return "ParameterErrorException";
    }
    
    public ParameterErrorException apply(final Seq<CallParam<?>> params) {
        return new ParameterErrorException(params);
    }
    
    public Option<Seq<CallParam<?>>> unapplySeq(final ParameterErrorException x$0) {
        return (Option<Seq<CallParam<?>>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.params()));
    }
    
    private Object readResolve() {
        return ParameterErrorException$.MODULE$;
    }
    
    private ParameterErrorException$() {
        MODULE$ = this;
    }
}
