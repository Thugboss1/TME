// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.utils;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.awt.Color;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 2, d1 = { "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0004¨\u0006\u0005" }, d2 = { "withAlpha", "Ljava/awt/Color;", "alpha", "", "", "tesla-core-lib" })
public final class MiscextensionsKt
{
    @NotNull
    public static final Color withAlpha(@NotNull final Color $receiver, final float alpha) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return withAlpha($receiver, (int)(alpha * 255.0f + 0.5f));
    }
    
    @NotNull
    public static final Color withAlpha(@NotNull final Color $receiver, final int alpha) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return new Color($receiver.getRed(), $receiver.getGreen(), $receiver.getBlue(), alpha);
    }
}
