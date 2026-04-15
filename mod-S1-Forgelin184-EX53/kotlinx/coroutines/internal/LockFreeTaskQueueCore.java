// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function2;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0019\b\u0000\u0018\u0000 2*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u000223B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0000j\b\u0012\u0004\u0012\u00028\u0000`\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0000j\b\u0012\u0004\u0012\u00028\u0000`\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u000e2\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\t\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0013J-\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u001b\"\u0004\b\u0001\u0010\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\"\u0010#J&\u0010%\u001a\u0004\u0018\u00010\u00012\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0019H\u0086\b¢\u0006\u0004\b%\u0010&J3\u0010)\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u000e2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003H\u0002¢\u0006\u0004\b)\u0010*R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010+R\u0013\u0010,\u001a\u00020\u00058F@\u0006¢\u0006\u0006\u001a\u0004\b,\u0010\u0013R\u0016\u0010-\u001a\u00020\u00038\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010.R\u0013\u00101\u001a\u00020\u00038F@\u0006¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00064" }, d2 = { "Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "", "E", "", "capacity", "", "singleConsumer", "<init>", "(IZ)V", "element", "addLast", "(Ljava/lang/Object;)I", "", "state", "Lkotlinx/coroutines/internal/Core;", "allocateNextCopy", "(J)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "allocateOrGetNextCopy", "close", "()Z", "index", "fillPlaceholder", "(ILjava/lang/Object;)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "isClosed", "R", "Lkotlin/Function1;", "transform", "", "map", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "markFrozen", "()J", "next", "()Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "removeFirstOrNull", "()Ljava/lang/Object;", "predicate", "removeFirstOrNullIf", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "oldHead", "newHead", "removeSlowPath", "(II)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "I", "isEmpty", "mask", "Z", "getSize", "()I", "size", "Companion", "Placeholder", "kotlinx-coroutines-core" })
public final class LockFreeTaskQueueCore<E>
{
    private final int mask;
    private volatile Object _next;
    private static final AtomicReferenceFieldUpdater _next$FU;
    public volatile /* synthetic */ long _state$internal;
    public static final /* synthetic */ AtomicLongFieldUpdater _state$FU$internal;
    public /* synthetic */ AtomicReferenceArray array$internal;
    private final int capacity;
    private final boolean singleConsumer;
    public static final int INITIAL_CAPACITY = 8;
    public static final int CAPACITY_BITS = 30;
    public static final int MAX_CAPACITY_MASK = 1073741823;
    public static final int HEAD_SHIFT = 0;
    public static final long HEAD_MASK = 1073741823L;
    public static final int TAIL_SHIFT = 30;
    public static final long TAIL_MASK = 1152921503533105152L;
    public static final int FROZEN_SHIFT = 60;
    public static final long FROZEN_MASK = 1152921504606846976L;
    public static final int CLOSED_SHIFT = 61;
    public static final long CLOSED_MASK = 2305843009213693952L;
    public static final int MIN_ADD_SPIN_CAPACITY = 1024;
    @JvmField
    @NotNull
    public static final Symbol REMOVE_FROZEN;
    public static final int ADD_SUCCESS = 0;
    public static final int ADD_FROZEN = 1;
    public static final int ADD_CLOSED = 2;
    public static final Companion Companion;
    
    public final boolean isEmpty() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: aload_0         /* this */
        //     4: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$internal:J
        //     7: lstore_2       
        //     8: astore_1        /* this_$iv */
        //     9: iconst_0       
        //    10: istore          $i$f$withState
        //    12: lload_2         /* $this$withState$iv */
        //    13: ldc2_w          1073741823
        //    16: land           
        //    17: iconst_0       
        //    18: lshr           
        //    19: l2i            
        //    20: istore          head$iv
        //    22: lload_2         /* $this$withState$iv */
        //    23: ldc2_w          1152921503533105152
        //    26: land           
        //    27: bipush          30
        //    29: lshr           
        //    30: l2i            
        //    31: istore          tail$iv
        //    33: iload           head$iv
        //    35: iload           tail$iv
        //    37: istore          7
        //    39: istore          head
        //    41: iconst_0       
        //    42: istore          $i$a$-withState-LockFreeTaskQueueCore$isEmpty$1
        //    44: iload           head
        //    46: iload           tail
        //    48: if_icmpne       55
        //    51: iconst_1       
        //    52: goto            56
        //    55: iconst_0       
        //    56: nop            
        //    57: ireturn        
        //    StackMapTable: 00 02 FF 00 37 00 09 07 00 02 07 00 46 04 01 01 01 01 01 01 00 00 40 01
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
    
    public final int getSize() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: aload_0         /* this */
        //     4: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$internal:J
        //     7: lstore_2       
        //     8: astore_1        /* this_$iv */
        //     9: iconst_0       
        //    10: istore          $i$f$withState
        //    12: lload_2         /* $this$withState$iv */
        //    13: ldc2_w          1073741823
        //    16: land           
        //    17: iconst_0       
        //    18: lshr           
        //    19: l2i            
        //    20: istore          head$iv
        //    22: lload_2         /* $this$withState$iv */
        //    23: ldc2_w          1152921503533105152
        //    26: land           
        //    27: bipush          30
        //    29: lshr           
        //    30: l2i            
        //    31: istore          tail$iv
        //    33: iload           head$iv
        //    35: iload           tail$iv
        //    37: istore          7
        //    39: istore          head
        //    41: iconst_0       
        //    42: istore          $i$a$-withState-LockFreeTaskQueueCore$size$1
        //    44: iload           tail
        //    46: iload           head
        //    48: isub           
        //    49: ldc             1073741823
        //    51: iand           
        //    52: nop            
        //    53: ireturn        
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
    
    public final boolean close() {
        final LockFreeTaskQueueCore $this$update$iv = this;
        final int $i$f$update = 0;
        while (true) {
            final long state;
            final long cur$iv = state = $this$update$iv._state$internal;
            final int n = 0;
            if ((state & 0x2000000000000000L) != 0x0L) {
                return true;
            }
            if ((state & 0x1000000000000000L) != 0x0L) {
                return false;
            }
            final long upd$iv = state | 0x2000000000000000L;
            if (LockFreeTaskQueueCore._state$FU$internal.compareAndSet($this$update$iv, cur$iv, upd$iv)) {
                return true;
            }
        }
    }
    
    public final int addLast(@NotNull final E element) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "element"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: astore_2        /* $this$loop$iv */
        //     8: iconst_0       
        //     9: istore_3        /* $i$f$loop */
        //    10: nop            
        //    11: aload_2         /* $this$loop$iv */
        //    12: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$internal:J
        //    15: lstore          state
        //    17: iconst_0       
        //    18: istore          $i$a$-loop-LockFreeTaskQueueCore$addLast$1
        //    20: lload           state
        //    22: ldc2_w          3458764513820540928
        //    25: land           
        //    26: lconst_0       
        //    27: lcmp           
        //    28: ifeq            40
        //    31: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //    34: lload           state
        //    36: invokevirtual   kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion.addFailReason:(J)I
        //    39: ireturn        
        //    40: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //    43: lload           state
        //    45: lstore          7
        //    47: astore          this_$iv
        //    49: iconst_0       
        //    50: istore          $i$f$withState
        //    52: lload           $this$withState$iv
        //    54: ldc2_w          1073741823
        //    57: land           
        //    58: iconst_0       
        //    59: lshr           
        //    60: l2i            
        //    61: istore          head$iv
        //    63: lload           $this$withState$iv
        //    65: ldc2_w          1152921503533105152
        //    68: land           
        //    69: bipush          30
        //    71: lshr           
        //    72: l2i            
        //    73: istore          tail$iv
        //    75: iload           head$iv
        //    77: iload           tail$iv
        //    79: istore          13
        //    81: istore          head
        //    83: iconst_0       
        //    84: istore          $i$a$-withState-LockFreeTaskQueueCore$addLast$1$1
        //    86: aload_0         /* this */
        //    87: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //    90: istore          mask
        //    92: iload           tail
        //    94: iconst_2       
        //    95: iadd           
        //    96: iload           mask
        //    98: iand           
        //    99: iload           head
        //   101: iload           mask
        //   103: iand           
        //   104: if_icmpne       109
        //   107: iconst_1       
        //   108: ireturn        
        //   109: aload_0         /* this */
        //   110: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.singleConsumer:Z
        //   113: ifne            163
        //   116: aload_0         /* this */
        //   117: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.array$internal:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   120: iload           tail
        //   122: iload           mask
        //   124: iand           
        //   125: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //   128: ifnull          163
        //   131: aload_0         /* this */
        //   132: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.capacity:I
        //   135: sipush          1024
        //   138: if_icmplt       158
        //   141: iload           tail
        //   143: iload           head
        //   145: isub           
        //   146: ldc             1073741823
        //   148: iand           
        //   149: aload_0         /* this */
        //   150: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.capacity:I
        //   153: iconst_1       
        //   154: ishr           
        //   155: if_icmple       160
        //   158: iconst_1       
        //   159: ireturn        
        //   160: goto            264
        //   163: iload           tail
        //   165: iconst_1       
        //   166: iadd           
        //   167: ldc             1073741823
        //   169: iand           
        //   170: istore          newTail
        //   172: aload_0         /* this */
        //   173: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$FU$internal:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
        //   176: swap           
        //   177: lload           state
        //   179: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //   182: lload           state
        //   184: iload           newTail
        //   186: invokevirtual   kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion.updateTail:(JI)J
        //   189: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.compareAndSet:(Ljava/lang/Object;JJ)Z
        //   192: ifeq            261
        //   195: aload_0         /* this */
        //   196: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.array$internal:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   199: iload           tail
        //   201: iload           mask
        //   203: iand           
        //   204: aload_1         /* element */
        //   205: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.set:(ILjava/lang/Object;)V
        //   208: aload_0         /* this */
        //   209: checkcast       Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   212: astore          cur
        //   214: nop            
        //   215: aload           cur
        //   217: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$internal:J
        //   220: ldc2_w          1152921504606846976
        //   223: land           
        //   224: lconst_0       
        //   225: lcmp           
        //   226: ifne            232
        //   229: goto            259
        //   232: aload           cur
        //   234: invokevirtual   kotlinx/coroutines/internal/LockFreeTaskQueueCore.next:()Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   237: iload           tail
        //   239: aload_1         /* element */
        //   240: invokespecial   kotlinx/coroutines/internal/LockFreeTaskQueueCore.fillPlaceholder:(ILjava/lang/Object;)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   243: dup            
        //   244: ifnull          250
        //   247: goto            254
        //   250: pop            
        //   251: goto            259
        //   254: astore          cur
        //   256: goto            214
        //   259: iconst_0       
        //   260: ireturn        
        //   261: nop            
        //   262: nop            
        //   263: nop            
        //   264: nop            
        //   265: goto            10
        //    Signature:
        //  (TE;)I
        //    StackMapTable: 00 0D FD 00 0A 07 00 02 01 FD 00 1D 04 01 FF 00 44 00 0F 07 00 02 07 00 05 07 00 02 01 04 01 04 07 00 46 01 01 01 01 01 01 01 00 00 30 01 02 FD 00 32 01 07 00 02 11 51 07 00 02 43 07 00 02 04 FA 00 01 FA 00 02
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
    
    private final LockFreeTaskQueueCore<E> fillPlaceholder(final int index, final E element) {
        final Object old = this.array$internal.get(index & this.mask);
        if (old instanceof Placeholder && ((Placeholder)old).index == index) {
            this.array$internal.set(index & this.mask, element);
            return this;
        }
        return null;
    }
    
    @Nullable
    public final Object removeFirstOrNull() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* this_$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$removeFirstOrNullIf */
        //     4: aload_1         /* this_$iv */
        //     5: astore_3        /* $this$loop$iv$iv */
        //     6: iconst_0       
        //     7: istore          $i$f$loop
        //     9: nop            
        //    10: aload_3         /* $this$loop$iv$iv */
        //    11: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$internal:J
        //    14: lstore          state$iv
        //    16: iconst_0       
        //    17: istore          $i$a$-loop-LockFreeTaskQueueCore$removeFirstOrNullIf$1$iv
        //    19: lload           state$iv
        //    21: ldc2_w          1152921504606846976
        //    24: land           
        //    25: lconst_0       
        //    26: lcmp           
        //    27: ifeq            36
        //    30: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.REMOVE_FROZEN:Lkotlinx/coroutines/internal/Symbol;
        //    33: goto            264
        //    36: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //    39: lload           state$iv
        //    41: lstore          8
        //    43: astore          this_$iv$iv
        //    45: iconst_0       
        //    46: istore          $i$f$withState
        //    48: lload           $this$withState$iv$iv
        //    50: ldc2_w          1073741823
        //    53: land           
        //    54: iconst_0       
        //    55: lshr           
        //    56: l2i            
        //    57: istore          head$iv$iv
        //    59: lload           $this$withState$iv$iv
        //    61: ldc2_w          1152921503533105152
        //    64: land           
        //    65: bipush          30
        //    67: lshr           
        //    68: l2i            
        //    69: istore          tail$iv$iv
        //    71: iload           head$iv$iv
        //    73: iload           tail$iv$iv
        //    75: istore          14
        //    77: istore          head$iv
        //    79: iconst_0       
        //    80: istore          $i$a$-withState-LockFreeTaskQueueCore$removeFirstOrNullIf$1$1$iv
        //    82: iload           tail$iv
        //    84: aload_1         /* this_$iv */
        //    85: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //    88: iand           
        //    89: iload           head$iv
        //    91: aload_1         /* this_$iv */
        //    92: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //    95: iand           
        //    96: if_icmpne       103
        //    99: aconst_null    
        //   100: goto            264
        //   103: aload_1         /* this_$iv */
        //   104: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.array$internal:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   107: iload           head$iv
        //   109: aload_1         /* this_$iv */
        //   110: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //   113: iand           
        //   114: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //   117: astore          element$iv
        //   119: aload           element$iv
        //   121: ifnonnull       138
        //   124: aload_1         /* this_$iv */
        //   125: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getSingleConsumer$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)Z
        //   128: ifeq            135
        //   131: aconst_null    
        //   132: goto            264
        //   135: goto            261
        //   138: aload           element$iv
        //   140: instanceof      Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Placeholder;
        //   143: ifeq            150
        //   146: aconst_null    
        //   147: goto            264
        //   150: aload           element$iv
        //   152: astore          it
        //   154: iconst_0       
        //   155: istore          $i$a$-removeFirstOrNullIf-LockFreeTaskQueueCore$removeFirstOrNull$1
        //   157: iconst_1       
        //   158: ifne            165
        //   161: aconst_null    
        //   162: goto            264
        //   165: iload           head$iv
        //   167: iconst_1       
        //   168: iadd           
        //   169: ldc             1073741823
        //   171: iand           
        //   172: istore          newHead$iv
        //   174: aload_1         /* this_$iv */
        //   175: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$FU$internal:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
        //   178: swap           
        //   179: lload           state$iv
        //   181: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //   184: lload           state$iv
        //   186: iload           newHead$iv
        //   188: invokevirtual   kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion.updateHead:(JI)J
        //   191: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.compareAndSet:(Ljava/lang/Object;JJ)Z
        //   194: ifeq            217
        //   197: aload_1         /* this_$iv */
        //   198: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.array$internal:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   201: iload           head$iv
        //   203: aload_1         /* this_$iv */
        //   204: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //   207: iand           
        //   208: aconst_null    
        //   209: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.set:(ILjava/lang/Object;)V
        //   212: aload           element$iv
        //   214: goto            264
        //   217: aload_1         /* this_$iv */
        //   218: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getSingleConsumer$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)Z
        //   221: ifne            227
        //   224: goto            261
        //   227: aload_1         /* this_$iv */
        //   228: checkcast       Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   231: astore          cur$iv
        //   233: nop            
        //   234: aload           cur$iv
        //   236: iload           head$iv
        //   238: iload           newHead$iv
        //   240: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$removeSlowPath:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;II)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   243: dup            
        //   244: ifnull          250
        //   247: goto            256
        //   250: pop            
        //   251: aload           element$iv
        //   253: goto            264
        //   256: astore          cur$iv
        //   258: goto            233
        //   261: goto            9
        //   264: areturn        
        //    StackMapTable: 00 0E FF 00 09 00 05 07 00 02 07 00 02 01 07 00 02 01 00 00 FD 00 1A 04 01 FF 00 42 00 0F 07 00 02 07 00 02 01 07 00 02 01 04 01 04 07 00 46 01 01 01 01 01 01 00 00 FC 00 1F 07 00 05 02 0B FD 00 0E 07 00 05 01 FF 00 33 00 12 07 00 02 07 00 02 01 07 00 02 01 04 01 04 07 00 46 01 01 01 01 01 01 07 00 05 01 01 00 00 09 FF 00 05 00 12 07 00 02 07 00 02 01 07 00 02 01 04 01 04 07 00 46 01 01 01 01 01 01 07 00 05 01 07 00 02 00 00 50 07 00 02 45 07 00 02 F9 00 04 FF 00 02 00 07 07 00 02 07 00 02 01 07 00 02 01 04 01 00 01 07 00 05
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
    public final Object removeFirstOrNullIf(@NotNull final Function1<? super E, Boolean> predicate) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: istore_2        /* $i$f$removeFirstOrNullIf */
        //     3: aload_1         /* predicate */
        //     4: ldc             "predicate"
        //     6: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     9: aload_0         /* this */
        //    10: astore_3        /* $this$loop$iv */
        //    11: iconst_0       
        //    12: istore          $i$f$loop
        //    14: nop            
        //    15: aload_3         /* $this$loop$iv */
        //    16: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$internal:J
        //    19: lstore          state
        //    21: iconst_0       
        //    22: istore          $i$a$-loop-LockFreeTaskQueueCore$removeFirstOrNullIf$1
        //    24: lload           state
        //    26: ldc2_w          1152921504606846976
        //    29: land           
        //    30: lconst_0       
        //    31: lcmp           
        //    32: ifeq            39
        //    35: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.REMOVE_FROZEN:Lkotlinx/coroutines/internal/Symbol;
        //    38: areturn        
        //    39: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //    42: lload           state
        //    44: lstore          8
        //    46: astore          this_$iv
        //    48: iconst_0       
        //    49: istore          $i$f$withState
        //    51: lload           $this$withState$iv
        //    53: ldc2_w          1073741823
        //    56: land           
        //    57: iconst_0       
        //    58: lshr           
        //    59: l2i            
        //    60: istore          head$iv
        //    62: lload           $this$withState$iv
        //    64: ldc2_w          1152921503533105152
        //    67: land           
        //    68: bipush          30
        //    70: lshr           
        //    71: l2i            
        //    72: istore          tail$iv
        //    74: iload           head$iv
        //    76: iload           tail$iv
        //    78: istore          14
        //    80: istore          head
        //    82: iconst_0       
        //    83: istore          $i$a$-withState-LockFreeTaskQueueCore$removeFirstOrNullIf$1$1
        //    85: iload           tail
        //    87: aload_0         /* this */
        //    88: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //    91: iand           
        //    92: iload           head
        //    94: aload_0         /* this */
        //    95: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //    98: iand           
        //    99: if_icmpne       104
        //   102: aconst_null    
        //   103: areturn        
        //   104: aload_0         /* this */
        //   105: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.array$internal:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   108: iload           head
        //   110: aload_0         /* this */
        //   111: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //   114: iand           
        //   115: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //   118: astore          element
        //   120: aload           element
        //   122: ifnonnull       137
        //   125: aload_0         /* this */
        //   126: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getSingleConsumer$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)Z
        //   129: ifeq            134
        //   132: aconst_null    
        //   133: areturn        
        //   134: goto            258
        //   137: aload           element
        //   139: instanceof      Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Placeholder;
        //   142: ifeq            147
        //   145: aconst_null    
        //   146: areturn        
        //   147: aload_1         /* predicate */
        //   148: aload           element
        //   150: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   155: checkcast       Ljava/lang/Boolean;
        //   158: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   161: ifne            166
        //   164: aconst_null    
        //   165: areturn        
        //   166: iload           head
        //   168: iconst_1       
        //   169: iadd           
        //   170: ldc             1073741823
        //   172: iand           
        //   173: istore          newHead
        //   175: aload_0         /* this */
        //   176: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$FU$internal:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
        //   179: swap           
        //   180: lload           state
        //   182: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //   185: lload           state
        //   187: iload           newHead
        //   189: invokevirtual   kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion.updateHead:(JI)J
        //   192: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.compareAndSet:(Ljava/lang/Object;JJ)Z
        //   195: ifeq            216
        //   198: aload_0         /* this */
        //   199: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.array$internal:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   202: iload           head
        //   204: aload_0         /* this */
        //   205: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //   208: iand           
        //   209: aconst_null    
        //   210: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.set:(ILjava/lang/Object;)V
        //   213: aload           element
        //   215: areturn        
        //   216: aload_0         /* this */
        //   217: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getSingleConsumer$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)Z
        //   220: ifne            226
        //   223: goto            258
        //   226: aload_0         /* this */
        //   227: checkcast       Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   230: astore          cur
        //   232: nop            
        //   233: aload           cur
        //   235: iload           head
        //   237: iload           newHead
        //   239: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$removeSlowPath:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;II)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   242: dup            
        //   243: ifnull          249
        //   246: goto            253
        //   249: pop            
        //   250: aload           element
        //   252: areturn        
        //   253: astore          cur
        //   255: goto            232
        //   258: goto            14
        //    Signature:
        //  (Lkotlin/jvm/functions/Function1<-TE;Ljava/lang/Boolean;>;)Ljava/lang/Object;
        //    StackMapTable: 00 0D FE 00 0E 01 07 00 02 01 FD 00 18 04 01 FF 00 40 00 0F 07 00 02 07 00 E0 01 07 00 02 01 04 01 04 07 00 46 01 01 01 01 01 01 00 00 FC 00 1D 07 00 05 02 09 12 FC 00 31 01 09 FC 00 05 07 00 02 50 07 00 02 43 07 00 02 F9 00 04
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
    
    private final LockFreeTaskQueueCore<E> removeSlowPath(final int oldHead, final int newHead) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_3        /* $this$loop$iv */
        //     2: iconst_0       
        //     3: istore          $i$f$loop
        //     5: nop            
        //     6: aload_3         /* $this$loop$iv */
        //     7: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$internal:J
        //    10: lstore          state
        //    12: iconst_0       
        //    13: istore          $i$a$-loop-LockFreeTaskQueueCore$removeSlowPath$1
        //    15: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //    18: lload           state
        //    20: lstore          8
        //    22: astore          this_$iv
        //    24: iconst_0       
        //    25: istore          $i$f$withState
        //    27: lload           $this$withState$iv
        //    29: ldc2_w          1073741823
        //    32: land           
        //    33: iconst_0       
        //    34: lshr           
        //    35: l2i            
        //    36: istore          head$iv
        //    38: lload           $this$withState$iv
        //    40: ldc2_w          1152921503533105152
        //    43: land           
        //    44: bipush          30
        //    46: lshr           
        //    47: l2i            
        //    48: istore          tail$iv
        //    50: iload           head$iv
        //    52: iload           tail$iv
        //    54: istore          14
        //    56: istore          head
        //    58: iconst_0       
        //    59: istore          $i$a$-withState-LockFreeTaskQueueCore$removeSlowPath$1$1
        //    61: iconst_0       
        //    62: istore          17
        //    64: invokestatic    kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //    67: ifeq            98
        //    70: iconst_0       
        //    71: istore          $i$a$-assert-LockFreeTaskQueueCore$removeSlowPath$1$1$1
        //    73: iload           head
        //    75: iload_1         /* oldHead */
        //    76: if_icmpne       83
        //    79: iconst_1       
        //    80: goto            84
        //    83: iconst_0       
        //    84: ifne            98
        //    87: new             Ljava/lang/AssertionError;
        //    90: dup            
        //    91: invokespecial   java/lang/AssertionError.<init>:()V
        //    94: checkcast       Ljava/lang/Throwable;
        //    97: athrow         
        //    98: lload           state
        //   100: ldc2_w          1152921504606846976
        //   103: land           
        //   104: lconst_0       
        //   105: lcmp           
        //   106: ifeq            114
        //   109: aload_0         /* this */
        //   110: invokevirtual   kotlinx/coroutines/internal/LockFreeTaskQueueCore.next:()Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   113: areturn        
        //   114: aload_0         /* this */
        //   115: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$FU$internal:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
        //   118: swap           
        //   119: lload           state
        //   121: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //   124: lload           state
        //   126: iload_2         /* newHead */
        //   127: invokevirtual   kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion.updateHead:(JI)J
        //   130: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.compareAndSet:(Ljava/lang/Object;JJ)Z
        //   133: ifeq            153
        //   136: aload_0         /* this */
        //   137: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.array$internal:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   140: iload           head
        //   142: aload_0         /* this */
        //   143: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //   146: iand           
        //   147: aconst_null    
        //   148: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.set:(ILjava/lang/Object;)V
        //   151: aconst_null    
        //   152: areturn        
        //   153: nop            
        //   154: nop            
        //   155: nop            
        //   156: goto            5
        //    Signature:
        //  (II)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore<TE;>;
        //    StackMapTable: 00 06 FD 00 05 07 00 02 01 FF 00 4D 00 11 07 00 02 01 01 07 00 02 01 04 01 04 07 00 46 01 01 01 01 01 01 01 01 00 00 40 01 FA 00 0D 0F 26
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
    public final LockFreeTaskQueueCore<E> next() {
        return this.allocateOrGetNextCopy(this.markFrozen());
    }
    
    private final long markFrozen() {
        final LockFreeTaskQueueCore $this$updateAndGet$iv = this;
        final int $i$f$updateAndGet = 0;
        while (true) {
            final long state;
            final long cur$iv = state = $this$updateAndGet$iv._state$internal;
            final int n = 0;
            if ((state & 0x1000000000000000L) != 0x0L) {
                return state;
            }
            final long upd$iv = state | 0x1000000000000000L;
            if (LockFreeTaskQueueCore._state$FU$internal.compareAndSet($this$updateAndGet$iv, cur$iv, upd$iv)) {
                return upd$iv;
            }
        }
    }
    
    private final LockFreeTaskQueueCore<E> allocateOrGetNextCopy(final long state) {
        final LockFreeTaskQueueCore $this$loop$iv = this;
        final int $i$f$loop = 0;
        LockFreeTaskQueueCore next;
        while (true) {
            next = (LockFreeTaskQueueCore)$this$loop$iv._next;
            final int n = 0;
            if (next != null) {
                break;
            }
            LockFreeTaskQueueCore._next$FU.compareAndSet(this, null, this.allocateNextCopy(state));
        }
        return next;
    }
    
    private final LockFreeTaskQueueCore<E> allocateNextCopy(final long state) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aload_0         /* this */
        //     5: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.capacity:I
        //     8: iconst_2       
        //     9: imul           
        //    10: aload_0         /* this */
        //    11: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.singleConsumer:Z
        //    14: invokespecial   kotlinx/coroutines/internal/LockFreeTaskQueueCore.<init>:(IZ)V
        //    17: astore_3        /* next */
        //    18: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //    21: lload_1         /* state */
        //    22: lstore          5
        //    24: astore          this_$iv
        //    26: iconst_0       
        //    27: istore          $i$f$withState
        //    29: lload           $this$withState$iv
        //    31: ldc2_w          1073741823
        //    34: land           
        //    35: iconst_0       
        //    36: lshr           
        //    37: l2i            
        //    38: istore          head$iv
        //    40: lload           $this$withState$iv
        //    42: ldc2_w          1152921503533105152
        //    45: land           
        //    46: bipush          30
        //    48: lshr           
        //    49: l2i            
        //    50: istore          tail$iv
        //    52: iload           head$iv
        //    54: iload           tail$iv
        //    56: istore          10
        //    58: istore          head
        //    60: iconst_0       
        //    61: istore          $i$a$-withState-LockFreeTaskQueueCore$allocateNextCopy$1
        //    63: iload           head
        //    65: istore          index
        //    67: iload           index
        //    69: aload_0         /* this */
        //    70: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //    73: iand           
        //    74: iload           tail
        //    76: aload_0         /* this */
        //    77: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //    80: iand           
        //    81: if_icmpeq       139
        //    84: aload_0         /* this */
        //    85: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.array$internal:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //    88: iload           index
        //    90: aload_0         /* this */
        //    91: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //    94: iand           
        //    95: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //    98: dup            
        //    99: ifnull          105
        //   102: goto            115
        //   105: pop            
        //   106: new             Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Placeholder;
        //   109: dup            
        //   110: iload           index
        //   112: invokespecial   kotlinx/coroutines/internal/LockFreeTaskQueueCore$Placeholder.<init>:(I)V
        //   115: astore          value
        //   117: aload_3         /* next */
        //   118: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.array$internal:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   121: iload           index
        //   123: aload_3         /* next */
        //   124: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //   127: iand           
        //   128: aload           value
        //   130: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.set:(ILjava/lang/Object;)V
        //   133: iinc            index, 1
        //   136: goto            67
        //   139: aload_3         /* next */
        //   140: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //   143: lload_1         /* state */
        //   144: ldc2_w          1152921504606846976
        //   147: invokevirtual   kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion.wo:(JJ)J
        //   150: putfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$internal:J
        //   153: nop            
        //   154: nop            
        //   155: nop            
        //   156: aload_3         /* next */
        //   157: areturn        
        //    Signature:
        //  (J)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore<TE;>;
        //    StackMapTable: 00 04 FF 00 43 00 0C 07 00 02 04 07 00 02 07 00 46 04 01 01 01 01 01 01 01 00 00 65 07 00 05 49 07 00 05 17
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
    public final <R> List<R> map(@NotNull final Function1<? super E, ? extends R> transform) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "transform"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: new             Ljava/util/ArrayList;
        //    10: dup            
        //    11: aload_0         /* this */
        //    12: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.capacity:I
        //    15: invokespecial   java/util/ArrayList.<init>:(I)V
        //    18: astore_2        /* res */
        //    19: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //    22: aload_0         /* this */
        //    23: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$internal:J
        //    26: lstore          4
        //    28: astore_3        /* this_$iv */
        //    29: iconst_0       
        //    30: istore          $i$f$withState
        //    32: lload           $this$withState$iv
        //    34: ldc2_w          1073741823
        //    37: land           
        //    38: iconst_0       
        //    39: lshr           
        //    40: l2i            
        //    41: istore          head$iv
        //    43: lload           $this$withState$iv
        //    45: ldc2_w          1152921503533105152
        //    48: land           
        //    49: bipush          30
        //    51: lshr           
        //    52: l2i            
        //    53: istore          tail$iv
        //    55: iload           head$iv
        //    57: iload           tail$iv
        //    59: istore          9
        //    61: istore          head
        //    63: iconst_0       
        //    64: istore          $i$a$-withState-LockFreeTaskQueueCore$map$1
        //    66: iload           head
        //    68: istore          index
        //    70: iload           index
        //    72: aload_0         /* this */
        //    73: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //    76: iand           
        //    77: iload           tail
        //    79: aload_0         /* this */
        //    80: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //    83: iand           
        //    84: if_icmpeq       138
        //    87: aload_0         /* this */
        //    88: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.array$internal:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //    91: iload           index
        //    93: aload_0         /* this */
        //    94: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.mask:I
        //    97: iand           
        //    98: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //   101: astore          element
        //   103: aload           element
        //   105: ifnull          132
        //   108: aload           element
        //   110: instanceof      Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Placeholder;
        //   113: ifne            132
        //   116: aload_2         /* res */
        //   117: aload_1         /* transform */
        //   118: aload           element
        //   120: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   125: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   128: pop            
        //   129: goto            132
        //   132: iinc            index, 1
        //   135: goto            70
        //   138: nop            
        //   139: nop            
        //   140: nop            
        //   141: aload_2         /* res */
        //   142: checkcast       Ljava/util/List;
        //   145: areturn        
        //    Signature:
        //  <R:Ljava/lang/Object;>(Lkotlin/jvm/functions/Function1<-TE;+TR;>;)Ljava/util/List<TR;>;
        //    StackMapTable: 00 03 FF 00 46 00 0C 07 00 02 07 00 E0 07 01 1D 07 00 46 04 01 01 01 01 01 01 01 00 00 FC 00 3D 07 00 05 FA 00 05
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
    
    public final boolean isClosed() {
        return (this._state$internal & 0x2000000000000000L) != 0x0L;
    }
    
    public LockFreeTaskQueueCore(final int capacity, final boolean singleConsumer) {
        this.capacity = capacity;
        this.singleConsumer = singleConsumer;
        this.mask = this.capacity - 1;
        this._next = null;
        this._state$internal = 0L;
        this.array$internal = new AtomicReferenceArray(this.capacity);
        if (this.mask > 1073741823) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if ((this.capacity & this.mask) != 0x0) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }
    
    static {
        Companion = new Companion(null);
        REMOVE_FROZEN = new Symbol("REMOVE_FROZEN");
        _next$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeTaskQueueCore.class, Object.class, "_next");
        _state$FU$internal = AtomicLongFieldUpdater.newUpdater(LockFreeTaskQueueCore.class, "_state$internal");
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005" }, d2 = { "Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Placeholder;", "", "index", "", "(I)V", "kotlinx-coroutines-core" })
    public static final class Placeholder
    {
        @JvmField
        public final int index;
        
        public Placeholder(final int index) {
            this.index = index;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0016\u001a\u00020\u0004*\u00020\tJ\u0012\u0010\u0017\u001a\u00020\t*\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0004J\u0012\u0010\u0019\u001a\u00020\t*\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0004JP\u0010\u001b\u001a\u0002H\u001c\"\u0004\b\u0001\u0010\u001c*\u00020\t26\u0010\u001d\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\"\u0012\u0004\u0012\u0002H\u001c0\u001eH\u0086\b¢\u0006\u0002\u0010#J\u0015\u0010$\u001a\u00020\t*\u00020\t2\u0006\u0010%\u001a\u00020\tH\u0086\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006&" }, d2 = { "Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;", "", "()V", "ADD_CLOSED", "", "ADD_FROZEN", "ADD_SUCCESS", "CAPACITY_BITS", "CLOSED_MASK", "", "CLOSED_SHIFT", "FROZEN_MASK", "FROZEN_SHIFT", "HEAD_MASK", "HEAD_SHIFT", "INITIAL_CAPACITY", "MAX_CAPACITY_MASK", "MIN_ADD_SPIN_CAPACITY", "REMOVE_FROZEN", "Lkotlinx/coroutines/internal/Symbol;", "TAIL_MASK", "TAIL_SHIFT", "addFailReason", "updateHead", "newHead", "updateTail", "newTail", "withState", "T", "block", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "head", "tail", "(JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "wo", "other", "kotlinx-coroutines-core" })
    public static final class Companion
    {
        public final long wo(final long $this$wo, final long other) {
            return $this$wo & ~other;
        }
        
        public final long updateHead(final long $this$updateHead, final int newHead) {
            return this.wo($this$updateHead, 1073741823L) | (long)newHead << 0;
        }
        
        public final long updateTail(final long $this$updateTail, final int newTail) {
            return this.wo($this$updateTail, 1152921503533105152L) | (long)newTail << 30;
        }
        
        public final <T> T withState(final long $this$withState, @NotNull final Function2<? super Integer, ? super Integer, ? extends T> block) {
            final int $i$f$withState = 0;
            Intrinsics.checkParameterIsNotNull(block, "block");
            final int head = (int)(($this$withState & 0x3FFFFFFFL) >> 0);
            final int tail = (int)(($this$withState & 0xFFFFFFFC0000000L) >> 30);
            return (T)block.invoke(head, tail);
        }
        
        public final int addFailReason(final long $this$addFailReason) {
            return (($this$addFailReason & 0x2000000000000000L) != 0x0L) ? 2 : 1;
        }
        
        private Companion() {
        }
    }
}
