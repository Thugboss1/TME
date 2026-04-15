// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.channels;

import kotlin.jvm.JvmField;
import kotlinx.coroutines.internal.ConcurrentKt;
import kotlin.TypeCastException;
import kotlinx.coroutines.selects.SelectKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.selects.SelectInstance;
import kotlin.Unit;
import java.util.concurrent.locks.Lock;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.DeprecationLevel;
import kotlin.Deprecated;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u00019B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010 \u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0017J\u0018\u0010 \u001a\u00020#2\u000e\u0010!\u001a\n\u0018\u00010$j\u0004\u0018\u0001`%H\u0016J\u0012\u0010&\u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\b\u0010'\u001a\u00020#H\u0002J\u0012\u0010(\u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010)\u001a\u00020\u0015H\u0002J\u0015\u0010*\u001a\u00028\u00002\u0006\u0010+\u001a\u00020\u0015H\u0002¢\u0006\u0002\u0010,J\u0015\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010/J!\u00100\u001a\u00020\t2\u0006\u0010.\u001a\u00028\u00002\n\u00101\u001a\u0006\u0012\u0002\b\u000302H\u0014¢\u0006\u0002\u00103J\u000e\u00104\u001a\b\u0012\u0004\u0012\u00028\u000005H\u0016J-\u00106\u001a\u00020#2\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d2\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001dH\u0082\u0010R\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00060\u0010j\u0002`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00178TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00178TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u001b\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d0\u001cj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d`\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:" }, d2 = { "Lkotlinx/coroutines/channels/ArrayBroadcastChannel;", "E", "Lkotlinx/coroutines/channels/AbstractSendChannel;", "Lkotlinx/coroutines/channels/BroadcastChannel;", "capacity", "", "(I)V", "buffer", "", "", "[Ljava/lang/Object;", "bufferDebugString", "", "getBufferDebugString", "()Ljava/lang/String;", "bufferLock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "getCapacity", "()I", "head", "", "isBufferAlwaysFull", "", "()Z", "isBufferFull", "size", "subscribers", "", "Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;", "Lkotlinx/coroutines/internal/SubscribersList;", "tail", "cancel", "cause", "", "", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cancelInternal", "checkSubOffers", "close", "computeMinHead", "elementAt", "index", "(J)Ljava/lang/Object;", "offerInternal", "element", "(Ljava/lang/Object;)Ljava/lang/Object;", "offerSelectInternal", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "openSubscription", "Lkotlinx/coroutines/channels/ReceiveChannel;", "updateHead", "addSub", "removeSub", "Subscriber", "kotlinx-coroutines-core" })
public final class ArrayBroadcastChannel<E> extends AbstractSendChannel<E> implements BroadcastChannel<E>
{
    private final ReentrantLock bufferLock;
    private final Object[] buffer;
    private volatile long head;
    private volatile long tail;
    private volatile int size;
    private final List<Subscriber<E>> subscribers;
    private final int capacity;
    
    @Override
    protected boolean isBufferAlwaysFull() {
        return false;
    }
    
    @Override
    protected boolean isBufferFull() {
        return this.size >= this.capacity;
    }
    
    @NotNull
    @Override
    public ReceiveChannel<E> openSubscription() {
        final Subscriber it = new Subscriber((ArrayBroadcastChannel<E>)this);
        final int n = 0;
        updateHead$default(this, it, null, 2, null);
        return it;
    }
    
    @Override
    public boolean close(@Nullable final Throwable cause) {
        if (!super.close(cause)) {
            return false;
        }
        this.checkSubOffers();
        return true;
    }
    
    @Override
    public void cancel(@Nullable final CancellationException cause) {
        this.cancelInternal(cause);
    }
    
    private final boolean cancelInternal(final Throwable cause) {
        final boolean it = this.close(cause);
        final int n = 0;
        for (final Subscriber sub : this.subscribers) {
            sub.cancelInternal$kotlinx_coroutines_core(cause);
        }
        return it;
    }
    
    @NotNull
    @Override
    protected Object offerInternal(final E element) {
        final ReentrantLock $this$withLock$iv = this.bufferLock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            final Closed<?> closedForSend = this.getClosedForSend();
            if (closedForSend != null) {
                final Closed it = closedForSend;
                final int n2 = 0;
                return it;
            }
            final int size = this.size;
            if (size >= this.capacity) {
                return AbstractChannelKt.OFFER_FAILED;
            }
            final long tail = this.tail;
            this.buffer[(int)(tail % this.capacity)] = element;
            this.size = size + 1;
            this.tail = tail + 1L;
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        this.checkSubOffers();
        return AbstractChannelKt.OFFER_SUCCESS;
    }
    
    @NotNull
    @Override
    protected Object offerSelectInternal(final E element, @NotNull final SelectInstance<?> select) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        final ReentrantLock $this$withLock$iv = this.bufferLock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            final Closed<?> closedForSend = this.getClosedForSend();
            if (closedForSend != null) {
                final Closed it = closedForSend;
                final int n2 = 0;
                return it;
            }
            final int size = this.size;
            if (size >= this.capacity) {
                return AbstractChannelKt.OFFER_FAILED;
            }
            if (!select.trySelect(null)) {
                return SelectKt.getALREADY_SELECTED();
            }
            final long tail = this.tail;
            this.buffer[(int)(tail % this.capacity)] = element;
            this.size = size + 1;
            this.tail = tail + 1L;
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        this.checkSubOffers();
        return AbstractChannelKt.OFFER_SUCCESS;
    }
    
    private final void checkSubOffers() {
        boolean updated = false;
        boolean hasSubs = false;
        for (final Subscriber sub : this.subscribers) {
            hasSubs = true;
            if (sub.checkOffer()) {
                updated = true;
            }
        }
        if (updated || !hasSubs) {
            updateHead$default(this, null, null, 3, null);
        }
    }
    
    private final void updateHead(Subscriber<E> addSub, Subscriber<E> removeSub) {
        while (true) {
            Object send = null;
            Object token = null;
            final ReentrantLock $this$withLock$iv = this.bufferLock;
            final int $i$f$withLock = 0;
            final Lock lock = $this$withLock$iv;
            lock.lock();
            Label_0372: {
                try {
                    final int n = 0;
                    if (addSub != null) {
                        addSub.subHead = this.tail;
                        final boolean wasEmpty = this.subscribers.isEmpty();
                        this.subscribers.add(addSub);
                        if (!wasEmpty) {
                            return;
                        }
                    }
                    if (removeSub != null) {
                        this.subscribers.remove(removeSub);
                        if (this.head != removeSub.subHead) {
                            return;
                        }
                    }
                    final long minHead = this.computeMinHead();
                    final long tail = this.tail;
                    long head = this.head;
                    final long targetHead = RangesKt___RangesKt.coerceAtMost(minHead, tail);
                    if (targetHead <= head) {
                        return;
                    }
                    int size = this.size;
                    while (head < targetHead) {
                        this.buffer[(int)(head % this.capacity)] = null;
                        final boolean wasFull = size >= this.capacity;
                        ++head;
                        this.head = head;
                        this.size = --size;
                        if (wasFull) {
                            while (true) {
                                final Send takeFirstSendOrPeekClosed = this.takeFirstSendOrPeekClosed();
                                if (takeFirstSendOrPeekClosed == null) {
                                    break;
                                }
                                send = takeFirstSendOrPeekClosed;
                                if (send instanceof Closed) {
                                    break;
                                }
                                final Object o = send;
                                if (o == null) {
                                    Intrinsics.throwNpe();
                                }
                                token = ((Send)o).tryResumeSend(null);
                                if (token == null) {
                                    continue;
                                }
                                final Object[] buffer = this.buffer;
                                final int n2 = (int)(tail % this.capacity);
                                final Object o2 = send;
                                if (o2 == null) {
                                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.Send");
                                }
                                buffer[n2] = ((Send)o2).getPollResult();
                                this.size = size + 1;
                                this.tail = tail + 1L;
                                final Unit instance = Unit.INSTANCE;
                                break Label_0372;
                            }
                        }
                    }
                    return;
                }
                finally {
                    lock.unlock();
                }
            }
            final Object o3 = send;
            if (o3 == null) {
                Intrinsics.throwNpe();
            }
            ((Send)o3).completeResumeSend(token);
            this.checkSubOffers();
            removeSub = null;
            addSub = null;
        }
    }
    
    static /* synthetic */ void updateHead$default(final ArrayBroadcastChannel arrayBroadcastChannel, Subscriber addSub, Subscriber removeSub, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            addSub = null;
        }
        if ((n & 0x2) != 0x0) {
            removeSub = null;
        }
        arrayBroadcastChannel.updateHead(addSub, removeSub);
    }
    
    private final long computeMinHead() {
        long minHead = Long.MAX_VALUE;
        for (final Subscriber sub : this.subscribers) {
            minHead = RangesKt___RangesKt.coerceAtMost(minHead, sub.subHead);
        }
        return minHead;
    }
    
    private final E elementAt(final long index) {
        return (E)this.buffer[(int)(index % this.capacity)];
    }
    
    @NotNull
    @Override
    protected String getBufferDebugString() {
        return "(buffer:capacity=" + this.buffer.length + ",size=" + this.size + ')';
    }
    
    public final int getCapacity() {
        return this.capacity;
    }
    
    public ArrayBroadcastChannel(final int capacity) {
        this.capacity = capacity;
        if (this.capacity < 1) {
            final int n = 0;
            throw new IllegalArgumentException(("ArrayBroadcastChannel capacity must be at least 1, but " + this.capacity + " was specified").toString());
        }
        this.bufferLock = new ReentrantLock();
        this.buffer = new Object[this.capacity];
        this.subscribers = ConcurrentKt.subscriberList();
    }
    
    public static final /* synthetic */ long access$getTail$p(final ArrayBroadcastChannel $this) {
        return $this.tail;
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0012\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0010¢\u0006\u0002\b\u0015J\u0006\u0010\u0016\u001a\u00020\bJ\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\bH\u0002J\n\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014J\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001fH\u0014R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u0014\u0010\n\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\tR\u0012\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00060\u0010j\u0002`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 " }, d2 = { "Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;", "E", "Lkotlinx/coroutines/channels/AbstractChannel;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "broadcastChannel", "Lkotlinx/coroutines/channels/ArrayBroadcastChannel;", "(Lkotlinx/coroutines/channels/ArrayBroadcastChannel;)V", "isBufferAlwaysEmpty", "", "()Z", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "subHead", "", "subLock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "cancelInternal", "cause", "", "cancelInternal$kotlinx_coroutines_core", "checkOffer", "clearBuffer", "", "needsToCheckOfferWithoutLock", "peekUnderLock", "", "pollInternal", "pollSelectInternal", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "kotlinx-coroutines-core" })
    private static final class Subscriber<E> extends AbstractChannel<E> implements ReceiveChannel<E>
    {
        private final ReentrantLock subLock;
        @JvmField
        public volatile long subHead;
        private final ArrayBroadcastChannel<E> broadcastChannel;
        
        @Override
        protected boolean isBufferAlwaysEmpty() {
            return false;
        }
        
        @Override
        protected boolean isBufferEmpty() {
            return this.subHead >= ArrayBroadcastChannel.access$getTail$p((ArrayBroadcastChannel<Object>)this.broadcastChannel);
        }
        
        @Override
        protected boolean isBufferAlwaysFull() {
            throw new IllegalStateException("Should not be used".toString());
        }
        
        @Override
        protected boolean isBufferFull() {
            throw new IllegalStateException("Should not be used".toString());
        }
        
        @Override
        public boolean cancelInternal$kotlinx_coroutines_core(@Nullable final Throwable cause) {
            final boolean closed = this.close(cause);
            final int n = 0;
            if (closed) {
                ArrayBroadcastChannel.updateHead$default((ArrayBroadcastChannel<Object>)this.broadcastChannel, null, this, 1, null);
            }
            this.clearBuffer();
            return closed;
        }
        
        private final void clearBuffer() {
            final ReentrantLock $this$withLock$iv = this.subLock;
            final int $i$f$withLock = 0;
            final Lock lock = $this$withLock$iv;
            lock.lock();
            try {
                final int n = 0;
                this.subHead = ArrayBroadcastChannel.access$getTail$p((ArrayBroadcastChannel<Object>)this.broadcastChannel);
                final Unit instance = Unit.INSTANCE;
            }
            finally {
                lock.unlock();
            }
        }
        
        public final boolean checkOffer() {
            boolean updated = false;
            Closed closed = null;
            while (this.needsToCheckOfferWithoutLock()) {
                if (!this.subLock.tryLock()) {
                    break;
                }
                ReceiveOrClosed receive = null;
                Object token = null;
                try {
                    final Object result = this.peekUnderLock();
                    if (result == AbstractChannelKt.POLL_FAILED) {
                        continue;
                    }
                    if (result instanceof Closed) {
                        closed = (Closed)result;
                        break;
                    }
                    final ReceiveOrClosed<E> takeFirstReceiveOrPeekClosed = this.takeFirstReceiveOrPeekClosed();
                    if (takeFirstReceiveOrPeekClosed == null) {
                        break;
                    }
                    receive = takeFirstReceiveOrPeekClosed;
                    if (receive instanceof Closed) {
                        break;
                    }
                    token = receive.tryResumeReceive(result, null);
                    if (token == null) {
                        continue;
                    }
                    final long subHead = this.subHead++;
                    updated = true;
                }
                finally {
                    this.subLock.unlock();
                }
                final ReceiveOrClosed receiveOrClosed = receive;
                if (receiveOrClosed == null) {
                    Intrinsics.throwNpe();
                }
                receiveOrClosed.completeResumeReceive(token);
            }
            final Closed closed2 = closed;
            if (closed2 != null) {
                final Closed it = closed2;
                final int n = 0;
                this.close(it.closeCause);
            }
            return updated;
        }
        
        @Nullable
        @Override
        protected Object pollInternal() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: istore_1        /* updated */
            //     2: aload_0         /* this */
            //     3: getfield        kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.subLock:Ljava/util/concurrent/locks/ReentrantLock;
            //     6: astore_3        /* $this$withLock$iv */
            //     7: iconst_0       
            //     8: istore          $i$f$withLock
            //    10: aload_3         /* $this$withLock$iv */
            //    11: checkcast       Ljava/util/concurrent/locks/Lock;
            //    14: astore          5
            //    16: iconst_0       
            //    17: istore          6
            //    19: aload           5
            //    21: invokeinterface java/util/concurrent/locks/Lock.lock:()V
            //    26: nop            
            //    27: iconst_0       
            //    28: istore          $i$a$-withLock-ArrayBroadcastChannel$Subscriber$pollInternal$result$1
            //    30: aload_0         /* this */
            //    31: invokespecial   kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.peekUnderLock:()Ljava/lang/Object;
            //    34: astore          result
            //    36: nop            
            //    37: aload           result
            //    39: instanceof      Lkotlinx/coroutines/channels/Closed;
            //    42: ifeq            48
            //    45: goto            75
            //    48: aload           result
            //    50: getstatic       kotlinx/coroutines/channels/AbstractChannelKt.POLL_FAILED:Ljava/lang/Object;
            //    53: if_acmpne       59
            //    56: goto            75
            //    59: aload_0         /* this */
            //    60: getfield        kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.subHead:J
            //    63: lstore          subHead
            //    65: aload_0         /* this */
            //    66: lload           subHead
            //    68: lconst_1       
            //    69: ladd           
            //    70: putfield        kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.subHead:J
            //    73: iconst_1       
            //    74: istore_1        /* updated */
            //    75: aload           result
            //    77: nop            
            //    78: astore          null
            //    80: aload           5
            //    82: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
            //    87: aload           7
            //    89: goto            104
            //    92: astore          7
            //    94: aload           5
            //    96: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
            //   101: aload           7
            //   103: athrow         
            //   104: nop            
            //   105: astore_2        /* result */
            //   106: aload_2         /* result */
            //   107: dup            
            //   108: instanceof      Lkotlinx/coroutines/channels/Closed;
            //   111: ifne            116
            //   114: pop            
            //   115: aconst_null    
            //   116: checkcast       Lkotlinx/coroutines/channels/Closed;
            //   119: dup            
            //   120: ifnull          149
            //   123: astore_3       
            //   124: iconst_0       
            //   125: istore          4
            //   127: iconst_0       
            //   128: istore          5
            //   130: aload_3        
            //   131: astore          it
            //   133: iconst_0       
            //   134: istore          $i$a$-also-ArrayBroadcastChannel$Subscriber$pollInternal$1
            //   136: aload_0         /* this */
            //   137: aload           it
            //   139: getfield        kotlinx/coroutines/channels/Closed.closeCause:Ljava/lang/Throwable;
            //   142: invokevirtual   kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.close:(Ljava/lang/Throwable;)Z
            //   145: pop            
            //   146: goto            150
            //   149: pop            
            //   150: aload_0         /* this */
            //   151: invokevirtual   kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.checkOffer:()Z
            //   154: ifeq            159
            //   157: iconst_1       
            //   158: istore_1        /* updated */
            //   159: iload_1         /* updated */
            //   160: ifeq            174
            //   163: aload_0         /* this */
            //   164: getfield        kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.broadcastChannel:Lkotlinx/coroutines/channels/ArrayBroadcastChannel;
            //   167: aconst_null    
            //   168: aconst_null    
            //   169: iconst_3       
            //   170: aconst_null    
            //   171: invokestatic    kotlinx/coroutines/channels/ArrayBroadcastChannel.updateHead$default:(Lkotlinx/coroutines/channels/ArrayBroadcastChannel;Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;ILjava/lang/Object;)V
            //   174: aload_2         /* result */
            //   175: areturn        
            //    StackMapTable: 00 0A FF 00 30 00 09 07 00 02 01 00 07 00 72 01 07 00 64 01 01 07 00 45 00 00 0A 0F FF 00 10 00 07 07 00 02 01 00 07 00 72 01 07 00 64 01 00 01 07 00 4F FF 00 0B 00 09 07 00 02 01 00 07 00 72 01 07 00 64 01 07 00 45 07 00 45 00 01 07 00 45 FF 00 0B 00 09 07 00 02 01 07 00 45 07 00 72 01 07 00 64 01 07 00 45 07 00 45 00 01 07 00 45 60 07 00 77 FF 00 00 00 09 07 00 02 01 07 00 45 07 00 45 01 00 00 00 07 00 45 00 00 08 0E
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type
            //  -----  -----  -----  -----  ----
            //  26     80     92     104    Any
            //  92     94     92     104    Any
            // 
            // The error that occurred was:
            // 
            // java.lang.ArrayIndexOutOfBoundsException: -1
            //     at java.util.ArrayList.elementData(ArrayList.java:424)
            //     at java.util.ArrayList.remove(ArrayList.java:501)
            //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
            //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:414)
            //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:484)
            //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
            //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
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
        
        @Nullable
        @Override
        protected Object pollSelectInternal(@NotNull final SelectInstance<?> select) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "select"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: iconst_0       
            //     7: istore_2        /* updated */
            //     8: aload_0         /* this */
            //     9: getfield        kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.subLock:Ljava/util/concurrent/locks/ReentrantLock;
            //    12: astore          $this$withLock$iv
            //    14: iconst_0       
            //    15: istore          $i$f$withLock
            //    17: aload           $this$withLock$iv
            //    19: checkcast       Ljava/util/concurrent/locks/Lock;
            //    22: astore          6
            //    24: iconst_0       
            //    25: istore          7
            //    27: aload           6
            //    29: invokeinterface java/util/concurrent/locks/Lock.lock:()V
            //    34: nop            
            //    35: iconst_0       
            //    36: istore          $i$a$-withLock-ArrayBroadcastChannel$Subscriber$pollSelectInternal$result$1
            //    38: aload_0         /* this */
            //    39: invokespecial   kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.peekUnderLock:()Ljava/lang/Object;
            //    42: astore          result
            //    44: nop            
            //    45: aload           result
            //    47: instanceof      Lkotlinx/coroutines/channels/Closed;
            //    50: ifeq            56
            //    53: goto            101
            //    56: aload           result
            //    58: getstatic       kotlinx/coroutines/channels/AbstractChannelKt.POLL_FAILED:Ljava/lang/Object;
            //    61: if_acmpne       67
            //    64: goto            101
            //    67: aload_1         /* select */
            //    68: aconst_null    
            //    69: invokeinterface kotlinx/coroutines/selects/SelectInstance.trySelect:(Ljava/lang/Object;)Z
            //    74: ifne            85
            //    77: invokestatic    kotlinx/coroutines/selects/SelectKt.getALREADY_SELECTED:()Ljava/lang/Object;
            //    80: astore          result
            //    82: goto            101
            //    85: aload_0         /* this */
            //    86: getfield        kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.subHead:J
            //    89: lstore          subHead
            //    91: aload_0         /* this */
            //    92: lload           subHead
            //    94: lconst_1       
            //    95: ladd           
            //    96: putfield        kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.subHead:J
            //    99: iconst_1       
            //   100: istore_2        /* updated */
            //   101: aload           result
            //   103: nop            
            //   104: astore          12
            //   106: aload           6
            //   108: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
            //   113: aload           12
            //   115: goto            130
            //   118: astore          12
            //   120: aload           6
            //   122: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
            //   127: aload           12
            //   129: athrow         
            //   130: nop            
            //   131: astore_3        /* result */
            //   132: aload_3         /* result */
            //   133: dup            
            //   134: instanceof      Lkotlinx/coroutines/channels/Closed;
            //   137: ifne            142
            //   140: pop            
            //   141: aconst_null    
            //   142: checkcast       Lkotlinx/coroutines/channels/Closed;
            //   145: dup            
            //   146: ifnull          177
            //   149: astore          4
            //   151: iconst_0       
            //   152: istore          5
            //   154: iconst_0       
            //   155: istore          6
            //   157: aload           4
            //   159: astore          it
            //   161: iconst_0       
            //   162: istore          $i$a$-also-ArrayBroadcastChannel$Subscriber$pollSelectInternal$1
            //   164: aload_0         /* this */
            //   165: aload           it
            //   167: getfield        kotlinx/coroutines/channels/Closed.closeCause:Ljava/lang/Throwable;
            //   170: invokevirtual   kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.close:(Ljava/lang/Throwable;)Z
            //   173: pop            
            //   174: goto            178
            //   177: pop            
            //   178: aload_0         /* this */
            //   179: invokevirtual   kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.checkOffer:()Z
            //   182: ifeq            187
            //   185: iconst_1       
            //   186: istore_2        /* updated */
            //   187: iload_2         /* updated */
            //   188: ifeq            202
            //   191: aload_0         /* this */
            //   192: getfield        kotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber.broadcastChannel:Lkotlinx/coroutines/channels/ArrayBroadcastChannel;
            //   195: aconst_null    
            //   196: aconst_null    
            //   197: iconst_3       
            //   198: aconst_null    
            //   199: invokestatic    kotlinx/coroutines/channels/ArrayBroadcastChannel.updateHead$default:(Lkotlinx/coroutines/channels/ArrayBroadcastChannel;Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;ILjava/lang/Object;)V
            //   202: aload_3         /* result */
            //   203: areturn        
            //    Signature:
            //  (Lkotlinx/coroutines/selects/SelectInstance<*>;)Ljava/lang/Object;
            //    StackMapTable: 00 0B FF 00 38 00 0A 07 00 02 07 00 B1 01 00 07 00 72 01 07 00 64 01 01 07 00 45 00 00 0A 11 0F FF 00 10 00 08 07 00 02 07 00 B1 01 00 07 00 72 01 07 00 64 01 00 01 07 00 4F FF 00 0B 00 0D 07 00 02 07 00 B1 01 00 07 00 72 01 07 00 64 01 01 07 00 45 00 00 07 00 45 00 01 07 00 45 FF 00 0B 00 0D 07 00 02 07 00 B1 01 07 00 45 07 00 72 01 07 00 64 01 01 07 00 45 00 00 07 00 45 00 01 07 00 45 62 07 00 77 FF 00 00 00 0D 07 00 02 07 00 B1 01 07 00 45 07 00 45 01 00 00 01 07 00 45 00 00 07 00 45 00 00 08 0E
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type
            //  -----  -----  -----  -----  ----
            //  34     106    118    130    Any
            //  118    120    118    130    Any
            // 
            // The error that occurred was:
            // 
            // java.lang.ArrayIndexOutOfBoundsException: -1
            //     at java.util.ArrayList.elementData(ArrayList.java:424)
            //     at java.util.ArrayList.remove(ArrayList.java:501)
            //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
            //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:414)
            //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:484)
            //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
            //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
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
        
        private final boolean needsToCheckOfferWithoutLock() {
            return this.getClosedForReceive() == null && (!this.isBufferEmpty() || this.broadcastChannel.getClosedForReceive() != null);
        }
        
        private final Object peekUnderLock() {
            final long subHead = this.subHead;
            final Closed closedBroadcast = this.broadcastChannel.getClosedForReceive();
            final long tail = ArrayBroadcastChannel.access$getTail$p((ArrayBroadcastChannel<Object>)this.broadcastChannel);
            if (subHead >= tail) {
                Object poll_FAILED;
                Closed closedForReceive;
                if ((closedForReceive = (Closed)(poll_FAILED = closedBroadcast)) == null) {
                    poll_FAILED = (closedForReceive = this.getClosedForReceive());
                }
                if (closedForReceive == null) {
                    poll_FAILED = AbstractChannelKt.POLL_FAILED;
                }
                return poll_FAILED;
            }
            final Object result = ((ArrayBroadcastChannel<Object>)this.broadcastChannel).elementAt(subHead);
            final Closed closedSub = this.getClosedForReceive();
            if (closedSub != null) {
                return closedSub;
            }
            return result;
        }
        
        public Subscriber(@NotNull final ArrayBroadcastChannel<E> broadcastChannel) {
            Intrinsics.checkParameterIsNotNull(broadcastChannel, "broadcastChannel");
            this.broadcastChannel = broadcastChannel;
            this.subLock = new ReentrantLock();
        }
    }
}
