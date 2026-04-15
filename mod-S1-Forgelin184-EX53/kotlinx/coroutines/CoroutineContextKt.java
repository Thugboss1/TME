// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlinx.coroutines.internal.SystemPropsKt;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u000b\u001a\u00020\fH\u0000\u001a4\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0013H\u0080\b¢\u0006\u0002\u0010\u0014\u001a\u0014\u0010\u0015\u001a\u00020\b*\u00020\u00162\u0006\u0010\u000f\u001a\u00020\bH\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0017" }, d2 = { "COROUTINES_SCHEDULER_PROPERTY_NAME", "", "DEBUG_THREAD_NAME_SEPARATOR", "useCoroutinesScheduler", "", "getUseCoroutinesScheduler", "()Z", "coroutineName", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineName", "(Lkotlin/coroutines/CoroutineContext;)Ljava/lang/String;", "createDefaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "withCoroutineContext", "T", "context", "countOrElement", "", "block", "Lkotlin/Function0;", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "newCoroutineContext", "Lkotlinx/coroutines/CoroutineScope;", "kotlinx-coroutines-core" })
public final class CoroutineContextKt
{
    @NotNull
    public static final String COROUTINES_SCHEDULER_PROPERTY_NAME = "kotlinx.coroutines.scheduler";
    private static final boolean useCoroutinesScheduler;
    private static final String DEBUG_THREAD_NAME_SEPARATOR = " @";
    
    public static final boolean getUseCoroutinesScheduler() {
        return CoroutineContextKt.useCoroutinesScheduler;
    }
    
    @NotNull
    public static final CoroutineDispatcher createDefaultDispatcher() {
        return CoroutineContextKt.useCoroutinesScheduler ? DefaultScheduler.INSTANCE : ((CoroutineDispatcher)CommonPool.INSTANCE);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final CoroutineContext newCoroutineContext(@NotNull final CoroutineScope $this$newCoroutineContext, @NotNull final CoroutineContext context) {
        Intrinsics.checkParameterIsNotNull($this$newCoroutineContext, "$this$newCoroutineContext");
        Intrinsics.checkParameterIsNotNull(context, "context");
        final CoroutineContext combined = $this$newCoroutineContext.getCoroutineContext().plus(context);
        final CoroutineContext debug = DebugKt.getDEBUG() ? combined.plus(new CoroutineId(DebugKt.getCOROUTINE_ID().incrementAndGet())) : combined;
        return (combined != Dispatchers.getDefault() && combined.get((CoroutineContext.Key<CoroutineContext.Element>)ContinuationInterceptor.Key) == null) ? debug.plus(Dispatchers.getDefault()) : debug;
    }
    
    public static final <T> T withCoroutineContext(@NotNull final CoroutineContext context, @Nullable final Object countOrElement, @NotNull final Function0<? extends T> block) {
        final int $i$f$withCoroutineContext = 0;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(block, "block");
        final Object oldValue = ThreadContextKt.updateThreadContext(context, countOrElement);
        try {
            return (T)block.invoke();
        }
        finally {
            InlineMarker.finallyStart(1);
            ThreadContextKt.restoreThreadContext(context, oldValue);
            InlineMarker.finallyEnd(1);
        }
    }
    
    @Nullable
    public static final String getCoroutineName(@NotNull final CoroutineContext $this$coroutineName) {
        Intrinsics.checkParameterIsNotNull($this$coroutineName, "$this$coroutineName");
        if (!DebugKt.getDEBUG()) {
            return null;
        }
        final CoroutineId coroutineId2 = $this$coroutineName.get((CoroutineContext.Key<CoroutineId>)CoroutineId.Key);
        if (coroutineId2 != null) {
            final CoroutineId coroutineId = coroutineId2;
            final CoroutineName coroutineName2 = (CoroutineName)$this$coroutineName.get((CoroutineContext.Key<CoroutineContext.Element>)CoroutineName.Key);
            String name;
            if (coroutineName2 == null || (name = coroutineName2.getName()) == null) {
                name = "coroutine";
            }
            final String coroutineName = name;
            return coroutineName + '#' + coroutineId.getId();
        }
        return null;
    }
    
    static {
        final String value = SystemPropsKt.systemProp("kotlinx.coroutines.scheduler");
        final int n = 0;
        final String s = value;
        boolean useCoroutinesScheduler2 = false;
        Label_0153: {
            Label_0100: {
                if (s != null) {
                    final String s2 = s;
                    switch (s2.hashCode()) {
                        case 0: {
                            if (s2.equals("")) {
                                break Label_0100;
                            }
                            break;
                        }
                        case 109935: {
                            if (s2.equals("off")) {
                                useCoroutinesScheduler2 = false;
                                break Label_0153;
                            }
                            break;
                        }
                        case 3551: {
                            if (s2.equals("on")) {
                                break Label_0100;
                            }
                            break;
                        }
                    }
                    throw new IllegalStateException(("System property 'kotlinx.coroutines.scheduler' has unrecognized value '" + value + '\'').toString());
                }
            }
            useCoroutinesScheduler2 = true;
        }
        useCoroutinesScheduler = useCoroutinesScheduler2;
    }
}
