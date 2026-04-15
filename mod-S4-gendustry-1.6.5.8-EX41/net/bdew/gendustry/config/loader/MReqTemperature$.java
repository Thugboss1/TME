// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class MReqTemperature$ extends AbstractFunction1<String, MReqTemperature> implements Serializable
{
    public static final MReqTemperature$ MODULE$;
    
    static {
        new MReqTemperature$();
    }
    
    public final String toString() {
        return "MReqTemperature";
    }
    
    public MReqTemperature apply(final String temperature) {
        return new MReqTemperature(temperature);
    }
    
    public Option<String> unapply(final MReqTemperature x$0) {
        return (Option<String>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.temperature()));
    }
    
    private Object readResolve() {
        return MReqTemperature$.MODULE$;
    }
    
    private MReqTemperature$() {
        MODULE$ = this;
    }
}
