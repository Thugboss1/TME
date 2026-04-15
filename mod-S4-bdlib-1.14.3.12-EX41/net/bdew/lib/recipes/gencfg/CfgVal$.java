// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.gencfg;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction2;

public final class CfgVal$ extends AbstractFunction2<String, ConfigEntry, CfgVal> implements Serializable
{
    public static final CfgVal$ MODULE$;
    
    static {
        new CfgVal$();
    }
    
    public final String toString() {
        return "CfgVal";
    }
    
    public CfgVal apply(final String id, final ConfigEntry value) {
        return new CfgVal(id, value);
    }
    
    public Option<Tuple2<String, ConfigEntry>> unapply(final CfgVal x$0) {
        return (Option<Tuple2<String, ConfigEntry>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.id(), (Object)x$0.value())));
    }
    
    private Object readResolve() {
        return CfgVal$.MODULE$;
    }
    
    private CfgVal$() {
        MODULE$ = this;
    }
}
