// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.selects;

import kotlinx.coroutines.internal.Symbol;
import kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.Nullable;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.Continuation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u001e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a8\u0010\n\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b2\u001f\b\u0004\u0010\f\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H\u0086H\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0011\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u0016\u0010\u0006\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0003\"\u0016\u0010\b\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\t\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012" }, d2 = { "ALREADY_SELECTED", "", "ALREADY_SELECTED$annotations", "()V", "getALREADY_SELECTED", "()Ljava/lang/Object;", "RESUMED", "RESUMED$annotations", "UNDECIDED", "UNDECIDED$annotations", "select", "R", "builder", "Lkotlin/Function1;", "Lkotlinx/coroutines/selects/SelectBuilder;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core" })
public final class SelectKt
{
    @NotNull
    private static final Object ALREADY_SELECTED;
    private static final Object UNDECIDED;
    private static final Object RESUMED;
    
    @Nullable
    public static final <R> Object select(@NotNull final Function1<? super SelectBuilder<? super R>, Unit> builder, @NotNull final Continuation<? super R> $completion) {
        final int $i$f$select = 0;
        final Continuation uCont = $completion;
        final int n = 0;
        final SelectBuilderImpl scope = new SelectBuilderImpl(uCont);
        try {
            builder.invoke(scope);
        }
        catch (final Throwable e) {
            scope.handleBuilderException(e);
        }
        final Object result = scope.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result;
    }
    
    @Nullable
    private static final Object select$$forInline(@NotNull final Function1 builder, @NotNull final Continuation frame) {
        final int $i$f$select = 0;
        InlineMarker.mark(0);
        final Continuation uCont = frame;
        final int n = 0;
        final SelectBuilderImpl scope = new SelectBuilderImpl(uCont);
        try {
            builder.invoke(scope);
        }
        catch (final Throwable e) {
            scope.handleBuilderException(e);
        }
        final Object result = scope.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(frame);
        }
        InlineMarker.mark(1);
        return result;
    }
    
    @NotNull
    public static final Object getALREADY_SELECTED() {
        return SelectKt.ALREADY_SELECTED;
    }
    
    static {
        ALREADY_SELECTED = new Symbol("ALREADY_SELECTED");
        UNDECIDED = new Symbol("UNDECIDED");
        RESUMED = new Symbol("RESUMED");
    }
}
