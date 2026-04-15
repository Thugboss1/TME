// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.internal;

import java.util.List;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0001\u0010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0015\u0010\u0016J&\u0010\u0018\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0010H\u0086\b¢\u0006\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001a\u001a\u00020\u00038F@\u0006¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000eR\u0013\u0010\u001e\u001a\u00020\u001b8F@\u0006¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f" }, d2 = { "Lkotlinx/coroutines/internal/LockFreeTaskQueue;", "", "E", "", "singleConsumer", "<init>", "(Z)V", "element", "addLast", "(Ljava/lang/Object;)Z", "", "close", "()V", "isClosed", "()Z", "R", "Lkotlin/Function1;", "transform", "", "map", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "removeFirstOrNull", "()Ljava/lang/Object;", "predicate", "removeFirstOrNullIf", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "isEmpty", "", "getSize", "()I", "size", "kotlinx-coroutines-core" })
public class LockFreeTaskQueue<E>
{
    public volatile /* synthetic */ Object _cur$internal;
    public static final /* synthetic */ AtomicReferenceFieldUpdater _cur$FU$internal;
    
    public final boolean isEmpty() {
        return ((LockFreeTaskQueueCore)this._cur$internal).isEmpty();
    }
    
    public final int getSize() {
        return ((LockFreeTaskQueueCore)this._cur$internal).getSize();
    }
    
    public final void close() {
        final LockFreeTaskQueue $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final LockFreeTaskQueueCore cur = (LockFreeTaskQueueCore)$this$loop$iv._cur$internal;
            final int n = 0;
            if (cur.close()) {
                break;
            }
            LockFreeTaskQueue._cur$FU$internal.compareAndSet(this, cur, cur.next());
        }
    }
    
    public final boolean addLast(@NotNull final E element) {
        Intrinsics.checkParameterIsNotNull(element, "element");
        final LockFreeTaskQueue $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final LockFreeTaskQueueCore cur = (LockFreeTaskQueueCore)$this$loop$iv._cur$internal;
            final int n = 0;
            switch (cur.addLast(element)) {
                case 0: {
                    return true;
                }
                case 2: {
                    return false;
                }
                case 1: {
                    LockFreeTaskQueue._cur$FU$internal.compareAndSet(this, cur, cur.next());
                    continue;
                }
            }
        }
    }
    
    @Nullable
    public final E removeFirstOrNull() {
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
        //    11: getfield        kotlinx/coroutines/internal/LockFreeTaskQueue._cur$internal:Ljava/lang/Object;
        //    14: checkcast       Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //    17: astore          cur$iv
        //    19: iconst_0       
        //    20: istore          $i$a$-loop-LockFreeTaskQueue$removeFirstOrNullIf$1$iv
        //    22: aload           cur$iv
        //    24: astore          this_$iv$iv
        //    26: iconst_0       
        //    27: istore          $i$f$removeFirstOrNullIf
        //    29: aload           this_$iv$iv
        //    31: astore          $this$loop$iv$iv$iv
        //    33: iconst_0       
        //    34: istore          $i$f$loop
        //    36: nop            
        //    37: aload           $this$loop$iv$iv$iv
        //    39: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$internal:J
        //    42: lstore          state$iv$iv
        //    44: iconst_0       
        //    45: istore          $i$a$-loop-LockFreeTaskQueueCore$removeFirstOrNullIf$1$iv$iv
        //    47: lload           state$iv$iv
        //    49: ldc2_w          1152921504606846976
        //    52: land           
        //    53: lconst_0       
        //    54: lcmp           
        //    55: ifeq            64
        //    58: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.REMOVE_FROZEN:Lkotlinx/coroutines/internal/Symbol;
        //    61: goto            299
        //    64: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //    67: lload           state$iv$iv
        //    69: lstore          14
        //    71: astore          this_$iv$iv$iv
        //    73: iconst_0       
        //    74: istore          $i$f$withState
        //    76: lload           $this$withState$iv$iv$iv
        //    78: ldc2_w          1073741823
        //    81: land           
        //    82: iconst_0       
        //    83: lshr           
        //    84: l2i            
        //    85: istore          head$iv$iv$iv
        //    87: lload           $this$withState$iv$iv$iv
        //    89: ldc2_w          1152921503533105152
        //    92: land           
        //    93: bipush          30
        //    95: lshr           
        //    96: l2i            
        //    97: istore          tail$iv$iv$iv
        //    99: iload           head$iv$iv$iv
        //   101: iload           tail$iv$iv$iv
        //   103: istore          20
        //   105: istore          head$iv$iv
        //   107: iconst_0       
        //   108: istore          $i$a$-withState-LockFreeTaskQueueCore$removeFirstOrNullIf$1$1$iv$iv
        //   110: iload           tail$iv$iv
        //   112: aload           this_$iv$iv
        //   114: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //   117: iand           
        //   118: iload           head$iv$iv
        //   120: aload           this_$iv$iv
        //   122: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //   125: iand           
        //   126: if_icmpne       133
        //   129: aconst_null    
        //   130: goto            299
        //   133: aload           this_$iv$iv
        //   135: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.array$internal:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   138: iload           head$iv$iv
        //   140: aload           this_$iv$iv
        //   142: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //   145: iand           
        //   146: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //   149: astore          element$iv$iv
        //   151: aload           element$iv$iv
        //   153: ifnonnull       171
        //   156: aload           this_$iv$iv
        //   158: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getSingleConsumer$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)Z
        //   161: ifeq            168
        //   164: aconst_null    
        //   165: goto            299
        //   168: goto            296
        //   171: aload           element$iv$iv
        //   173: instanceof      Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Placeholder;
        //   176: ifeq            183
        //   179: aconst_null    
        //   180: goto            299
        //   183: aload           element$iv$iv
        //   185: astore          it
        //   187: iconst_0       
        //   188: istore          $i$a$-removeFirstOrNullIf-LockFreeTaskQueue$removeFirstOrNull$1
        //   190: iconst_1       
        //   191: ifne            198
        //   194: aconst_null    
        //   195: goto            299
        //   198: iload           head$iv$iv
        //   200: iconst_1       
        //   201: iadd           
        //   202: ldc             1073741823
        //   204: iand           
        //   205: istore          newHead$iv$iv
        //   207: aload           this_$iv$iv
        //   209: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$FU$internal:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
        //   212: swap           
        //   213: lload           state$iv$iv
        //   215: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //   218: lload           state$iv$iv
        //   220: iload           newHead$iv$iv
        //   222: invokevirtual   kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion.updateHead:(JI)J
        //   225: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.compareAndSet:(Ljava/lang/Object;JJ)Z
        //   228: ifeq            253
        //   231: aload           this_$iv$iv
        //   233: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.array$internal:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   236: iload           head$iv$iv
        //   238: aload           this_$iv$iv
        //   240: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //   243: iand           
        //   244: aconst_null    
        //   245: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.set:(ILjava/lang/Object;)V
        //   248: aload           element$iv$iv
        //   250: goto            299
        //   253: aload           this_$iv$iv
        //   255: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getSingleConsumer$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)Z
        //   258: ifne            264
        //   261: goto            296
        //   264: aload           this_$iv$iv
        //   266: astore          cur$iv$iv
        //   268: nop            
        //   269: aload           cur$iv$iv
        //   271: iload           head$iv$iv
        //   273: iload           newHead$iv$iv
        //   275: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$removeSlowPath:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;II)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   278: dup            
        //   279: ifnull          285
        //   282: goto            291
        //   285: pop            
        //   286: aload           element$iv$iv
        //   288: goto            299
        //   291: astore          cur$iv$iv
        //   293: goto            268
        //   296: goto            36
        //   299: astore          result$iv
        //   301: aload           result$iv
        //   303: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.REMOVE_FROZEN:Lkotlinx/coroutines/internal/Symbol;
        //   306: if_acmpeq       314
        //   309: aload           result$iv
        //   311: goto            335
        //   314: aload_1         /* this_$iv */
        //   315: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueue._cur$FU$internal:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //   318: swap           
        //   319: aload           cur$iv
        //   321: aload           cur$iv
        //   323: invokevirtual   kotlinx/coroutines/internal/LockFreeTaskQueueCore.next:()Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   326: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //   329: pop            
        //   330: nop            
        //   331: nop            
        //   332: goto            9
        //   335: areturn        
        //    Signature:
        //  ()TE;
        //    StackMapTable: 00 11 FF 00 09 00 05 07 00 02 07 00 02 01 07 00 02 01 00 00 FF 00 1A 00 0B 07 00 02 07 00 02 01 07 00 02 01 07 00 35 01 07 00 35 01 07 00 35 01 00 00 FD 00 1B 04 01 FF 00 44 00 15 07 00 02 07 00 02 01 07 00 02 01 07 00 35 01 07 00 35 01 07 00 35 01 04 01 04 07 00 73 01 01 01 01 01 01 00 00 FC 00 22 07 00 05 02 0B FD 00 0E 07 00 05 01 FF 00 36 00 18 07 00 02 07 00 02 01 07 00 02 01 07 00 35 01 07 00 35 01 07 00 35 01 04 01 04 07 00 73 01 01 01 01 01 01 07 00 05 01 01 00 00 0A FF 00 03 00 18 07 00 02 07 00 02 01 07 00 02 01 07 00 35 01 07 00 35 01 07 00 35 01 04 01 04 07 00 73 01 01 01 01 01 01 07 00 05 01 07 00 35 00 00 50 07 00 35 45 07 00 35 F9 00 04 FF 00 02 00 0D 07 00 02 07 00 02 01 07 00 02 01 07 00 35 01 07 00 35 01 07 00 35 01 04 01 00 01 07 00 05 FF 00 0E 00 1A 07 00 02 07 00 02 01 07 00 02 01 07 00 35 01 07 00 35 01 07 00 35 01 04 01 00 00 00 00 00 00 00 00 00 00 00 00 07 00 05 00 00 54 07 00 05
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
    public final E removeFirstOrNullIf(@NotNull final Function1<? super E, Boolean> predicate) {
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
        //    16: getfield        kotlinx/coroutines/internal/LockFreeTaskQueue._cur$internal:Ljava/lang/Object;
        //    19: checkcast       Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //    22: astore          cur
        //    24: iconst_0       
        //    25: istore          $i$a$-loop-LockFreeTaskQueue$removeFirstOrNullIf$1
        //    27: aload           cur
        //    29: astore          this_$iv
        //    31: iconst_0       
        //    32: istore          $i$f$removeFirstOrNullIf
        //    34: aload           this_$iv
        //    36: astore          $this$loop$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$loop
        //    41: nop            
        //    42: aload           $this$loop$iv$iv
        //    44: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$internal:J
        //    47: lstore          state$iv
        //    49: iconst_0       
        //    50: istore          $i$a$-loop-LockFreeTaskQueueCore$removeFirstOrNullIf$1$iv
        //    52: lload           state$iv
        //    54: ldc2_w          1152921504606846976
        //    57: land           
        //    58: lconst_0       
        //    59: lcmp           
        //    60: ifeq            69
        //    63: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.REMOVE_FROZEN:Lkotlinx/coroutines/internal/Symbol;
        //    66: goto            310
        //    69: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //    72: lload           state$iv
        //    74: lstore          14
        //    76: astore          this_$iv$iv
        //    78: iconst_0       
        //    79: istore          $i$f$withState
        //    81: lload           $this$withState$iv$iv
        //    83: ldc2_w          1073741823
        //    86: land           
        //    87: iconst_0       
        //    88: lshr           
        //    89: l2i            
        //    90: istore          head$iv$iv
        //    92: lload           $this$withState$iv$iv
        //    94: ldc2_w          1152921503533105152
        //    97: land           
        //    98: bipush          30
        //   100: lshr           
        //   101: l2i            
        //   102: istore          tail$iv$iv
        //   104: iload           head$iv$iv
        //   106: iload           tail$iv$iv
        //   108: istore          20
        //   110: istore          head$iv
        //   112: iconst_0       
        //   113: istore          $i$a$-withState-LockFreeTaskQueueCore$removeFirstOrNullIf$1$1$iv
        //   115: iload           tail$iv
        //   117: aload           this_$iv
        //   119: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //   122: iand           
        //   123: iload           head$iv
        //   125: aload           this_$iv
        //   127: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //   130: iand           
        //   131: if_icmpne       138
        //   134: aconst_null    
        //   135: goto            310
        //   138: aload           this_$iv
        //   140: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.array$internal:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   143: iload           head$iv
        //   145: aload           this_$iv
        //   147: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //   150: iand           
        //   151: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //   154: astore          element$iv
        //   156: aload           element$iv
        //   158: ifnonnull       176
        //   161: aload           this_$iv
        //   163: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getSingleConsumer$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)Z
        //   166: ifeq            173
        //   169: aconst_null    
        //   170: goto            310
        //   173: goto            307
        //   176: aload           element$iv
        //   178: instanceof      Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Placeholder;
        //   181: ifeq            188
        //   184: aconst_null    
        //   185: goto            310
        //   188: aload_1         /* predicate */
        //   189: aload           element$iv
        //   191: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   196: checkcast       Ljava/lang/Boolean;
        //   199: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   202: ifne            209
        //   205: aconst_null    
        //   206: goto            310
        //   209: iload           head$iv
        //   211: iconst_1       
        //   212: iadd           
        //   213: ldc             1073741823
        //   215: iand           
        //   216: istore          newHead$iv
        //   218: aload           this_$iv
        //   220: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$FU$internal:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
        //   223: swap           
        //   224: lload           state$iv
        //   226: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //   229: lload           state$iv
        //   231: iload           newHead$iv
        //   233: invokevirtual   kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion.updateHead:(JI)J
        //   236: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.compareAndSet:(Ljava/lang/Object;JJ)Z
        //   239: ifeq            264
        //   242: aload           this_$iv
        //   244: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.array$internal:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   247: iload           head$iv
        //   249: aload           this_$iv
        //   251: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //   254: iand           
        //   255: aconst_null    
        //   256: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.set:(ILjava/lang/Object;)V
        //   259: aload           element$iv
        //   261: goto            310
        //   264: aload           this_$iv
        //   266: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getSingleConsumer$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)Z
        //   269: ifne            275
        //   272: goto            307
        //   275: aload           this_$iv
        //   277: astore          cur$iv
        //   279: nop            
        //   280: aload           cur$iv
        //   282: iload           head$iv
        //   284: iload           newHead$iv
        //   286: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$removeSlowPath:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;II)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   289: dup            
        //   290: ifnull          296
        //   293: goto            302
        //   296: pop            
        //   297: aload           element$iv
        //   299: goto            310
        //   302: astore          cur$iv
        //   304: goto            279
        //   307: goto            41
        //   310: astore          result
        //   312: aload           result
        //   314: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.REMOVE_FROZEN:Lkotlinx/coroutines/internal/Symbol;
        //   317: if_acmpeq       323
        //   320: aload           result
        //   322: areturn        
        //   323: aload_0         /* this */
        //   324: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueue._cur$FU$internal:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //   327: swap           
        //   328: aload           cur
        //   330: aload           cur
        //   332: invokevirtual   kotlinx/coroutines/internal/LockFreeTaskQueueCore.next:()Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   335: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //   338: pop            
        //   339: nop            
        //   340: nop            
        //   341: goto            14
        //    Signature:
        //  (Lkotlin/jvm/functions/Function1<-TE;Ljava/lang/Boolean;>;)TE;
        //    StackMapTable: 00 10 FE 00 0E 01 07 00 02 01 FF 00 1A 00 0B 07 00 02 07 00 B3 01 07 00 02 01 07 00 35 01 07 00 35 01 07 00 35 01 00 00 FD 00 1B 04 01 FF 00 44 00 15 07 00 02 07 00 B3 01 07 00 02 01 07 00 35 01 07 00 35 01 07 00 35 01 04 01 04 07 00 73 01 01 01 01 01 01 00 00 FC 00 22 07 00 05 02 0B 14 FC 00 36 01 0A FC 00 03 07 00 35 50 07 00 35 45 07 00 35 F9 00 04 FF 00 02 00 0D 07 00 02 07 00 B3 01 07 00 02 01 07 00 35 01 07 00 35 01 07 00 35 01 04 01 00 01 07 00 05 FF 00 0C 00 1A 07 00 02 07 00 B3 01 07 00 02 01 07 00 35 01 07 00 35 01 07 00 35 01 04 01 00 00 00 00 00 00 00 00 00 00 00 00 07 00 05 00 00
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
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return ((LockFreeTaskQueueCore)this._cur$internal).map(transform);
    }
    
    public final boolean isClosed() {
        return ((LockFreeTaskQueueCore)this._cur$internal).isClosed();
    }
    
    public LockFreeTaskQueue(final boolean singleConsumer) {
        this._cur$internal = new LockFreeTaskQueueCore(8, singleConsumer);
    }
    
    static {
        _cur$FU$internal = AtomicReferenceFieldUpdater.newUpdater(LockFreeTaskQueue.class, Object.class, "_cur$internal");
    }
}
