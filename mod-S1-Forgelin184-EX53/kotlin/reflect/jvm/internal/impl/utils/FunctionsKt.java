// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public final class FunctionsKt
{
    private static final Function1<Object, Object> IDENTITY;
    private static final Function1<Object, Boolean> ALWAYS_TRUE;
    private static final Function1<Object, Object> ALWAYS_NULL;
    @NotNull
    private static final Function1<Object, Unit> DO_NOTHING;
    @NotNull
    private static final Function2<Object, Object, Unit> DO_NOTHING_2;
    @NotNull
    private static final Function3<Object, Object, Object, Unit> DO_NOTHING_3;
    
    @NotNull
    public static final <T> Function1<T, Boolean> alwaysTrue() {
        return (Function1<T, Boolean>)FunctionsKt.ALWAYS_TRUE;
    }
    
    @NotNull
    public static final Function2<Object, Object, Unit> getDO_NOTHING_2() {
        return FunctionsKt.DO_NOTHING_2;
    }
    
    @NotNull
    public static final Function3<Object, Object, Object, Unit> getDO_NOTHING_3() {
        return FunctionsKt.DO_NOTHING_3;
    }
    
    static {
        IDENTITY = (Function1)FunctionsKt$IDENTITY.FunctionsKt$IDENTITY$1.INSTANCE;
        ALWAYS_TRUE = (Function1)FunctionsKt$ALWAYS_TRUE.FunctionsKt$ALWAYS_TRUE$1.INSTANCE;
        ALWAYS_NULL = (Function1)FunctionsKt$ALWAYS_NULL.FunctionsKt$ALWAYS_NULL$1.INSTANCE;
        DO_NOTHING = (Function1)FunctionsKt$DO_NOTHING.FunctionsKt$DO_NOTHING$1.INSTANCE;
        DO_NOTHING_2 = (Function2)FunctionsKt$DO_NOTHING_2.FunctionsKt$DO_NOTHING_2$1.INSTANCE;
        DO_NOTHING_3 = (Function3)FunctionsKt$DO_NOTHING_3.FunctionsKt$DO_NOTHING_3$1.INSTANCE;
    }
}
