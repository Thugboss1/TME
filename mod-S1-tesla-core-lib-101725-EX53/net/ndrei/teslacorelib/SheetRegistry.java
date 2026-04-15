// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib;

import kotlin.jvm.functions.Function1;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003" }, d2 = { "Lnet/ndrei/teslacorelib/SheetRegistry;", "Lnet/ndrei/teslacorelib/MaterialItemRegistry;", "()V", "tesla-core-lib" })
public final class SheetRegistry extends MaterialItemRegistry
{
    public static final SheetRegistry INSTANCE;
    
    private SheetRegistry() {
        super("registerSheets", (Function1<? super String, String>)SheetRegistry$1.INSTANCE);
    }
    
    static {
        INSTANCE = new SheetRegistry();
    }
}
