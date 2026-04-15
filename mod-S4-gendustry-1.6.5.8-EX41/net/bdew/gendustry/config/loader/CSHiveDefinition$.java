// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction2;

public final class CSHiveDefinition$ extends AbstractFunction2<String, List<HiveDefStatement>, CSHiveDefinition> implements Serializable
{
    public static final CSHiveDefinition$ MODULE$;
    
    static {
        new CSHiveDefinition$();
    }
    
    public final String toString() {
        return "CSHiveDefinition";
    }
    
    public CSHiveDefinition apply(final String id, final List<HiveDefStatement> definition) {
        return new CSHiveDefinition(id, definition);
    }
    
    public Option<Tuple2<String, List<HiveDefStatement>>> unapply(final CSHiveDefinition x$0) {
        return (Option<Tuple2<String, List<HiveDefStatement>>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.id(), (Object)x$0.definition())));
    }
    
    private Object readResolve() {
        return CSHiveDefinition$.MODULE$;
    }
    
    private CSHiveDefinition$() {
        MODULE$ = this;
    }
}
