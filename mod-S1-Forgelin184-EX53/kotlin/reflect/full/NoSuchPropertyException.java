// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.full;

import org.jetbrains.annotations.Nullable;
import kotlin.SinceKotlin;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002¢\u0006\u0002\u0010\u0004¨\u0006\u0005" }, d2 = { "Lkotlin/reflect/full/NoSuchPropertyException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "(Ljava/lang/Exception;)V", "kotlin-reflection" })
@SinceKotlin(version = "1.1")
public final class NoSuchPropertyException extends Exception
{
    public NoSuchPropertyException(@Nullable final Exception cause) {
        super(cause);
    }
    
    public NoSuchPropertyException() {
        this(null, 1, null);
    }
}
