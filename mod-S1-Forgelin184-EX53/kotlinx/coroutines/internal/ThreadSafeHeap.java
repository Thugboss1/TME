// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.internal;

import java.util.Arrays;
import kotlinx.coroutines.DebugKt;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import kotlin.Unit;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0018\b\u0017\u0018\u0000*\u0012\b\u0000\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0004j\u0002`\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\u000bJ.\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u00002\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u000e0\rH\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0007J\u0011\u0010\u0013\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ&\u0010 \u001a\u0004\u0018\u00018\u00002\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\rH\u0086\b¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\"\u0010\u0014J\u0018\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u001bH\u0082\u0010¢\u0006\u0004\b$\u0010%J\u0018\u0010&\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u001bH\u0082\u0010¢\u0006\u0004\b&\u0010%J\u001f\u0010(\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001bH\u0002¢\u0006\u0004\b(\u0010)R \u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0013\u0010,\u001a\u00020\u000e8F@\u0006¢\u0006\u0006\u001a\u0004\b,\u0010-R$\u00102\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u001b8F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u0010%¨\u00063" }, d2 = { "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "", "T", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", "node", "", "addImpl", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)V", "addLast", "Lkotlin/Function1;", "", "cond", "addLastIf", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;Lkotlin/jvm/functions/Function1;)Z", "clear", "firstImpl", "()Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "peek", "", "realloc", "()[Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "remove", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)Z", "", "index", "removeAtImpl", "(I)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "predicate", "removeFirstIf", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "removeFirstOrNull", "i", "siftDownFrom", "(I)V", "siftUpFrom", "j", "swap", "(II)V", "a", "[Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "isEmpty", "()Z", "value", "getSize", "()I", "setSize", "size", "kotlinx-coroutines-core" })
@InternalCoroutinesApi
public class ThreadSafeHeap<T extends ThreadSafeHeapNode & Comparable<? super T>>
{
    private T[] a;
    private volatile int _size;
    
    public final int getSize() {
        return this._size;
    }
    
    private final void setSize(final int value) {
        this._size = value;
    }
    
    public final boolean isEmpty() {
        return this.getSize() == 0;
    }
    
    public final void clear() {
        final Object lock$iv = this;
        final int $i$f$synchronized = 0;
        synchronized (lock$iv) {
            final int n = 0;
            final T[] a = this.a;
            if (a != null) {
                ArraysKt___ArraysJvmKt.fill$default(a, null, 0, 0, 6, null);
            }
            this._size = 0;
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    @Nullable
    public final T peek() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* lock$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$synchronized */
        //     4: iconst_0       
        //     5: istore_3       
        //     6: iconst_0       
        //     7: istore          4
        //     9: aload_1         /* lock$iv */
        //    10: monitorenter   
        //    11: nop            
        //    12: iconst_0       
        //    13: istore          $i$a$-synchronized-ThreadSafeHeap$peek$1
        //    15: aload_0         /* this */
        //    16: invokevirtual   kotlinx/coroutines/internal/ThreadSafeHeap.firstImpl:()Lkotlinx/coroutines/internal/ThreadSafeHeapNode;
        //    19: astore          4
        //    21: aload_1         /* lock$iv */
        //    22: monitorexit    
        //    23: aload           4
        //    25: goto            35
        //    28: astore          4
        //    30: aload_1         /* lock$iv */
        //    31: monitorexit    
        //    32: aload           4
        //    34: athrow         
        //    35: nop            
        //    36: areturn        
        //    Signature:
        //  ()TT;
        //    StackMapTable: 00 02 FF 00 1C 00 04 07 00 02 07 00 02 01 01 00 01 07 00 5A FF 00 06 00 06 07 00 02 07 00 02 01 01 07 00 63 01 00 01 07 00 63
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  11     21     28     35     Any
        //  28     30     28     35     Any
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
    
    @Nullable
    public final T removeFirstOrNull() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* lock$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$synchronized */
        //     4: iconst_0       
        //     5: istore_3       
        //     6: iconst_0       
        //     7: istore          4
        //     9: aload_1         /* lock$iv */
        //    10: monitorenter   
        //    11: nop            
        //    12: iconst_0       
        //    13: istore          $i$a$-synchronized-ThreadSafeHeap$removeFirstOrNull$1
        //    15: aload_0         /* this */
        //    16: invokevirtual   kotlinx/coroutines/internal/ThreadSafeHeap.getSize:()I
        //    19: ifle            30
        //    22: aload_0         /* this */
        //    23: iconst_0       
        //    24: invokevirtual   kotlinx/coroutines/internal/ThreadSafeHeap.removeAtImpl:(I)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;
        //    27: goto            31
        //    30: aconst_null    
        //    31: astore          4
        //    33: aload_1         /* lock$iv */
        //    34: monitorexit    
        //    35: aload           4
        //    37: goto            47
        //    40: astore          4
        //    42: aload_1         /* lock$iv */
        //    43: monitorexit    
        //    44: aload           4
        //    46: athrow         
        //    47: nop            
        //    48: areturn        
        //    Signature:
        //  ()TT;
        //    StackMapTable: 00 04 FF 00 1E 00 06 07 00 02 07 00 02 01 01 01 01 00 00 40 07 00 63 FF 00 08 00 04 07 00 02 07 00 02 01 01 00 01 07 00 5A FF 00 06 00 06 07 00 02 07 00 02 01 01 07 00 63 01 00 01 07 00 63
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  11     33     40     47     Any
        //  40     42     40     47     Any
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
    
    @Nullable
    public final T removeFirstIf(@NotNull final Function1<? super T, Boolean> predicate) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: istore_2        /* $i$f$removeFirstIf */
        //     3: aload_1         /* predicate */
        //     4: ldc             "predicate"
        //     6: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     9: aload_0         /* this */
        //    10: astore_3        /* lock$iv */
        //    11: iconst_0       
        //    12: istore          $i$f$synchronized
        //    14: iconst_0       
        //    15: istore          5
        //    17: iconst_0       
        //    18: istore          6
        //    20: aload_3         /* lock$iv */
        //    21: monitorenter   
        //    22: nop            
        //    23: iconst_0       
        //    24: istore          $i$a$-synchronized-ThreadSafeHeap$removeFirstIf$1
        //    26: aload_0         /* this */
        //    27: invokevirtual   kotlinx/coroutines/internal/ThreadSafeHeap.firstImpl:()Lkotlinx/coroutines/internal/ThreadSafeHeapNode;
        //    30: dup            
        //    31: ifnull          37
        //    34: goto            54
        //    37: pop            
        //    38: aconst_null    
        //    39: astore          9
        //    41: iconst_2       
        //    42: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    45: aload_3        
        //    46: monitorexit    
        //    47: iconst_2       
        //    48: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    51: aload           9
        //    53: areturn        
        //    54: astore          first
        //    56: aload_1         /* predicate */
        //    57: aload           first
        //    59: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    64: checkcast       Ljava/lang/Boolean;
        //    67: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    70: ifeq            81
        //    73: aload_0         /* this */
        //    74: iconst_0       
        //    75: invokevirtual   kotlinx/coroutines/internal/ThreadSafeHeap.removeAtImpl:(I)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;
        //    78: goto            82
        //    81: aconst_null    
        //    82: nop            
        //    83: astore          6
        //    85: iconst_1       
        //    86: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    89: aload_3         /* lock$iv */
        //    90: monitorexit    
        //    91: iconst_1       
        //    92: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    95: aload           6
        //    97: goto            115
        //   100: astore          6
        //   102: iconst_1       
        //   103: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   106: aload_3         /* lock$iv */
        //   107: monitorexit    
        //   108: iconst_1       
        //   109: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   112: aload           6
        //   114: athrow         
        //   115: nop            
        //   116: areturn        
        //    Signature:
        //  (Lkotlin/jvm/functions/Function1<-TT;Ljava/lang/Boolean;>;)TT;
        //    StackMapTable: 00 06 FF 00 25 00 08 07 00 02 07 00 71 01 07 00 02 01 01 01 01 00 01 07 00 63 50 07 00 63 FC 00 1A 07 00 63 40 07 00 63 FF 00 11 00 06 07 00 02 07 00 71 01 07 00 02 01 01 00 01 07 00 5A FF 00 0E 00 09 07 00 02 07 00 71 01 07 00 02 01 01 07 00 63 01 07 00 63 00 01 07 00 63
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  22     41     100    115    Any
        //  54     85     100    115    Any
        //  100    102    100    115    Any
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
    
    public final void addLast(@NotNull final T node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        final Object lock$iv = this;
        final int $i$f$synchronized = 0;
        synchronized (lock$iv) {
            final int n = 0;
            this.addImpl(node);
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    public final boolean addLastIf(@NotNull final T node, @NotNull final Function1<? super T, Boolean> cond) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: istore_3        /* $i$f$addLastIf */
        //     3: aload_1         /* node */
        //     4: ldc             "node"
        //     6: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     9: aload_2         /* cond */
        //    10: ldc             "cond"
        //    12: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    15: aload_0         /* this */
        //    16: astore          lock$iv
        //    18: iconst_0       
        //    19: istore          $i$f$synchronized
        //    21: iconst_0       
        //    22: istore          6
        //    24: iconst_0       
        //    25: istore          7
        //    27: aload           lock$iv
        //    29: monitorenter   
        //    30: nop            
        //    31: iconst_0       
        //    32: istore          $i$a$-synchronized-ThreadSafeHeap$addLastIf$1
        //    34: aload_2         /* cond */
        //    35: aload_0         /* this */
        //    36: invokevirtual   kotlinx/coroutines/internal/ThreadSafeHeap.firstImpl:()Lkotlinx/coroutines/internal/ThreadSafeHeapNode;
        //    39: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    44: checkcast       Ljava/lang/Boolean;
        //    47: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    50: ifeq            62
        //    53: aload_0         /* this */
        //    54: aload_1         /* node */
        //    55: invokevirtual   kotlinx/coroutines/internal/ThreadSafeHeap.addImpl:(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)V
        //    58: iconst_1       
        //    59: goto            63
        //    62: iconst_0       
        //    63: istore          7
        //    65: iconst_1       
        //    66: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    69: aload           lock$iv
        //    71: monitorexit    
        //    72: iconst_1       
        //    73: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    76: iload           7
        //    78: goto            97
        //    81: astore          7
        //    83: iconst_1       
        //    84: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    87: aload           lock$iv
        //    89: monitorexit    
        //    90: iconst_1       
        //    91: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    94: aload           7
        //    96: athrow         
        //    97: nop            
        //    98: ireturn        
        //    Signature:
        //  (TT;Lkotlin/jvm/functions/Function1<-TT;Ljava/lang/Boolean;>;)Z
        //    StackMapTable: 00 04 FF 00 3E 00 09 07 00 02 07 00 63 07 00 71 01 07 00 02 01 01 01 01 00 00 40 01 FF 00 11 00 07 07 00 02 07 00 63 07 00 71 01 07 00 02 01 01 00 01 07 00 5A FF 00 0F 00 09 07 00 02 07 00 63 07 00 71 01 07 00 02 01 01 01 01 00 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  30     65     81     97     Any
        //  81     83     81     97     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.ArrayIndexOutOfBoundsException: -1
        //     at java.util.ArrayList.elementData(ArrayList.java:424)
        //     at java.util.ArrayList.remove(ArrayList.java:501)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:581)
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
    
    public final boolean remove(@NotNull final T node) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "node"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: astore_2        /* lock$iv */
        //     8: iconst_0       
        //     9: istore_3        /* $i$f$synchronized */
        //    10: iconst_0       
        //    11: istore          4
        //    13: iconst_0       
        //    14: istore          5
        //    16: aload_2         /* lock$iv */
        //    17: monitorenter   
        //    18: nop            
        //    19: iconst_0       
        //    20: istore          $i$a$-synchronized-ThreadSafeHeap$remove$1
        //    22: aload_1         /* node */
        //    23: invokeinterface kotlinx/coroutines/internal/ThreadSafeHeapNode.getHeap:()Lkotlinx/coroutines/internal/ThreadSafeHeap;
        //    28: ifnonnull       35
        //    31: iconst_0       
        //    32: goto            87
        //    35: aload_1         /* node */
        //    36: invokeinterface kotlinx/coroutines/internal/ThreadSafeHeapNode.getIndex:()I
        //    41: istore          index
        //    43: iconst_0       
        //    44: istore          8
        //    46: invokestatic    kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //    49: ifeq            79
        //    52: iconst_0       
        //    53: istore          $i$a$-assert-ThreadSafeHeap$remove$1$1
        //    55: iload           index
        //    57: iflt            64
        //    60: iconst_1       
        //    61: goto            65
        //    64: iconst_0       
        //    65: ifne            79
        //    68: new             Ljava/lang/AssertionError;
        //    71: dup            
        //    72: invokespecial   java/lang/AssertionError.<init>:()V
        //    75: checkcast       Ljava/lang/Throwable;
        //    78: athrow         
        //    79: aload_0         /* this */
        //    80: iload           index
        //    82: invokevirtual   kotlinx/coroutines/internal/ThreadSafeHeap.removeAtImpl:(I)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;
        //    85: pop            
        //    86: iconst_1       
        //    87: istore          10
        //    89: aload_2        
        //    90: monitorexit    
        //    91: iload           10
        //    93: ireturn        
        //    94: astore          5
        //    96: aload_2         /* lock$iv */
        //    97: monitorexit    
        //    98: aload           5
        //   100: athrow         
        //    Signature:
        //  (TT;)Z
        //    StackMapTable: 00 06 FF 00 23 00 07 07 00 02 07 00 63 07 00 02 01 01 01 01 00 00 FE 00 1C 01 01 01 40 01 FA 00 0D FF 00 07 00 07 07 00 02 07 00 63 07 00 02 01 01 01 01 00 01 01 FF 00 06 00 05 07 00 02 07 00 63 07 00 02 01 01 00 01 07 00 5A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  18     89     94     101    Any
        //  94     96     94     101    Any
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
    
    @PublishedApi
    @Nullable
    public final T firstImpl() {
        final T[] a = this.a;
        return (T)((a != null) ? a[0] : null);
    }
    
    @PublishedApi
    @NotNull
    public final T removeAtImpl(final int index) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (this.getSize() <= 0) {
                throw new AssertionError();
            }
        }
        final T[] a2 = this.a;
        if (a2 == null) {
            Intrinsics.throwNpe();
        }
        final ThreadSafeHeapNode[] a = a2;
        this.setSize(this.getSize() - 1);
        Label_0137: {
            if (index < this.getSize()) {
                this.swap(index, this.getSize());
                final int j = (index - 1) / 2;
                if (index > 0) {
                    final ThreadSafeHeapNode threadSafeHeapNode = a[index];
                    if (threadSafeHeapNode == null) {
                        Intrinsics.throwNpe();
                    }
                    final Comparable<ThreadSafeHeapNode> comparable = (Comparable<ThreadSafeHeapNode>)threadSafeHeapNode;
                    final ThreadSafeHeapNode threadSafeHeapNode2 = a[j];
                    if (threadSafeHeapNode2 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (comparable.compareTo(threadSafeHeapNode2) < 0) {
                        this.swap(index, j);
                        this.siftUpFrom(j);
                        break Label_0137;
                    }
                }
                this.siftDownFrom(index);
            }
        }
        final ThreadSafeHeapNode threadSafeHeapNode3 = a[this.getSize()];
        if (threadSafeHeapNode3 == null) {
            Intrinsics.throwNpe();
        }
        final ThreadSafeHeapNode result = threadSafeHeapNode3;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n2 = 0;
            if (result.getHeap() != this) {
                throw new AssertionError();
            }
        }
        result.setHeap(null);
        result.setIndex(-1);
        a[this.getSize()] = null;
        return (T)result;
    }
    
    @PublishedApi
    public final void addImpl(@NotNull final T node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (node.getHeap() != null) {
                throw new AssertionError();
            }
        }
        node.setHeap(this);
        final ThreadSafeHeapNode[] a = this.realloc();
        final int size;
        this.setSize((size = this.getSize()) + 1);
        final int i = size;
        (a[i] = node).setIndex(i);
        this.siftUpFrom(i);
    }
    
    private final void siftUpFrom(int i) {
        while (i > 0) {
            final T[] a2 = this.a;
            if (a2 == null) {
                Intrinsics.throwNpe();
            }
            final ThreadSafeHeapNode[] a = a2;
            final int j = (i - 1) / 2;
            final ThreadSafeHeapNode threadSafeHeapNode = a[j];
            if (threadSafeHeapNode == null) {
                Intrinsics.throwNpe();
            }
            final Comparable<ThreadSafeHeapNode> comparable = (Comparable<ThreadSafeHeapNode>)threadSafeHeapNode;
            final ThreadSafeHeapNode threadSafeHeapNode2 = a[i];
            if (threadSafeHeapNode2 == null) {
                Intrinsics.throwNpe();
            }
            if (comparable.compareTo(threadSafeHeapNode2) <= 0) {
                return;
            }
            this.swap(i, j);
            i = j;
        }
    }
    
    private final void siftDownFrom(int i) {
        while (true) {
            int j = 2 * i + 1;
            if (j >= this.getSize()) {
                return;
            }
            final T[] a2 = this.a;
            if (a2 == null) {
                Intrinsics.throwNpe();
            }
            final ThreadSafeHeapNode[] a = a2;
            if (j + 1 < this.getSize()) {
                final ThreadSafeHeapNode threadSafeHeapNode = a[j + 1];
                if (threadSafeHeapNode == null) {
                    Intrinsics.throwNpe();
                }
                final Comparable<ThreadSafeHeapNode> comparable = (Comparable<ThreadSafeHeapNode>)threadSafeHeapNode;
                final ThreadSafeHeapNode threadSafeHeapNode2 = a[j];
                if (threadSafeHeapNode2 == null) {
                    Intrinsics.throwNpe();
                }
                if (comparable.compareTo(threadSafeHeapNode2) < 0) {
                    ++j;
                }
            }
            final ThreadSafeHeapNode threadSafeHeapNode3 = a[i];
            if (threadSafeHeapNode3 == null) {
                Intrinsics.throwNpe();
            }
            final Comparable<ThreadSafeHeapNode> comparable2 = (Comparable<ThreadSafeHeapNode>)threadSafeHeapNode3;
            final ThreadSafeHeapNode threadSafeHeapNode4 = a[j];
            if (threadSafeHeapNode4 == null) {
                Intrinsics.throwNpe();
            }
            if (comparable2.compareTo(threadSafeHeapNode4) <= 0) {
                return;
            }
            this.swap(i, j);
            i = j;
        }
    }
    
    private final T[] realloc() {
        final ThreadSafeHeapNode[] a = this.a;
        ThreadSafeHeapNode[] array;
        if (a == null) {
            final ThreadSafeHeapNode[] it = new ThreadSafeHeapNode[4];
            final int n = 0;
            this.a = (T[])it;
            array = it;
        }
        else if (this.getSize() >= a.length) {
            final T[] copy = Arrays.copyOf(a, this.getSize() * 2);
            Intrinsics.checkExpressionValueIsNotNull(copy, "java.util.Arrays.copyOf(this, newSize)");
            final T[] array2 = copy;
            final ThreadSafeHeapNode[] it = array2;
            final int n2 = 0;
            this.a = (T[])it;
            array = array2;
        }
        else {
            array = a;
        }
        return (T[])array;
    }
    
    private final void swap(final int i, final int j) {
        final T[] a2 = this.a;
        if (a2 == null) {
            Intrinsics.throwNpe();
        }
        final ThreadSafeHeapNode[] a = a2;
        final ThreadSafeHeapNode threadSafeHeapNode = a[j];
        if (threadSafeHeapNode == null) {
            Intrinsics.throwNpe();
        }
        final ThreadSafeHeapNode ni = threadSafeHeapNode;
        final ThreadSafeHeapNode threadSafeHeapNode2 = a[i];
        if (threadSafeHeapNode2 == null) {
            Intrinsics.throwNpe();
        }
        final ThreadSafeHeapNode nj = threadSafeHeapNode2;
        a[i] = ni;
        a[j] = nj;
        ni.setIndex(i);
        nj.setIndex(j);
    }
    
    public ThreadSafeHeap() {
        this._size = 0;
    }
}
