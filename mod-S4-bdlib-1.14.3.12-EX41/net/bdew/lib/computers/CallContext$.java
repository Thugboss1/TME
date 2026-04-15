// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import net.minecraft.tileentity.TileEntity;
import scala.Serializable;

public final class CallContext$ implements Serializable
{
    public static final CallContext$ MODULE$;
    
    static {
        new CallContext$();
    }
    
    @Override
    public final String toString() {
        return "CallContext";
    }
    
    public <T extends TileEntity> CallContext<T> apply(final T tile, final Object[] rawParams) {
        return new CallContext<T>(tile, rawParams);
    }
    
    public <T extends TileEntity> Option<Tuple2<T, Object[]>> unapply(final CallContext<T> x$0) {
        return (Option<Tuple2<T, Object[]>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2(x$0.tile(), (Object)x$0.rawParams())));
    }
    
    private Object readResolve() {
        return CallContext$.MODULE$;
    }
    
    private CallContext$() {
        MODULE$ = this;
    }
}
