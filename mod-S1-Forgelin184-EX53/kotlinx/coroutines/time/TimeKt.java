// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.time;

import java.time.temporal.ChronoUnit;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.CoroutineScope;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.selects.SelectBuilder;
import org.jetbrains.annotations.Nullable;
import kotlinx.coroutines.DelayKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import java.time.Duration;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0004\u001aH\u0010\u0005\u001a\u0002H\u0006\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0002\u001a\u00020\u00032'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\fH\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\r\u001aJ\u0010\u000e\u001a\u0004\u0018\u0001H\u0006\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0002\u001a\u00020\u00032'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\fH\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\r\u001a\f\u0010\u000f\u001a\u00020\u0010*\u00020\u0003H\u0002\u001aD\u0010\u0011\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00132\u0006\u0010\u0002\u001a\u00020\u00032\u001c\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0014\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016" }, d2 = { "delay", "", "duration", "Ljava/time/Duration;", "(Ljava/time/Duration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withTimeout", "T", "block", "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Ljava/time/Duration;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withTimeoutOrNull", "coerceToMillis", "", "onTimeout", "R", "Lkotlinx/coroutines/selects/SelectBuilder;", "Lkotlin/Function1;", "(Lkotlinx/coroutines/selects/SelectBuilder;Ljava/time/Duration;Lkotlin/jvm/functions/Function1;)V", "kotlinx-coroutines-jdk8" })
public final class TimeKt
{
    @Nullable
    public static final Object delay(@NotNull final Duration duration, @NotNull final Continuation<? super Unit> $completion) {
        return DelayKt.delay(coerceToMillis(duration), $completion);
    }
    
    public static final <R> void onTimeout(@NotNull final SelectBuilder<? super R> $this$onTimeout, @NotNull final Duration duration, @NotNull final Function1<? super Continuation<? super R>, ?> block) {
        Intrinsics.checkParameterIsNotNull($this$onTimeout, "$this$onTimeout");
        Intrinsics.checkParameterIsNotNull(duration, "duration");
        Intrinsics.checkParameterIsNotNull(block, "block");
        $this$onTimeout.onTimeout(coerceToMillis(duration), block);
    }
    
    @Nullable
    public static final <T> Object withTimeout(@NotNull final Duration duration, @NotNull final Function2<? super CoroutineScope, ? super Continuation<? super T>, ?> block, @NotNull final Continuation<? super T> $completion) {
        return TimeoutKt.withTimeout(coerceToMillis(duration), (Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)block, (Continuation<? super Object>)$completion);
    }
    
    @Nullable
    public static final <T> Object withTimeoutOrNull(@NotNull final Duration duration, @NotNull final Function2<? super CoroutineScope, ? super Continuation<? super T>, ?> block, @NotNull final Continuation<? super T> $completion) {
        return TimeoutKt.withTimeoutOrNull(coerceToMillis(duration), (Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)block, (Continuation<? super Object>)$completion);
    }
    
    private static final long coerceToMillis(@NotNull final Duration $this$coerceToMillis) {
        if ($this$coerceToMillis.compareTo(Duration.ZERO) <= 0) {
            return 0L;
        }
        if ($this$coerceToMillis.compareTo(ChronoUnit.MILLIS.getDuration()) <= 0) {
            return 1L;
        }
        final long maxSeconds = 9223372036854775L;
        final int maxNanos = 807000000;
        return ($this$coerceToMillis.getSeconds() < maxSeconds || ($this$coerceToMillis.getSeconds() == maxSeconds && $this$coerceToMillis.getNano() < maxNanos)) ? $this$coerceToMillis.toMillis() : Long.MAX_VALUE;
    }
}
