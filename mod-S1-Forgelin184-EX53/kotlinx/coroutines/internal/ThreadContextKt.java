// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.internal;

import kotlin.TypeCastException;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlinx.coroutines.ThreadContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0000\u001a\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0000\u001a\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"$\u0010\u0002\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\",\u0010\u0006\u001a \u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\" \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\" \u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013" }, d2 = { "ZERO", "Lkotlinx/coroutines/internal/Symbol;", "countAll", "Lkotlin/Function2;", "", "Lkotlin/coroutines/CoroutineContext$Element;", "findOne", "Lkotlinx/coroutines/ThreadContextElement;", "restoreState", "Lkotlinx/coroutines/internal/ThreadState;", "updateState", "restoreThreadContext", "", "context", "Lkotlin/coroutines/CoroutineContext;", "oldState", "threadContextElements", "updateThreadContext", "countOrElement", "kotlinx-coroutines-core" })
public final class ThreadContextKt
{
    private static final Symbol ZERO;
    private static final Function2<Object, CoroutineContext.Element, Object> countAll;
    private static final Function2<ThreadContextElement<?>, CoroutineContext.Element, ThreadContextElement<?>> findOne;
    private static final Function2<ThreadState, CoroutineContext.Element, ThreadState> updateState;
    private static final Function2<ThreadState, CoroutineContext.Element, ThreadState> restoreState;
    
    @NotNull
    public static final Object threadContextElements(@NotNull final CoroutineContext context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        final Integer fold = context.fold(0, (Function2<? super Integer, ? super CoroutineContext.Element, ? extends Integer>)ThreadContextKt.countAll);
        if (fold == null) {
            Intrinsics.throwNpe();
        }
        return fold;
    }
    
    @Nullable
    public static final Object updateThreadContext(@NotNull final CoroutineContext context, @Nullable final Object countOrElement) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Object threadContextElements = countOrElement;
        if (countOrElement == null) {
            threadContextElements = threadContextElements(context);
        }
        final Object countOrElement2 = threadContextElements;
        Object o;
        if (countOrElement2 == Integer.valueOf(0)) {
            o = ThreadContextKt.ZERO;
        }
        else if (countOrElement2 instanceof Integer) {
            o = context.fold(new ThreadState(context, ((Number)countOrElement2).intValue()), (Function2<? super ThreadState, ? super CoroutineContext.Element, ? extends ThreadState>)ThreadContextKt.updateState);
        }
        else {
            final Object o2 = countOrElement2;
            if (o2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            }
            final ThreadContextElement element = (ThreadContextElement)o2;
            o = element.updateThreadContext(context);
        }
        return o;
    }
    
    public static final void restoreThreadContext(@NotNull final CoroutineContext context, @Nullable final Object oldState) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (oldState == ThreadContextKt.ZERO) {
            return;
        }
        if (oldState instanceof ThreadState) {
            ((ThreadState)oldState).start();
            context.fold(oldState, (Function2<? super Object, ? super CoroutineContext.Element, ?>)ThreadContextKt.restoreState);
        }
        else {
            final ThreadContextElement fold = context.fold((ThreadContextElement)null, (Function2<? super ThreadContextElement, ? super CoroutineContext.Element, ? extends ThreadContextElement>)ThreadContextKt.findOne);
            if (fold == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            }
            final ThreadContextElement element = fold;
            element.restoreThreadContext(context, oldState);
        }
    }
    
    static {
        ZERO = new Symbol("ZERO");
        countAll = (Function2)ThreadContextKt$countAll.ThreadContextKt$countAll$1.INSTANCE;
        findOne = (Function2)ThreadContextKt$findOne.ThreadContextKt$findOne$1.INSTANCE;
        updateState = (Function2)ThreadContextKt$updateState.ThreadContextKt$updateState$1.INSTANCE;
        restoreState = (Function2)ThreadContextKt$restoreState.ThreadContextKt$restoreState$1.INSTANCE;
    }
}
