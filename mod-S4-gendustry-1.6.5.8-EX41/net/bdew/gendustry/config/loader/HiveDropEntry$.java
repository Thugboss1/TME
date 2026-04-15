// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple4;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.recipes.StackRef;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction4;

public final class HiveDropEntry$ extends AbstractFunction4<Object, String, Object, List<StackRef>, HiveDropEntry> implements Serializable
{
    public static final HiveDropEntry$ MODULE$;
    
    static {
        new HiveDropEntry$();
    }
    
    public final String toString() {
        return "HiveDropEntry";
    }
    
    public HiveDropEntry apply(final int chance, final String uid, final float ignobleShare, final List<StackRef> additional) {
        return new HiveDropEntry(chance, uid, ignobleShare, additional);
    }
    
    public Option<Tuple4<Object, String, Object, List<StackRef>>> unapply(final HiveDropEntry x$0) {
        return (Option<Tuple4<Object, String, Object, List<StackRef>>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple4((Object)BoxesRunTime.boxToInteger(x$0.chance()), (Object)x$0.uid(), (Object)BoxesRunTime.boxToFloat(x$0.ignobleShare()), (Object)x$0.additional())));
    }
    
    private Object readResolve() {
        return HiveDropEntry$.MODULE$;
    }
    
    private HiveDropEntry$() {
        MODULE$ = this;
    }
}
