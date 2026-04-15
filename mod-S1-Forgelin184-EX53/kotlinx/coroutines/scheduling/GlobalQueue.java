// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.scheduling;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlinx.coroutines.internal.LockFreeTaskQueue;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007" }, d2 = { "Lkotlinx/coroutines/scheduling/GlobalQueue;", "Lkotlinx/coroutines/internal/LockFreeTaskQueue;", "Lkotlinx/coroutines/scheduling/Task;", "()V", "removeFirstWithModeOrNull", "mode", "Lkotlinx/coroutines/scheduling/TaskMode;", "kotlinx-coroutines-core" })
public class GlobalQueue extends LockFreeTaskQueue<Task>
{
    @Nullable
    public final Task removeFirstWithModeOrNull(@NotNull final TaskMode mode) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "mode"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: astore_2        /* this_$iv */
        //     8: iconst_0       
        //     9: istore_3        /* $i$f$removeFirstOrNullIf */
        //    10: aload_2         /* this_$iv */
        //    11: astore          $this$loop$iv$iv
        //    13: iconst_0       
        //    14: istore          $i$f$loop
        //    16: nop            
        //    17: aload           $this$loop$iv$iv
        //    19: getfield        kotlinx/coroutines/internal/LockFreeTaskQueue._cur$internal:Ljava/lang/Object;
        //    22: checkcast       Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //    25: astore          cur$iv
        //    27: iconst_0       
        //    28: istore          $i$a$-loop-LockFreeTaskQueue$removeFirstOrNullIf$1$iv
        //    30: aload           cur$iv
        //    32: astore          this_$iv$iv
        //    34: iconst_0       
        //    35: istore          $i$f$removeFirstOrNullIf
        //    37: aload           this_$iv$iv
        //    39: astore          $this$loop$iv$iv$iv
        //    41: iconst_0       
        //    42: istore          $i$f$loop
        //    44: nop            
        //    45: aload           $this$loop$iv$iv$iv
        //    47: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$internal:J
        //    50: lstore          state$iv$iv
        //    52: iconst_0       
        //    53: istore          $i$a$-loop-LockFreeTaskQueueCore$removeFirstOrNullIf$1$iv$iv
        //    55: lload           state$iv$iv
        //    57: ldc2_w          1152921504606846976
        //    60: land           
        //    61: lconst_0       
        //    62: lcmp           
        //    63: ifeq            72
        //    66: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.REMOVE_FROZEN:Lkotlinx/coroutines/internal/Symbol;
        //    69: goto            323
        //    72: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //    75: lload           state$iv$iv
        //    77: lstore          15
        //    79: astore          this_$iv$iv$iv
        //    81: iconst_0       
        //    82: istore          $i$f$withState
        //    84: lload           $this$withState$iv$iv$iv
        //    86: ldc2_w          1073741823
        //    89: land           
        //    90: iconst_0       
        //    91: lshr           
        //    92: l2i            
        //    93: istore          head$iv$iv$iv
        //    95: lload           $this$withState$iv$iv$iv
        //    97: ldc2_w          1152921503533105152
        //   100: land           
        //   101: bipush          30
        //   103: lshr           
        //   104: l2i            
        //   105: istore          tail$iv$iv$iv
        //   107: iload           head$iv$iv$iv
        //   109: iload           tail$iv$iv$iv
        //   111: istore          21
        //   113: istore          head$iv$iv
        //   115: iconst_0       
        //   116: istore          $i$a$-withState-LockFreeTaskQueueCore$removeFirstOrNullIf$1$1$iv$iv
        //   118: iload           tail$iv$iv
        //   120: aload           this_$iv$iv
        //   122: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //   125: iand           
        //   126: iload           head$iv$iv
        //   128: aload           this_$iv$iv
        //   130: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //   133: iand           
        //   134: if_icmpne       141
        //   137: aconst_null    
        //   138: goto            323
        //   141: aload           this_$iv$iv
        //   143: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.array$internal:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   146: iload           head$iv$iv
        //   148: aload           this_$iv$iv
        //   150: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //   153: iand           
        //   154: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //   157: astore          element$iv$iv
        //   159: aload           element$iv$iv
        //   161: ifnonnull       179
        //   164: aload           this_$iv$iv
        //   166: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getSingleConsumer$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)Z
        //   169: ifeq            176
        //   172: aconst_null    
        //   173: goto            323
        //   176: goto            320
        //   179: aload           element$iv$iv
        //   181: instanceof      Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Placeholder;
        //   184: ifeq            191
        //   187: aconst_null    
        //   188: goto            323
        //   191: aload           element$iv$iv
        //   193: checkcast       Lkotlinx/coroutines/scheduling/Task;
        //   196: astore          it
        //   198: iconst_0       
        //   199: istore          $i$a$-removeFirstOrNullIf-GlobalQueue$removeFirstWithModeOrNull$1
        //   201: aload           it
        //   203: invokevirtual   kotlinx/coroutines/scheduling/Task.getMode:()Lkotlinx/coroutines/scheduling/TaskMode;
        //   206: aload_1         /* mode */
        //   207: if_acmpne       214
        //   210: iconst_1       
        //   211: goto            215
        //   214: iconst_0       
        //   215: ifne            222
        //   218: aconst_null    
        //   219: goto            323
        //   222: iload           head$iv$iv
        //   224: iconst_1       
        //   225: iadd           
        //   226: ldc             1073741823
        //   228: iand           
        //   229: istore          newHead$iv$iv
        //   231: aload           this_$iv$iv
        //   233: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore._state$FU$internal:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
        //   236: swap           
        //   237: lload           state$iv$iv
        //   239: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.Companion:Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;
        //   242: lload           state$iv$iv
        //   244: iload           newHead$iv$iv
        //   246: invokevirtual   kotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion.updateHead:(JI)J
        //   249: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.compareAndSet:(Ljava/lang/Object;JJ)Z
        //   252: ifeq            277
        //   255: aload           this_$iv$iv
        //   257: getfield        kotlinx/coroutines/internal/LockFreeTaskQueueCore.array$internal:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   260: iload           head$iv$iv
        //   262: aload           this_$iv$iv
        //   264: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getMask$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)I
        //   267: iand           
        //   268: aconst_null    
        //   269: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.set:(ILjava/lang/Object;)V
        //   272: aload           element$iv$iv
        //   274: goto            323
        //   277: aload           this_$iv$iv
        //   279: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$getSingleConsumer$p:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;)Z
        //   282: ifne            288
        //   285: goto            320
        //   288: aload           this_$iv$iv
        //   290: astore          cur$iv$iv
        //   292: nop            
        //   293: aload           cur$iv$iv
        //   295: iload           head$iv$iv
        //   297: iload           newHead$iv$iv
        //   299: invokestatic    kotlinx/coroutines/internal/LockFreeTaskQueueCore.access$removeSlowPath:(Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;II)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   302: dup            
        //   303: ifnull          309
        //   306: goto            315
        //   309: pop            
        //   310: aload           element$iv$iv
        //   312: goto            323
        //   315: astore          cur$iv$iv
        //   317: goto            292
        //   320: goto            44
        //   323: astore          result$iv
        //   325: aload           result$iv
        //   327: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueueCore.REMOVE_FROZEN:Lkotlinx/coroutines/internal/Symbol;
        //   330: if_acmpeq       338
        //   333: aload           result$iv
        //   335: goto            359
        //   338: aload_2         /* this_$iv */
        //   339: getstatic       kotlinx/coroutines/internal/LockFreeTaskQueue._cur$FU$internal:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //   342: swap           
        //   343: aload           cur$iv
        //   345: aload           cur$iv
        //   347: invokevirtual   kotlinx/coroutines/internal/LockFreeTaskQueueCore.next:()Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;
        //   350: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //   353: pop            
        //   354: nop            
        //   355: nop            
        //   356: goto            16
        //   359: checkcast       Lkotlinx/coroutines/scheduling/Task;
        //   362: areturn        
        //    StackMapTable: 00 13 FF 00 10 00 06 07 00 02 07 00 25 07 00 02 01 07 00 02 01 00 00 FF 00 1B 00 0C 07 00 02 07 00 25 07 00 02 01 07 00 02 01 07 00 2B 01 07 00 2B 01 07 00 2B 01 00 00 FD 00 1B 04 01 FF 00 44 00 16 07 00 02 07 00 25 07 00 02 01 07 00 02 01 07 00 2B 01 07 00 2B 01 07 00 2B 01 04 01 04 07 00 43 01 01 01 01 01 01 00 00 FC 00 22 07 00 53 02 0B FD 00 16 07 00 57 01 40 01 06 FF 00 36 00 19 07 00 02 07 00 25 07 00 02 01 07 00 02 01 07 00 2B 01 07 00 2B 01 07 00 2B 01 04 01 04 07 00 43 01 01 01 01 01 01 07 00 53 01 01 00 00 0A FF 00 03 00 19 07 00 02 07 00 25 07 00 02 01 07 00 02 01 07 00 2B 01 07 00 2B 01 07 00 2B 01 04 01 04 07 00 43 01 01 01 01 01 01 07 00 53 01 07 00 2B 00 00 50 07 00 2B 45 07 00 2B F9 00 04 FF 00 02 00 0E 07 00 02 07 00 25 07 00 02 01 07 00 02 01 07 00 2B 01 07 00 2B 01 07 00 2B 01 04 01 00 01 07 00 53 FF 00 0E 00 1B 07 00 02 07 00 25 07 00 02 01 07 00 02 01 07 00 2B 01 07 00 2B 01 07 00 2B 01 04 01 00 00 00 00 00 00 00 00 00 00 00 00 07 00 53 00 00 54 07 00 53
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
    
    public GlobalQueue() {
        super(false);
    }
}
