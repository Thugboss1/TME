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

public final class HDTemperature$ extends AbstractFunction1<List<String>, HDTemperature> implements Serializable
{
    public static final HDTemperature$ MODULE$;
    
    static {
        new HDTemperature$();
    }
    
    public final String toString() {
        return "HDTemperature";
    }
    
    public HDTemperature apply(final List<String> temperatures) {
        return new HDTemperature(temperatures);
    }
    
    public Option<List<String>> unapply(final HDTemperature x$0) {
        return (Option<List<String>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.temperatures()));
    }
    
    private Object readResolve() {
        return HDTemperature$.MODULE$;
    }
    
    private HDTemperature$() {
        MODULE$ = this;
    }
}
