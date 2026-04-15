// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.gencfg;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction2;

public final class CsCfgSection$ extends AbstractFunction2<String, List<CfgEntry>, CsCfgSection> implements Serializable
{
    public static final CsCfgSection$ MODULE$;
    
    static {
        new CsCfgSection$();
    }
    
    public final String toString() {
        return "CsCfgSection";
    }
    
    public CsCfgSection apply(final String id, final List<CfgEntry> vals) {
        return new CsCfgSection(id, vals);
    }
    
    public Option<Tuple2<String, List<CfgEntry>>> unapply(final CsCfgSection x$0) {
        return (Option<Tuple2<String, List<CfgEntry>>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.id(), (Object)x$0.vals())));
    }
    
    private Object readResolve() {
        return CsCfgSection$.MODULE$;
    }
    
    private CsCfgSection$() {
        MODULE$ = this;
    }
}
