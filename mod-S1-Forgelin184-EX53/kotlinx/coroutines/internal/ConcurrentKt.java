// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.internal;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.List;
import java.lang.reflect.Method;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000\u001a\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u0002H\u00040\fj\b\u0012\u0004\u0012\u0002H\u0004`\r\"\u0004\b\u0000\u0010\u0004H\u0000\u001a*\u0010\u000e\u001a\u0002H\u000f\"\u0004\b\u0000\u0010\u000f*\u00060\u0010j\u0002`\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0013H\u0080\b¢\u0006\u0002\u0010\u0014\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000*\f\b\u0000\u0010\u0015\"\u00020\u00102\u00020\u0010¨\u0006\u0016" }, d2 = { "REMOVE_FUTURE_ON_CANCEL", "Ljava/lang/reflect/Method;", "identitySet", "", "E", "expectedSize", "", "removeFutureOnCancel", "", "executor", "Ljava/util/concurrent/Executor;", "subscriberList", "", "Lkotlinx/coroutines/internal/SubscribersList;", "withLock", "T", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "action", "Lkotlin/Function0;", "(Ljava/util/concurrent/locks/ReentrantLock;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "ReentrantLock", "kotlinx-coroutines-core" })
public final class ConcurrentKt
{
    private static final Method REMOVE_FUTURE_ON_CANCEL;
    
    @NotNull
    public static final <E> List<E> subscriberList() {
        return new CopyOnWriteArrayList<E>();
    }
    
    public static final <T> T withLock(@NotNull final ReentrantLock $this$withLock, @NotNull final Function0<? extends T> action) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: istore_2        /* $i$f$withLock */
        //     3: aload_0         /* $this$withLock */
        //     4: ldc             "$this$withLock"
        //     6: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     9: aload_1         /* action */
        //    10: ldc             "action"
        //    12: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    15: aload_0         /* $this$withLock */
        //    16: checkcast       Ljava/util/concurrent/locks/Lock;
        //    19: astore_3       
        //    20: iconst_0       
        //    21: istore          4
        //    23: aload_3        
        //    24: invokeinterface java/util/concurrent/locks/Lock.lock:()V
        //    29: nop            
        //    30: aload_1         /* action */
        //    31: invokeinterface kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    36: astore          5
        //    38: iconst_1       
        //    39: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    42: aload_3        
        //    43: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    48: iconst_1       
        //    49: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    52: aload           5
        //    54: goto            76
        //    57: astore          5
        //    59: iconst_1       
        //    60: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    63: aload_3        
        //    64: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    69: iconst_1       
        //    70: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    73: aload           5
        //    75: athrow         
        //    76: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Ljava/util/concurrent/locks/ReentrantLock;Lkotlin/jvm/functions/Function0<+TT;>;)TT;
        //    StackMapTable: 00 02 FF 00 39 00 05 07 00 52 07 00 40 01 07 00 3B 01 00 01 07 00 54 FF 00 12 00 06 07 00 52 07 00 40 01 07 00 3B 01 07 00 04 00 01 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  29     38     57     76     Any
        //  57     59     57     76     Any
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
    public static final <E> Set<E> identitySet(final int expectedSize) {
        final Set<Object> setFromMap = (Set<Object>)Collections.newSetFromMap(new IdentityHashMap<E, Boolean>(expectedSize));
        Intrinsics.checkExpressionValueIsNotNull(setFromMap, "Collections.newSetFromMa\u2026ityHashMap(expectedSize))");
        return (Set<E>)setFromMap;
    }
    
    public static final boolean removeFutureOnCancel(@NotNull final Executor executor) {
        Intrinsics.checkParameterIsNotNull(executor, "executor");
        try {
            Executor executor3 = executor;
            if (!(executor instanceof ScheduledExecutorService)) {
                executor3 = null;
            }
            final ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService)executor3;
            if (scheduledExecutorService == null) {
                return false;
            }
            final ScheduledExecutorService executor2 = scheduledExecutorService;
            final Method remove_FUTURE_ON_CANCEL = ConcurrentKt.REMOVE_FUTURE_ON_CANCEL;
            if (remove_FUTURE_ON_CANCEL != null) {
                remove_FUTURE_ON_CANCEL.invoke(executor2, true);
                return true;
            }
            return false;
        }
        catch (final Throwable e) {
            return true;
        }
    }
    
    static {
        Method method;
        try {
            method = ScheduledThreadPoolExecutor.class.getMethod("setRemoveOnCancelPolicy", Boolean.TYPE);
        }
        catch (final Throwable e) {
            method = null;
        }
        REMOVE_FUTURE_ON_CANCEL = method;
    }
}
