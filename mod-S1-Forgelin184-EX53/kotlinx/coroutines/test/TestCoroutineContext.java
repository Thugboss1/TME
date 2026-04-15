// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.test;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.EventLoop;
import kotlin.coroutines.AbstractCoroutineContextElement;
import java.util.ArrayList;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;
import java.util.Iterator;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.Nullable;
import kotlin.TypeCastException;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import kotlinx.coroutines.internal.ThreadSafeHeap;
import kotlinx.coroutines.CoroutineExceptionHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import kotlin.coroutines.CoroutineContext;

@Deprecated(message = "This API has been deprecated to integrate with Structured Concurrency.", replaceWith = @ReplaceWith(imports = { "kotlin.coroutines.test" }, expression = "TestCoroutineScope"), level = DeprecationLevel.WARNING)
@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001<B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0019J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0019J$\u0010\u001d\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u00032\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020!0 J$\u0010\"\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u00032\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020!0 J*\u0010#\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u00032\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020!0 J$\u0010$\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u00032\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020!0 J\u0006\u0010%\u001a\u00020\u001bJ\u0014\u0010&\u001a\u00020\u001b2\n\u0010'\u001a\u00060(j\u0002`)H\u0002J5\u0010*\u001a\u0002H+\"\u0004\b\u0000\u0010+2\u0006\u0010,\u001a\u0002H+2\u0018\u0010-\u001a\u0014\u0012\u0004\u0012\u0002H+\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002H+0.H\u0016¢\u0006\u0002\u00100J(\u00101\u001a\u0004\u0018\u0001H2\"\b\b\u0000\u00102*\u00020/2\f\u00103\u001a\b\u0012\u0004\u0012\u0002H204H\u0096\u0002¢\u0006\u0002\u00105J\u0014\u00106\u001a\u00020\u00012\n\u00103\u001a\u0006\u0012\u0002\b\u000304H\u0016J\u0010\u00107\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0019J\u001c\u00108\u001a\u00020\u00122\n\u0010'\u001a\u00060(j\u0002`)2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J\b\u00109\u001a\u00020\u0006H\u0002J\b\u0010:\u001a\u00020\u0003H\u0016J\u0006\u0010;\u001a\u00020\u001bJ\u0010\u0010;\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00060\bR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006=" }, d2 = { "Lkotlinx/coroutines/test/TestCoroutineContext;", "Lkotlin/coroutines/CoroutineContext;", "name", "", "(Ljava/lang/String;)V", "counter", "", "ctxDispatcher", "Lkotlinx/coroutines/test/TestCoroutineContext$Dispatcher;", "ctxHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptions", "", "", "getExceptions", "()Ljava/util/List;", "queue", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/test/TimedRunnableObsolete;", "time", "uncaughtExceptions", "", "advanceTimeBy", "delayTime", "unit", "Ljava/util/concurrent/TimeUnit;", "advanceTimeTo", "", "targetTime", "assertAllUnhandledExceptions", "message", "predicate", "Lkotlin/Function1;", "", "assertAnyUnhandledException", "assertExceptions", "assertUnhandledException", "cancelAllActions", "enqueue", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "Lkotlin/coroutines/CoroutineContext$Element;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "get", "E", "key", "Lkotlin/coroutines/CoroutineContext$Key;", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "minusKey", "now", "postDelayed", "processNextEvent", "toString", "triggerActions", "Dispatcher", "kotlinx-coroutines-core" })
public final class TestCoroutineContext implements CoroutineContext
{
    private final List<Throwable> uncaughtExceptions;
    private final Dispatcher ctxDispatcher;
    private final CoroutineExceptionHandler ctxHandler;
    private final ThreadSafeHeap<TimedRunnableObsolete> queue;
    private long counter;
    private long time;
    private final String name;
    
    @NotNull
    public final List<Throwable> getExceptions() {
        return this.uncaughtExceptions;
    }
    
    @Override
    public <R> R fold(final R initial, @NotNull final Function2<? super R, ? super Element, ? extends R> operation) {
        Intrinsics.checkParameterIsNotNull(operation, "operation");
        return (R)operation.invoke((Object)operation.invoke(initial, this.ctxDispatcher), this.ctxHandler);
    }
    
    @Nullable
    @Override
    public <E extends Element> E get(@NotNull final Key<E> key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        Element element;
        if (key == ContinuationInterceptor.Key) {
            final Dispatcher ctxDispatcher = this.ctxDispatcher;
            if (ctxDispatcher == null) {
                throw new TypeCastException("null cannot be cast to non-null type E");
            }
            element = ctxDispatcher;
        }
        else if (key == CoroutineExceptionHandler.Key) {
            final CoroutineExceptionHandler ctxHandler = this.ctxHandler;
            if (ctxHandler == null) {
                throw new TypeCastException("null cannot be cast to non-null type E");
            }
            element = ctxHandler;
        }
        else {
            element = null;
        }
        return (E)element;
    }
    
    @NotNull
    @Override
    public CoroutineContext minusKey(@NotNull final Key<?> key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return (key == ContinuationInterceptor.Key) ? this.ctxHandler : ((key == CoroutineExceptionHandler.Key) ? this.ctxDispatcher : ((CoroutineContext)this));
    }
    
    public final long now(@NotNull final TimeUnit unit) {
        Intrinsics.checkParameterIsNotNull(unit, "unit");
        return unit.convert(this.time, TimeUnit.NANOSECONDS);
    }
    
    public final long advanceTimeBy(final long delayTime, @NotNull final TimeUnit unit) {
        Intrinsics.checkParameterIsNotNull(unit, "unit");
        final long oldTime = this.time;
        this.advanceTimeTo(oldTime + unit.toNanos(delayTime), TimeUnit.NANOSECONDS);
        return unit.convert(this.time - oldTime, TimeUnit.NANOSECONDS);
    }
    
    public final void advanceTimeTo(final long targetTime, @NotNull final TimeUnit unit) {
        Intrinsics.checkParameterIsNotNull(unit, "unit");
        final long nanoTime = unit.toNanos(targetTime);
        this.triggerActions(nanoTime);
        if (nanoTime > this.time) {
            this.time = nanoTime;
        }
    }
    
    public final void triggerActions() {
        this.triggerActions(this.time);
    }
    
    public final void cancelAllActions() {
        if (!this.queue.isEmpty()) {
            this.queue.clear();
        }
    }
    
    public final void assertUnhandledException(@NotNull final String message, @NotNull final Function1<? super Throwable, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        if (this.uncaughtExceptions.size() != 1 || !predicate.invoke(this.uncaughtExceptions.get(0))) {
            throw new AssertionError((Object)message);
        }
        this.uncaughtExceptions.clear();
    }
    
    public final void assertAllUnhandledExceptions(@NotNull final String message, @NotNull final Function1<? super Throwable, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        final Iterable $this$all$iv = this.uncaughtExceptions;
        final int $i$f$all = 0;
        boolean b = false;
        Label_0095: {
            if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                b = true;
            }
            else {
                for (final Object element$iv : $this$all$iv) {
                    if (!predicate.invoke((Object)element$iv)) {
                        b = false;
                        break Label_0095;
                    }
                }
                b = true;
            }
        }
        if (!b) {
            throw new AssertionError((Object)message);
        }
        this.uncaughtExceptions.clear();
    }
    
    public final void assertAnyUnhandledException(@NotNull final String message, @NotNull final Function1<? super Throwable, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        final Iterable $this$any$iv = this.uncaughtExceptions;
        final int $i$f$any = 0;
        boolean b = false;
        Label_0095: {
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                b = false;
            }
            else {
                for (final Object element$iv : $this$any$iv) {
                    if (predicate.invoke((Object)element$iv)) {
                        b = true;
                        break Label_0095;
                    }
                }
                b = false;
            }
        }
        if (!b) {
            throw new AssertionError((Object)message);
        }
        this.uncaughtExceptions.clear();
    }
    
    public final void assertExceptions(@NotNull final String message, @NotNull final Function1<? super List<? extends Throwable>, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        if (!predicate.invoke(this.uncaughtExceptions)) {
            throw new AssertionError((Object)message);
        }
        this.uncaughtExceptions.clear();
    }
    
    private final void enqueue(final Runnable block) {
        final ThreadSafeHeap<TimedRunnableObsolete> queue = this.queue;
        final long counter;
        this.counter = (counter = this.counter) + 1L;
        queue.addLast(new TimedRunnableObsolete(block, counter, 0L, 4, null));
    }
    
    private final TimedRunnableObsolete postDelayed(final Runnable block, final long delayTime) {
        final long counter;
        this.counter = (counter = this.counter) + 1L;
        final TimedRunnableObsolete it = new TimedRunnableObsolete(block, counter, this.time + TimeUnit.MILLISECONDS.toNanos(delayTime));
        final int n = 0;
        this.queue.addLast(it);
        return it;
    }
    
    private final long processNextEvent() {
        final TimedRunnableObsolete current = this.queue.peek();
        if (current != null) {
            this.triggerActions(current.time);
        }
        return this.queue.isEmpty() ? Long.MAX_VALUE : 0L;
    }
    
    private final void triggerActions(final long targetTime) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_0         /* this */
        //     2: getfield        kotlinx/coroutines/test/TestCoroutineContext.queue:Lkotlinx/coroutines/internal/ThreadSafeHeap;
        //     5: astore          this_$iv
        //     7: iconst_0       
        //     8: istore          $i$f$removeFirstIf
        //    10: aload           this_$iv
        //    12: astore          lock$iv$iv
        //    14: iconst_0       
        //    15: istore          $i$f$synchronized
        //    17: iconst_0       
        //    18: istore          8
        //    20: iconst_0       
        //    21: istore          9
        //    23: aload           lock$iv$iv
        //    25: monitorenter   
        //    26: nop            
        //    27: iconst_0       
        //    28: istore          $i$a$-synchronized-ThreadSafeHeap$removeFirstIf$1$iv
        //    30: aload           this_$iv
        //    32: invokevirtual   kotlinx/coroutines/internal/ThreadSafeHeap.firstImpl:()Lkotlinx/coroutines/internal/ThreadSafeHeapNode;
        //    35: dup            
        //    36: ifnull          42
        //    39: goto            54
        //    42: pop            
        //    43: aconst_null    
        //    44: astore          11
        //    46: aload           6
        //    48: monitorexit    
        //    49: aload           11
        //    51: goto            115
        //    54: astore          first$iv
        //    56: aload           first$iv
        //    58: checkcast       Lkotlinx/coroutines/test/TimedRunnableObsolete;
        //    61: astore          it
        //    63: iconst_0       
        //    64: istore          $i$a$-removeFirstIf-TestCoroutineContext$triggerActions$current$1
        //    66: aload           it
        //    68: getfield        kotlinx/coroutines/test/TimedRunnableObsolete.time:J
        //    71: lload_1         /* targetTime */
        //    72: lcmp           
        //    73: ifgt            80
        //    76: iconst_1       
        //    77: goto            81
        //    80: iconst_0       
        //    81: ifeq            93
        //    84: aload           this_$iv
        //    86: iconst_0       
        //    87: invokevirtual   kotlinx/coroutines/internal/ThreadSafeHeap.removeAtImpl:(I)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;
        //    90: goto            94
        //    93: aconst_null    
        //    94: nop            
        //    95: astore          9
        //    97: aload           lock$iv$iv
        //    99: monitorexit    
        //   100: aload           9
        //   102: goto            113
        //   105: astore          9
        //   107: aload           lock$iv$iv
        //   109: monitorexit    
        //   110: aload           9
        //   112: athrow         
        //   113: nop            
        //   114: nop            
        //   115: checkcast       Lkotlinx/coroutines/test/TimedRunnableObsolete;
        //   118: dup            
        //   119: ifnull          125
        //   122: goto            129
        //   125: pop            
        //   126: goto            154
        //   129: astore_3        /* current */
        //   130: aload_3         /* current */
        //   131: getfield        kotlinx/coroutines/test/TimedRunnableObsolete.time:J
        //   134: lconst_0       
        //   135: lcmp           
        //   136: ifeq            147
        //   139: aload_0         /* this */
        //   140: aload_3         /* current */
        //   141: getfield        kotlinx/coroutines/test/TimedRunnableObsolete.time:J
        //   144: putfield        kotlinx/coroutines/test/TestCoroutineContext.time:J
        //   147: aload_3         /* current */
        //   148: invokevirtual   kotlinx/coroutines/test/TimedRunnableObsolete.run:()V
        //   151: goto            0
        //   154: return         
        //    StackMapTable: 00 0E 00 FF 00 29 00 0A 07 00 02 04 00 07 00 B5 01 07 00 B5 01 01 01 01 00 01 07 01 0E 4B 07 01 0E FF 00 19 00 0E 07 00 02 04 00 07 00 B5 01 07 00 B5 01 01 01 01 00 07 01 0E 07 01 07 01 00 00 40 01 0B 40 07 01 0E FF 00 0A 00 08 07 00 02 04 00 07 00 B5 01 07 00 B5 01 01 00 01 07 00 D9 FF 00 07 00 0E 07 00 02 04 00 07 00 B5 01 07 00 B5 01 01 07 01 0E 01 00 07 01 0E 07 01 07 01 00 01 07 01 0E FF 00 01 00 0A 07 00 02 04 00 07 00 B5 01 07 00 B5 01 01 00 01 00 01 07 01 0E 49 07 01 07 43 07 01 07 FF 00 11 00 0A 07 00 02 04 07 01 07 07 00 B5 01 07 00 B5 01 01 00 01 00 00 FF 00 06 00 0A 07 00 02 04 00 07 00 B5 01 07 00 B5 01 01 00 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  26     46     105    113    Any
        //  54     97     105    113    Any
        //  105    107    105    113    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.ArrayIndexOutOfBoundsException: -1
        //     at java.util.ArrayList.elementData(ArrayList.java:424)
        //     at java.util.ArrayList.remove(ArrayList.java:501)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:599)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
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
    @Override
    public String toString() {
        String s;
        if ((s = this.name) == null) {
            s = "TestCoroutineContext@" + DebugStringsKt.getHexAddress(this);
        }
        return s;
    }
    
    public TestCoroutineContext(@Nullable final String name) {
        this.name = name;
        this.uncaughtExceptions = new ArrayList<Throwable>();
        this.ctxDispatcher = new Dispatcher();
        final int $i$f$CoroutineExceptionHandler = 0;
        this.ctxHandler = new CoroutineExceptionHandler(CoroutineExceptionHandler.Key, this) {
            @Override
            public void handleException(@NotNull final CoroutineContext context, @NotNull final Throwable exception) {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: ldc             "context"
                //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
                //     6: aload_2         /* exception */
                //     7: ldc             "exception"
                //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
                //    12: aload_1         /* context */
                //    13: aload_2         /* exception */
                //    14: astore_3       
                //    15: astore          $noName_0
                //    17: iconst_0       
                //    18: istore          $i$a$-CoroutineExceptionHandler-TestCoroutineContext$ctxHandler$1
                //    20: aload_0         /* this */
                //    21: getfield        kotlinx/coroutines/test/TestCoroutineContext$$special$$inlined$CoroutineExceptionHandler$1.this$0:Lkotlinx/coroutines/test/TestCoroutineContext;
                //    24: invokestatic    kotlinx/coroutines/test/TestCoroutineContext.access$getUncaughtExceptions$p:(Lkotlinx/coroutines/test/TestCoroutineContext;)Ljava/util/List;
                //    27: checkcast       Ljava/util/Collection;
                //    30: astore          6
                //    32: iconst_0       
                //    33: istore          7
                //    35: aload           6
                //    37: aload_3         /* exception */
                //    38: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
                //    43: pop            
                //    44: return         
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
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformCall(AstMethodBodyBuilder.java:1151)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:993)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:377)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:213)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
        };
        this.queue = new ThreadSafeHeap<TimedRunnableObsolete>();
    }
    
    public TestCoroutineContext() {
        this(null, 1, null);
    }
    
    @NotNull
    @Override
    public CoroutineContext plus(@NotNull final CoroutineContext context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return DefaultImpls.plus(this, context);
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tj\u0002`\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\n\u0010\b\u001a\u00060\tj\u0002`\nH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u001e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016¨\u0006\u0017" }, d2 = { "Lkotlinx/coroutines/test/TestCoroutineContext$Dispatcher;", "Lkotlinx/coroutines/EventLoop;", "Lkotlinx/coroutines/Delay;", "(Lkotlinx/coroutines/test/TestCoroutineContext;)V", "dispatch", "", "context", "Lkotlin/coroutines/CoroutineContext;", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "", "processNextEvent", "scheduleResumeAfterDelay", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "shouldBeProcessedFromContext", "", "toString", "", "kotlinx-coroutines-core" })
    private final class Dispatcher extends EventLoop implements Delay
    {
        @Override
        public void dispatch(@NotNull final CoroutineContext context, @NotNull final Runnable block) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(block, "block");
            TestCoroutineContext.this.enqueue(block);
        }
        
        @Override
        public boolean shouldBeProcessedFromContext() {
            return true;
        }
        
        @Override
        public void scheduleResumeAfterDelay(final long timeMillis, @NotNull final CancellableContinuation<? super Unit> continuation) {
            Intrinsics.checkParameterIsNotNull(continuation, "continuation");
            final TestCoroutineContext this$0 = TestCoroutineContext.this;
            final int $i$f$Runnable = 0;
            this$0.postDelayed(new Runnable(this, continuation) {
                @Override
                public final void run() {
                    final int n = 0;
                    final CancellableContinuation $this$with = this.$continuation$inlined;
                    final int n2 = 0;
                    $this$with.resumeUndispatched(this.this$0, Unit.INSTANCE);
                }
            }, timeMillis);
        }
        
        @NotNull
        @Override
        public DisposableHandle invokeOnTimeout(final long timeMillis, @NotNull final Runnable block) {
            Intrinsics.checkParameterIsNotNull(block, "block");
            final TimedRunnableObsolete node = TestCoroutineContext.this.postDelayed(block, timeMillis);
            return (DisposableHandle)new TestCoroutineContext$Dispatcher$invokeOnTimeout.TestCoroutineContext$Dispatcher$invokeOnTimeout$1(this, node);
        }
        
        @Override
        public long processNextEvent() {
            return TestCoroutineContext.this.processNextEvent();
        }
        
        @NotNull
        @Override
        public String toString() {
            return "Dispatcher(" + TestCoroutineContext.this + ')';
        }
        
        public Dispatcher() {
            EventLoop.incrementUseCount$default(this, false, 1, null);
        }
        
        @Nullable
        @Override
        public Object delay(final long time, @NotNull final Continuation<? super Unit> $completion) {
            return Delay.DefaultImpls.delay(this, time, $completion);
        }
    }
}
