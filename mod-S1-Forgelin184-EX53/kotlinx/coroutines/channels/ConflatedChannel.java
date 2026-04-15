// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.channels;

import kotlinx.coroutines.selects.SelectKt;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlinx.coroutines.selects.SelectInstance;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0002J\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0011J!\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u00002\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0014¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0014J\u001b\u0010\u0019\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a2\u0006\u0010\u0010\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006¨\u0006\u001c" }, d2 = { "Lkotlinx/coroutines/channels/ConflatedChannel;", "E", "Lkotlinx/coroutines/channels/AbstractChannel;", "()V", "isBufferAlwaysEmpty", "", "()Z", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "conflatePreviousSendBuffered", "", "node", "Lkotlinx/coroutines/channels/AbstractSendChannel$SendBuffered;", "offerInternal", "", "element", "(Ljava/lang/Object;)Ljava/lang/Object;", "offerSelectInternal", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "onClosedIdempotent", "closed", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "sendConflated", "Lkotlinx/coroutines/channels/ReceiveOrClosed;", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/ReceiveOrClosed;", "kotlinx-coroutines-core" })
public class ConflatedChannel<E> extends AbstractChannel<E>
{
    @Override
    protected final boolean isBufferAlwaysEmpty() {
        return true;
    }
    
    @Override
    protected final boolean isBufferEmpty() {
        return true;
    }
    
    @Override
    protected final boolean isBufferAlwaysFull() {
        return false;
    }
    
    @Override
    protected final boolean isBufferFull() {
        return false;
    }
    
    @Override
    protected void onClosedIdempotent(@NotNull final LockFreeLinkedListNode closed) {
        Intrinsics.checkParameterIsNotNull(closed, "closed");
        LockFreeLinkedListNode prevNode;
        if (!((prevNode = closed.getPrevNode()) instanceof SendBuffered)) {
            prevNode = null;
        }
        final SendBuffered sendBuffered = (SendBuffered)prevNode;
        if (sendBuffered != null) {
            final SendBuffered lastBuffered = sendBuffered;
            final int n = 0;
            this.conflatePreviousSendBuffered(lastBuffered);
        }
    }
    
    private final ReceiveOrClosed<?> sendConflated(final E element) {
        final SendBuffered node = new SendBuffered((E)element);
        final LockFreeLinkedListNode this_$iv = this.getQueue();
        final int $i$f$addLastIfPrev = 0;
        LockFreeLinkedListNode prev$iv;
        do {
            final Object prev2 = this_$iv.getPrev();
            if (prev2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            final LockFreeLinkedListNode prev;
            prev$iv = (prev = (LockFreeLinkedListNode)prev2);
            final int n = 0;
            if (prev instanceof ReceiveOrClosed) {
                return (ReceiveOrClosed)prev;
            }
            if (!true) {
                break;
            }
        } while (!prev$iv.addNext(node, this_$iv));
        this.conflatePreviousSendBuffered(node);
        return null;
    }
    
    private final void conflatePreviousSendBuffered(final SendBuffered<? extends E> node) {
        for (LockFreeLinkedListNode prev = node.getPrevNode(); prev instanceof SendBuffered; prev = prev.getPrevNode()) {
            if (!prev.remove()) {
                prev.helpRemove();
            }
        }
    }
    
    @NotNull
    @Override
    protected Object offerInternal(final E element) {
        while (true) {
            final Object result = super.offerInternal(element);
            if (result == AbstractChannelKt.OFFER_SUCCESS) {
                return AbstractChannelKt.OFFER_SUCCESS;
            }
            if (result == AbstractChannelKt.OFFER_FAILED) {
                final ReceiveOrClosed sendResult = this.sendConflated(element);
                if (sendResult == null) {
                    return AbstractChannelKt.OFFER_SUCCESS;
                }
                if (sendResult instanceof Closed) {
                    return sendResult;
                }
                continue;
            }
            else {
                if (result instanceof Closed) {
                    return result;
                }
                throw new IllegalStateException(("Invalid offerInternal result " + result).toString());
            }
        }
    }
    
    @NotNull
    @Override
    protected Object offerSelectInternal(final E element, @NotNull final SelectInstance<?> select) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        while (true) {
            Object o;
            if (this.getHasReceiveOrClosed()) {
                o = super.offerSelectInternal(element, select);
            }
            else if ((o = select.performAtomicTrySelect(this.describeSendConflated(element))) == null) {
                o = AbstractChannelKt.OFFER_SUCCESS;
            }
            final Object result = o;
            if (result == SelectKt.getALREADY_SELECTED()) {
                return SelectKt.getALREADY_SELECTED();
            }
            if (result == AbstractChannelKt.OFFER_SUCCESS) {
                return AbstractChannelKt.OFFER_SUCCESS;
            }
            if (result == AbstractChannelKt.OFFER_FAILED) {
                continue;
            }
            if (result instanceof Closed) {
                return result;
            }
            throw new IllegalStateException(("Invalid result " + result).toString());
        }
    }
}
