// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

public final class ClassicTypeCheckerContextKt
{
    private static final String errorMessage(@NotNull final Object $this$errorMessage) {
        return "ClassicTypeCheckerContext couldn't handle " + Reflection.getOrCreateKotlinClass($this$errorMessage.getClass()) + ' ' + $this$errorMessage;
    }
}
