// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.selects;

import kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.Nullable;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a2\u0010\u0000\u001a\u00020\u00012\u001f\b\u0004\u0010\u0002\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0006H\u0087H\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b" }, d2 = { "whileSelect", "", "builder", "Lkotlin/Function1;", "Lkotlinx/coroutines/selects/SelectBuilder;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core" })
public final class WhileSelectKt
{
    @ExperimentalCoroutinesApi
    @Nullable
    public static final Object whileSelect(@NotNull Function1<? super SelectBuilder<? super Boolean>, Unit> builder, @NotNull final Continuation<? super Unit> $completion) {
        final Continuation $continuation;
        Label_0049: {
            if ($completion instanceof WhileSelectKt$whileSelect.WhileSelectKt$whileSelect$1) {
                final WhileSelectKt$whileSelect.WhileSelectKt$whileSelect$1 whileSelectKt$whileSelect$1 = (WhileSelectKt$whileSelect.WhileSelectKt$whileSelect$1)$completion;
                if ((whileSelectKt$whileSelect$1.label & Integer.MIN_VALUE) != 0x0) {
                    final WhileSelectKt$whileSelect.WhileSelectKt$whileSelect$1 whileSelectKt$whileSelect$2 = whileSelectKt$whileSelect$1;
                    whileSelectKt$whileSelect$2.label -= Integer.MIN_VALUE;
                    break Label_0049;
                }
            }
            $continuation = (Continuation)new WhileSelectKt$whileSelect.WhileSelectKt$whileSelect$1((Continuation)$completion);
        }
        final Object $result = ((WhileSelectKt$whileSelect.WhileSelectKt$whileSelect$1)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        while (true) {
            Object result = null;
            Label_0199: {
                switch (((WhileSelectKt$whileSelect.WhileSelectKt$whileSelect$1)$continuation).label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        final int $i$f$whileSelect = 0;
                        break;
                    }
                    case 1: {
                        builder = (Function1)((WhileSelectKt$whileSelect.WhileSelectKt$whileSelect$1)$continuation).L$0;
                        ResultKt.throwOnFailure($result);
                        result = $result;
                        break Label_0199;
                    }
                    default: {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                final int $i$f$select = 0;
                ((WhileSelectKt$whileSelect.WhileSelectKt$whileSelect$1)$continuation).L$0 = builder;
                ((WhileSelectKt$whileSelect.WhileSelectKt$whileSelect$1)$continuation).label = 1;
                final Continuation uCont$iv = $continuation;
                final int n = 0;
                final SelectBuilderImpl scope$iv = new SelectBuilderImpl(uCont$iv);
                try {
                    builder.invoke(scope$iv);
                }
                catch (final Throwable e$iv) {
                    scope$iv.handleBuilderException(e$iv);
                }
                final Object o = result = scope$iv.getResult();
                if (o == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended($continuation);
                }
                if (o == coroutine_SUSPENDED) {
                    return coroutine_SUSPENDED;
                }
            }
            if (result) {
                continue;
            }
            break;
        }
        return Unit.INSTANCE;
    }
    
    @ExperimentalCoroutinesApi
    @Nullable
    private static final Object whileSelect$$forInline(@NotNull final Function1 builder, @NotNull final Continuation frame) {
        final int $i$f$whileSelect = 0;
        Object result;
        do {
            final int $i$f$select = 0;
            InlineMarker.mark(0);
            final Continuation uCont$iv = frame;
            final int n = 0;
            final SelectBuilderImpl scope$iv = new SelectBuilderImpl(uCont$iv);
            try {
                builder.invoke(scope$iv);
            }
            catch (final Throwable e$iv) {
                scope$iv.handleBuilderException(e$iv);
            }
            result = scope$iv.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(frame);
            }
            InlineMarker.mark(1);
        } while (result);
        return Unit.INSTANCE;
    }
}
