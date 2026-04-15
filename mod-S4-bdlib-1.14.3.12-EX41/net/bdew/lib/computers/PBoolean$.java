// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.runtime.Nothing$;

public final class PBoolean$ extends ParamSimple<Boolean, Nothing$>
{
    public static final PBoolean$ MODULE$;
    
    static {
        new PBoolean$();
    }
    
    private Object readResolve() {
        return PBoolean$.MODULE$;
    }
    
    private PBoolean$() {
        super("boolean", Boolean.class);
        MODULE$ = this;
    }
}
