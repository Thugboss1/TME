// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.channels;

import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import org.jetbrains.annotations.Nullable;
import kotlinx.coroutines.selects.SelectKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u001b\u001a\u00020\u001cH\u0014J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0004H\u0002J\u0015\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010!J!\u0010\"\u001a\u00020\b2\u0006\u0010 \u001a\u00028\u00002\n\u0010#\u001a\u0006\u0012\u0002\b\u00030$H\u0014¢\u0006\u0002\u0010%J\n\u0010&\u001a\u0004\u0018\u00010\bH\u0014J\u0016\u0010'\u001a\u0004\u0018\u00010\b2\n\u0010#\u001a\u0006\u0012\u0002\b\u00030$H\u0014R\u0018\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00128DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00128DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00128DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00128DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0013R\u0012\u0010\u0017\u001a\u00060\u0018j\u0002`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006(" }, d2 = { "Lkotlinx/coroutines/channels/ArrayChannel;", "E", "Lkotlinx/coroutines/channels/AbstractChannel;", "capacity", "", "(I)V", "buffer", "", "", "[Ljava/lang/Object;", "bufferDebugString", "", "getBufferDebugString", "()Ljava/lang/String;", "getCapacity", "()I", "head", "isBufferAlwaysEmpty", "", "()Z", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "size", "cleanupSendQueueOnCancel", "", "ensureCapacity", "currentSize", "offerInternal", "element", "(Ljava/lang/Object;)Ljava/lang/Object;", "offerSelectInternal", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "pollInternal", "pollSelectInternal", "kotlinx-coroutines-core" })
public class ArrayChannel<E> extends AbstractChannel<E>
{
    private final ReentrantLock lock;
    private Object[] buffer;
    private int head;
    private volatile int size;
    private final int capacity;
    
    @Override
    protected final boolean isBufferAlwaysEmpty() {
        return false;
    }
    
    @Override
    protected final boolean isBufferEmpty() {
        return this.size == 0;
    }
    
    @Override
    protected final boolean isBufferAlwaysFull() {
        return false;
    }
    
    @Override
    protected final boolean isBufferFull() {
        return this.size == this.capacity;
    }
    
    @NotNull
    @Override
    protected Object offerInternal(final E element) {
        Object receive = null;
        Object token = null;
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        Label_0267: {
            try {
                final int n = 0;
                final int size = this.size;
                final Closed<?> closedForSend = this.getClosedForSend();
                if (closedForSend != null) {
                    final Closed it = closedForSend;
                    final int n2 = 0;
                    return it;
                }
                if (size < this.capacity) {
                    this.size = size + 1;
                    if (size == 0) {
                        while (true) {
                            final ReceiveOrClosed<E> takeFirstReceiveOrPeekClosed = this.takeFirstReceiveOrPeekClosed();
                            if (takeFirstReceiveOrPeekClosed == null) {
                                break;
                            }
                            receive = takeFirstReceiveOrPeekClosed;
                            if (receive instanceof Closed) {
                                this.size = size;
                                final Object o = receive;
                                if (o == null) {
                                    Intrinsics.throwNpe();
                                }
                                return o;
                            }
                            final Object o2 = receive;
                            if (o2 == null) {
                                Intrinsics.throwNpe();
                            }
                            token = ((ReceiveOrClosed<E>)o2).tryResumeReceive(element, null);
                            if (token != null) {
                                this.size = size;
                                final Unit instance = Unit.INSTANCE;
                                break Label_0267;
                            }
                        }
                    }
                    this.ensureCapacity(size);
                    this.buffer[(this.head + size) % this.buffer.length] = element;
                    return AbstractChannelKt.OFFER_SUCCESS;
                }
                return AbstractChannelKt.OFFER_FAILED;
            }
            finally {
                lock.unlock();
            }
        }
        final Object o3 = receive;
        if (o3 == null) {
            Intrinsics.throwNpe();
        }
        ((ReceiveOrClosed)o3).completeResumeReceive(token);
        final Object o4 = receive;
        if (o4 == null) {
            Intrinsics.throwNpe();
        }
        return ((ReceiveOrClosed)o4).getOfferResult();
    }
    
    @NotNull
    @Override
    protected Object offerSelectInternal(final E element, @NotNull final SelectInstance<?> select) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        Object receive = null;
        Object token = null;
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        Label_0399: {
            try {
                final int n = 0;
                final int size = this.size;
                final Closed<?> closedForSend = this.getClosedForSend();
                if (closedForSend != null) {
                    final Closed it = closedForSend;
                    final int n2 = 0;
                    return it;
                }
                if (size >= this.capacity) {
                    return AbstractChannelKt.OFFER_FAILED;
                }
                this.size = size + 1;
                if (size == 0) {
                    final TryOfferDesc offerOp = (TryOfferDesc)this.describeTryOffer(element);
                    final Object failure = select.performAtomicTrySelect(offerOp);
                    if (failure == null) {
                        this.size = size;
                        receive = ((LockFreeLinkedListNode.RemoveFirstDesc)offerOp).getResult();
                        token = offerOp.resumeToken;
                        if (DebugKt.getASSERTIONS_ENABLED()) {
                            final int n3 = 0;
                            if (token == null) {
                                throw new AssertionError();
                            }
                        }
                        final Unit instance = Unit.INSTANCE;
                        break Label_0399;
                    }
                    if (failure != AbstractChannelKt.OFFER_FAILED) {
                        if (failure == SelectKt.getALREADY_SELECTED() || failure instanceof Closed) {
                            this.size = size;
                            return failure;
                        }
                        throw new IllegalStateException(("performAtomicTrySelect(describeTryOffer) returned " + failure).toString());
                    }
                }
                if (!select.trySelect(null)) {
                    this.size = size;
                    return SelectKt.getALREADY_SELECTED();
                }
                this.ensureCapacity(size);
                this.buffer[(this.head + size) % this.buffer.length] = element;
                return AbstractChannelKt.OFFER_SUCCESS;
            }
            finally {
                lock.unlock();
            }
        }
        final Object o = receive;
        if (o == null) {
            Intrinsics.throwNpe();
        }
        final Object o2 = token;
        if (o2 == null) {
            Intrinsics.throwNpe();
        }
        ((ReceiveOrClosed)o).completeResumeReceive(o2);
        final Object o3 = receive;
        if (o3 == null) {
            Intrinsics.throwNpe();
        }
        return ((ReceiveOrClosed)o3).getOfferResult();
    }
    
    private final void ensureCapacity(final int currentSize) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_0         /* this */
        //     2: getfield        kotlinx/coroutines/channels/ArrayChannel.buffer:[Ljava/lang/Object;
        //     5: arraylength    
        //     6: if_icmplt       89
        //     9: aload_0         /* this */
        //    10: getfield        kotlinx/coroutines/channels/ArrayChannel.buffer:[Ljava/lang/Object;
        //    13: arraylength    
        //    14: iconst_2       
        //    15: imul           
        //    16: istore_3       
        //    17: aload_0         /* this */
        //    18: getfield        kotlinx/coroutines/channels/ArrayChannel.capacity:I
        //    21: istore          4
        //    23: iconst_0       
        //    24: istore          5
        //    26: iload_3        
        //    27: iload           4
        //    29: invokestatic    java/lang/Math.min:(II)I
        //    32: istore_2        /* newSize */
        //    33: iload_2         /* newSize */
        //    34: anewarray       Ljava/lang/Object;
        //    37: astore_3        /* newBuffer */
        //    38: iconst_0       
        //    39: istore          4
        //    41: iload_1         /* currentSize */
        //    42: istore          5
        //    44: iload           4
        //    46: iload           5
        //    48: if_icmpge       79
        //    51: aload_3         /* newBuffer */
        //    52: iload           i
        //    54: aload_0         /* this */
        //    55: getfield        kotlinx/coroutines/channels/ArrayChannel.buffer:[Ljava/lang/Object;
        //    58: aload_0         /* this */
        //    59: getfield        kotlinx/coroutines/channels/ArrayChannel.head:I
        //    62: iload           i
        //    64: iadd           
        //    65: aload_0         /* this */
        //    66: getfield        kotlinx/coroutines/channels/ArrayChannel.buffer:[Ljava/lang/Object;
        //    69: arraylength    
        //    70: irem           
        //    71: aaload         
        //    72: aastore        
        //    73: iinc            i, 1
        //    76: goto            44
        //    79: aload_0         /* this */
        //    80: aload_3         /* newBuffer */
        //    81: putfield        kotlinx/coroutines/channels/ArrayChannel.buffer:[Ljava/lang/Object;
        //    84: aload_0         /* this */
        //    85: iconst_0       
        //    86: putfield        kotlinx/coroutines/channels/ArrayChannel.head:I
        //    89: return         
        //    StackMapTable: 00 03 FF 00 2C 00 06 07 00 02 01 01 07 00 D4 01 01 00 00 22 FF 00 09 00 02 07 00 02 01 00 00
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
    
    @Nullable
    @Override
    protected Object pollInternal() {
        Object send = null;
        Object token = null;
        Object result = null;
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            final int size = this.size;
            if (size == 0) {
                Object o;
                if ((o = this.getClosedForSend()) == null) {
                    o = AbstractChannelKt.POLL_FAILED;
                }
                return o;
            }
            result = this.buffer[this.head];
            this.buffer[this.head] = null;
            this.size = size - 1;
            Object replacement = AbstractChannelKt.POLL_FAILED;
            if (size == this.capacity) {
                while (true) {
                    final Send takeFirstSendOrPeekClosed = this.takeFirstSendOrPeekClosed();
                    if (takeFirstSendOrPeekClosed == null) {
                        break;
                    }
                    final Send send2;
                    send = (send2 = takeFirstSendOrPeekClosed);
                    if (send2 == null) {
                        Intrinsics.throwNpe();
                    }
                    token = send2.tryResumeSend(null);
                    if (token != null) {
                        final Object o2 = send;
                        if (o2 == null) {
                            Intrinsics.throwNpe();
                        }
                        replacement = ((Send)o2).getPollResult();
                        break;
                    }
                }
            }
            if (replacement != AbstractChannelKt.POLL_FAILED && !(replacement instanceof Closed)) {
                this.size = size;
                this.buffer[(this.head + size) % this.buffer.length] = replacement;
            }
            this.head = (this.head + 1) % this.buffer.length;
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        if (token != null) {
            final Object o3 = send;
            if (o3 == null) {
                Intrinsics.throwNpe();
            }
            ((Send)o3).completeResumeSend(token);
        }
        return result;
    }
    
    @Nullable
    @Override
    protected Object pollSelectInternal(@NotNull final SelectInstance<?> select) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        Object send = null;
        Object token = null;
        Object result = null;
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            final int size = this.size;
            if (size == 0) {
                Object o;
                if ((o = this.getClosedForSend()) == null) {
                    o = AbstractChannelKt.POLL_FAILED;
                }
                return o;
            }
            result = this.buffer[this.head];
            this.buffer[this.head] = null;
            this.size = size - 1;
            Object replacement = AbstractChannelKt.POLL_FAILED;
            if (size == this.capacity) {
                final TryPollDesc pollOp = (TryPollDesc)this.describeTryPoll();
                final Object failure = select.performAtomicTrySelect(pollOp);
                if (failure == null) {
                    send = ((LockFreeLinkedListNode.RemoveFirstDesc)pollOp).getResult();
                    token = pollOp.resumeToken;
                    if (DebugKt.getASSERTIONS_ENABLED()) {
                        final int n2 = 0;
                        if (token == null) {
                            throw new AssertionError();
                        }
                    }
                    final Object o2 = send;
                    if (o2 == null) {
                        Intrinsics.throwNpe();
                    }
                    replacement = ((Send)o2).getPollResult();
                }
                else if (failure != AbstractChannelKt.POLL_FAILED) {
                    if (failure == SelectKt.getALREADY_SELECTED()) {
                        this.size = size;
                        this.buffer[this.head] = result;
                        return failure;
                    }
                    if (!(failure instanceof Closed)) {
                        throw new IllegalStateException(("performAtomicTrySelect(describeTryOffer) returned " + failure).toString());
                    }
                    send = failure;
                    token = ((Closed)failure).tryResumeSend(null);
                    replacement = failure;
                }
            }
            if (replacement != AbstractChannelKt.POLL_FAILED && !(replacement instanceof Closed)) {
                this.size = size;
                this.buffer[(this.head + size) % this.buffer.length] = replacement;
            }
            else if (!select.trySelect(null)) {
                this.size = size;
                this.buffer[this.head] = result;
                return SelectKt.getALREADY_SELECTED();
            }
            this.head = (this.head + 1) % this.buffer.length;
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        if (token != null) {
            final Object o3 = send;
            if (o3 == null) {
                Intrinsics.throwNpe();
            }
            ((Send)o3).completeResumeSend(token);
        }
        return result;
    }
    
    @Override
    protected void cleanupSendQueueOnCancel() {
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            for (int size = this.size, i = 0; i < size; ++i) {
                final int it = i;
                final int n2 = 0;
                this.buffer[this.head] = 0;
                this.head = (this.head + 1) % this.buffer.length;
            }
            this.size = 0;
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        super.cleanupSendQueueOnCancel();
    }
    
    @NotNull
    @Override
    protected String getBufferDebugString() {
        return "(buffer:capacity=" + this.capacity + ",size=" + this.size + ')';
    }
    
    public final int getCapacity() {
        return this.capacity;
    }
    
    public ArrayChannel(final int capacity) {
        this.capacity = capacity;
        if (this.capacity < 1) {
            final int n = 0;
            throw new IllegalArgumentException(("ArrayChannel capacity must be at least 1, but " + this.capacity + " was specified").toString());
        }
        this.lock = new ReentrantLock();
        this.buffer = new Object[Math.min(this.capacity, 8)];
    }
}
