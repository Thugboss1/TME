// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class MReqHumidity$ extends AbstractFunction1<String, MReqHumidity> implements Serializable
{
    public static final MReqHumidity$ MODULE$;
    
    static {
        new MReqHumidity$();
    }
    
    public final String toString() {
        return "MReqHumidity";
    }
    
    public MReqHumidity apply(final String humidity) {
        return new MReqHumidity(humidity);
    }
    
    public Option<String> unapply(final MReqHumidity x$0) {
        return (Option<String>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.humidity()));
    }
    
    private Object readResolve() {
        return MReqHumidity$.MODULE$;
    }
    
    private MReqHumidity$() {
        MODULE$ = this;
    }
}
