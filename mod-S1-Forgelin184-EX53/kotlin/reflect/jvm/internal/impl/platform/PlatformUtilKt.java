// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.platform;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class PlatformUtilKt
{
    @NotNull
    public static final String getPresentableDescription(@NotNull final TargetPlatform $this$presentableDescription) {
        Intrinsics.checkParameterIsNotNull($this$presentableDescription, "$this$presentableDescription");
        return CollectionsKt___CollectionsKt.joinToString$default($this$presentableDescription.getComponentPlatforms(), "/", null, null, 0, null, null, 62, null);
    }
}
