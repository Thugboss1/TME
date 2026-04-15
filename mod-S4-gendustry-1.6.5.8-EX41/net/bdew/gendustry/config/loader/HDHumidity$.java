// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction1;

public final class HDHumidity$ extends AbstractFunction1<List<String>, HDHumidity> implements Serializable
{
    public static final HDHumidity$ MODULE$;
    
    static {
        new HDHumidity$();
    }
    
    public final String toString() {
        return "HDHumidity";
    }
    
    public HDHumidity apply(final List<String> humidityLevels) {
        return new HDHumidity(humidityLevels);
    }
    
    public Option<List<String>> unapply(final HDHumidity x$0) {
        return (Option<List<String>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.humidityLevels()));
    }
    
    private Object readResolve() {
        return HDHumidity$.MODULE$;
    }
    
    private HDHumidity$() {
        MODULE$ = this;
    }
}
