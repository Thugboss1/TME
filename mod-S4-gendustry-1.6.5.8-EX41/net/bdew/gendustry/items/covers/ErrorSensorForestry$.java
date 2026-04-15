// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.items.covers;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import forestry.api.core.IErrorState;
import scala.runtime.AbstractFunction1;

public final class ErrorSensorForestry$ extends AbstractFunction1<IErrorState, ErrorSensorForestry> implements Serializable
{
    public static final ErrorSensorForestry$ MODULE$;
    
    static {
        new ErrorSensorForestry$();
    }
    
    public final String toString() {
        return "ErrorSensorForestry";
    }
    
    public ErrorSensorForestry apply(final IErrorState state) {
        return new ErrorSensorForestry(state);
    }
    
    public Option<IErrorState> unapply(final ErrorSensorForestry x$0) {
        return (Option<IErrorState>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.state()));
    }
    
    private Object readResolve() {
        return ErrorSensorForestry$.MODULE$;
    }
    
    private ErrorSensorForestry$() {
        MODULE$ = this;
    }
}
