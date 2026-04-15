// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import scala.Enumeration;
import scala.runtime.AbstractFunction2;

public final class MsgOutputCfgRSMode$ extends AbstractFunction2<Object, Enumeration.Value, MsgOutputCfgRSMode> implements Serializable
{
    public static final MsgOutputCfgRSMode$ MODULE$;
    
    static {
        new MsgOutputCfgRSMode$();
    }
    
    public final String toString() {
        return "MsgOutputCfgRSMode";
    }
    
    public MsgOutputCfgRSMode apply(final int output, final Enumeration.Value rsMode) {
        return new MsgOutputCfgRSMode(output, rsMode);
    }
    
    public Option<Tuple2<Object, Enumeration.Value>> unapply(final MsgOutputCfgRSMode x$0) {
        return (Option<Tuple2<Object, Enumeration.Value>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)BoxesRunTime.boxToInteger(x$0.output()), (Object)x$0.rsMode())));
    }
    
    private Object readResolve() {
        return MsgOutputCfgRSMode$.MODULE$;
    }
    
    private MsgOutputCfgRSMode$() {
        MODULE$ = this;
    }
}
