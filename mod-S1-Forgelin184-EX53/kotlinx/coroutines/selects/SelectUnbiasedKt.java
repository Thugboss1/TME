// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.selects;

import kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.Nullable;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0018\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a8\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u001f\b\u0004\u0010\u0002\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086H\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b" }, d2 = { "selectUnbiased", "R", "builder", "Lkotlin/Function1;", "Lkotlinx/coroutines/selects/SelectBuilder;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core" })
public final class SelectUnbiasedKt
{
    @Nullable
    public static final <R> Object selectUnbiased(@NotNull final Function1<? super SelectBuilder<? super R>, Unit> builder, @NotNull final Continuation<? super R> $completion) {
        final int $i$f$selectUnbiased = 0;
        final Continuation uCont = $completion;
        final int n = 0;
        final UnbiasedSelectBuilderImpl scope = new UnbiasedSelectBuilderImpl(uCont);
        try {
            builder.invoke(scope);
        }
        catch (final Throwable e) {
            scope.handleBuilderException(e);
        }
        final Object initSelectResult = scope.initSelectResult();
        if (initSelectResult == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return initSelectResult;
    }
    
    @Nullable
    private static final Object selectUnbiased$$forInline(@NotNull final Function1 builder, @NotNull final Continuation frame) {
        final int $i$f$selectUnbiased = 0;
        InlineMarker.mark(0);
        final Continuation uCont = frame;
        final int n = 0;
        final UnbiasedSelectBuilderImpl scope = new UnbiasedSelectBuilderImpl(uCont);
        try {
            builder.invoke(scope);
        }
        catch (final Throwable e) {
            scope.handleBuilderException(e);
        }
        final Object initSelectResult = scope.initSelectResult();
        if (initSelectResult == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(frame);
        }
        InlineMarker.mark(1);
        return initSelectResult;
    }
}
