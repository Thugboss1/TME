// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import kotlin.coroutines.CoroutineContext;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u00042\u00020\u0005B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0015\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001cJ\r\u0010\u001d\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001eJ\r\u0010\u001f\u001a\u00020 H\u0010¢\u0006\u0002\b!J\u0018\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\tH\u0014J\u0015\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010'J\u0012\u0010(\u001a\u00020\u00192\b\u0010)\u001a\u0004\u0018\u00010*H\u0004J\b\u0010+\u001a\u00020\u0019H\u0014J\r\u0010,\u001a\u00020\u0019H\u0000¢\u0006\u0002\b-J\u001c\u0010.\u001a\u00020\u00192\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u000000\u00f8\u0001\u0000¢\u0006\u0002\u0010'JM\u00101\u001a\u00020\u0019\"\u0004\b\u0001\u001022\u0006\u00101\u001a\u0002032\u0006\u00104\u001a\u0002H22'\u00105\u001a#\b\u0001\u0012\u0004\u0012\u0002H2\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010*06¢\u0006\u0002\b7\u00f8\u0001\u0000¢\u0006\u0002\u00108J4\u00101\u001a\u00020\u00192\u0006\u00101\u001a\u0002032\u001c\u00105\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010*09\u00f8\u0001\u0000¢\u0006\u0002\u0010:R\u0017\u0010\u000b\u001a\u00020\u0007¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00138PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0006\u001a\u00020\u00078\u0004X\u0085\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006;" }, d2 = { "Lkotlinx/coroutines/AbstractCoroutine;", "T", "Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/Job;", "Lkotlin/coroutines/Continuation;", "Lkotlinx/coroutines/CoroutineScope;", "parentContext", "Lkotlin/coroutines/CoroutineContext;", "active", "", "(Lkotlin/coroutines/CoroutineContext;Z)V", "context", "context$annotations", "()V", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "getCoroutineContext", "defaultResumeMode", "", "getDefaultResumeMode$kotlinx_coroutines_core", "()I", "isActive", "()Z", "handleOnCompletionException", "", "exception", "", "handleOnCompletionException$kotlinx_coroutines_core", "initParentJob", "initParentJob$kotlinx_coroutines_core", "nameString", "", "nameString$kotlinx_coroutines_core", "onCancelled", "cause", "handled", "onCompleted", "value", "(Ljava/lang/Object;)V", "onCompletionInternal", "state", "", "onStart", "onStartInternal", "onStartInternal$kotlinx_coroutines_core", "resumeWith", "result", "Lkotlin/Result;", "start", "R", "Lkotlinx/coroutines/CoroutineStart;", "receiver", "block", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/CoroutineStart;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/Function1;", "(Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function1;)V", "kotlinx-coroutines-core" })
@InternalCoroutinesApi
public abstract class AbstractCoroutine<T> extends JobSupport implements Job, Continuation<T>, CoroutineScope
{
    @NotNull
    private final CoroutineContext context;
    @JvmField
    @NotNull
    protected final CoroutineContext parentContext;
    
    @NotNull
    @Override
    public final CoroutineContext getContext() {
        return this.context;
    }
    
    @NotNull
    @Override
    public CoroutineContext getCoroutineContext() {
        return this.context;
    }
    
    @Override
    public boolean isActive() {
        return super.isActive();
    }
    
    public final void initParentJob$kotlinx_coroutines_core() {
        this.initParentJobInternal$kotlinx_coroutines_core(this.parentContext.get((CoroutineContext.Key<Job>)Job.Key));
    }
    
    protected void onStart() {
    }
    
    @Override
    public final void onStartInternal$kotlinx_coroutines_core() {
        this.onStart();
    }
    
    protected void onCompleted(final T value) {
    }
    
    protected void onCancelled(@NotNull final Throwable cause, final boolean handled) {
        Intrinsics.checkParameterIsNotNull(cause, "cause");
    }
    
    @Override
    protected final void onCompletionInternal(@Nullable final Object state) {
        if (state instanceof CompletedExceptionally) {
            this.onCancelled(((CompletedExceptionally)state).cause, ((CompletedExceptionally)state).getHandled());
        }
        else {
            this.onCompleted(state);
        }
    }
    
    public int getDefaultResumeMode$kotlinx_coroutines_core() {
        return 0;
    }
    
    @Override
    public final void resumeWith(@NotNull final Object result) {
        this.makeCompletingOnce$kotlinx_coroutines_core(CompletedExceptionallyKt.toState(result), this.getDefaultResumeMode$kotlinx_coroutines_core());
    }
    
    @Override
    public final void handleOnCompletionException$kotlinx_coroutines_core(@NotNull final Throwable exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        CoroutineExceptionHandlerKt.handleCoroutineException(this.context, exception);
    }
    
    @NotNull
    @Override
    public String nameString$kotlinx_coroutines_core() {
        final String coroutineName2 = CoroutineContextKt.getCoroutineName(this.context);
        if (coroutineName2 != null) {
            final String coroutineName = coroutineName2;
            return '\"' + coroutineName + "\":" + super.nameString$kotlinx_coroutines_core();
        }
        return super.nameString$kotlinx_coroutines_core();
    }
    
    public final void start(@NotNull final CoroutineStart start, @NotNull final Function1<? super Continuation<? super T>, ?> block) {
        Intrinsics.checkParameterIsNotNull(start, "start");
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.initParentJob$kotlinx_coroutines_core();
        start.invoke((Function1<? super Continuation<? super Object>, ?>)block, (Continuation<? super Object>)this);
    }
    
    public final <R> void start(@NotNull final CoroutineStart start, final R receiver, @NotNull final Function2<? super R, ? super Continuation<? super T>, ?> block) {
        Intrinsics.checkParameterIsNotNull(start, "start");
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.initParentJob$kotlinx_coroutines_core();
        start.invoke((Function2<? super R, ? super Continuation<? super Object>, ?>)block, receiver, (Continuation<? super Object>)this);
    }
    
    public AbstractCoroutine(@NotNull final CoroutineContext parentContext, final boolean active) {
        Intrinsics.checkParameterIsNotNull(parentContext, "parentContext");
        super(active);
        this.parentContext = parentContext;
        this.context = this.parentContext.plus(this);
    }
}
