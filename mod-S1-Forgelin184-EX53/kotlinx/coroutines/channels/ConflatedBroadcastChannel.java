// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.channels;

import kotlin.jvm.JvmField;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.SelectClause2;
import kotlin.coroutines.Continuation;
import java.util.concurrent.CancellationException;
import kotlin.DeprecationLevel;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DebugKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.TypeCastException;
import org.jetbrains.annotations.Nullable;
import kotlinx.coroutines.internal.Symbol;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 B*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0004CBDEB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005B\u0007¢\u0006\u0004\b\u0004\u0010\u0006J?\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u00072\u0014\u0010\t\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0018\u00010\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0010\u001a\u00020\u00142\u000e\u0010\u000e\u001a\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u0013H\u0016¢\u0006\u0004\b\u0010\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0011J\u001d\u0010\u0017\u001a\u00020\u00142\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001c\u001a\u00020\u00142\u0018\u0010\u001b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u00140\u0019j\u0002`\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010 \u001a\u00028\u0000H\u0002¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0016¢\u0006\u0004\b'\u0010(JX\u00101\u001a\u00020\u0014\"\u0004\b\u0001\u0010)2\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00010*2\u0006\u0010 \u001a\u00028\u00002(\u00100\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000-\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010.\u0012\u0006\u0012\u0004\u0018\u00010/0,H\u0002\u00f8\u0001\u0000¢\u0006\u0004\b1\u00102J?\u00103\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0018\u00010\u00072\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b3\u0010\fJ\u001b\u00104\u001a\u00020\u00142\u0006\u0010 \u001a\u00028\u0000H\u0096@\u00f8\u0001\u0000¢\u0006\u0004\b4\u00105R\u0016\u00106\u001a\u00020\u000f8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0016\u00108\u001a\u00020\u000f8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00107R(\u0010<\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000-098V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0019\u0010\u0003\u001a\u00028\u00008F@\u0006¢\u0006\f\u0012\u0004\b?\u0010\u0006\u001a\u0004\b=\u0010>R\u0015\u0010A\u001a\u0004\u0018\u00018\u00008F@\u0006¢\u0006\u0006\u001a\u0004\b@\u0010>\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006F" }, d2 = { "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel;", "E", "Lkotlinx/coroutines/channels/BroadcastChannel;", "value", "<init>", "(Ljava/lang/Object;)V", "()V", "", "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;", "list", "subscriber", "addSubscriber", "([Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;)[Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;", "", "cause", "", "cancel", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "", "(Ljava/util/concurrent/CancellationException;)V", "close", "closeSubscriber", "(Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;)V", "Lkotlin/Function1;", "Lkotlinx/coroutines/channels/Handler;", "handler", "invokeOnClose", "(Lkotlin/jvm/functions/Function1;)V", "invokeOnCloseHandler", "(Ljava/lang/Throwable;)V", "element", "offer", "(Ljava/lang/Object;)Z", "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Closed;", "offerInternal", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Closed;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "openSubscription", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/Function2;", "Lkotlinx/coroutines/channels/SendChannel;", "Lkotlin/coroutines/Continuation;", "", "block", "registerSelectSend", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "removeSubscriber", "send", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isClosedForSend", "()Z", "isFull", "Lkotlinx/coroutines/selects/SelectClause2;", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "onSend", "getValue", "()Ljava/lang/Object;", "value$annotations", "getValueOrNull", "valueOrNull", "Companion", "Closed", "State", "Subscriber", "kotlinx-coroutines-core" })
@ExperimentalCoroutinesApi
public final class ConflatedBroadcastChannel<E> implements BroadcastChannel<E>
{
    private volatile Object _state;
    private static final AtomicReferenceFieldUpdater _state$FU;
    private volatile int _updating;
    private static final AtomicIntegerFieldUpdater _updating$FU;
    private volatile Object onCloseHandler;
    private static final AtomicReferenceFieldUpdater onCloseHandler$FU;
    private static final Closed CLOSED;
    private static final Symbol UNDEFINED;
    private static final State<Object> INITIAL_STATE;
    private static final Companion Companion;
    
    public final E getValue() {
        final ConflatedBroadcastChannel $this$loop$iv = this;
        final int $i$f$loop = 0;
        final Object state = $this$loop$iv._state;
        final int n = 0;
        final Object o = state;
        if (o instanceof Closed) {
            throw ((Closed)state).getValueException();
        }
        if (!(o instanceof State)) {
            throw new IllegalStateException(("Invalid state " + state).toString());
        }
        if (((State)state).value == ConflatedBroadcastChannel.UNDEFINED) {
            throw new IllegalStateException("No value");
        }
        return (E)((State)state).value;
    }
    
    @Nullable
    public final E getValueOrNull() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlinx/coroutines/channels/ConflatedBroadcastChannel._state:Ljava/lang/Object;
        //     4: astore_1        /* state */
        //     5: aload_1         /* state */
        //     6: instanceof      Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Closed;
        //     9: ifeq            16
        //    12: aconst_null    
        //    13: goto            88
        //    16: aload_1         /* state */
        //    17: instanceof      Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$State;
        //    20: ifeq            51
        //    23: getstatic       kotlinx/coroutines/channels/ConflatedBroadcastChannel.UNDEFINED:Lkotlinx/coroutines/internal/Symbol;
        //    26: astore_2       
        //    27: aload_1         /* state */
        //    28: checkcast       Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$State;
        //    31: getfield        kotlinx/coroutines/channels/ConflatedBroadcastChannel$State.value:Ljava/lang/Object;
        //    34: astore_3        /* value$iv */
        //    35: iconst_0       
        //    36: istore          $i$f$unbox
        //    38: aload_3         /* value$iv */
        //    39: aload_2         /* this_$iv */
        //    40: if_acmpne       47
        //    43: aconst_null    
        //    44: goto            48
        //    47: aload_3         /* value$iv */
        //    48: goto            88
        //    51: new             Ljava/lang/StringBuilder;
        //    54: dup            
        //    55: invokespecial   java/lang/StringBuilder.<init>:()V
        //    58: ldc             "Invalid state "
        //    60: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    63: aload_1         /* state */
        //    64: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    67: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    70: astore_2       
        //    71: iconst_0       
        //    72: istore_3       
        //    73: new             Ljava/lang/IllegalStateException;
        //    76: dup            
        //    77: aload_2        
        //    78: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    81: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //    84: checkcast       Ljava/lang/Throwable;
        //    87: athrow         
        //    88: areturn        
        //    Signature:
        //  ()TE;
        //    StackMapTable: 00 05 FC 00 10 07 00 05 FE 00 1E 07 00 9F 07 00 05 01 40 07 00 05 F8 00 02 64 07 00 05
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
    
    @Override
    public boolean isClosedForSend() {
        return this._state instanceof Closed;
    }
    
    @Override
    public boolean isFull() {
        return false;
    }
    
    @NotNull
    @Override
    public ReceiveChannel<E> openSubscription() {
        final Subscriber subscriber = new Subscriber((ConflatedBroadcastChannel<E>)this);
        final ConflatedBroadcastChannel $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            final Object o = state;
            if (o instanceof Closed) {
                subscriber.close(((Closed)state).closeCause);
                return subscriber;
            }
            if (!(o instanceof State)) {
                throw new IllegalStateException(("Invalid state " + state).toString());
            }
            if (((State)state).value != ConflatedBroadcastChannel.UNDEFINED) {
                subscriber.offerInternal(((State)state).value);
            }
            final Object value = ((State)state).value;
            final Object o2 = state;
            if (o2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ConflatedBroadcastChannel.State<E>");
            }
            final State update = new State(value, (Subscriber<Object>[])this.addSubscriber(((State)o2).subscribers, (Subscriber<E>)subscriber));
            if (ConflatedBroadcastChannel._state$FU.compareAndSet(this, state, update)) {
                return subscriber;
            }
        }
    }
    
    private final void closeSubscriber(final Subscriber<E> subscriber) {
        final ConflatedBroadcastChannel $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            final Object o = state;
            if (o instanceof Closed) {
                return;
            }
            if (!(o instanceof State)) {
                throw new IllegalStateException(("Invalid state " + state).toString());
            }
            final Object value = ((State)state).value;
            final Object o2 = state;
            if (o2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ConflatedBroadcastChannel.State<E>");
            }
            final Subscriber<E>[] subscribers = ((State)o2).subscribers;
            if (subscribers == null) {
                Intrinsics.throwNpe();
            }
            final State update = new State(value, (Subscriber<Object>[])this.removeSubscriber(subscribers, (Subscriber<E>)subscriber));
            if (ConflatedBroadcastChannel._state$FU.compareAndSet(this, state, update)) {
                return;
            }
        }
    }
    
    private final Subscriber<E>[] addSubscriber(final Subscriber<E>[] list, final Subscriber<E> subscriber) {
        if (list == null) {
            final int n = 1;
            final Subscriber[] array = new Subscriber[n];
            for (int i = 0; i < n; ++i) {
                final Subscriber[] array2 = array;
                final int n2 = i;
                final Subscriber[] array3 = array2;
                final int n3 = 0;
                array3[n2] = subscriber;
            }
            return array;
        }
        return ArraysKt___ArraysJvmKt.plus(list, subscriber);
    }
    
    private final Subscriber<E>[] removeSubscriber(final Subscriber<E>[] list, final Subscriber<E> subscriber) {
        final int n = list.length;
        final int i = ArraysKt___ArraysKt.indexOf(list, subscriber);
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n2 = 0;
            if (i < 0) {
                throw new AssertionError();
            }
        }
        if (n == 1) {
            return null;
        }
        final Subscriber[] update = new Subscriber[n - 1];
        ArraysKt___ArraysJvmKt.copyInto$default(list, update, 0, 0, i, 6, null);
        ArraysKt___ArraysJvmKt.copyInto$default(list, update, i, i + 1, 0, 8, null);
        return update;
    }
    
    @Override
    public boolean close(@Nullable final Throwable cause) {
        final ConflatedBroadcastChannel $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            final Object o = state;
            if (o instanceof Closed) {
                return false;
            }
            if (!(o instanceof State)) {
                throw new IllegalStateException(("Invalid state " + state).toString());
            }
            final Closed update = (cause == null) ? ConflatedBroadcastChannel.CLOSED : new Closed(cause);
            if (!ConflatedBroadcastChannel._state$FU.compareAndSet(this, state, update)) {
                continue;
            }
            final Object o2 = state;
            if (o2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ConflatedBroadcastChannel.State<E>");
            }
            final Subscriber<E>[] subscribers = ((State)o2).subscribers;
            if (subscribers != null) {
                final Object[] $this$forEach$iv = subscribers;
                final int $i$f$forEach = 0;
                for (final Subscriber it : $this$forEach$iv) {
                    final Object element$iv = it;
                    final int n2 = 0;
                    it.close(cause);
                }
            }
            this.invokeOnCloseHandler(cause);
            return true;
        }
    }
    
    private final void invokeOnCloseHandler(final Throwable cause) {
        final Object handler = this.onCloseHandler;
        if (handler != null && handler != AbstractChannelKt.HANDLER_INVOKED && ConflatedBroadcastChannel.onCloseHandler$FU.compareAndSet(this, handler, AbstractChannelKt.HANDLER_INVOKED)) {
            ((Function1)TypeIntrinsics.beforeCheckcastToFunctionOfArity(handler, 1)).invoke(cause);
        }
    }
    
    @Override
    public void invokeOnClose(@NotNull final Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        if (ConflatedBroadcastChannel.onCloseHandler$FU.compareAndSet(this, null, handler)) {
            final Object state = this._state;
            if (state instanceof Closed && ConflatedBroadcastChannel.onCloseHandler$FU.compareAndSet(this, handler, AbstractChannelKt.HANDLER_INVOKED)) {
                handler.invoke(((Closed)state).closeCause);
            }
            return;
        }
        final Object value = this.onCloseHandler;
        if (value == AbstractChannelKt.HANDLER_INVOKED) {
            throw new IllegalStateException("Another handler was already registered and successfully invoked");
        }
        throw new IllegalStateException("Another handler was already registered: " + value);
    }
    
    @Override
    public void cancel(@Nullable final CancellationException cause) {
        this.close(cause);
    }
    
    @Nullable
    @Override
    public Object send(final E element, @NotNull final Continuation<? super Unit> $completion) {
        final Closed offerInternal = this.offerInternal(element);
        if (offerInternal != null) {
            final Closed it = offerInternal;
            final int n = 0;
            throw it.getSendException();
        }
        return Unit.INSTANCE;
    }
    
    @Override
    public boolean offer(final E element) {
        final Closed offerInternal = this.offerInternal(element);
        if (offerInternal != null) {
            final Closed it = offerInternal;
            final int n = 0;
            throw it.getSendException();
        }
        return true;
    }
    
    private final Closed offerInternal(final E element) {
        if (!ConflatedBroadcastChannel._updating$FU.compareAndSet(this, 0, 1)) {
            return null;
        }
        try {
            final ConflatedBroadcastChannel $this$loop$iv = this;
            final int $i$f$loop = 0;
            while (true) {
                final Object state = $this$loop$iv._state;
                final int n = 0;
                final Object o = state;
                if (o instanceof Closed) {
                    return (Closed)state;
                }
                if (!(o instanceof State)) {
                    throw new IllegalStateException(("Invalid state " + state).toString());
                }
                final Object o2 = state;
                if (o2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ConflatedBroadcastChannel.State<E>");
                }
                final State update = new State(element, (Subscriber<Object>[])((State)o2).subscribers);
                if (ConflatedBroadcastChannel._state$FU.compareAndSet(this, state, update)) {
                    final Subscriber<E>[] subscribers = ((State)state).subscribers;
                    if (subscribers != null) {
                        final Object[] $this$forEach$iv = subscribers;
                        final int $i$f$forEach = 0;
                        for (final Subscriber it : $this$forEach$iv) {
                            final Object element$iv = it;
                            final int n2 = 0;
                            it.offerInternal(element);
                        }
                    }
                    return null;
                }
            }
        }
        finally {
            this._updating = 0;
        }
    }
    
    @NotNull
    @Override
    public SelectClause2<E, SendChannel<E>> getOnSend() {
        return (SelectClause2<E, SendChannel<E>>)new ConflatedBroadcastChannel$onSend.ConflatedBroadcastChannel$onSend$1(this);
    }
    
    private final <R> void registerSelectSend(final SelectInstance<? super R> select, final E element, final Function2<? super SendChannel<? super E>, ? super Continuation<? super R>, ?> block) {
        if (!select.trySelect(null)) {
            return;
        }
        final Closed offerInternal = this.offerInternal(element);
        if (offerInternal != null) {
            final Closed it = offerInternal;
            final int n = 0;
            select.resumeSelectCancellableWithException(it.getSendException());
            return;
        }
        UndispatchedKt.startCoroutineUnintercepted((Function2<? super ConflatedBroadcastChannel, ? super Continuation<? super Object>, ?>)block, this, select.getCompletion());
    }
    
    public ConflatedBroadcastChannel() {
        this._state = ConflatedBroadcastChannel.INITIAL_STATE;
        this._updating = 0;
        this.onCloseHandler = null;
    }
    
    public ConflatedBroadcastChannel(final E value) {
        this();
        ConflatedBroadcastChannel._state$FU.lazySet(this, new State(value, null));
    }
    
    static {
        Companion = new Companion(null);
        CLOSED = new Closed(null);
        UNDEFINED = new Symbol("UNDEFINED");
        INITIAL_STATE = new State<Object>(ConflatedBroadcastChannel.UNDEFINED, null);
        _state$FU = AtomicReferenceFieldUpdater.newUpdater(ConflatedBroadcastChannel.class, Object.class, "_state");
        _updating$FU = AtomicIntegerFieldUpdater.newUpdater(ConflatedBroadcastChannel.class, "_updating");
        onCloseHandler$FU = AtomicReferenceFieldUpdater.newUpdater(ConflatedBroadcastChannel.class, Object.class, "onCloseHandler");
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0002¨\u0006\u000b" }, d2 = { "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Companion;", "", "()V", "CLOSED", "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Closed;", "CLOSED$annotations", "INITIAL_STATE", "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$State;", "UNDEFINED", "Lkotlinx/coroutines/internal/Symbol;", "UNDEFINED$annotations", "kotlinx-coroutines-core" })
    private static final class Companion
    {
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007R \u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\t" }, d2 = { "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$State;", "E", "", "value", "subscribers", "", "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;", "(Ljava/lang/Object;[Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;)V", "[Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;", "kotlinx-coroutines-core" })
    private static final class State<E>
    {
        @JvmField
        @Nullable
        public final Object value;
        @JvmField
        @Nullable
        public final Subscriber<E>[] subscribers;
        
        public State(@Nullable final Object value, @Nullable final Subscriber<E>[] subscribers) {
            this.value = value;
            this.subscribers = subscribers;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\n" }, d2 = { "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Closed;", "", "closeCause", "", "(Ljava/lang/Throwable;)V", "sendException", "getSendException", "()Ljava/lang/Throwable;", "valueException", "getValueException", "kotlinx-coroutines-core" })
    private static final class Closed
    {
        @JvmField
        @Nullable
        public final Throwable closeCause;
        
        @NotNull
        public final Throwable getSendException() {
            Throwable closeCause;
            if ((closeCause = this.closeCause) == null) {
                closeCause = new ClosedSendChannelException("Channel was closed");
            }
            return closeCause;
        }
        
        @NotNull
        public final Throwable getValueException() {
            Throwable closeCause;
            if ((closeCause = this.closeCause) == null) {
                closeCause = new IllegalStateException("Channel was closed");
            }
            return closeCause;
        }
        
        public Closed(@Nullable final Throwable closeCause) {
            this.closeCause = closeCause;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0010¢\u0006\u0002\b\u000bJ\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u000fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010" }, d2 = { "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;", "E", "Lkotlinx/coroutines/channels/ConflatedChannel;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "broadcastChannel", "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel;", "(Lkotlinx/coroutines/channels/ConflatedBroadcastChannel;)V", "cancelInternal", "", "cause", "", "cancelInternal$kotlinx_coroutines_core", "offerInternal", "", "element", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx-coroutines-core" })
    private static final class Subscriber<E> extends ConflatedChannel<E> implements ReceiveChannel<E>
    {
        private final ConflatedBroadcastChannel<E> broadcastChannel;
        
        @Override
        public boolean cancelInternal$kotlinx_coroutines_core(@Nullable final Throwable cause) {
            final boolean closed = this.close(cause);
            final int n = 0;
            if (closed) {
                ((ConflatedBroadcastChannel<Object>)this.broadcastChannel).closeSubscriber(this);
            }
            return closed;
        }
        
        @NotNull
        public Object offerInternal(final E element) {
            return super.offerInternal(element);
        }
        
        public Subscriber(@NotNull final ConflatedBroadcastChannel<E> broadcastChannel) {
            Intrinsics.checkParameterIsNotNull(broadcastChannel, "broadcastChannel");
            this.broadcastChannel = broadcastChannel;
        }
    }
}
