// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.scheduling.TaskContext;
import kotlin.Unit;
import kotlin.ResultKt;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmField;
import kotlin.Metadata;
import kotlinx.coroutines.scheduling.Task;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000e\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0010¢\u0006\u0002\b\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0002\b\u0013J\u001f\u0010\u0014\u001a\u0002H\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0010¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0002\b\u001aJ\u0006\u0010\u001b\u001a\u00020\fJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u000eH ¢\u0006\u0002\b\u001dR\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX \u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e" }, d2 = { "Lkotlinx/coroutines/DispatchedTask;", "T", "Lkotlinx/coroutines/scheduling/Task;", "Lkotlinx/coroutines/SchedulerTask;", "resumeMode", "", "(I)V", "delegate", "Lkotlin/coroutines/Continuation;", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "cancelResult", "", "state", "", "cause", "", "cancelResult$kotlinx_coroutines_core", "getExceptionalResult", "getExceptionalResult$kotlinx_coroutines_core", "getSuccessfulResult", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "handleFatalException", "exception", "finallyException", "handleFatalException$kotlinx_coroutines_core", "run", "takeState", "takeState$kotlinx_coroutines_core", "kotlinx-coroutines-core" })
public abstract class DispatchedTask<T> extends Task
{
    @JvmField
    public int resumeMode;
    
    @NotNull
    public abstract Continuation<T> getDelegate$kotlinx_coroutines_core();
    
    @Nullable
    public abstract Object takeState$kotlinx_coroutines_core();
    
    public void cancelResult$kotlinx_coroutines_core(@Nullable final Object state, @NotNull final Throwable cause) {
        Intrinsics.checkParameterIsNotNull(cause, "cause");
    }
    
    public <T> T getSuccessfulResult$kotlinx_coroutines_core(@Nullable final Object state) {
        return (T)state;
    }
    
    @Nullable
    public final Throwable getExceptionalResult$kotlinx_coroutines_core(@Nullable final Object state) {
        Object o = state;
        if (!(state instanceof CompletedExceptionally)) {
            o = null;
        }
        final CompletedExceptionally completedExceptionally = (CompletedExceptionally)o;
        return (completedExceptionally != null) ? completedExceptionally.cause : null;
    }
    
    @Override
    public final void run() {
        final TaskContext taskContext = this.taskContext;
        Throwable fatalException = null;
        try {
            final Continuation<T> delegate$kotlinx_coroutines_core = this.getDelegate$kotlinx_coroutines_core();
            if (delegate$kotlinx_coroutines_core == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.DispatchedContinuation<T>");
            }
            final DispatchedContinuation delegate = (DispatchedContinuation)delegate$kotlinx_coroutines_core;
            final Continuation continuation = delegate.continuation;
            final CoroutineContext context = continuation.getContext();
            final Object state = this.takeState$kotlinx_coroutines_core();
            final Object countOrElement$iv = delegate.countOrElement;
            final int $i$f$withCoroutineContext = 0;
            final Object oldValue$iv = ThreadContextKt.updateThreadContext(context, countOrElement$iv);
            try {
                final int n = 0;
                final Throwable exception = this.getExceptionalResult$kotlinx_coroutines_core(state);
                final Job job = ResumeModeKt.isCancellableMode(this.resumeMode) ? context.get((CoroutineContext.Key<Job>)Job.Key) : null;
                if (exception == null && job != null && !job.isActive()) {
                    final CancellationException cause = job.getCancellationException();
                    this.cancelResult$kotlinx_coroutines_core(state, cause);
                    final Continuation $this$resumeWithStackTrace$iv = continuation;
                    final int $i$f$resumeWithStackTrace = 0;
                    final Continuation continuation2 = $this$resumeWithStackTrace$iv;
                    final Result.Companion companion = Result.Companion;
                    continuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(StackTraceRecoveryKt.recoverStackTrace((Throwable)cause, $this$resumeWithStackTrace$iv))));
                }
                else if (exception != null) {
                    final Continuation $this$resumeWithStackTrace$iv2 = continuation;
                    final int $i$f$resumeWithStackTrace2 = 0;
                    final Continuation continuation3 = $this$resumeWithStackTrace$iv2;
                    final Result.Companion companion2 = Result.Companion;
                    continuation3.resumeWith(Result.constructor-impl(ResultKt.createFailure(StackTraceRecoveryKt.recoverStackTrace(exception, $this$resumeWithStackTrace$iv2))));
                }
                else {
                    final Continuation continuation4 = continuation;
                    final Object successfulResult$kotlinx_coroutines_core = this.getSuccessfulResult$kotlinx_coroutines_core(state);
                    final Continuation continuation5 = continuation4;
                    final Result.Companion companion3 = Result.Companion;
                    continuation5.resumeWith(Result.constructor-impl(successfulResult$kotlinx_coroutines_core));
                }
                final Unit instance = Unit.INSTANCE;
            }
            finally {
                ThreadContextKt.restoreThreadContext(context, oldValue$iv);
            }
        }
        catch (final Throwable e) {
            fatalException = e;
        }
        finally {
            Object o;
            try {
                final Result.Companion companion4 = Result.Companion;
                final DispatchedTask $this$runCatching = this;
                final int n2 = 0;
                taskContext.afterTask();
                o = Result.constructor-impl(Unit.INSTANCE);
            }
            catch (final Throwable exception2) {
                final Result.Companion companion5 = Result.Companion;
                o = Result.constructor-impl(ResultKt.createFailure(exception2));
            }
            final Object result = o;
            this.handleFatalException$kotlinx_coroutines_core(fatalException, Result.exceptionOrNull-impl(result));
        }
    }
    
    public final void handleFatalException$kotlinx_coroutines_core(@Nullable final Throwable exception, @Nullable final Throwable finallyException) {
        if (exception == null && finallyException == null) {
            return;
        }
        if (exception != null && finallyException != null) {
            final Throwable $this$addSuppressedThrowable$iv = exception;
            final int $i$f$addSuppressedThrowable = 0;
            ExceptionsKt__ExceptionsKt.addSuppressed($this$addSuppressedThrowable$iv, finallyException);
        }
        Throwable t;
        if ((t = exception) == null) {
            t = finallyException;
        }
        final Throwable cause = t;
        final String string = "Fatal exception in coroutines machinery for " + this + ". " + "Please read KDoc to 'handleFatalException' method and report this incident to maintainers";
        final Throwable cause2 = cause;
        if (cause2 == null) {
            Intrinsics.throwNpe();
        }
        final CoroutinesInternalError reason = new CoroutinesInternalError(string, cause2);
        CoroutineExceptionHandlerKt.handleCoroutineException(this.getDelegate$kotlinx_coroutines_core().getContext(), reason);
    }
    
    public DispatchedTask(final int resumeMode) {
        this.resumeMode = resumeMode;
    }
}
