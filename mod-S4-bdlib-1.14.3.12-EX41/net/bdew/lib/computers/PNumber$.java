// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.runtime.Nothing$;

public final class PNumber$ extends ParamSimple<Double, Nothing$>
{
    public static final PNumber$ MODULE$;
    
    static {
        new PNumber$();
    }
    
    private Object readResolve() {
        return PNumber$.MODULE$;
    }
    
    private PNumber$() {
        super("number", Double.class);
        MODULE$ = this;
    }
}
