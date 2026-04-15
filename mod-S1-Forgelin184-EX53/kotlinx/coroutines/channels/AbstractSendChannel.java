// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.channels;

import kotlin.coroutines.ContinuationKt;
import kotlinx.coroutines.DebugKt;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import kotlinx.coroutines.selects.SelectKt;
import kotlinx.coroutines.DisposableHandle;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.selects.SelectClause2;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.LockFreeLinkedListKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.ResultKt;
import kotlin.Result;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.YieldKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.TypeCastException;
import org.jetbrains.annotations.Nullable;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.selects.SelectInstance;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0005_`abcB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u000e\u0012\u0002\b\u00030\u000ej\u0006\u0012\u0002\b\u0003`\u000f2\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u000e\u0012\u0002\b\u00030\u000ej\u0006\u0012\u0002\b\u0003`\u000f2\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001e\u001a\u00020\u001d2\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010#\u001a\u00020\u001d2\u0018\u0010\"\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u001d0 j\u0002`!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u001d2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00182\u0006\u0010\r\u001a\u00028\u0000H\u0014¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\u00020\u00182\u0006\u0010\r\u001a\u00028\u00002\n\u0010,\u001a\u0006\u0012\u0002\b\u00030+H\u0014¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020/H\u0014¢\u0006\u0004\b0\u00101JX\u00106\u001a\u00020\u001d\"\u0004\b\u0001\u001022\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00010+2\u0006\u0010\r\u001a\u00028\u00002(\u00105\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000104\u0012\u0006\u0012\u0004\u0018\u00010\u001803H\u0002\u00f8\u0001\u0000¢\u0006\u0004\b6\u00107J\u001b\u0010\u0017\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00028\u0000H\u0086@\u00f8\u0001\u0000¢\u0006\u0004\b\u0017\u00108J\u001d\u0010:\u001a\b\u0012\u0002\b\u0003\u0018\u0001092\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b:\u0010;J\u001b\u0010=\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00028\u0000H\u0080@\u00f8\u0001\u0000¢\u0006\u0004\b<\u00108J\u001b\u0010>\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00028\u0000H\u0082@\u00f8\u0001\u0000¢\u0006\u0004\b>\u00108J\u0017\u0010?\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u000109H\u0014¢\u0006\u0004\b?\u0010@J\u0011\u0010A\u001a\u0004\u0018\u00010\u0016H\u0004¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020C8T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\bF\u0010ER\u001c\u0010J\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b8D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u001c\u0010L\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b8D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\bK\u0010IR\u0016\u0010O\u001a\u00020\u00078B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020\u00078$@$X¤\u0004¢\u0006\u0006\u001a\u0004\bP\u0010NR\u0016\u0010Q\u001a\u00020\u00078$@$X¤\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010NR\u0013\u0010R\u001a\u00020\u00078F@\u0006¢\u0006\u0006\u001a\u0004\bR\u0010NR\u0013\u0010S\u001a\u00020\u00078F@\u0006¢\u0006\u0006\u001a\u0004\bS\u0010NR%\u0010W\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020T8F@\u0006¢\u0006\u0006\u001a\u0004\bU\u0010VR\u001c\u0010Y\u001a\u00020X8\u0004@\u0004X\u0084\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0016\u0010^\u001a\u00020C8B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010E\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006d" }, d2 = { "Lkotlinx/coroutines/channels/AbstractSendChannel;", "E", "Lkotlinx/coroutines/channels/SendChannel;", "<init>", "()V", "", "cause", "", "close", "(Ljava/lang/Throwable;)Z", "", "countQueueSize", "()I", "element", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lkotlinx/coroutines/internal/AddLastDesc;", "describeSendBuffered", "(Ljava/lang/Object;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "describeSendConflated", "Lkotlinx/coroutines/channels/AbstractSendChannel$TryOfferDesc;", "describeTryOffer", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/AbstractSendChannel$TryOfferDesc;", "Lkotlinx/coroutines/channels/Send;", "send", "", "enqueueSend", "(Lkotlinx/coroutines/channels/Send;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/Closed;", "closed", "", "helpClose", "(Lkotlinx/coroutines/channels/Closed;)V", "Lkotlin/Function1;", "Lkotlinx/coroutines/channels/Handler;", "handler", "invokeOnClose", "(Lkotlin/jvm/functions/Function1;)V", "invokeOnCloseHandler", "(Ljava/lang/Throwable;)V", "offer", "(Ljava/lang/Object;)Z", "offerInternal", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "offerSelectInternal", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "onClosedIdempotent", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "R", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "registerSelectSend", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ReceiveOrClosed;", "sendBuffered", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/ReceiveOrClosed;", "sendFair$kotlinx_coroutines_core", "sendFair", "sendSuspend", "takeFirstReceiveOrPeekClosed", "()Lkotlinx/coroutines/channels/ReceiveOrClosed;", "takeFirstSendOrPeekClosed", "()Lkotlinx/coroutines/channels/Send;", "", "toString", "()Ljava/lang/String;", "getBufferDebugString", "bufferDebugString", "getClosedForReceive", "()Lkotlinx/coroutines/channels/Closed;", "closedForReceive", "getClosedForSend", "closedForSend", "getFull", "()Z", "full", "isBufferAlwaysFull", "isBufferFull", "isClosedForSend", "isFull", "Lkotlinx/coroutines/selects/SelectClause2;", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "onSend", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "getQueue", "()Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "getQueueDebugStateString", "queueDebugStateString", "SendBuffered", "SendBufferedDesc", "SendConflatedDesc", "SendSelect", "TryOfferDesc", "kotlinx-coroutines-core" })
public abstract class AbstractSendChannel<E> implements SendChannel<E>
{
    @NotNull
    private final LockFreeLinkedListHead queue;
    private volatile Object onCloseHandler;
    private static final AtomicReferenceFieldUpdater onCloseHandler$FU;
    
    @NotNull
    protected final LockFreeLinkedListHead getQueue() {
        return this.queue;
    }
    
    protected abstract boolean isBufferAlwaysFull();
    
    protected abstract boolean isBufferFull();
    
    @NotNull
    protected Object offerInternal(final E element) {
        while (true) {
            final ReceiveOrClosed<E> takeFirstReceiveOrPeekClosed = this.takeFirstReceiveOrPeekClosed();
            if (takeFirstReceiveOrPeekClosed == null) {
                return AbstractChannelKt.OFFER_FAILED;
            }
            final ReceiveOrClosed receive = takeFirstReceiveOrPeekClosed;
            final Object token = receive.tryResumeReceive(element, null);
            if (token != null) {
                receive.completeResumeReceive(token);
                return receive.getOfferResult();
            }
        }
    }
    
    @NotNull
    protected Object offerSelectInternal(final E element, @NotNull final SelectInstance<?> select) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        final TryOfferDesc offerOp = this.describeTryOffer(element);
        final Object failure = select.performAtomicTrySelect(offerOp);
        if (failure != null) {
            return failure;
        }
        final ReceiveOrClosed receiveOrClosed;
        final ReceiveOrClosed receive = receiveOrClosed = (ReceiveOrClosed)((LockFreeLinkedListNode.RemoveFirstDesc)offerOp).getResult();
        final Object resumeToken = offerOp.resumeToken;
        if (resumeToken == null) {
            Intrinsics.throwNpe();
        }
        receiveOrClosed.completeResumeReceive(resumeToken);
        return receive.getOfferResult();
    }
    
    @Nullable
    protected final Closed<?> getClosedForSend() {
        LockFreeLinkedListNode prevNode;
        if (!((prevNode = this.queue.getPrevNode()) instanceof Closed)) {
            prevNode = null;
        }
        final Closed closed = (Closed)prevNode;
        Closed<?> closed2;
        if (closed != null) {
            final Closed it = closed;
            final int n = 0;
            this.helpClose(it);
            closed2 = it;
        }
        else {
            closed2 = null;
        }
        return closed2;
    }
    
    @Nullable
    protected final Closed<?> getClosedForReceive() {
        LockFreeLinkedListNode nextNode;
        if (!((nextNode = this.queue.getNextNode()) instanceof Closed)) {
            nextNode = null;
        }
        final Closed closed = (Closed)nextNode;
        Closed<?> closed2;
        if (closed != null) {
            final Closed it = closed;
            final int n = 0;
            this.helpClose(it);
            closed2 = it;
        }
        else {
            closed2 = null;
        }
        return closed2;
    }
    
    @Nullable
    protected final Send takeFirstSendOrPeekClosed() {
        final LockFreeLinkedListNode this_$iv = this.queue;
        final int $i$f$removeFirstIfIsInstanceOfOrPeekIf = 0;
        LockFreeLinkedListNode lockFreeLinkedListNode;
        while (true) {
            final Object next = this_$iv.getNext();
            if (next == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            final LockFreeLinkedListNode first$iv = (LockFreeLinkedListNode)next;
            if (first$iv == this_$iv) {
                lockFreeLinkedListNode = null;
                break;
            }
            if (!(first$iv instanceof Send)) {
                lockFreeLinkedListNode = null;
                break;
            }
            final Send it = (Send)first$iv;
            final int n = 0;
            if (it instanceof Closed) {
                lockFreeLinkedListNode = first$iv;
                break;
            }
            if (first$iv.remove()) {
                lockFreeLinkedListNode = first$iv;
                break;
            }
            first$iv.helpDelete();
        }
        return (Send)lockFreeLinkedListNode;
    }
    
    @Nullable
    protected final ReceiveOrClosed<?> sendBuffered(final E element) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlinx/coroutines/channels/AbstractSendChannel.queue:Lkotlinx/coroutines/internal/LockFreeLinkedListHead;
        //     4: astore_2       
        //     5: new             Lkotlinx/coroutines/channels/AbstractSendChannel$SendBuffered;
        //     8: dup            
        //     9: aload_1         /* element */
        //    10: invokespecial   kotlinx/coroutines/channels/AbstractSendChannel$SendBuffered.<init>:(Ljava/lang/Object;)V
        //    13: checkcast       Lkotlinx/coroutines/internal/LockFreeLinkedListNode;
        //    16: astore_3        /* node$iv */
        //    17: iconst_0       
        //    18: istore          $i$f$addLastIfPrev
        //    20: nop            
        //    21: aload_2         /* this_$iv */
        //    22: invokevirtual   kotlinx/coroutines/internal/LockFreeLinkedListNode.getPrev:()Ljava/lang/Object;
        //    25: dup            
        //    26: ifnonnull       39
        //    29: new             Lkotlin/TypeCastException;
        //    32: dup            
        //    33: ldc             "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        //    35: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    38: athrow         
        //    39: checkcast       Lkotlinx/coroutines/internal/LockFreeLinkedListNode;
        //    42: astore          prev$iv
        //    44: aload           prev$iv
        //    46: astore          prev
        //    48: iconst_0       
        //    49: istore          $i$a$-addLastIfPrev-AbstractSendChannel$sendBuffered$1
        //    51: aload           prev
        //    53: instanceof      Lkotlinx/coroutines/channels/ReceiveOrClosed;
        //    56: ifeq            65
        //    59: aload           prev
        //    61: checkcast       Lkotlinx/coroutines/channels/ReceiveOrClosed;
        //    64: areturn        
        //    65: iconst_1       
        //    66: ifne            72
        //    69: goto            88
        //    72: aload           prev$iv
        //    74: aload_3         /* node$iv */
        //    75: aload_2         /* this_$iv */
        //    76: invokevirtual   kotlinx/coroutines/internal/LockFreeLinkedListNode.addNext:(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Z
        //    79: ifeq            85
        //    82: goto            88
        //    85: goto            20
        //    88: aconst_null    
        //    89: areturn        
        //    Signature:
        //  (TE;)Lkotlinx/coroutines/channels/ReceiveOrClosed<*>;
        //    StackMapTable: 00 06 FE 00 14 07 00 BC 07 00 C4 01 52 07 00 05 FE 00 19 07 00 C4 07 00 C4 01 06 0C 02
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
    
    @NotNull
    protected final LockFreeLinkedListNode.AddLastDesc<?> describeSendBuffered(final E element) {
        return new SendBufferedDesc(this.queue, element);
    }
    
    @NotNull
    protected final LockFreeLinkedListNode.AddLastDesc<?> describeSendConflated(final E element) {
        return new SendConflatedDesc(this.queue, element);
    }
    
    @Override
    public final boolean isClosedForSend() {
        return this.getClosedForSend() != null;
    }
    
    @Override
    public final boolean isFull() {
        return this.getFull();
    }
    
    private final boolean getFull() {
        return !(this.queue.getNextNode() instanceof ReceiveOrClosed) && this.isBufferFull();
    }
    
    @Nullable
    @Override
    public final Object send(final E element, @NotNull final Continuation<? super Unit> $completion) {
        if (this.offer(element)) {
            return Unit.INSTANCE;
        }
        return this.sendSuspend(element, $completion);
    }
    
    @Nullable
    public final Object sendFair$kotlinx_coroutines_core(final E element, @NotNull final Continuation<? super Unit> $completion) {
        if (this.offer(element)) {
            return YieldKt.yield($completion);
        }
        return this.sendSuspend(element, $completion);
    }
    
    @Override
    public final boolean offer(final E element) {
        final Object result = this.offerInternal(element);
        if (result == AbstractChannelKt.OFFER_SUCCESS) {
            return true;
        }
        if (result == AbstractChannelKt.OFFER_FAILED) {
            final Closed<?> closedForSend = this.getClosedForSend();
            if (closedForSend != null) {
                final Throwable sendException = closedForSend.getSendException();
                if (sendException != null) {
                    final Throwable it = sendException;
                    final int n = 0;
                    final Throwable recoverStackTrace = StackTraceRecoveryKt.recoverStackTrace(it);
                    if (recoverStackTrace != null) {
                        throw recoverStackTrace;
                    }
                }
            }
            return false;
        }
        if (result instanceof Closed) {
            throw StackTraceRecoveryKt.recoverStackTrace(((Closed)result).getSendException());
        }
        throw new IllegalStateException(("offerInternal returned " + result).toString());
    }
    
    @Nullable
    final /* synthetic */ Object sendSuspend(final E element, @NotNull final Continuation<? super Unit> $completion) {
        final int $i$f$suspendAtomicCancellableCoroutine = 0;
        final Continuation uCont$iv = $completion;
        final int n = 0;
        final CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont$iv), 0);
        final CancellableContinuation cont = cancellable$iv;
        final int n2 = 0;
        while (true) {
            if (this.getFull()) {
                final SendElement send = new SendElement(element, cont);
                final Object enqueueResult = this.enqueueSend(send);
                if (enqueueResult == null) {
                    CancellableContinuationKt.removeOnCancellation(cont, send);
                    break;
                }
                if (enqueueResult instanceof Closed) {
                    this.helpClose((Closed)enqueueResult);
                    final Continuation continuation = cont;
                    final Throwable sendException = ((Closed)enqueueResult).getSendException();
                    final Continuation continuation2 = continuation;
                    final Result.Companion companion = Result.Companion;
                    continuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(sendException)));
                    break;
                }
                if (enqueueResult != AbstractChannelKt.ENQUEUE_FAILED) {
                    if (!(enqueueResult instanceof Receive)) {
                        throw new IllegalStateException(("enqueueSend returned " + enqueueResult).toString());
                    }
                }
            }
            final Object offerResult = this.offerInternal(element);
            if (offerResult == AbstractChannelKt.OFFER_SUCCESS) {
                final Continuation continuation3 = cont;
                final Unit instance = Unit.INSTANCE;
                final Continuation continuation4 = continuation3;
                final Result.Companion companion2 = Result.Companion;
                continuation4.resumeWith(Result.constructor-impl(instance));
                break;
            }
            if (offerResult == AbstractChannelKt.OFFER_FAILED) {
                continue;
            }
            if (offerResult instanceof Closed) {
                this.helpClose((Closed)offerResult);
                final Continuation continuation5 = cont;
                final Throwable sendException2 = ((Closed)offerResult).getSendException();
                final Continuation continuation6 = continuation5;
                final Result.Companion companion3 = Result.Companion;
                continuation6.resumeWith(Result.constructor-impl(ResultKt.createFailure(sendException2)));
                break;
            }
            throw new IllegalStateException(("offerInternal returned " + offerResult).toString());
        }
        final Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result;
    }
    
    private final Object enqueueSend(final Send send) {
        if (this.isBufferAlwaysFull()) {
            final LockFreeLinkedListNode this_$iv = this.queue;
            final int $i$f$addLastIfPrev = 0;
            LockFreeLinkedListNode prev$iv;
            do {
                final Object prev3 = this_$iv.getPrev();
                if (prev3 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                }
                final LockFreeLinkedListNode prev;
                prev$iv = (prev = (LockFreeLinkedListNode)prev3);
                final int n = 0;
                if (prev instanceof ReceiveOrClosed) {
                    return prev;
                }
                if (!true) {
                    break;
                }
            } while (!prev$iv.addNext(send, this_$iv));
        }
        else {
            final LockFreeLinkedListNode this_$iv = this.queue;
            final int $i$f$addLastIfPrevAndIf = 0;
            final LockFreeLinkedListNode this_$iv$iv = this_$iv;
            final int $i$f$makeCondAddOp = 0;
            final LockFreeLinkedListNode.CondAddOp condAdd$iv = new LockFreeLinkedListNode.CondAddOp(send, send, this) {
                @Nullable
                @Override
                public Object prepare(@NotNull final LockFreeLinkedListNode affected) {
                    Intrinsics.checkParameterIsNotNull(affected, "affected");
                    final int n = 0;
                    return this.this$0.isBufferFull() ? null : LockFreeLinkedListKt.getCONDITION_FALSE();
                }
            };
            boolean b = false;
        Label_0215:
            while (true) {
                final Object prev4 = this_$iv.getPrev();
                if (prev4 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                }
                final LockFreeLinkedListNode prev2;
                final LockFreeLinkedListNode prev$iv = prev2 = (LockFreeLinkedListNode)prev4;
                final int n2 = 0;
                if (prev2 instanceof ReceiveOrClosed) {
                    return prev2;
                }
                if (!true) {
                    b = false;
                    break;
                }
                switch (prev$iv.tryCondAddNext(send, this_$iv, condAdd$iv)) {
                    case 1: {
                        b = true;
                        break Label_0215;
                    }
                    case 2: {
                        b = false;
                        break Label_0215;
                    }
                    default: {
                        continue;
                    }
                }
            }
            if (!b) {
                return AbstractChannelKt.ENQUEUE_FAILED;
            }
        }
        return null;
    }
    
    @Override
    public boolean close(@Nullable final Throwable cause) {
        final Closed closed = new Closed(cause);
        final LockFreeLinkedListNode this_$iv = this.queue;
        final int $i$f$addLastIfPrev = 0;
        boolean b;
        while (true) {
            final Object prev = this_$iv.getPrev();
            if (prev == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            final LockFreeLinkedListNode it;
            final LockFreeLinkedListNode prev$iv = it = (LockFreeLinkedListNode)prev;
            final int n = 0;
            if (it instanceof Closed) {
                b = false;
                break;
            }
            if (prev$iv.addNext(closed, this_$iv)) {
                b = true;
                break;
            }
        }
        final boolean closeAdded = b;
        if (closeAdded) {
            this.helpClose(closed);
            this.invokeOnCloseHandler(cause);
            return true;
        }
        final LockFreeLinkedListNode prevNode = this.queue.getPrevNode();
        if (prevNode == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.Closed<*>");
        }
        final Closed actualClosed = (Closed)prevNode;
        this.helpClose(actualClosed);
        return false;
    }
    
    private final void invokeOnCloseHandler(final Throwable cause) {
        final Object handler = this.onCloseHandler;
        if (handler != null && handler != AbstractChannelKt.HANDLER_INVOKED && AbstractSendChannel.onCloseHandler$FU.compareAndSet(this, handler, AbstractChannelKt.HANDLER_INVOKED)) {
            ((Function1)TypeIntrinsics.beforeCheckcastToFunctionOfArity(handler, 1)).invoke(cause);
        }
    }
    
    @Override
    public void invokeOnClose(@NotNull final Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        if (AbstractSendChannel.onCloseHandler$FU.compareAndSet(this, null, handler)) {
            final Closed closedToken = this.getClosedForSend();
            if (closedToken != null && AbstractSendChannel.onCloseHandler$FU.compareAndSet(this, handler, AbstractChannelKt.HANDLER_INVOKED)) {
                handler.invoke(closedToken.closeCause);
            }
            return;
        }
        final Object value = this.onCloseHandler;
        if (value == AbstractChannelKt.HANDLER_INVOKED) {
            throw new IllegalStateException("Another handler was already registered and successfully invoked");
        }
        throw new IllegalStateException("Another handler was already registered: " + value);
    }
    
    private final void helpClose(final Closed<?> closed) {
        while (true) {
            final LockFreeLinkedListNode previous = closed.getPrevNode();
            if (previous instanceof LockFreeLinkedListHead || !(previous instanceof Receive)) {
                break;
            }
            if (!previous.remove()) {
                previous.helpRemove();
            }
            else {
                final Receive receive = (Receive)previous;
                ((Receive)previous).resumeReceiveClosed(closed);
            }
        }
        this.onClosedIdempotent(closed);
    }
    
    protected void onClosedIdempotent(@NotNull final LockFreeLinkedListNode closed) {
        Intrinsics.checkParameterIsNotNull(closed, "closed");
    }
    
    @Nullable
    protected ReceiveOrClosed<E> takeFirstReceiveOrPeekClosed() {
        final LockFreeLinkedListNode this_$iv = this.queue;
        final int $i$f$removeFirstIfIsInstanceOfOrPeekIf = 0;
        LockFreeLinkedListNode lockFreeLinkedListNode;
        while (true) {
            final Object next = this_$iv.getNext();
            if (next == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            final LockFreeLinkedListNode first$iv = (LockFreeLinkedListNode)next;
            if (first$iv == this_$iv) {
                lockFreeLinkedListNode = null;
                break;
            }
            if (!(first$iv instanceof ReceiveOrClosed)) {
                lockFreeLinkedListNode = null;
                break;
            }
            final ReceiveOrClosed it = (ReceiveOrClosed)first$iv;
            final int n = 0;
            if (it instanceof Closed) {
                lockFreeLinkedListNode = first$iv;
                break;
            }
            if (first$iv.remove()) {
                lockFreeLinkedListNode = first$iv;
                break;
            }
            first$iv.helpDelete();
        }
        return (ReceiveOrClosed<E>)lockFreeLinkedListNode;
    }
    
    @NotNull
    protected final TryOfferDesc<E> describeTryOffer(final E element) {
        return new TryOfferDesc<E>(element, this.queue);
    }
    
    @NotNull
    @Override
    public final SelectClause2<E, SendChannel<E>> getOnSend() {
        return (SelectClause2<E, SendChannel<E>>)new AbstractSendChannel$onSend.AbstractSendChannel$onSend$1(this);
    }
    
    private final <R> void registerSelectSend(final SelectInstance<? super R> select, final E element, final Function2<? super SendChannel<? super E>, ? super Continuation<? super R>, ?> block) {
        while (!select.isSelected()) {
            if (this.getFull()) {
                final SendSelect node = new SendSelect(element, (SendChannel<? super Object>)this, (SelectInstance<? super Object>)select, block);
                final Object enqueueResult = this.enqueueSend(node);
                if (enqueueResult == null) {
                    select.disposeOnSelect(node);
                    return;
                }
                if (enqueueResult instanceof Closed) {
                    this.helpClose((Closed<?>)enqueueResult);
                    throw StackTraceRecoveryKt.recoverStackTrace(((Closed)enqueueResult).getSendException());
                }
                if (enqueueResult != AbstractChannelKt.ENQUEUE_FAILED) {
                    if (!(enqueueResult instanceof Receive)) {
                        throw new IllegalStateException(("enqueueSend returned " + enqueueResult + ' ').toString());
                    }
                }
            }
            final Object offerResult = this.offerSelectInternal(element, select);
            if (offerResult == SelectKt.getALREADY_SELECTED()) {
                return;
            }
            if (offerResult == AbstractChannelKt.OFFER_FAILED) {
                continue;
            }
            if (offerResult == AbstractChannelKt.OFFER_SUCCESS) {
                UndispatchedKt.startCoroutineUnintercepted((Function2<? super AbstractSendChannel, ? super Continuation<? super Object>, ?>)block, this, select.getCompletion());
                return;
            }
            if (offerResult instanceof Closed) {
                this.helpClose((Closed<?>)offerResult);
                throw StackTraceRecoveryKt.recoverStackTrace(((Closed)offerResult).getSendException());
            }
            throw new IllegalStateException(("offerSelectInternal returned " + offerResult).toString());
        }
    }
    
    @NotNull
    @Override
    public String toString() {
        return DebugStringsKt.getClassSimpleName(this) + '@' + DebugStringsKt.getHexAddress(this) + '{' + this.getQueueDebugStateString() + '}' + this.getBufferDebugString();
    }
    
    private final String getQueueDebugStateString() {
        final LockFreeLinkedListNode head = this.queue.getNextNode();
        if (head == this.queue) {
            return "EmptyQueue";
        }
        final LockFreeLinkedListNode lockFreeLinkedListNode = head;
        String result = (lockFreeLinkedListNode instanceof Closed) ? head.toString() : ((lockFreeLinkedListNode instanceof Receive) ? "ReceiveQueued" : ((lockFreeLinkedListNode instanceof Send) ? "SendQueued" : ("UNEXPECTED:" + head)));
        final LockFreeLinkedListNode tail = this.queue.getPrevNode();
        if (tail != head) {
            result = result + ",queueSize=" + this.countQueueSize();
            if (tail instanceof Closed) {
                result = result + ",closedForSend=" + tail;
            }
        }
        return result;
    }
    
    private final int countQueueSize() {
        int size = 0;
        final LockFreeLinkedListHead this_$iv = this.queue;
        final int $i$f$forEach = 0;
        final Object next = this_$iv.getNext();
        if (next == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        }
        for (LockFreeLinkedListNode cur$iv = (LockFreeLinkedListNode)next; Intrinsics.areEqual(cur$iv, this_$iv) ^ true; cur$iv = cur$iv.getNextNode()) {
            if (cur$iv instanceof LockFreeLinkedListNode) {
                final LockFreeLinkedListNode it = cur$iv;
                final int n = 0;
                size++;
            }
        }
        return size;
    }
    
    @NotNull
    protected String getBufferDebugString() {
        return "";
    }
    
    public AbstractSendChannel() {
        this.queue = new LockFreeLinkedListHead();
        this.onCloseHandler = null;
    }
    
    static {
        onCloseHandler$FU = AtomicReferenceFieldUpdater.newUpdater(AbstractSendChannel.class, Object.class, "onCloseHandler");
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0012\u0018\u0000*\u0004\b\u0001\u0010\u00012\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0003`\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0001¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0014¨\u0006\r" }, d2 = { "Lkotlinx/coroutines/channels/AbstractSendChannel$SendBufferedDesc;", "E", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lkotlinx/coroutines/channels/AbstractSendChannel$SendBuffered;", "Lkotlinx/coroutines/internal/AddLastDesc;", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "element", "(Lkotlinx/coroutines/internal/LockFreeLinkedListHead;Ljava/lang/Object;)V", "failure", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "kotlinx-coroutines-core" })
    private static class SendBufferedDesc<E> extends AddLastDesc<SendBuffered<? extends E>>
    {
        @Nullable
        @Override
        protected Object failure(@NotNull final LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            return (affected instanceof Closed) ? affected : ((affected instanceof ReceiveOrClosed) ? AbstractChannelKt.OFFER_FAILED : null);
        }
        
        public SendBufferedDesc(@NotNull final LockFreeLinkedListHead queue, final E element) {
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            super(queue, new SendBuffered<Object>(element));
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0014¨\u0006\f" }, d2 = { "Lkotlinx/coroutines/channels/AbstractSendChannel$SendConflatedDesc;", "E", "Lkotlinx/coroutines/channels/AbstractSendChannel$SendBufferedDesc;", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "element", "(Lkotlinx/coroutines/internal/LockFreeLinkedListHead;Ljava/lang/Object;)V", "finishOnSuccess", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "next", "kotlinx-coroutines-core" })
    private static final class SendConflatedDesc<E> extends SendBufferedDesc<E>
    {
        @Override
        protected void finishOnSuccess(@NotNull final LockFreeLinkedListNode affected, @NotNull final LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            super.finishOnSuccess(affected, next);
            LockFreeLinkedListNode lockFreeLinkedListNode = affected;
            if (!(affected instanceof SendBuffered)) {
                lockFreeLinkedListNode = null;
            }
            final SendBuffered sendBuffered = (SendBuffered)lockFreeLinkedListNode;
            if (sendBuffered != null) {
                sendBuffered.remove();
            }
        }
        
        public SendConflatedDesc(@NotNull final LockFreeLinkedListHead queue, final E element) {
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            super(queue, element);
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0004\u0018\u0000*\u0004\b\u0001\u0010\u00012\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0003`\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\u0016\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0014R\u0012\u0010\u0005\u001a\u00028\u00018\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012" }, d2 = { "Lkotlinx/coroutines/channels/AbstractSendChannel$TryOfferDesc;", "E", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "Lkotlinx/coroutines/channels/ReceiveOrClosed;", "Lkotlinx/coroutines/internal/RemoveFirstDesc;", "element", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "(Ljava/lang/Object;Lkotlinx/coroutines/internal/LockFreeLinkedListHead;)V", "Ljava/lang/Object;", "resumeToken", "", "failure", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "validatePrepared", "", "node", "kotlinx-coroutines-core" })
    protected static final class TryOfferDesc<E> extends RemoveFirstDesc<ReceiveOrClosed<? super E>>
    {
        @JvmField
        @Nullable
        public Object resumeToken;
        @JvmField
        public final E element;
        
        @Nullable
        @Override
        protected Object failure(@NotNull final LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            return (affected instanceof Closed) ? affected : ((affected instanceof ReceiveOrClosed) ? null : AbstractChannelKt.OFFER_FAILED);
        }
        
        protected boolean validatePrepared(@NotNull final ReceiveOrClosed<? super E> node) {
            Intrinsics.checkParameterIsNotNull(node, "node");
            final Object tryResumeReceive = node.tryResumeReceive(this.element, this);
            if (tryResumeReceive != null) {
                final Object token = tryResumeReceive;
                this.resumeToken = token;
                return true;
            }
            return false;
        }
        
        public TryOfferDesc(final E element, @NotNull final LockFreeLinkedListHead queue) {
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            super(queue);
            this.element = element;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000F\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u0001*\u0004\b\u0002\u0010\u00022\u00020\u00032\u00020\u0004BX\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\n\u0012(\u0010\u000b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0016J\u0014\u0010\u0016\u001a\u00020\u00132\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u0016R7\u0010\u000b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f8\u0006X\u0087\u0004\u00f8\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u000fR\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\n8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d" }, d2 = { "Lkotlinx/coroutines/channels/AbstractSendChannel$SendSelect;", "E", "R", "Lkotlinx/coroutines/channels/Send;", "Lkotlinx/coroutines/DisposableHandle;", "pollResult", "", "channel", "Lkotlinx/coroutines/channels/SendChannel;", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/Object;Lkotlinx/coroutines/channels/SendChannel;Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "getPollResult", "()Ljava/lang/Object;", "completeResumeSend", "", "token", "dispose", "resumeSendClosed", "closed", "Lkotlinx/coroutines/channels/Closed;", "toString", "", "tryResumeSend", "idempotent", "kotlinx-coroutines-core" })
    private static final class SendSelect<E, R> extends Send implements DisposableHandle
    {
        @Nullable
        private final Object pollResult;
        @JvmField
        @NotNull
        public final SendChannel<E> channel;
        @JvmField
        @NotNull
        public final SelectInstance<R> select;
        @JvmField
        @NotNull
        public final Function2<SendChannel<? super E>, Continuation<? super R>, Object> block;
        
        @Nullable
        @Override
        public Object tryResumeSend(@Nullable final Object idempotent) {
            return this.select.trySelect(idempotent) ? AbstractChannelKt.SELECT_STARTED : null;
        }
        
        @Override
        public void completeResumeSend(@NotNull final Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n = 0;
                if (token != AbstractChannelKt.SELECT_STARTED) {
                    throw new AssertionError();
                }
            }
            ContinuationKt.startCoroutine((Function2<? super SendChannel<E>, ? super Continuation<? super Object>, ?>)this.block, this.channel, (Continuation<? super Object>)this.select.getCompletion());
        }
        
        @Override
        public void dispose() {
            this.remove();
        }
        
        @Override
        public void resumeSendClosed(@NotNull final Closed<?> closed) {
            Intrinsics.checkParameterIsNotNull(closed, "closed");
            if (this.select.trySelect(null)) {
                this.select.resumeSelectCancellableWithException(closed.getSendException());
            }
        }
        
        @NotNull
        @Override
        public String toString() {
            return "SendSelect(" + this.getPollResult() + ")[" + this.channel + ", " + this.select + ']';
        }
        
        @Nullable
        @Override
        public Object getPollResult() {
            return this.pollResult;
        }
        
        public SendSelect(@Nullable final Object pollResult, @NotNull final SendChannel<? super E> channel, @NotNull final SelectInstance<? super R> select, @NotNull final Function2<? super SendChannel<? super E>, ? super Continuation<? super R>, ?> block) {
            Intrinsics.checkParameterIsNotNull(channel, "channel");
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            this.pollResult = pollResult;
            this.channel = (SendChannel<E>)channel;
            this.select = (SelectInstance<R>)select;
            this.block = (Function2<SendChannel<? super E>, Continuation<? super R>, Object>)block;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0002\u0010\u0004J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0016J\u0014\u0010\r\u001a\u00020\u000b2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0016J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0016R\u0012\u0010\u0003\u001a\u00028\u00018\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012" }, d2 = { "Lkotlinx/coroutines/channels/AbstractSendChannel$SendBuffered;", "E", "Lkotlinx/coroutines/channels/Send;", "element", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "pollResult", "", "getPollResult", "()Ljava/lang/Object;", "completeResumeSend", "", "token", "resumeSendClosed", "closed", "Lkotlinx/coroutines/channels/Closed;", "tryResumeSend", "idempotent", "kotlinx-coroutines-core" })
    public static final class SendBuffered<E> extends Send
    {
        @JvmField
        public final E element;
        
        @Nullable
        @Override
        public Object getPollResult() {
            return this.element;
        }
        
        @Nullable
        @Override
        public Object tryResumeSend(@Nullable final Object idempotent) {
            return AbstractChannelKt.SEND_RESUMED;
        }
        
        @Override
        public void completeResumeSend(@NotNull final Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n = 0;
                if (token != AbstractChannelKt.SEND_RESUMED) {
                    throw new AssertionError();
                }
            }
        }
        
        @Override
        public void resumeSendClosed(@NotNull final Closed<?> closed) {
            Intrinsics.checkParameterIsNotNull(closed, "closed");
        }
        
        public SendBuffered(final E element) {
            this.element = element;
        }
    }
}
