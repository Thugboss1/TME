// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.nbt.converters;

import net.bdew.lib.nbt.Type$;
import scala.Option;
import scala.runtime.BoxesRunTime;
import scala.Some;
import net.bdew.lib.nbt.ConvertedType;

public final class TBoolean$ extends ConvertedType<Object, Object>
{
    public static final TBoolean$ MODULE$;
    
    static {
        new TBoolean$();
    }
    
    public byte encode(final boolean v) {
        return (byte)(v ? 1 : ((byte)0));
    }
    
    public Some<Object> decode(final byte v) {
        return (Some<Object>)new Some((Object)BoxesRunTime.boxToBoolean(v > (byte)0));
    }
    
    private TBoolean$() {
        super(Type$.MODULE$.TByte());
        MODULE$ = this;
    }
}
