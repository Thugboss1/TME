// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f" }, d2 = { "Lnet/ndrei/teslacorelib/ProxyLoadLevel;", "", "info", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getInfo", "()Ljava/lang/String;", "INITIAL", "CONSTRUCTION", "PRE_INIT", "BLOCKS", "ITEMS", "RECIPES", "INIT", "POST_INIT", "tesla-core-lib" })
public enum ProxyLoadLevel
{
    INITIAL("[n/a]"), 
    CONSTRUCTION("mod construction"), 
    PRE_INIT("mod pre initialization"), 
    BLOCKS("blocks registry event"), 
    ITEMS("items registry event"), 
    RECIPES("recipes registry event"), 
    INIT("mod initialization"), 
    POST_INIT("mod post initialization");
    
    @NotNull
    private final String info;
    
    @NotNull
    public final String getInfo() {
        return this.info;
    }
    
    protected ProxyLoadLevel(final String info) {
        Intrinsics.checkParameterIsNotNull((Object)info, "info");
        super($enum_name_or_ordinal$0, $enum_name_or_ordinal$1);
        this.info = info;
    }
}
