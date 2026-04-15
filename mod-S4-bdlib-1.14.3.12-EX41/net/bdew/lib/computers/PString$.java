// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.runtime.Nothing$;

public final class PString$ extends ParamSimple<String, Nothing$>
{
    public static final PString$ MODULE$;
    
    static {
        new PString$();
    }
    
    private Object readResolve() {
        return PString$.MODULE$;
    }
    
    private PString$() {
        super("string", String.class);
        MODULE$ = this;
    }
}
