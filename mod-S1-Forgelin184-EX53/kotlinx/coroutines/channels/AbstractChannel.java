// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.channels;

import kotlinx.coroutines.internal.Symbol;
import kotlin.coroutines.ContinuationKt;
import kotlin.jvm.JvmName;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.Unit;
import kotlinx.coroutines.CancelHandler;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import kotlinx.coroutines.selects.SelectKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DebugStringsKt;
import java.util.concurrent.CancellationException;
import kotlin.DeprecationLevel;
import kotlin.Deprecated;
import kotlinx.coroutines.internal.LockFreeLinkedListKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlin.TypeCastException;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.Result;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0007IJKLMNOB\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u0016\u0010\u0016\u001a\u00020\u00192\u000e\u0010\u0017\u001a\n\u0018\u00010\u001aj\u0004\u0018\u0001`\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0010¢\u0006\u0002\b\u001dJ\b\u0010\u001e\u001a\u00020\u0019H\u0014J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000 H\u0004J\u0016\u0010!\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0002JR\u0010$\u001a\u00020\u0006\"\u0004\b\u0001\u0010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H%0'2$\u0010(\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010*\u0012\n\u0012\b\u0012\u0004\u0012\u0002H%0+\u0012\u0006\u0012\u0004\u0018\u00010*0)2\u0006\u0010,\u001a\u00020-H\u0002\u00f8\u0001\u0000¢\u0006\u0002\u0010.J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u000000H\u0086\u0002J\b\u00101\u001a\u00020\u0019H\u0014J\b\u00102\u001a\u00020\u0019H\u0014J\r\u00103\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u00104J\n\u00105\u001a\u0004\u0018\u00010*H\u0014J\u0016\u00106\u001a\u0004\u0018\u00010*2\n\u0010&\u001a\u0006\u0012\u0002\b\u00030'H\u0014J\u0011\u0010\"\u001a\u00028\u0000H\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u00107J\u001a\u00108\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0000¢\u0006\u0002\u00107J\u0013\u00109\u001a\u0004\u0018\u00018\u0000H\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u00107J\u0019\u0010:\u001a\u0004\u0018\u00018\u00002\b\u0010;\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0002\u0010<J\u0017\u0010=\u001a\u00028\u00002\b\u0010;\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0002\u0010<J\u001f\u0010>\u001a\u0002H%\"\u0004\b\u0001\u0010%2\u0006\u0010,\u001a\u00020-H\u0082@\u00f8\u0001\u0000¢\u0006\u0002\u0010?JH\u0010@\u001a\u00020\u0019\"\u0004\b\u0001\u0010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H%0'2\"\u0010(\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u0002H%0+\u0012\u0006\u0012\u0004\u0018\u00010*0)H\u0002\u00f8\u0001\u0000¢\u0006\u0002\u0010AJQ\u0010B\u001a\u00020\u0019\"\u0004\b\u0001\u0010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H%0'2(\u0010(\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u0002H%0+\u0012\u0006\u0012\u0004\u0018\u00010*0)H\u0002\u00f8\u0001\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010AJJ\u0010C\u001a\u00020\u0019\"\u0004\b\u0001\u0010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H%0'2$\u0010(\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u0002H%0+\u0012\u0006\u0012\u0004\u0018\u00010*0)H\u0002\u00f8\u0001\u0000¢\u0006\u0002\u0010AJ \u0010D\u001a\u00020\u00192\n\u0010E\u001a\u0006\u0012\u0002\b\u00030F2\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030#H\u0002J\u0010\u0010G\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010HH\u0014R\u0014\u0010\u0005\u001a\u00020\u00068DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\u0006X¤\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\bR\u0012\u0010\n\u001a\u00020\u0006X¤\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\bR\u0011\u0010\f\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u000e8VX\u0096\u0004\u00f8\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0010R\u0019\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000e8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006P" }, d2 = { "Lkotlinx/coroutines/channels/AbstractChannel;", "E", "Lkotlinx/coroutines/channels/AbstractSendChannel;", "Lkotlinx/coroutines/channels/Channel;", "()V", "hasReceiveOrClosed", "", "getHasReceiveOrClosed", "()Z", "isBufferAlwaysEmpty", "isBufferEmpty", "isClosedForReceive", "isEmpty", "onReceive", "Lkotlinx/coroutines/selects/SelectClause1;", "getOnReceive", "()Lkotlinx/coroutines/selects/SelectClause1;", "onReceiveOrClosed", "Lkotlinx/coroutines/channels/ValueOrClosed;", "getOnReceiveOrClosed", "onReceiveOrNull", "getOnReceiveOrNull", "cancel", "cause", "", "", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cancelInternal", "cancelInternal$kotlinx_coroutines_core", "cleanupSendQueueOnCancel", "describeTryPoll", "Lkotlinx/coroutines/channels/AbstractChannel$TryPollDesc;", "enqueueReceive", "receive", "Lkotlinx/coroutines/channels/Receive;", "enqueueReceiveSelect", "R", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "receiveMode", "", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;I)Z", "iterator", "Lkotlinx/coroutines/channels/ChannelIterator;", "onReceiveDequeued", "onReceiveEnqueued", "poll", "()Ljava/lang/Object;", "pollInternal", "pollSelectInternal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveOrClosed", "receiveOrNull", "receiveOrNullResult", "result", "(Ljava/lang/Object;)Ljava/lang/Object;", "receiveResult", "receiveSuspend", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerSelectReceive", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "registerSelectReceiveOrClosed", "registerSelectReceiveOrNull", "removeReceiveOnCancel", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "takeFirstReceiveOrPeekClosed", "Lkotlinx/coroutines/channels/ReceiveOrClosed;", "IdempotentTokenValue", "Itr", "ReceiveElement", "ReceiveHasNext", "ReceiveSelect", "RemoveReceiveOnCancel", "TryPollDesc", "kotlinx-coroutines-core" })
public abstract class AbstractChannel<E> extends AbstractSendChannel<E> implements Channel<E>
{
    protected abstract boolean isBufferAlwaysEmpty();
    
    protected abstract boolean isBufferEmpty();
    
    @Nullable
    protected Object pollInternal() {
        while (true) {
            final Send takeFirstSendOrPeekClosed = this.takeFirstSendOrPeekClosed();
            if (takeFirstSendOrPeekClosed == null) {
                return AbstractChannelKt.POLL_FAILED;
            }
            final Send send = takeFirstSendOrPeekClosed;
            final Object token = send.tryResumeSend(null);
            if (token != null) {
                send.completeResumeSend(token);
                return send.getPollResult();
            }
        }
    }
    
    @Nullable
    protected Object pollSelectInternal(@NotNull final SelectInstance<?> select) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        final TryPollDesc pollOp = this.describeTryPoll();
        final Object failure = select.performAtomicTrySelect(pollOp);
        if (failure != null) {
            return failure;
        }
        final Send send2;
        final Send send = send2 = (Send)((LockFreeLinkedListNode.RemoveFirstDesc)pollOp).getResult();
        final Object resumeToken = pollOp.resumeToken;
        if (resumeToken == null) {
            Intrinsics.throwNpe();
        }
        send2.completeResumeSend(resumeToken);
        return pollOp.pollResult;
    }
    
    protected final boolean getHasReceiveOrClosed() {
        return this.getQueue().getNextNode() instanceof ReceiveOrClosed;
    }
    
    @Override
    public final boolean isClosedForReceive() {
        return this.getClosedForReceive() != null && this.isBufferEmpty();
    }
    
    @Override
    public final boolean isEmpty() {
        return !(this.getQueue().getNextNode() instanceof Send) && this.isBufferEmpty();
    }
    
    @Nullable
    @Override
    public final Object receive(@NotNull final Continuation<? super E> $completion) {
        final Object result = this.pollInternal();
        if (result != AbstractChannelKt.POLL_FAILED) {
            return this.receiveResult(result);
        }
        return this.receiveSuspend(0, (Continuation<? super Object>)$completion);
    }
    
    private final E receiveResult(final Object result) {
        if (result instanceof Closed) {
            throw StackTraceRecoveryKt.recoverStackTrace(((Closed)result).getReceiveException());
        }
        return (E)result;
    }
    
    @Nullable
    final /* synthetic */  <R> Object receiveSuspend(final int receiveMode, @NotNull final Continuation<? super R> $completion) {
        final int $i$f$suspendAtomicCancellableCoroutine = 0;
        final Continuation uCont$iv = $completion;
        final int n = 0;
        final CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont$iv), 0);
        final CancellableContinuation cont = cancellable$iv;
        final int n2 = 0;
        final ReceiveElement receive = new ReceiveElement(cont, receiveMode);
        while (true) {
            while (!this.enqueueReceive(receive)) {
                final Object result = this.pollInternal();
                if (result instanceof Closed) {
                    receive.resumeReceiveClosed((Closed)result);
                }
                else {
                    if (result == AbstractChannelKt.POLL_FAILED) {
                        continue;
                    }
                    final Continuation continuation = cont;
                    final Object resumeValue = receive.resumeValue(result);
                    final Continuation continuation2 = continuation;
                    final Result.Companion companion = Result.Companion;
                    continuation2.resumeWith(Result.constructor-impl(resumeValue));
                }
                final Object result2 = cancellable$iv.getResult();
                if (result2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended($completion);
                }
                return result2;
            }
            this.removeReceiveOnCancel(cont, receive);
            continue;
        }
    }
    
    private final boolean enqueueReceive(final Receive<? super E> receive) {
        boolean b = false;
        Label_0219: {
            if (this.isBufferAlwaysEmpty()) {
                final LockFreeLinkedListNode this_$iv = this.getQueue();
                final int $i$f$addLastIfPrev = 0;
                while (true) {
                    final Object prev = this_$iv.getPrev();
                    if (prev == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                    }
                    final LockFreeLinkedListNode it;
                    final LockFreeLinkedListNode prev$iv = it = (LockFreeLinkedListNode)prev;
                    final int n = 0;
                    if (it instanceof Send) {
                        b = false;
                        break;
                    }
                    if (prev$iv.addNext(receive, this_$iv)) {
                        b = true;
                        break;
                    }
                }
            }
            else {
                final LockFreeLinkedListNode this_$iv = this.getQueue();
                final int $i$f$addLastIfPrevAndIf = 0;
                final LockFreeLinkedListNode this_$iv$iv = this_$iv;
                final int $i$f$makeCondAddOp = 0;
                final LockFreeLinkedListNode.CondAddOp condAdd$iv = new LockFreeLinkedListNode.CondAddOp(receive, receive, this) {
                    @Nullable
                    @Override
                    public Object prepare(@NotNull final LockFreeLinkedListNode affected) {
                        Intrinsics.checkParameterIsNotNull(affected, "affected");
                        final int n = 0;
                        return this.this$0.isBufferEmpty() ? null : LockFreeLinkedListKt.getCONDITION_FALSE();
                    }
                };
                while (true) {
                    final Object prev2 = this_$iv.getPrev();
                    if (prev2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                    }
                    final LockFreeLinkedListNode it2;
                    final LockFreeLinkedListNode prev$iv = it2 = (LockFreeLinkedListNode)prev2;
                    final int n2 = 0;
                    if (it2 instanceof Send) {
                        b = false;
                        break;
                    }
                    switch (prev$iv.tryCondAddNext(receive, this_$iv, condAdd$iv)) {
                        case 1: {
                            b = true;
                            break Label_0219;
                        }
                        case 2: {
                            b = false;
                            break Label_0219;
                        }
                        default: {
                            continue;
                        }
                    }
                }
            }
        }
        final boolean result = b;
        if (result) {
            this.onReceiveEnqueued();
        }
        return result;
    }
    
    @Nullable
    @Override
    public final Object receiveOrNull(@NotNull final Continuation<? super E> $completion) {
        final Object result = this.pollInternal();
        if (result != AbstractChannelKt.POLL_FAILED) {
            return this.receiveOrNullResult(result);
        }
        return this.receiveSuspend(1, (Continuation<? super Object>)$completion);
    }
    
    private final E receiveOrNullResult(final Object result) {
        if (!(result instanceof Closed)) {
            return (E)result;
        }
        if (((Closed)result).closeCause != null) {
            throw StackTraceRecoveryKt.recoverStackTrace(((Closed)result).closeCause);
        }
        return null;
    }
    
    @Nullable
    @Override
    public final Object receiveOrClosed(@NotNull final Continuation<? super ValueOrClosed<? extends E>> $completion) {
        final Object result = this.pollInternal();
        if (result != AbstractChannelKt.POLL_FAILED) {
            final Object $this$toResult$iv = result;
            final int $i$f$toResult = 0;
            Object v;
            if ($this$toResult$iv instanceof Closed) {
                final ValueOrClosed.Companion companion = ValueOrClosed.Companion;
                final Throwable cause$iv$iv = ((Closed)$this$toResult$iv).closeCause;
                final int $i$f$closed$kotlinx_coroutines_core = 0;
                v = ValueOrClosed.constructor-impl(new ValueOrClosed.Closed(cause$iv$iv));
            }
            else {
                final ValueOrClosed.Companion companion2 = ValueOrClosed.Companion;
                final Object value$iv$iv = $this$toResult$iv;
                final int $i$f$value$kotlinx_coroutines_core = 0;
                v = ValueOrClosed.constructor-impl(value$iv$iv);
            }
            return ValueOrClosed.box-impl(v);
        }
        return this.receiveSuspend(2, (Continuation<? super Object>)$completion);
    }
    
    @Nullable
    @Override
    public final E poll() {
        final Object result = this.pollInternal();
        return (result == AbstractChannelKt.POLL_FAILED) ? null : this.receiveOrNullResult(result);
    }
    
    @Override
    public final void cancel(@Nullable final CancellationException cause) {
        this.cancelInternal$kotlinx_coroutines_core((cause != null) ? ((Throwable)cause) : ((Throwable)new CancellationException(DebugStringsKt.getClassSimpleName(this) + " was cancelled")));
    }
    
    public boolean cancelInternal$kotlinx_coroutines_core(@Nullable final Throwable cause) {
        final boolean it = this.close(cause);
        final int n = 0;
        this.cleanupSendQueueOnCancel();
        return it;
    }
    
    protected void cleanupSendQueueOnCancel() {
        final Closed<?> closedForSend = this.getClosedForSend();
        if (closedForSend == null) {
            throw new IllegalStateException("Cannot happen".toString());
        }
        final Closed closed = closedForSend;
        while (true) {
            final Send takeFirstSendOrPeekClosed = this.takeFirstSendOrPeekClosed();
            if (takeFirstSendOrPeekClosed == null) {
                throw new IllegalStateException("Cannot happen".toString());
            }
            final Send send = takeFirstSendOrPeekClosed;
            if (send instanceof Closed) {
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    final int n = 0;
                    if (send != closed) {
                        throw new AssertionError();
                    }
                }
                return;
            }
            send.resumeSendClosed(closed);
        }
    }
    
    @NotNull
    @Override
    public final ChannelIterator<E> iterator() {
        return new Itr<E>(this);
    }
    
    @NotNull
    protected final TryPollDesc<E> describeTryPoll() {
        return new TryPollDesc<E>(this.getQueue());
    }
    
    @NotNull
    @Override
    public final SelectClause1<E> getOnReceive() {
        return (SelectClause1<E>)new AbstractChannel$onReceive.AbstractChannel$onReceive$1(this);
    }
    
    private final <R> void registerSelectReceive(final SelectInstance<? super R> select, final Function2<? super E, ? super Continuation<? super R>, ?> block) {
        while (!select.isSelected()) {
            if (this.isEmpty()) {
                if (block == null) {
                    throw new TypeCastException("null cannot be cast to non-null type suspend (kotlin.Any?) -> R");
                }
                if (this.enqueueReceiveSelect((SelectInstance<? super Object>)select, (Function2<Object, ? super Continuation<? super Object>, ?>)block, 0)) {
                    return;
                }
                continue;
            }
            else {
                final Object pollResult = this.pollSelectInternal(select);
                if (pollResult == SelectKt.getALREADY_SELECTED()) {
                    return;
                }
                if (pollResult == AbstractChannelKt.POLL_FAILED) {
                    continue;
                }
                if (pollResult instanceof Closed) {
                    throw StackTraceRecoveryKt.recoverStackTrace(((Closed)pollResult).getReceiveException());
                }
                UndispatchedKt.startCoroutineUnintercepted((Function2<? super Object, ? super Continuation<? super Object>, ?>)block, pollResult, select.getCompletion());
            }
        }
    }
    
    @NotNull
    @Override
    public final SelectClause1<E> getOnReceiveOrNull() {
        return (SelectClause1<E>)new AbstractChannel$onReceiveOrNull.AbstractChannel$onReceiveOrNull$1(this);
    }
    
    private final <R> void registerSelectReceiveOrNull(final SelectInstance<? super R> select, final Function2<? super E, ? super Continuation<? super R>, ?> block) {
        while (!select.isSelected()) {
            if (this.isEmpty()) {
                if (block == null) {
                    throw new TypeCastException("null cannot be cast to non-null type suspend (kotlin.Any?) -> R");
                }
                if (this.enqueueReceiveSelect((SelectInstance<? super Object>)select, (Function2<Object, ? super Continuation<? super Object>, ?>)block, 1)) {
                    return;
                }
                continue;
            }
            else {
                final Object pollResult = this.pollSelectInternal(select);
                if (pollResult == SelectKt.getALREADY_SELECTED()) {
                    return;
                }
                if (pollResult == AbstractChannelKt.POLL_FAILED) {
                    continue;
                }
                if (!(pollResult instanceof Closed)) {
                    UndispatchedKt.startCoroutineUnintercepted((Function2<? super Object, ? super Continuation<? super Object>, ?>)block, pollResult, select.getCompletion());
                    return;
                }
                if (((Closed)pollResult).closeCause == null) {
                    if (select.trySelect(null)) {
                        UndispatchedKt.startCoroutineUnintercepted((Function2<? super Object, ? super Continuation<? super Object>, ?>)block, (Object)null, select.getCompletion());
                    }
                    return;
                }
                throw StackTraceRecoveryKt.recoverStackTrace(((Closed)pollResult).closeCause);
            }
        }
    }
    
    @NotNull
    @Override
    public SelectClause1<ValueOrClosed<E>> getOnReceiveOrClosed() {
        return (SelectClause1<ValueOrClosed<E>>)new AbstractChannel$onReceiveOrClosed.AbstractChannel$onReceiveOrClosed$1(this);
    }
    
    private final <R> void registerSelectReceiveOrClosed(final SelectInstance<? super R> select, final Function2<? super ValueOrClosed<? extends E>, ? super Continuation<? super R>, ?> block) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_1         /* select */
        //     2: invokeinterface kotlinx/coroutines/selects/SelectInstance.isSelected:()Z
        //     7: ifeq            11
        //    10: return         
        //    11: aload_0         /* this */
        //    12: invokevirtual   kotlinx/coroutines/channels/AbstractChannel.isEmpty:()Z
        //    15: ifeq            44
        //    18: aload_0         /* this */
        //    19: aload_1         /* select */
        //    20: aload_2         /* block */
        //    21: dup            
        //    22: ifnonnull       36
        //    25: new             Lkotlin/TypeCastException;
        //    28: dup            
        //    29: ldc_w           "null cannot be cast to non-null type suspend (kotlin.Any?) -> R"
        //    32: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    35: athrow         
        //    36: iconst_2       
        //    37: invokespecial   kotlinx/coroutines/channels/AbstractChannel.enqueueReceiveSelect:(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;I)Z
        //    40: ifeq            167
        //    43: return         
        //    44: aload_0         /* this */
        //    45: aload_1         /* select */
        //    46: invokevirtual   kotlinx/coroutines/channels/AbstractChannel.pollSelectInternal:(Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;
        //    49: astore_3        /* pollResult */
        //    50: nop            
        //    51: aload_3         /* pollResult */
        //    52: invokestatic    kotlinx/coroutines/selects/SelectKt.getALREADY_SELECTED:()Ljava/lang/Object;
        //    55: if_acmpne       59
        //    58: return         
        //    59: aload_3         /* pollResult */
        //    60: getstatic       kotlinx/coroutines/channels/AbstractChannelKt.POLL_FAILED:Ljava/lang/Object;
        //    63: if_acmpne       69
        //    66: goto            167
        //    69: aload_3         /* pollResult */
        //    70: instanceof      Lkotlinx/coroutines/channels/Closed;
        //    73: ifeq            129
        //    76: aload_2         /* block */
        //    77: getstatic       kotlinx/coroutines/channels/ValueOrClosed.Companion:Lkotlinx/coroutines/channels/ValueOrClosed$Companion;
        //    80: astore          4
        //    82: aload_3         /* pollResult */
        //    83: checkcast       Lkotlinx/coroutines/channels/Closed;
        //    86: getfield        kotlinx/coroutines/channels/Closed.closeCause:Ljava/lang/Throwable;
        //    89: astore          5
        //    91: astore          7
        //    93: iconst_0       
        //    94: istore          $i$f$closed$kotlinx_coroutines_core
        //    96: new             Lkotlinx/coroutines/channels/ValueOrClosed$Closed;
        //    99: dup            
        //   100: aload           cause$iv
        //   102: invokespecial   kotlinx/coroutines/channels/ValueOrClosed$Closed.<init>:(Ljava/lang/Throwable;)V
        //   105: invokestatic    kotlinx/coroutines/channels/ValueOrClosed.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   108: astore          8
        //   110: aload           7
        //   112: aload           8
        //   114: invokestatic    kotlinx/coroutines/channels/ValueOrClosed.box-impl:(Ljava/lang/Object;)Lkotlinx/coroutines/channels/ValueOrClosed;
        //   117: aload_1         /* select */
        //   118: invokeinterface kotlinx/coroutines/selects/SelectInstance.getCompletion:()Lkotlin/coroutines/Continuation;
        //   123: invokestatic    kotlinx/coroutines/intrinsics/UndispatchedKt.startCoroutineUnintercepted:(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V
        //   126: goto            167
        //   129: aload_2         /* block */
        //   130: getstatic       kotlinx/coroutines/channels/ValueOrClosed.Companion:Lkotlinx/coroutines/channels/ValueOrClosed$Companion;
        //   133: astore          4
        //   135: aload_3         /* pollResult */
        //   136: astore          5
        //   138: astore          7
        //   140: iconst_0       
        //   141: istore          $i$f$value$kotlinx_coroutines_core
        //   143: aload           value$iv
        //   145: invokestatic    kotlinx/coroutines/channels/ValueOrClosed.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   148: astore          8
        //   150: aload           7
        //   152: aload           8
        //   154: invokestatic    kotlinx/coroutines/channels/ValueOrClosed.box-impl:(Ljava/lang/Object;)Lkotlinx/coroutines/channels/ValueOrClosed;
        //   157: aload_1         /* select */
        //   158: invokeinterface kotlinx/coroutines/selects/SelectInstance.getCompletion:()Lkotlin/coroutines/Continuation;
        //   163: invokestatic    kotlinx/coroutines/intrinsics/UndispatchedKt.startCoroutineUnintercepted:(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V
        //   166: return         
        //   167: goto            0
        //    Signature:
        //  <R:Ljava/lang/Object;>(Lkotlinx/coroutines/selects/SelectInstance<-TR;>;Lkotlin/jvm/functions/Function2<-Lkotlinx/coroutines/channels/ValueOrClosed<+TE;>;-Lkotlin/coroutines/Continuation<-TR;>;*>;)V [from metadata: <R:Ljava/lang/Object;>(Lkotlinx/coroutines/selects/SelectInstance<-TR;>;Lkotlin/jvm/functions/Function2<-Lkotlinx/coroutines/channels/ValueOrClosed<+TE;>;-Lkotlin/coroutines/Continuation<-TR;>;+Ljava/lang/Object;>;)V]
        //  
        //    StackMapTable: 00 08 00 0A FF 00 18 00 03 07 00 02 07 00 A1 07 01 B9 00 03 07 00 02 07 00 A1 07 01 B9 07 FC 00 0E 07 00 8D 09 3B FA 00 25
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final <R> boolean enqueueReceiveSelect(final SelectInstance<? super R> select, final Function2<Object, ? super Continuation<? super R>, ?> block, final int receiveMode) {
        final ReceiveSelect node = new ReceiveSelect((AbstractChannel<Object>)this, (SelectInstance<? super Object>)select, block, receiveMode);
        final boolean result = this.enqueueReceive(node);
        if (result) {
            select.disposeOnSelect(node);
        }
        return result;
    }
    
    @Nullable
    @Override
    protected ReceiveOrClosed<E> takeFirstReceiveOrPeekClosed() {
        final ReceiveOrClosed it;
        final ReceiveOrClosed<E> receiveOrClosed = it = super.takeFirstReceiveOrPeekClosed();
        final int n = 0;
        if (it != null && !(it instanceof Closed)) {
            this.onReceiveDequeued();
        }
        return receiveOrClosed;
    }
    
    protected void onReceiveEnqueued() {
    }
    
    protected void onReceiveDequeued() {
    }
    
    private final void removeReceiveOnCancel(final CancellableContinuation<?> cont, final Receive<?> receive) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: new             Lkotlinx/coroutines/channels/AbstractChannel$RemoveReceiveOnCancel;
        //     4: dup            
        //     5: aload_0         /* this */
        //     6: aload_2         /* receive */
        //     7: invokespecial   kotlinx/coroutines/channels/AbstractChannel$RemoveReceiveOnCancel.<init>:(Lkotlinx/coroutines/channels/AbstractChannel;Lkotlinx/coroutines/channels/Receive;)V
        //    10: checkcast       Lkotlinx/coroutines/CancelHandlerBase;
        //    13: astore_3       
        //    14: astore          5
        //    16: iconst_0       
        //    17: istore          $i$f$getAsHandler
        //    19: aload_3         /* $this$asHandler$iv */
        //    20: checkcast       Lkotlin/jvm/functions/Function1;
        //    23: astore          6
        //    25: aload           5
        //    27: aload           6
        //    29: invokeinterface kotlinx/coroutines/CancellableContinuation.invokeOnCancellation:(Lkotlin/jvm/functions/Function1;)V
        //    34: return         
        //    Signature:
        //  (Lkotlinx/coroutines/CancellableContinuation<*>;Lkotlinx/coroutines/channels/Receive<*>;)V
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0004\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003H\u0014R\u0016\u0010\b\u001a\u0004\u0018\u00018\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012" }, d2 = { "Lkotlinx/coroutines/channels/AbstractChannel$TryPollDesc;", "E", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "Lkotlinx/coroutines/channels/Send;", "Lkotlinx/coroutines/internal/RemoveFirstDesc;", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "(Lkotlinx/coroutines/internal/LockFreeLinkedListHead;)V", "pollResult", "Ljava/lang/Object;", "resumeToken", "", "failure", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "validatePrepared", "", "node", "kotlinx-coroutines-core" })
    protected static final class TryPollDesc<E> extends RemoveFirstDesc<Send>
    {
        @JvmField
        @Nullable
        public Object resumeToken;
        @JvmField
        @Nullable
        public E pollResult;
        
        @Nullable
        @Override
        protected Object failure(@NotNull final LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            return (affected instanceof Closed) ? affected : ((affected instanceof Send) ? null : AbstractChannelKt.POLL_FAILED);
        }
        
        protected boolean validatePrepared(@NotNull final Send node) {
            Intrinsics.checkParameterIsNotNull(node, "node");
            final Object tryResumeSend = node.tryResumeSend(this);
            if (tryResumeSend != null) {
                final Object token = tryResumeSend;
                this.resumeToken = token;
                this.pollResult = (E)node.getPollResult();
                return true;
            }
            return false;
        }
        
        public TryPollDesc(@NotNull final LockFreeLinkedListHead queue) {
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            super(queue);
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b" }, d2 = { "Lkotlinx/coroutines/channels/AbstractChannel$RemoveReceiveOnCancel;", "Lkotlinx/coroutines/CancelHandler;", "receive", "Lkotlinx/coroutines/channels/Receive;", "(Lkotlinx/coroutines/channels/AbstractChannel;Lkotlinx/coroutines/channels/Receive;)V", "invoke", "", "cause", "", "toString", "", "kotlinx-coroutines-core" })
    private final class RemoveReceiveOnCancel extends CancelHandler
    {
        private final Receive<?> receive;
        
        @Override
        public void invoke(@Nullable final Throwable cause) {
            if (this.receive.remove()) {
                AbstractChannel.this.onReceiveDequeued();
            }
        }
        
        @NotNull
        @Override
        public String toString() {
            return "RemoveReceiveOnCancel[" + this.receive + ']';
        }
        
        public RemoveReceiveOnCancel(final Receive<?> receive) {
            Intrinsics.checkParameterIsNotNull(receive, "receive");
            this.receive = receive;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0011\u0010\u000e\u001a\u00020\u000fH\u0096B\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0010J\u0012\u0010\u0011\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0011\u0010\u0012\u001a\u00020\u000fH\u0082@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0013\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\u000bR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014" }, d2 = { "Lkotlinx/coroutines/channels/AbstractChannel$Itr;", "E", "Lkotlinx/coroutines/channels/ChannelIterator;", "channel", "Lkotlinx/coroutines/channels/AbstractChannel;", "(Lkotlinx/coroutines/channels/AbstractChannel;)V", "getChannel", "()Lkotlinx/coroutines/channels/AbstractChannel;", "result", "", "getResult", "()Ljava/lang/Object;", "setResult", "(Ljava/lang/Object;)V", "hasNext", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasNextResult", "hasNextSuspend", "next", "kotlinx-coroutines-core" })
    private static final class Itr<E> implements ChannelIterator<E>
    {
        @Nullable
        private Object result;
        @NotNull
        private final AbstractChannel<E> channel;
        
        @Nullable
        public final Object getResult() {
            return this.result;
        }
        
        public final void setResult(@Nullable final Object <set-?>) {
            this.result = <set-?>;
        }
        
        @Nullable
        @Override
        public Object hasNext(@NotNull final Continuation<? super Boolean> $completion) {
            if (this.result != AbstractChannelKt.POLL_FAILED) {
                return Boxing.boxBoolean(this.hasNextResult(this.result));
            }
            this.result = this.channel.pollInternal();
            if (this.result != AbstractChannelKt.POLL_FAILED) {
                return Boxing.boxBoolean(this.hasNextResult(this.result));
            }
            return this.hasNextSuspend($completion);
        }
        
        private final boolean hasNextResult(final Object result) {
            if (!(result instanceof Closed)) {
                return true;
            }
            if (((Closed)result).closeCause != null) {
                throw StackTraceRecoveryKt.recoverStackTrace(((Closed)result).getReceiveException());
            }
            return false;
        }
        
        @Nullable
        final /* synthetic */ Object hasNextSuspend(@NotNull final Continuation<? super Boolean> $completion) {
            final int $i$f$suspendAtomicCancellableCoroutine = 0;
            final Continuation uCont$iv = $completion;
            final int n = 0;
            final CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont$iv), 0);
            final CancellableContinuation cont = cancellable$iv;
            final int n2 = 0;
            final ReceiveHasNext receive = new ReceiveHasNext((Itr<E>)this, cont);
            while (true) {
                while (!this.getChannel().enqueueReceive(receive)) {
                    final Object result = this.getChannel().pollInternal();
                    this.setResult(result);
                    if (result instanceof Closed) {
                        if (((Closed)result).closeCause == null) {
                            final Continuation continuation = cont;
                            final Boolean boxBoolean = Boxing.boxBoolean(false);
                            final Continuation continuation2 = continuation;
                            final Result.Companion companion = Result.Companion;
                            continuation2.resumeWith(Result.constructor-impl(boxBoolean));
                        }
                        else {
                            final Continuation continuation3 = cont;
                            final Throwable receiveException = ((Closed)result).getReceiveException();
                            final Continuation continuation4 = continuation3;
                            final Result.Companion companion2 = Result.Companion;
                            continuation4.resumeWith(Result.constructor-impl(ResultKt.createFailure(receiveException)));
                        }
                    }
                    else {
                        if (result == AbstractChannelKt.POLL_FAILED) {
                            continue;
                        }
                        final Continuation continuation5 = cont;
                        final Boolean boxBoolean2 = Boxing.boxBoolean(true);
                        final Continuation continuation6 = continuation5;
                        final Result.Companion companion3 = Result.Companion;
                        continuation6.resumeWith(Result.constructor-impl(boxBoolean2));
                    }
                    final Object result2 = cancellable$iv.getResult();
                    if (result2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended($completion);
                    }
                    return result2;
                }
                this.getChannel().removeReceiveOnCancel(cont, receive);
                continue;
            }
        }
        
        @Override
        public E next() {
            final Object result = this.result;
            if (result instanceof Closed) {
                throw StackTraceRecoveryKt.recoverStackTrace(((Closed)result).getReceiveException());
            }
            if (result != AbstractChannelKt.POLL_FAILED) {
                this.result = AbstractChannelKt.POLL_FAILED;
                return (E)result;
            }
            throw new IllegalStateException("'hasNext' should be called prior to 'next' invocation");
        }
        
        @NotNull
        public final AbstractChannel<E> getChannel() {
            return this.channel;
        }
        
        public Itr(@NotNull final AbstractChannel<E> channel) {
            Intrinsics.checkParameterIsNotNull(channel, "channel");
            this.channel = channel;
            this.result = AbstractChannelKt.POLL_FAILED;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\u0014\u0010\f\u001a\u00020\n2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0016J\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00028\u0001¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0016J!\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00028\u00012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0002\u0010\u0016R\u0018\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017" }, d2 = { "Lkotlinx/coroutines/channels/AbstractChannel$ReceiveElement;", "E", "Lkotlinx/coroutines/channels/Receive;", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "receiveMode", "", "(Lkotlinx/coroutines/CancellableContinuation;I)V", "completeResumeReceive", "", "token", "resumeReceiveClosed", "closed", "Lkotlinx/coroutines/channels/Closed;", "resumeValue", "value", "(Ljava/lang/Object;)Ljava/lang/Object;", "toString", "", "tryResumeReceive", "idempotent", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx-coroutines-core" })
    private static final class ReceiveElement<E> extends Receive<E>
    {
        @JvmField
        @NotNull
        public final CancellableContinuation<Object> cont;
        @JvmField
        public final int receiveMode;
        
        @Nullable
        public final Object resumeValue(final E value) {
            return switch (this.receiveMode) {
                case 2 -> {
                    final ValueOrClosed.Companion this_$iv = ValueOrClosed.Companion;
                    final int $i$f$value$kotlinx_coroutines_core = 0;
                    yield ValueOrClosed.box-impl(ValueOrClosed.constructor-impl(value));
                }
                default -> value;
            };
        }
        
        @Nullable
        @Override
        public Object tryResumeReceive(final E value, @Nullable final Object idempotent) {
            return this.cont.tryResume(this.resumeValue(value), idempotent);
        }
        
        @Override
        public void completeResumeReceive(@NotNull final Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            this.cont.completeResume(token);
        }
        
        @Override
        public void resumeReceiveClosed(@NotNull final Closed<?> closed) {
            Intrinsics.checkParameterIsNotNull(closed, "closed");
            if (this.receiveMode == 1 && closed.closeCause == null) {
                final Continuation continuation = this.cont;
                final Object value = null;
                final Continuation continuation2 = continuation;
                final Result.Companion companion = Result.Companion;
                continuation2.resumeWith(Result.constructor-impl(value));
            }
            else if (this.receiveMode == 2) {
                final Continuation continuation3 = this.cont;
                final Closed $this$toResult$iv = closed;
                final int $i$f$toResult = 0;
                final ValueOrClosed.Companion companion2 = ValueOrClosed.Companion;
                final Throwable cause$iv$iv = $this$toResult$iv.closeCause;
                final int $i$f$closed$kotlinx_coroutines_core = 0;
                final ValueOrClosed<Object> box-impl = ValueOrClosed.box-impl(ValueOrClosed.constructor-impl(new ValueOrClosed.Closed(cause$iv$iv)));
                final Continuation continuation4 = continuation3;
                final Result.Companion companion3 = Result.Companion;
                continuation4.resumeWith(Result.constructor-impl(box-impl));
            }
            else {
                final Continuation continuation5 = this.cont;
                final Throwable receiveException = closed.getReceiveException();
                final Continuation continuation6 = continuation5;
                final Result.Companion companion4 = Result.Companion;
                continuation6.resumeWith(Result.constructor-impl(ResultKt.createFailure(receiveException)));
            }
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ReceiveElement[receiveMode=" + this.receiveMode + ']';
        }
        
        public ReceiveElement(@NotNull final CancellableContinuation<Object> cont, final int receiveMode) {
            Intrinsics.checkParameterIsNotNull(cont, "cont");
            this.cont = cont;
            this.receiveMode = receiveMode;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B!\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0014\u0010\r\u001a\u00020\n2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J!\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00028\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\u0015R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016" }, d2 = { "Lkotlinx/coroutines/channels/AbstractChannel$ReceiveHasNext;", "E", "Lkotlinx/coroutines/channels/Receive;", "iterator", "Lkotlinx/coroutines/channels/AbstractChannel$Itr;", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Lkotlinx/coroutines/channels/AbstractChannel$Itr;Lkotlinx/coroutines/CancellableContinuation;)V", "completeResumeReceive", "", "token", "", "resumeReceiveClosed", "closed", "Lkotlinx/coroutines/channels/Closed;", "toString", "", "tryResumeReceive", "value", "idempotent", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx-coroutines-core" })
    private static final class ReceiveHasNext<E> extends Receive<E>
    {
        @JvmField
        @NotNull
        public final Itr<E> iterator;
        @JvmField
        @NotNull
        public final CancellableContinuation<Boolean> cont;
        
        @Nullable
        @Override
        public Object tryResumeReceive(final E value, @Nullable final Object idempotent) {
            final Object token = this.cont.tryResume(true, idempotent);
            if (token != null) {
                if (idempotent != null) {
                    return new IdempotentTokenValue(token, value);
                }
                this.iterator.setResult(value);
            }
            return token;
        }
        
        @Override
        public void completeResumeReceive(@NotNull final Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            if (token instanceof IdempotentTokenValue) {
                this.iterator.setResult(((IdempotentTokenValue)token).value);
                this.cont.completeResume(((IdempotentTokenValue)token).token);
            }
            else {
                this.cont.completeResume(token);
            }
        }
        
        @Override
        public void resumeReceiveClosed(@NotNull final Closed<?> closed) {
            Intrinsics.checkParameterIsNotNull(closed, "closed");
            final Object token = (closed.closeCause == null) ? CancellableContinuation.DefaultImpls.tryResume$default(this.cont, false, null, 2, null) : this.cont.tryResumeWithException(StackTraceRecoveryKt.recoverStackTrace(closed.getReceiveException(), this.cont));
            if (token != null) {
                this.iterator.setResult(closed);
                this.cont.completeResume(token);
            }
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ReceiveHasNext";
        }
        
        public ReceiveHasNext(@NotNull final Itr<E> iterator, @NotNull final CancellableContinuation<? super Boolean> cont) {
            Intrinsics.checkParameterIsNotNull(iterator, "iterator");
            Intrinsics.checkParameterIsNotNull(cont, "cont");
            this.iterator = iterator;
            this.cont = (CancellableContinuation<Boolean>)cont;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u0001*\u0004\b\u0002\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u00032\u00020\u0004BR\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u0012$\u0010\t\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0012\u0006\u0010\r\u001a\u00020\u000e\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000bH\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\u0014\u0010\u0015\u001a\u00020\u00122\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J!\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00028\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\u001dR3\u0010\t\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006X\u0087\u0004\u00f8\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0010R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e" }, d2 = { "Lkotlinx/coroutines/channels/AbstractChannel$ReceiveSelect;", "R", "E", "Lkotlinx/coroutines/channels/Receive;", "Lkotlinx/coroutines/DisposableHandle;", "channel", "Lkotlinx/coroutines/channels/AbstractChannel;", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "receiveMode", "", "(Lkotlinx/coroutines/channels/AbstractChannel;Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;I)V", "Lkotlin/jvm/functions/Function2;", "completeResumeReceive", "", "token", "dispose", "resumeReceiveClosed", "closed", "Lkotlinx/coroutines/channels/Closed;", "toString", "", "tryResumeReceive", "value", "idempotent", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx-coroutines-core" })
    private static final class ReceiveSelect<R, E> extends Receive<E> implements DisposableHandle
    {
        @JvmField
        @NotNull
        public final AbstractChannel<E> channel;
        @JvmField
        @NotNull
        public final SelectInstance<R> select;
        @JvmField
        @NotNull
        public final Function2<Object, Continuation<? super R>, Object> block;
        @JvmField
        public final int receiveMode;
        
        @Nullable
        @Override
        public Object tryResumeReceive(final E value, @Nullable final Object idempotent) {
            Object null_VALUE;
            if (this.select.trySelect(idempotent)) {
                if ((null_VALUE = value) == null) {
                    null_VALUE = AbstractChannelKt.NULL_VALUE;
                }
            }
            else {
                null_VALUE = null;
            }
            return null_VALUE;
        }
        
        @Override
        public void completeResumeReceive(@NotNull final Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            final Symbol this_$iv = AbstractChannelKt.NULL_VALUE;
            final int $i$f$unbox = 0;
            final Object value = (token == this_$iv) ? null : token;
            final Function2<Object, Continuation<? super R>, Object> block = this.block;
            Object box-impl;
            if (this.receiveMode == 2) {
                final ValueOrClosed.Companion companion = ValueOrClosed.Companion;
                final int $i$f$value$kotlinx_coroutines_core = 0;
                box-impl = ValueOrClosed.box-impl(ValueOrClosed.constructor-impl(value));
            }
            else {
                box-impl = value;
            }
            ContinuationKt.startCoroutine((Function2<? super Object, ? super Continuation<? super Object>, ?>)block, box-impl, (Continuation<? super Object>)this.select.getCompletion());
        }
        
        @Override
        public void resumeReceiveClosed(@NotNull final Closed<?> closed) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "closed"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_0         /* this */
            //     7: getfield        kotlinx/coroutines/channels/AbstractChannel$ReceiveSelect.select:Lkotlinx/coroutines/selects/SelectInstance;
            //    10: aconst_null    
            //    11: invokeinterface kotlinx/coroutines/selects/SelectInstance.trySelect:(Ljava/lang/Object;)Z
            //    16: ifne            20
            //    19: return         
            //    20: aload_0         /* this */
            //    21: getfield        kotlinx/coroutines/channels/AbstractChannel$ReceiveSelect.receiveMode:I
            //    24: tableswitch {
            //                0: 52
            //                1: 121
            //                2: 68
            //          default: 161
            //        }
            //    52: aload_0         /* this */
            //    53: getfield        kotlinx/coroutines/channels/AbstractChannel$ReceiveSelect.select:Lkotlinx/coroutines/selects/SelectInstance;
            //    56: aload_1         /* closed */
            //    57: invokevirtual   kotlinx/coroutines/channels/Closed.getReceiveException:()Ljava/lang/Throwable;
            //    60: invokeinterface kotlinx/coroutines/selects/SelectInstance.resumeSelectCancellableWithException:(Ljava/lang/Throwable;)V
            //    65: goto            161
            //    68: aload_0         /* this */
            //    69: getfield        kotlinx/coroutines/channels/AbstractChannel$ReceiveSelect.block:Lkotlin/jvm/functions/Function2;
            //    72: getstatic       kotlinx/coroutines/channels/ValueOrClosed.Companion:Lkotlinx/coroutines/channels/ValueOrClosed$Companion;
            //    75: astore_2       
            //    76: aload_1         /* closed */
            //    77: getfield        kotlinx/coroutines/channels/Closed.closeCause:Ljava/lang/Throwable;
            //    80: astore_3       
            //    81: astore          5
            //    83: iconst_0       
            //    84: istore          $i$f$closed$kotlinx_coroutines_core
            //    86: new             Lkotlinx/coroutines/channels/ValueOrClosed$Closed;
            //    89: dup            
            //    90: aload_3         /* cause$iv */
            //    91: invokespecial   kotlinx/coroutines/channels/ValueOrClosed$Closed.<init>:(Ljava/lang/Throwable;)V
            //    94: invokestatic    kotlinx/coroutines/channels/ValueOrClosed.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
            //    97: astore          6
            //    99: aload           5
            //   101: aload           6
            //   103: invokestatic    kotlinx/coroutines/channels/ValueOrClosed.box-impl:(Ljava/lang/Object;)Lkotlinx/coroutines/channels/ValueOrClosed;
            //   106: aload_0         /* this */
            //   107: getfield        kotlinx/coroutines/channels/AbstractChannel$ReceiveSelect.select:Lkotlinx/coroutines/selects/SelectInstance;
            //   110: invokeinterface kotlinx/coroutines/selects/SelectInstance.getCompletion:()Lkotlin/coroutines/Continuation;
            //   115: invokestatic    kotlin/coroutines/ContinuationKt.startCoroutine:(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V
            //   118: goto            161
            //   121: aload_1         /* closed */
            //   122: getfield        kotlinx/coroutines/channels/Closed.closeCause:Ljava/lang/Throwable;
            //   125: ifnonnull       148
            //   128: aload_0         /* this */
            //   129: getfield        kotlinx/coroutines/channels/AbstractChannel$ReceiveSelect.block:Lkotlin/jvm/functions/Function2;
            //   132: aconst_null    
            //   133: aload_0         /* this */
            //   134: getfield        kotlinx/coroutines/channels/AbstractChannel$ReceiveSelect.select:Lkotlinx/coroutines/selects/SelectInstance;
            //   137: invokeinterface kotlinx/coroutines/selects/SelectInstance.getCompletion:()Lkotlin/coroutines/Continuation;
            //   142: invokestatic    kotlin/coroutines/ContinuationKt.startCoroutine:(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V
            //   145: goto            161
            //   148: aload_0         /* this */
            //   149: getfield        kotlinx/coroutines/channels/AbstractChannel$ReceiveSelect.select:Lkotlinx/coroutines/selects/SelectInstance;
            //   152: aload_1         /* closed */
            //   153: invokevirtual   kotlinx/coroutines/channels/Closed.getReceiveException:()Ljava/lang/Throwable;
            //   156: invokeinterface kotlinx/coroutines/selects/SelectInstance.resumeSelectCancellableWithException:(Ljava/lang/Throwable;)V
            //   161: return         
            //    Signature:
            //  (Lkotlinx/coroutines/channels/Closed<*>;)V
            //    StackMapTable: 00 06 14 1F 0F 34 1A 0C
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
            //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
            //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
            //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
            //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
            //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @Override
        public void dispose() {
            if (this.remove()) {
                this.channel.onReceiveDequeued();
            }
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ReceiveSelect[" + this.select + ",receiveMode=" + this.receiveMode + ']';
        }
        
        public ReceiveSelect(@NotNull final AbstractChannel<E> channel, @NotNull final SelectInstance<? super R> select, @NotNull final Function2<Object, ? super Continuation<? super R>, ?> block, final int receiveMode) {
            Intrinsics.checkParameterIsNotNull(channel, "channel");
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            this.channel = channel;
            this.select = (SelectInstance<R>)select;
            this.block = (Function2<Object, Continuation<? super R>, Object>)block;
            this.receiveMode = receiveMode;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0002\u0010\u0005R\u0010\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00028\u00018\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007" }, d2 = { "Lkotlinx/coroutines/channels/AbstractChannel$IdempotentTokenValue;", "E", "", "token", "value", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Ljava/lang/Object;", "kotlinx-coroutines-core" })
    private static final class IdempotentTokenValue<E>
    {
        @JvmField
        @NotNull
        public final Object token;
        @JvmField
        public final E value;
        
        public IdempotentTokenValue(@NotNull final Object token, final E value) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            this.token = token;
            this.value = value;
        }
    }
}
