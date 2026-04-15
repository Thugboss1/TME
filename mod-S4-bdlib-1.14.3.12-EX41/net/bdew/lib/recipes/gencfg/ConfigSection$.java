// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.gencfg;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class ConfigSection$ extends AbstractFunction1<String, ConfigSection> implements Serializable
{
    public static final ConfigSection$ MODULE$;
    
    static {
        new ConfigSection$();
    }
    
    public final String toString() {
        return "ConfigSection";
    }
    
    public ConfigSection apply(final String pfx) {
        return new ConfigSection(pfx);
    }
    
    public Option<String> unapply(final ConfigSection x$0) {
        return (Option<String>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.pfx()));
    }
    
    public String $lessinit$greater$default$1() {
        return "";
    }
    
    public String apply$default$1() {
        return "";
    }
    
    private Object readResolve() {
        return ConfigSection$.MODULE$;
    }
    
    private ConfigSection$() {
        MODULE$ = this;
    }
}
