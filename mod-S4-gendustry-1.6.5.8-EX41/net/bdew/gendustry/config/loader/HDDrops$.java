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

public final class HDDrops$ extends AbstractFunction1<List<HiveDropEntry>, HDDrops> implements Serializable
{
    public static final HDDrops$ MODULE$;
    
    static {
        new HDDrops$();
    }
    
    public final String toString() {
        return "HDDrops";
    }
    
    public HDDrops apply(final List<HiveDropEntry> drops) {
        return new HDDrops(drops);
    }
    
    public Option<List<HiveDropEntry>> unapply(final HDDrops x$0) {
        return (Option<List<HiveDropEntry>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.drops()));
    }
    
    private Object readResolve() {
        return HDDrops$.MODULE$;
    }
    
    private HDDrops$() {
        MODULE$ = this;
    }
}
