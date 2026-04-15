// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.internal;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import kotlin.reflect.KClass;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Constructor;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.functions.Function1;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a*\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0002\u001a1\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0006j\u0002`\u00072\u0014\b\u0004\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0006H\u0082\b\u001a!\u0010\u000f\u001a\u0004\u0018\u0001H\u0010\"\b\b\u0000\u0010\u0010*\u00020\u00052\u0006\u0010\u0011\u001a\u0002H\u0010H\u0000¢\u0006\u0002\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\u00042\b\b\u0002\u0010\u0014\u001a\u00020\tH\u0082\u0010\u001a\u0018\u0010\u0015\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0016\u001a\u00020\tH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"4\u0010\u0002\u001a(\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0006j\u0002`\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000*(\b\u0002\u0010\u0017\"\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00062\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0006¨\u0006\u0018" }, d2 = { "cacheLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "exceptionCtors", "Ljava/util/WeakHashMap;", "Ljava/lang/Class;", "", "Lkotlin/Function1;", "Lkotlinx/coroutines/internal/Ctor;", "throwableFields", "", "createConstructor", "constructor", "Ljava/lang/reflect/Constructor;", "safeCtor", "block", "tryCopyException", "E", "exception", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "fieldsCount", "accumulator", "fieldsCountOrDefault", "defaultValue", "Ctor", "kotlinx-coroutines-core" })
public final class ExceptionsConstuctorKt
{
    private static final int throwableFields;
    private static final ReentrantReadWriteLock cacheLock;
    private static final WeakHashMap<Class<? extends Throwable>, Function1<Throwable, Throwable>> exceptionCtors;
    
    @Nullable
    public static final <E extends Throwable> E tryCopyException(@NotNull final E exception) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "exception"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* exception */
        //     7: instanceof      Lkotlinx/coroutines/CopyableThrowable;
        //    10: ifeq            80
        //    13: iconst_0       
        //    14: istore_1       
        //    15: nop            
        //    16: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //    19: astore_2       
        //    20: iconst_0       
        //    21: istore_3        /* $i$a$-runCatching-ExceptionsConstuctorKt$tryCopyException$1 */
        //    22: aload_0         /* exception */
        //    23: checkcast       Lkotlinx/coroutines/CopyableThrowable;
        //    26: invokeinterface kotlinx/coroutines/CopyableThrowable.createCopy:()Ljava/lang/Throwable;
        //    31: astore_3        /* $i$a$-runCatching-ExceptionsConstuctorKt$tryCopyException$1 */
        //    32: iconst_0       
        //    33: istore          4
        //    35: aload_3        
        //    36: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //    39: astore_2       
        //    40: goto            60
        //    43: astore_3       
        //    44: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //    47: astore          4
        //    49: iconst_0       
        //    50: istore          5
        //    52: aload_3        
        //    53: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //    56: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //    59: astore_2       
        //    60: aload_2        
        //    61: astore_1       
        //    62: iconst_0       
        //    63: istore_2       
        //    64: aload_1        
        //    65: invokestatic    kotlin/Result.isFailure-impl:(Ljava/lang/Object;)Z
        //    68: ifeq            75
        //    71: aconst_null    
        //    72: goto            76
        //    75: aload_1        
        //    76: checkcast       Ljava/lang/Throwable;
        //    79: areturn        
        //    80: getstatic       kotlinx/coroutines/internal/ExceptionsConstuctorKt.cacheLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //    83: astore_1       
        //    84: iconst_0       
        //    85: istore_2       
        //    86: aload_1        
        //    87: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //    90: astore_3       
        //    91: aload_3        
        //    92: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //    95: nop            
        //    96: iconst_0       
        //    97: istore          $i$a$-read-ExceptionsConstuctorKt$tryCopyException$2
        //    99: getstatic       kotlinx/coroutines/internal/ExceptionsConstuctorKt.exceptionCtors:Ljava/util/WeakHashMap;
        //   102: aload_0         /* exception */
        //   103: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   106: invokevirtual   java/util/WeakHashMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   109: checkcast       Lkotlin/jvm/functions/Function1;
        //   112: astore          null
        //   114: aload_3        
        //   115: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   118: aload           4
        //   120: goto            132
        //   123: astore          4
        //   125: aload_3        
        //   126: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   129: aload           4
        //   131: athrow         
        //   132: dup            
        //   133: ifnull          159
        //   136: astore_1       
        //   137: iconst_0       
        //   138: istore_2       
        //   139: iconst_0       
        //   140: istore_3       
        //   141: aload_1        
        //   142: astore          cachedCtor
        //   144: iconst_0       
        //   145: istore          $i$a$-let-ExceptionsConstuctorKt$tryCopyException$3
        //   147: aload           cachedCtor
        //   149: aload_0         /* exception */
        //   150: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   155: checkcast       Ljava/lang/Throwable;
        //   158: areturn        
        //   159: pop            
        //   160: getstatic       kotlinx/coroutines/internal/ExceptionsConstuctorKt.throwableFields:I
        //   163: aload_0         /* exception */
        //   164: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   167: iconst_0       
        //   168: invokestatic    kotlinx/coroutines/internal/ExceptionsConstuctorKt.fieldsCountOrDefault:(Ljava/lang/Class;I)I
        //   171: if_icmpeq       372
        //   174: getstatic       kotlinx/coroutines/internal/ExceptionsConstuctorKt.cacheLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //   177: astore_1       
        //   178: iconst_0       
        //   179: istore_2       
        //   180: aload_1        
        //   181: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //   184: astore_3       
        //   185: aload_1        
        //   186: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.getWriteHoldCount:()I
        //   189: ifne            199
        //   192: aload_1        
        //   193: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.getReadHoldCount:()I
        //   196: goto            200
        //   199: iconst_0       
        //   200: istore          4
        //   202: iconst_0       
        //   203: istore          5
        //   205: iconst_0       
        //   206: istore          6
        //   208: iconst_0       
        //   209: istore          6
        //   211: iload           4
        //   213: istore          7
        //   215: iload           6
        //   217: iload           7
        //   219: if_icmpge       239
        //   222: iload           6
        //   224: istore          8
        //   226: iconst_0       
        //   227: istore          9
        //   229: aload_3        
        //   230: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   233: iinc            6, 1
        //   236: goto            215
        //   239: aload_1        
        //   240: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.writeLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;
        //   243: astore          5
        //   245: aload           5
        //   247: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.lock:()V
        //   250: nop            
        //   251: iconst_0       
        //   252: istore          $i$a$-write-ExceptionsConstuctorKt$tryCopyException$4
        //   254: getstatic       kotlinx/coroutines/internal/ExceptionsConstuctorKt.exceptionCtors:Ljava/util/WeakHashMap;
        //   257: checkcast       Ljava/util/Map;
        //   260: aload_0         /* exception */
        //   261: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   264: getstatic       kotlinx/coroutines/internal/ExceptionsConstuctorKt$tryCopyException$4$1.INSTANCE:Lkotlinx/coroutines/internal/ExceptionsConstuctorKt$tryCopyException$4$1;
        //   267: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   272: pop            
        //   273: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   276: astore          6
        //   278: iconst_0       
        //   279: istore          7
        //   281: iconst_0       
        //   282: istore          8
        //   284: iconst_0       
        //   285: istore          8
        //   287: iload           4
        //   289: istore          9
        //   291: iload           8
        //   293: iload           9
        //   295: if_icmpge       315
        //   298: iload           8
        //   300: istore          10
        //   302: iconst_0       
        //   303: istore          11
        //   305: aload_3        
        //   306: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //   309: iinc            8, 1
        //   312: goto            291
        //   315: aload           5
        //   317: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   320: goto            370
        //   323: astore          6
        //   325: iconst_0       
        //   326: istore          7
        //   328: iconst_0       
        //   329: istore          8
        //   331: iconst_0       
        //   332: istore          8
        //   334: iload           4
        //   336: istore          9
        //   338: iload           8
        //   340: iload           9
        //   342: if_icmpge       362
        //   345: iload           8
        //   347: istore          10
        //   349: iconst_0       
        //   350: istore          11
        //   352: aload_3        
        //   353: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //   356: iinc            8, 1
        //   359: goto            338
        //   362: aload           5
        //   364: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   367: aload           6
        //   369: athrow         
        //   370: aconst_null    
        //   371: areturn        
        //   372: aconst_null    
        //   373: checkcast       Lkotlin/jvm/functions/Function1;
        //   376: astore_1        /* ctor */
        //   377: aload_0         /* exception */
        //   378: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   381: invokevirtual   java/lang/Class.getConstructors:()[Ljava/lang/reflect/Constructor;
        //   384: dup            
        //   385: ldc             "exception.javaClass.constructors"
        //   387: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   390: astore_3        /* $this$sortedByDescending$iv */
        //   391: iconst_0       
        //   392: istore          $i$f$sortedByDescending
        //   394: aload_3         /* $this$sortedByDescending$iv */
        //   395: astore          5
        //   397: iconst_0       
        //   398: istore          6
        //   400: new             Lkotlinx/coroutines/internal/ExceptionsConstuctorKt$tryCopyException$$inlined$sortedByDescending$1;
        //   403: dup            
        //   404: invokespecial   kotlinx/coroutines/internal/ExceptionsConstuctorKt$tryCopyException$$inlined$sortedByDescending$1.<init>:()V
        //   407: checkcast       Ljava/util/Comparator;
        //   410: astore          7
        //   412: aload           5
        //   414: aload           7
        //   416: invokestatic    kotlin/collections/ArraysKt.sortedWith:([Ljava/lang/Object;Ljava/util/Comparator;)Ljava/util/List;
        //   419: astore_2        /* constructors */
        //   420: aload_2         /* constructors */
        //   421: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   426: astore          4
        //   428: aload           4
        //   430: invokeinterface java/util/Iterator.hasNext:()Z
        //   435: ifeq            470
        //   438: aload           4
        //   440: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   445: checkcast       Ljava/lang/reflect/Constructor;
        //   448: astore_3        /* constructor */
        //   449: aload_3         /* constructor */
        //   450: dup            
        //   451: ldc             "constructor"
        //   453: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   456: invokestatic    kotlinx/coroutines/internal/ExceptionsConstuctorKt.createConstructor:(Ljava/lang/reflect/Constructor;)Lkotlin/jvm/functions/Function1;
        //   459: astore_1        /* ctor */
        //   460: aload_1         /* ctor */
        //   461: ifnull          467
        //   464: goto            470
        //   467: goto            428
        //   470: getstatic       kotlinx/coroutines/internal/ExceptionsConstuctorKt.cacheLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //   473: astore_3       
        //   474: iconst_0       
        //   475: istore          4
        //   477: aload_3        
        //   478: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //   481: astore          5
        //   483: aload_3        
        //   484: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.getWriteHoldCount:()I
        //   487: ifne            497
        //   490: aload_3        
        //   491: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.getReadHoldCount:()I
        //   494: goto            498
        //   497: iconst_0       
        //   498: istore          6
        //   500: iconst_0       
        //   501: istore          7
        //   503: iconst_0       
        //   504: istore          8
        //   506: iconst_0       
        //   507: istore          8
        //   509: iload           6
        //   511: istore          9
        //   513: iload           8
        //   515: iload           9
        //   517: if_icmpge       538
        //   520: iload           8
        //   522: istore          10
        //   524: iconst_0       
        //   525: istore          11
        //   527: aload           5
        //   529: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   532: iinc            8, 1
        //   535: goto            513
        //   538: aload_3        
        //   539: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.writeLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;
        //   542: astore          7
        //   544: aload           7
        //   546: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.lock:()V
        //   549: nop            
        //   550: iconst_0       
        //   551: istore          $i$a$-write-ExceptionsConstuctorKt$tryCopyException$5
        //   553: getstatic       kotlinx/coroutines/internal/ExceptionsConstuctorKt.exceptionCtors:Ljava/util/WeakHashMap;
        //   556: checkcast       Ljava/util/Map;
        //   559: aload_0         /* exception */
        //   560: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   563: aload_1         /* ctor */
        //   564: dup            
        //   565: ifnull          571
        //   568: goto            578
        //   571: pop            
        //   572: getstatic       kotlinx/coroutines/internal/ExceptionsConstuctorKt$tryCopyException$5$1.INSTANCE:Lkotlinx/coroutines/internal/ExceptionsConstuctorKt$tryCopyException$5$1;
        //   575: checkcast       Lkotlin/jvm/functions/Function1;
        //   578: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   583: pop            
        //   584: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   587: astore          8
        //   589: iconst_0       
        //   590: istore          9
        //   592: iconst_0       
        //   593: istore          10
        //   595: iconst_0       
        //   596: istore          10
        //   598: iload           6
        //   600: istore          11
        //   602: iload           10
        //   604: iload           11
        //   606: if_icmpge       627
        //   609: iload           10
        //   611: istore          12
        //   613: iconst_0       
        //   614: istore          13
        //   616: aload           5
        //   618: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //   621: iinc            10, 1
        //   624: goto            602
        //   627: aload           7
        //   629: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   632: goto            683
        //   635: astore          8
        //   637: iconst_0       
        //   638: istore          9
        //   640: iconst_0       
        //   641: istore          10
        //   643: iconst_0       
        //   644: istore          10
        //   646: iload           6
        //   648: istore          11
        //   650: iload           10
        //   652: iload           11
        //   654: if_icmpge       675
        //   657: iload           10
        //   659: istore          12
        //   661: iconst_0       
        //   662: istore          13
        //   664: aload           5
        //   666: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //   669: iinc            10, 1
        //   672: goto            650
        //   675: aload           7
        //   677: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   680: aload           8
        //   682: athrow         
        //   683: aload_1         /* ctor */
        //   684: dup            
        //   685: ifnull          700
        //   688: aload_0         /* exception */
        //   689: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   694: checkcast       Ljava/lang/Throwable;
        //   697: goto            702
        //   700: pop            
        //   701: aconst_null    
        //   702: areturn        
        //    Signature:
        //  <E:Ljava/lang/Throwable;>(TE;)TE;
        //    StackMapTable: 00 24 FF 00 2B 00 02 07 00 31 01 00 01 07 00 31 FD 00 10 07 00 04 07 00 31 FF 00 0E 00 04 07 00 31 07 00 04 01 07 00 31 00 00 40 07 00 04 F8 00 03 FF 00 2A 00 04 07 00 31 07 00 56 01 07 00 5C 00 01 07 00 31 FF 00 08 00 05 07 00 31 07 00 56 01 07 00 5C 07 00 6D 00 01 07 00 6D 5A 07 00 6D 27 40 01 FF 00 0E 00 08 07 00 31 07 00 56 01 07 00 5C 01 01 01 01 00 00 17 FF 00 33 00 0B 07 00 31 07 00 56 01 07 00 5C 01 07 00 85 07 00 94 01 01 01 01 00 00 17 FF 00 07 00 08 07 00 31 07 00 56 01 07 00 5C 01 07 00 85 00 01 00 01 07 00 31 FF 00 0E 00 0A 07 00 31 07 00 56 01 07 00 5C 01 07 00 85 07 00 31 01 01 01 00 00 17 FF 00 07 00 0B 07 00 31 07 00 56 01 07 00 5C 01 07 00 85 07 00 94 01 01 01 01 00 00 FF 00 01 00 05 07 00 31 07 00 56 01 07 00 5C 07 00 6D 00 00 FF 00 37 00 08 07 00 31 07 00 6D 07 00 B2 07 00 04 07 00 B8 07 00 BA 01 07 00 AA 00 00 FF 00 26 00 08 07 00 31 07 00 6D 07 00 B2 07 00 C4 07 00 B8 07 00 BA 01 07 00 AA 00 00 FF 00 02 00 08 07 00 31 07 00 6D 07 00 B2 07 00 04 07 00 B8 07 00 BA 01 07 00 AA 00 00 FF 00 1A 00 08 07 00 31 07 00 6D 07 00 B2 07 00 56 01 07 00 5C 01 07 00 AA 00 00 40 01 FF 00 0E 00 0A 07 00 31 07 00 6D 07 00 B2 07 00 56 01 07 00 5C 01 01 01 01 00 00 18 FF 00 20 00 0D 07 00 31 07 00 6D 07 00 B2 07 00 56 01 07 00 5C 01 07 00 85 01 01 00 00 01 00 03 07 00 88 07 00 9A 07 00 6D FF 00 06 00 0D 07 00 31 07 00 6D 07 00 B2 07 00 56 01 07 00 5C 01 07 00 85 01 01 00 00 01 00 03 07 00 88 07 00 9A 07 00 6D FF 00 17 00 0D 07 00 31 07 00 6D 07 00 B2 07 00 56 01 07 00 5C 01 07 00 85 07 00 94 01 01 01 01 00 00 18 FF 00 07 00 0A 07 00 31 07 00 6D 07 00 B2 07 00 56 01 07 00 5C 01 07 00 85 00 01 00 01 07 00 31 FF 00 0E 00 0C 07 00 31 07 00 6D 07 00 B2 07 00 56 01 07 00 5C 01 07 00 85 07 00 31 01 01 01 00 00 18 FF 00 07 00 0D 07 00 31 07 00 6D 07 00 B2 07 00 56 01 07 00 5C 01 07 00 85 07 00 94 01 01 01 01 00 00 50 07 00 6D 41 07 00 31
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  15     40     43     60     Ljava/lang/Throwable;
        //  95     114    123    132    Any
        //  123    125    123    132    Any
        //  250    278    323    370    Any
        //  323    325    323    370    Any
        //  549    589    635    683    Any
        //  635    637    635    683    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.ArrayIndexOutOfBoundsException: -1
        //     at java.util.ArrayList.elementData(ArrayList.java:424)
        //     at java.util.ArrayList.remove(ArrayList.java:501)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:547)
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
    
    private static final Function1<Throwable, Throwable> createConstructor(final Constructor<?> constructor) {
        final Class[] p = constructor.getParameterTypes();
        return switch (p.length) {
            case 2 -> {
                if (Intrinsics.areEqual(p[0], String.class) && Intrinsics.areEqual(p[1], Throwable.class)) {
                    final int $i$f$safeCtor = 0;
                    yield new Function1<Throwable, Throwable>(constructor) {
                        @Nullable
                        @Override
                        public final Throwable invoke(@NotNull final Throwable e) {
                            Intrinsics.checkParameterIsNotNull(e, "e");
                            Object o;
                            try {
                                final Result.Companion companion = Result.Companion;
                                final int n = 0;
                                final Throwable e2 = e;
                                final int n2 = 0;
                                final Throwable instance = this.$constructor$inlined.newInstance(e2.getMessage(), e2);
                                if (instance == null) {
                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Throwable");
                                }
                                o = Result.constructor-impl(instance);
                            }
                            catch (final Throwable exception) {
                                final Result.Companion companion2 = Result.Companion;
                                o = Result.constructor-impl(ResultKt.createFailure(exception));
                            }
                            final Object $this = o;
                            return (Throwable)(Result.isFailure-impl($this) ? null : $this);
                        }
                    };
                }
                yield null;
            }
            case 1 -> {
                final Class clazz = p[0];
                if (Intrinsics.areEqual(clazz, Throwable.class)) {
                    final int $i$f$safeCtor2 = 0;
                    yield new Function1<Throwable, Throwable>(constructor) {
                        @Nullable
                        @Override
                        public final Throwable invoke(@NotNull final Throwable e) {
                            Intrinsics.checkParameterIsNotNull(e, "e");
                            Object o;
                            try {
                                final Result.Companion companion = Result.Companion;
                                final int n = 0;
                                final Throwable e2 = e;
                                final int n2 = 0;
                                final Throwable instance = this.$constructor$inlined.newInstance(e2);
                                if (instance == null) {
                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Throwable");
                                }
                                o = Result.constructor-impl(instance);
                            }
                            catch (final Throwable exception) {
                                final Result.Companion companion2 = Result.Companion;
                                o = Result.constructor-impl(ResultKt.createFailure(exception));
                            }
                            final Object $this = o;
                            return (Throwable)(Result.isFailure-impl($this) ? null : $this);
                        }
                    };
                }
                if (Intrinsics.areEqual(clazz, String.class)) {
                    final int $i$f$safeCtor2 = 0;
                    yield new Function1<Throwable, Throwable>(constructor) {
                        @Nullable
                        @Override
                        public final Throwable invoke(@NotNull final Throwable e) {
                            Intrinsics.checkParameterIsNotNull(e, "e");
                            Object o;
                            try {
                                final Result.Companion companion = Result.Companion;
                                final int n = 0;
                                final Throwable e2 = e;
                                final int n2 = 0;
                                final Throwable instance = this.$constructor$inlined.newInstance(e2.getMessage());
                                if (instance == null) {
                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Throwable");
                                }
                                final Throwable it = instance;
                                final int n3 = 0;
                                it.initCause(e2);
                                o = Result.constructor-impl(it);
                            }
                            catch (final Throwable exception) {
                                final Result.Companion companion2 = Result.Companion;
                                o = Result.constructor-impl(ResultKt.createFailure(exception));
                            }
                            final Object $this = o;
                            return (Throwable)(Result.isFailure-impl($this) ? null : $this);
                        }
                    };
                }
                yield null;
            }
            case 0 -> {
                final int $i$f$safeCtor = 0;
                yield new Function1<Throwable, Throwable>(constructor) {
                    @Nullable
                    @Override
                    public final Throwable invoke(@NotNull final Throwable e) {
                        Intrinsics.checkParameterIsNotNull(e, "e");
                        Object o;
                        try {
                            final Result.Companion companion = Result.Companion;
                            final int n = 0;
                            final Throwable e2 = e;
                            final int n2 = 0;
                            final Throwable instance = this.$constructor$inlined.newInstance(new Object[0]);
                            if (instance == null) {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Throwable");
                            }
                            final Throwable it = instance;
                            final int n3 = 0;
                            it.initCause(e2);
                            o = Result.constructor-impl(it);
                        }
                        catch (final Throwable exception) {
                            final Result.Companion companion2 = Result.Companion;
                            o = Result.constructor-impl(ResultKt.createFailure(exception));
                        }
                        final Object $this = o;
                        return (Throwable)(Result.isFailure-impl($this) ? null : $this);
                    }
                };
            }
            default -> null;
        };
    }
    
    private static final Function1<Throwable, Throwable> safeCtor(final Function1<? super Throwable, ? extends Throwable> block) {
        final int $i$f$safeCtor = 0;
        return (Function1<Throwable, Throwable>)new ExceptionsConstuctorKt$safeCtor.ExceptionsConstuctorKt$safeCtor$1((Function1)block);
    }
    
    private static final int fieldsCountOrDefault(@NotNull final Class<?> $this$fieldsCountOrDefault, final int defaultValue) {
        final KClass<Object> kotlinClass = JvmClassMappingKt.getKotlinClass($this$fieldsCountOrDefault);
        Object o;
        try {
            final Result.Companion companion = Result.Companion;
            final KClass $this$runCatching = kotlinClass;
            final int n = 0;
            o = Result.constructor-impl(fieldsCount$default($this$fieldsCountOrDefault, 0, 1, null));
        }
        catch (final Throwable exception) {
            final Result.Companion companion2 = Result.Companion;
            o = Result.constructor-impl(ResultKt.createFailure(exception));
        }
        final Object $this = o;
        final Integer value = defaultValue;
        return ((Number)(Result.isFailure-impl($this) ? value : $this)).intValue();
    }
    
    private static final int fieldsCount(@NotNull Class<?> $this$fieldsCount, int accumulator) {
        int totalFields;
        while (true) {
            final Field[] declaredFields = $this$fieldsCount.getDeclaredFields();
            Intrinsics.checkExpressionValueIsNotNull(declaredFields, "declaredFields");
            final Object[] $this$count$iv = declaredFields;
            final int $i$f$count = 0;
            int count$iv = 0;
            for (final Field it : $this$count$iv) {
                final Object element$iv = it;
                final int n = 0;
                final Field value = it;
                Intrinsics.checkExpressionValueIsNotNull(value, "it");
                if (!Modifier.isStatic(value.getModifiers())) {
                    ++count$iv;
                }
            }
            final int fieldsCount = count$iv;
            totalFields = accumulator + fieldsCount;
            final Class superclass = $this$fieldsCount.getSuperclass();
            if (superclass == null) {
                break;
            }
            final Class clazz;
            final Class superClass = clazz = superclass;
            accumulator = totalFields;
            $this$fieldsCount = clazz;
        }
        return totalFields;
    }
    
    static /* synthetic */ int fieldsCount$default(final Class $this$fieldsCount, int accumulator, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            accumulator = 0;
        }
        return fieldsCount($this$fieldsCount, accumulator);
    }
    
    static {
        throwableFields = fieldsCountOrDefault(Throwable.class, -1);
        cacheLock = new ReentrantReadWriteLock();
        exceptionCtors = new WeakHashMap<Class<? extends Throwable>, Function1<Throwable, Throwable>>();
    }
}
