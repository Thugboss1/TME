// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.network;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction2;

public final class MsgOutputCfgSlot$ extends AbstractFunction2<Object, String, MsgOutputCfgSlot> implements Serializable
{
    public static final MsgOutputCfgSlot$ MODULE$;
    
    static {
        new MsgOutputCfgSlot$();
    }
    
    public final String toString() {
        return "MsgOutputCfgSlot";
    }
    
    public MsgOutputCfgSlot apply(final int output, final String slot) {
        return new MsgOutputCfgSlot(output, slot);
    }
    
    public Option<Tuple2<Object, String>> unapply(final MsgOutputCfgSlot x$0) {
        return (Option<Tuple2<Object, String>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)BoxesRunTime.boxToInteger(x$0.output()), (Object)x$0.slot())));
    }
    
    private Object readResolve() {
        return MsgOutputCfgSlot$.MODULE$;
    }
    
    private MsgOutputCfgSlot$() {
        MODULE$ = this;
    }
}
