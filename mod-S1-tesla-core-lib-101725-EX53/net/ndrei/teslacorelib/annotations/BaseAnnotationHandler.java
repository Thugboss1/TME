// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.annotations;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import kotlin.Unit;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import kotlin.jvm.functions.Function3;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002Br\b\u0004\u0012M\u0010\u0003\u001aI\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0004\u0012\u001a\u0010\r\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000e\"\u0006\u0012\u0002\b\u00030\u000f¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0016\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nR\u001f\u0010\r\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000e¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012RX\u0010\u0003\u001aI\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017" }, d2 = { "Lnet/ndrei/teslacorelib/annotations/BaseAnnotationHandler;", "T", "", "handler", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "thing", "Lnet/minecraftforge/fml/common/discovery/ASMDataTable;", "asm", "Lnet/minecraftforge/fml/common/ModContainer;", "container", "", "annotations", "", "Lkotlin/reflect/KClass;", "(Lkotlin/jvm/functions/Function3;[Lkotlin/reflect/KClass;)V", "getAnnotations", "()[Lkotlin/reflect/KClass;", "[Lkotlin/reflect/KClass;", "getHandler", "()Lkotlin/jvm/functions/Function3;", "process", "tesla-core-lib" })
public abstract class BaseAnnotationHandler<T>
{
    @NotNull
    private final Function3<T, ASMDataTable, ModContainer, Unit> handler;
    @NotNull
    private final KClass<?>[] annotations;
    
    public final void process(@NotNull final ASMDataTable asm, @Nullable final ModContainer container) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "asm"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: new             Ljava/util/LinkedHashSet;
        //     9: dup            
        //    10: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    13: checkcast       Ljava/util/Set;
        //    16: astore_3        /* all */
        //    17: aload_0         /* this */
        //    18: getfield        net/ndrei/teslacorelib/annotations/BaseAnnotationHandler.annotations:[Lkotlin/reflect/KClass;
        //    21: astore          $receiver$iv
        //    23: aload           $receiver$iv
        //    25: arraylength    
        //    26: istore          5
        //    28: iconst_0       
        //    29: istore          6
        //    31: iload           6
        //    33: iload           5
        //    35: if_icmpge       83
        //    38: aload           $receiver$iv
        //    40: iload           6
        //    42: aaload         
        //    43: astore          element$iv
        //    45: aload           element$iv
        //    47: astore          it
        //    49: aload_3         /* all */
        //    50: aload_1         /* asm */
        //    51: aload           it
        //    53: invokestatic    kotlin/jvm/JvmClassMappingKt.getJavaClass:(Lkotlin/reflect/KClass;)Ljava/lang/Class;
        //    56: invokevirtual   java/lang/Class.getCanonicalName:()Ljava/lang/String;
        //    59: invokevirtual   net/minecraftforge/fml/common/discovery/ASMDataTable.getAll:(Ljava/lang/String;)Ljava/util/Set;
        //    62: dup            
        //    63: ldc             "asm.getAll(it.java.canonicalName)"
        //    65: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    68: checkcast       Ljava/util/Collection;
        //    71: invokeinterface java/util/Set.addAll:(Ljava/util/Collection;)Z
        //    76: pop            
        //    77: iinc            6, 1
        //    80: goto            31
        //    83: nop            
        //    84: aload_2         /* container */
        //    85: dup            
        //    86: ifnull          101
        //    89: invokeinterface net/minecraftforge/fml/common/ModContainer.getOwnedPackages:()Ljava/util/List;
        //    94: dup            
        //    95: ifnull          101
        //    98: goto            105
        //   101: pop            
        //   102: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   105: astore          packages
        //   107: aload_3         /* all */
        //   108: checkcast       Ljava/lang/Iterable;
        //   111: astore          5
        //   113: nop            
        //   114: aload           $receiver$iv
        //   116: astore          6
        //   118: new             Ljava/util/ArrayList;
        //   121: dup            
        //   122: invokespecial   java/util/ArrayList.<init>:()V
        //   125: checkcast       Ljava/util/Collection;
        //   128: astore          destination$iv$iv
        //   130: aload           $receiver$iv$iv
        //   132: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   137: astore          8
        //   139: aload           8
        //   141: invokeinterface java/util/Iterator.hasNext:()Z
        //   146: ifeq            299
        //   149: aload           8
        //   151: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   156: astore          element$iv$iv
        //   158: aload           element$iv$iv
        //   160: checkcast       Lnet/minecraftforge/fml/common/discovery/ASMDataTable$ASMData;
        //   163: astore          it
        //   165: aload           packages
        //   167: invokeinterface java/util/List.isEmpty:()Z
        //   172: ifne            278
        //   175: aload           packages
        //   177: checkcast       Ljava/lang/Iterable;
        //   180: astore          $receiver$iv
        //   182: aload           $receiver$iv
        //   184: instanceof      Ljava/util/Collection;
        //   187: ifeq            207
        //   190: aload           $receiver$iv
        //   192: checkcast       Ljava/util/Collection;
        //   195: invokeinterface java/util/Collection.isEmpty:()Z
        //   200: ifeq            207
        //   203: iconst_0       
        //   204: goto            275
        //   207: aload           $receiver$iv
        //   209: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   214: astore          12
        //   216: aload           12
        //   218: invokeinterface java/util/Iterator.hasNext:()Z
        //   223: ifeq            274
        //   226: aload           12
        //   228: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   233: astore          element$iv
        //   235: aload           element$iv
        //   237: checkcast       Ljava/lang/String;
        //   240: astore          p
        //   242: aload           it
        //   244: invokevirtual   net/minecraftforge/fml/common/discovery/ASMDataTable$ASMData.getClassName:()Ljava/lang/String;
        //   247: dup            
        //   248: ldc             "it.className"
        //   250: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   253: aload           p
        //   255: dup            
        //   256: ldc             "p"
        //   258: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   261: iconst_0       
        //   262: iconst_2       
        //   263: aconst_null    
        //   264: invokestatic    kotlin/text/StringsKt.startsWith$default:(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
        //   267: ifeq            216
        //   270: iconst_1       
        //   271: goto            275
        //   274: iconst_0       
        //   275: ifeq            282
        //   278: iconst_1       
        //   279: goto            283
        //   282: iconst_0       
        //   283: ifeq            139
        //   286: aload           destination$iv$iv
        //   288: aload           element$iv$iv
        //   290: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   295: pop            
        //   296: goto            139
        //   299: aload           destination$iv$iv
        //   301: checkcast       Ljava/util/List;
        //   304: checkcast       Ljava/lang/Iterable;
        //   307: astore          5
        //   309: nop            
        //   310: aload           $receiver$iv
        //   312: astore          6
        //   314: new             Ljava/util/ArrayList;
        //   317: dup            
        //   318: invokespecial   java/util/ArrayList.<init>:()V
        //   321: checkcast       Ljava/util/Collection;
        //   324: astore          destination$iv$iv
        //   326: aload           $receiver$iv$iv
        //   328: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   333: astore          8
        //   335: aload           8
        //   337: invokeinterface java/util/Iterator.hasNext:()Z
        //   342: ifeq            611
        //   345: aload           8
        //   347: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   352: astore          element$iv$iv
        //   354: aload           element$iv$iv
        //   356: checkcast       Lnet/minecraftforge/fml/common/discovery/ASMDataTable$ASMData;
        //   359: astore          it
        //   361: aload_2         /* container */
        //   362: ifnull          594
        //   365: aload           it
        //   367: invokevirtual   net/minecraftforge/fml/common/discovery/ASMDataTable$ASMData.getAnnotationInfo:()Ljava/util/Map;
        //   370: ifnull          594
        //   373: aload           it
        //   375: invokevirtual   net/minecraftforge/fml/common/discovery/ASMDataTable$ASMData.getAnnotationInfo:()Ljava/util/Map;
        //   378: ldc             "configFlags"
        //   380: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //   385: ifeq            594
        //   388: aload           it
        //   390: invokevirtual   net/minecraftforge/fml/common/discovery/ASMDataTable$ASMData.getAnnotationInfo:()Ljava/util/Map;
        //   393: ldc             "configFlags"
        //   395: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   400: dup            
        //   401: instanceof      Ljava/util/ArrayList;
        //   404: ifne            409
        //   407: pop            
        //   408: aconst_null    
        //   409: checkcast       Ljava/util/ArrayList;
        //   412: dup            
        //   413: ifnull          419
        //   416: goto            424
        //   419: pop            
        //   420: iconst_1       
        //   421: goto            595
        //   424: astore          flags
        //   426: aload_2         /* container */
        //   427: invokeinterface net/minecraftforge/fml/common/ModContainer.getMod:()Ljava/lang/Object;
        //   432: dup            
        //   433: instanceof      Lnet/ndrei/teslacorelib/config/IModConfigFlagsProvider;
        //   436: ifne            441
        //   439: pop            
        //   440: aconst_null    
        //   441: checkcast       Lnet/ndrei/teslacorelib/config/IModConfigFlagsProvider;
        //   444: astore          config
        //   446: aload           flags
        //   448: checkcast       Ljava/lang/Iterable;
        //   451: astore          $receiver$iv
        //   453: aload           $receiver$iv
        //   455: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   460: astore          14
        //   462: aload           14
        //   464: invokeinterface java/util/Iterator.hasNext:()Z
        //   469: ifeq            593
        //   472: aload           14
        //   474: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   479: astore          element$iv
        //   481: aload           element$iv
        //   483: astore          it
        //   485: aload           it
        //   487: dup            
        //   488: instanceof      Ljava/lang/String;
        //   491: ifne            496
        //   494: pop            
        //   495: aconst_null    
        //   496: checkcast       Ljava/lang/String;
        //   499: astore          flag
        //   501: aload           flag
        //   503: ifnull          588
        //   506: aload           flag
        //   508: checkcast       Ljava/lang/CharSequence;
        //   511: invokestatic    kotlin/text/StringsKt.isBlank:(Ljava/lang/CharSequence;)Z
        //   514: ifne            588
        //   517: aload           flag
        //   519: ldc             "mod-exists:"
        //   521: iconst_0       
        //   522: iconst_2       
        //   523: aconst_null    
        //   524: invokestatic    kotlin/text/StringsKt.startsWith$default:(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
        //   527: ifeq            567
        //   530: aload           flag
        //   532: astore          18
        //   534: ldc             "mod-exists:"
        //   536: invokevirtual   java/lang/String.length:()I
        //   539: istore          19
        //   541: aload           18
        //   543: iload           19
        //   545: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   548: dup            
        //   549: ldc             "(this as java.lang.String).substring(startIndex)"
        //   551: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   554: invokestatic    net/minecraftforge/fml/common/Loader.isModLoaded:(Ljava/lang/String;)Z
        //   557: ifne            588
        //   560: iconst_0       
        //   561: goto            595
        //   564: nop            
        //   565: nop            
        //   566: athrow         
        //   567: aload           config
        //   569: ifnull          584
        //   572: aload           config
        //   574: aload           flag
        //   576: invokeinterface net/ndrei/teslacorelib/config/IModConfigFlagsProvider.getFlag:(Ljava/lang/String;)Z
        //   581: ifne            588
        //   584: iconst_0       
        //   585: goto            595
        //   588: nop            
        //   589: nop            
        //   590: goto            462
        //   593: nop            
        //   594: iconst_1       
        //   595: ifeq            335
        //   598: aload           destination$iv$iv
        //   600: aload           element$iv$iv
        //   602: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   607: pop            
        //   608: goto            335
        //   611: aload           destination$iv$iv
        //   613: checkcast       Ljava/util/List;
        //   616: checkcast       Ljava/lang/Iterable;
        //   619: astore          5
        //   621: nop            
        //   622: aload           $receiver$iv
        //   624: astore          6
        //   626: new             Lnet/ndrei/teslacorelib/annotations/BaseAnnotationHandler$process$$inlined$sortedBy$1;
        //   629: dup            
        //   630: invokespecial   net/ndrei/teslacorelib/annotations/BaseAnnotationHandler$process$$inlined$sortedBy$1.<init>:()V
        //   633: checkcast       Ljava/util/Comparator;
        //   636: astore          7
        //   638: aload           6
        //   640: aload           7
        //   642: invokestatic    kotlin/collections/CollectionsKt.sortedWith:(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;
        //   645: checkcast       Ljava/lang/Iterable;
        //   648: astore          5
        //   650: nop            
        //   651: aload           $receiver$iv
        //   653: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   658: astore          6
        //   660: aload           6
        //   662: invokeinterface java/util/Iterator.hasNext:()Z
        //   667: ifeq            888
        //   670: aload           6
        //   672: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   677: astore          element$iv
        //   679: aload           element$iv
        //   681: checkcast       Lnet/minecraftforge/fml/common/discovery/ASMDataTable$ASMData;
        //   684: astore          it
        //   686: nop            
        //   687: aload           it
        //   689: invokevirtual   net/minecraftforge/fml/common/discovery/ASMDataTable$ASMData.getClassName:()Ljava/lang/String;
        //   692: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //   695: astore          9
        //   697: goto            744
        //   700: astore          e
        //   702: getstatic       net/ndrei/teslacorelib/TeslaCoreLib.INSTANCE:Lnet/ndrei/teslacorelib/TeslaCoreLib;
        //   705: invokevirtual   net/ndrei/teslacorelib/TeslaCoreLib.getLogger:()Lorg/apache/logging/log4j/Logger;
        //   708: new             Ljava/lang/StringBuilder;
        //   711: dup            
        //   712: invokespecial   java/lang/StringBuilder.<init>:()V
        //   715: ldc             "Annotated class '"
        //   717: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   720: aload           it
        //   722: invokevirtual   net/minecraftforge/fml/common/discovery/ASMDataTable$ASMData.getClassName:()Ljava/lang/String;
        //   725: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   728: ldc             "' not found!"
        //   730: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   733: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   736: invokeinterface org/apache/logging/log4j/Logger.warn:(Ljava/lang/String;)V
        //   741: aconst_null    
        //   742: astore          9
        //   744: aload           9
        //   746: astore          c
        //   748: aload           c
        //   750: ifnull          883
        //   753: nop            
        //   754: aload           c
        //   756: invokestatic    kotlin/jvm/JvmClassMappingKt.getKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   759: invokeinterface kotlin/reflect/KClass.getObjectInstance:()Ljava/lang/Object;
        //   764: ifnull          780
        //   767: aload           c
        //   769: invokestatic    kotlin/jvm/JvmClassMappingKt.getKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   772: invokeinterface kotlin/reflect/KClass.getObjectInstance:()Ljava/lang/Object;
        //   777: goto            805
        //   780: aload           c
        //   782: iconst_0       
        //   783: anewarray       Ljava/lang/Class;
        //   786: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   789: dup            
        //   790: ifnull          803
        //   793: iconst_0       
        //   794: anewarray       Ljava/lang/Object;
        //   797: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   800: goto            805
        //   803: pop            
        //   804: aconst_null    
        //   805: astore          10
        //   807: goto            860
        //   810: astore          e
        //   812: getstatic       net/ndrei/teslacorelib/TeslaCoreLib.INSTANCE:Lnet/ndrei/teslacorelib/TeslaCoreLib;
        //   815: invokevirtual   net/ndrei/teslacorelib/TeslaCoreLib.getLogger:()Lorg/apache/logging/log4j/Logger;
        //   818: new             Ljava/lang/StringBuilder;
        //   821: dup            
        //   822: invokespecial   java/lang/StringBuilder.<init>:()V
        //   825: ldc             "Annotated class '"
        //   827: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   830: aload           it
        //   832: invokevirtual   net/minecraftforge/fml/common/discovery/ASMDataTable$ASMData.getClassName:()Ljava/lang/String;
        //   835: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   838: ldc_w           "' could not be casted to desired type!"
        //   841: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   844: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   847: aload           e
        //   849: checkcast       Ljava/lang/Throwable;
        //   852: invokeinterface org/apache/logging/log4j/Logger.error:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   857: aconst_null    
        //   858: astore          10
        //   860: aload           10
        //   862: astore          instance
        //   864: aload           instance
        //   866: ifnull          883
        //   869: aload_0         /* this */
        //   870: getfield        net/ndrei/teslacorelib/annotations/BaseAnnotationHandler.handler:Lkotlin/jvm/functions/Function3;
        //   873: aload           instance
        //   875: aload_1         /* asm */
        //   876: aload_2         /* container */
        //   877: invokeinterface kotlin/jvm/functions/Function3.invoke:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   882: pop            
        //   883: nop            
        //   884: nop            
        //   885: goto            660
        //   888: nop            
        //   889: return         
        //    StackMapTable: 00 26 FF 00 1F 00 07 07 00 02 07 00 44 07 00 46 07 00 40 07 00 47 01 01 00 00 33 51 07 00 05 43 07 00 6D FF 00 21 00 09 07 00 02 07 00 44 07 00 46 07 00 40 07 00 6D 07 00 6F 07 00 6F 07 00 5E 07 00 78 00 00 FE 00 43 07 00 05 07 00 82 07 00 6F FC 00 08 07 00 78 39 FF 00 00 00 0C 07 00 02 07 00 44 07 00 46 07 00 40 07 00 6D 07 00 6F 07 00 6F 07 00 5E 07 00 78 07 00 05 07 00 82 07 00 6F 00 01 01 FA 00 02 FC 00 03 07 00 6F FF 00 00 00 0B 07 00 02 07 00 44 07 00 46 07 00 40 07 00 6D 07 00 6F 07 00 6F 07 00 5E 07 00 78 07 00 05 07 00 82 00 01 01 F9 00 0F 23 FF 00 49 00 0B 07 00 02 07 00 44 07 00 46 07 00 40 07 00 6D 07 00 6F 07 00 6F 07 00 5E 07 00 78 07 00 05 07 00 82 00 01 07 00 05 49 07 00 71 44 07 00 71 FF 00 10 00 0C 07 00 02 07 00 44 07 00 46 07 00 40 07 00 6D 07 00 6F 07 00 6F 07 00 5E 07 00 78 07 00 05 07 00 82 07 00 71 00 01 07 00 05 FE 00 14 07 00 AD 07 00 6F 07 00 78 FF 00 21 00 11 07 00 02 07 00 44 07 00 46 07 00 40 07 00 6D 07 00 6F 07 00 6F 07 00 5E 07 00 78 07 00 05 07 00 82 07 00 71 07 00 AD 07 00 6F 07 00 78 07 00 05 07 00 05 00 01 07 00 05 FF 00 43 00 00 00 01 07 00 C7 FF 00 02 00 12 07 00 02 07 00 44 07 00 46 07 00 40 07 00 6D 07 00 6F 07 00 6F 07 00 5E 07 00 78 07 00 05 07 00 82 07 00 71 07 00 AD 07 00 6F 07 00 78 07 00 05 07 00 05 07 00 88 00 00 10 03 F8 00 04 FF 00 00 00 0B 07 00 02 07 00 44 07 00 46 07 00 40 07 00 6D 07 00 6F 07 00 6F 07 00 5E 07 00 78 07 00 05 07 00 82 00 00 40 01 F9 00 0F FF 00 30 00 09 07 00 02 07 00 44 07 00 46 07 00 40 07 00 6D 07 00 6F 07 00 78 07 00 05 07 00 05 00 00 FF 00 27 00 09 07 00 02 07 00 44 07 00 46 07 00 40 07 00 6D 07 00 6F 07 00 78 07 00 05 07 00 82 00 01 07 00 2F FC 00 2B 07 00 4F FD 00 23 00 07 00 4F 56 07 01 04 41 07 00 05 44 07 00 31 FF 00 31 00 0C 07 00 02 07 00 44 07 00 46 07 00 40 07 00 6D 07 00 6F 07 00 78 07 00 05 07 00 82 07 00 4F 07 00 05 07 00 4F 00 00 FF 00 16 00 0C 07 00 02 07 00 44 07 00 46 07 00 40 07 00 6D 07 00 6F 07 00 78 07 00 05 07 00 82 07 00 05 00 07 00 4F 00 00 FF 00 04 00 09 07 00 02 07 00 44 07 00 46 07 00 40 07 00 6D 07 00 6F 07 00 78 07 00 05 07 00 05 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  686    697    700    744    Ljava/lang/ClassNotFoundException;
        //  753    807    810    860    Ljava/lang/ClassCastException;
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
    public final Function3<T, ASMDataTable, ModContainer, Unit> getHandler() {
        return this.handler;
    }
    
    @NotNull
    public final KClass<?>[] getAnnotations() {
        return this.annotations;
    }
    
    protected BaseAnnotationHandler(@NotNull final Function3<? super T, ? super ASMDataTable, ? super ModContainer, Unit> handler, @NotNull final KClass<?>... annotations) {
        Intrinsics.checkParameterIsNotNull((Object)handler, "handler");
        Intrinsics.checkParameterIsNotNull((Object)annotations, "annotations");
        this.handler = (Function3<T, ASMDataTable, ModContainer, Unit>)handler;
        this.annotations = annotations;
    }
}
