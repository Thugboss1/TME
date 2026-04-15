// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.Map;

public final class ClassMapperLite
{
    private static final Map<String, String> map;
    public static final ClassMapperLite INSTANCE;
    
    @JvmStatic
    @NotNull
    public static final String mapClass(@NotNull final String classId) {
        Intrinsics.checkParameterIsNotNull(classId, "classId");
        String string;
        if ((string = ClassMapperLite.map.get(classId)) == null) {
            string = 'L' + StringsKt__StringsJVMKt.replace$default(classId, '.', '$', false, 4, null) + ';';
        }
        return string;
    }
    
    private ClassMapperLite() {
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite.<init>:()V
        //     7: astore_0       
        //     8: aload_0        
        //     9: putstatic       kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite.INSTANCE:Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite;
        //    12: iconst_0       
        //    13: istore_1       
        //    14: new             Ljava/util/LinkedHashMap;
        //    17: dup            
        //    18: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    21: checkcast       Ljava/util/Map;
        //    24: astore_1       
        //    25: iconst_0       
        //    26: istore_2       
        //    27: iconst_0       
        //    28: istore_3       
        //    29: aload_1        
        //    30: astore          $this$apply
        //    32: iconst_0       
        //    33: istore          $i$a$-apply-ClassMapperLite$map$1
        //    35: bipush          16
        //    37: anewarray       Ljava/lang/String;
        //    40: dup            
        //    41: iconst_0       
        //    42: ldc             "Boolean"
        //    44: aastore        
        //    45: dup            
        //    46: iconst_1       
        //    47: ldc             "Z"
        //    49: aastore        
        //    50: dup            
        //    51: iconst_2       
        //    52: ldc             "Char"
        //    54: aastore        
        //    55: dup            
        //    56: iconst_3       
        //    57: ldc             "C"
        //    59: aastore        
        //    60: dup            
        //    61: iconst_4       
        //    62: ldc             "Byte"
        //    64: aastore        
        //    65: dup            
        //    66: iconst_5       
        //    67: ldc             "B"
        //    69: aastore        
        //    70: dup            
        //    71: bipush          6
        //    73: ldc             "Short"
        //    75: aastore        
        //    76: dup            
        //    77: bipush          7
        //    79: ldc             "S"
        //    81: aastore        
        //    82: dup            
        //    83: bipush          8
        //    85: ldc             "Int"
        //    87: aastore        
        //    88: dup            
        //    89: bipush          9
        //    91: ldc             "I"
        //    93: aastore        
        //    94: dup            
        //    95: bipush          10
        //    97: ldc             "Float"
        //    99: aastore        
        //   100: dup            
        //   101: bipush          11
        //   103: ldc             "F"
        //   105: aastore        
        //   106: dup            
        //   107: bipush          12
        //   109: ldc             "Long"
        //   111: aastore        
        //   112: dup            
        //   113: bipush          13
        //   115: ldc             "J"
        //   117: aastore        
        //   118: dup            
        //   119: bipush          14
        //   121: ldc             "Double"
        //   123: aastore        
        //   124: dup            
        //   125: bipush          15
        //   127: ldc             "D"
        //   129: aastore        
        //   130: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   133: astore          primitives
        //   135: aload           primitives
        //   137: checkcast       Ljava/util/Collection;
        //   140: invokestatic    kotlin/collections/CollectionsKt.getIndices:(Ljava/util/Collection;)Lkotlin/ranges/IntRange;
        //   143: checkcast       Lkotlin/ranges/IntProgression;
        //   146: iconst_2       
        //   147: invokestatic    kotlin/ranges/RangesKt.step:(Lkotlin/ranges/IntProgression;I)Lkotlin/ranges/IntProgression;
        //   150: dup            
        //   151: dup            
        //   152: invokevirtual   kotlin/ranges/IntProgression.getFirst:()I
        //   155: istore          7
        //   157: invokevirtual   kotlin/ranges/IntProgression.getLast:()I
        //   160: istore          8
        //   162: invokevirtual   kotlin/ranges/IntProgression.getStep:()I
        //   165: istore          9
        //   167: iload           7
        //   169: iload           8
        //   171: iload           9
        //   173: iflt            182
        //   176: if_icmpgt       326
        //   179: goto            185
        //   182: if_icmplt       326
        //   185: aload           $this$apply
        //   187: new             Ljava/lang/StringBuilder;
        //   190: dup            
        //   191: invokespecial   java/lang/StringBuilder.<init>:()V
        //   194: ldc             "kotlin/"
        //   196: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   199: aload           primitives
        //   201: iload           i
        //   203: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   208: checkcast       Ljava/lang/String;
        //   211: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   214: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   217: aload           primitives
        //   219: iload           i
        //   221: iconst_1       
        //   222: iadd           
        //   223: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   228: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   233: pop            
        //   234: aload           $this$apply
        //   236: new             Ljava/lang/StringBuilder;
        //   239: dup            
        //   240: invokespecial   java/lang/StringBuilder.<init>:()V
        //   243: ldc             "kotlin/"
        //   245: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   248: aload           primitives
        //   250: iload           i
        //   252: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   257: checkcast       Ljava/lang/String;
        //   260: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   263: ldc             "Array"
        //   265: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   268: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   271: new             Ljava/lang/StringBuilder;
        //   274: dup            
        //   275: invokespecial   java/lang/StringBuilder.<init>:()V
        //   278: bipush          91
        //   280: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   283: aload           primitives
        //   285: iload           i
        //   287: iconst_1       
        //   288: iadd           
        //   289: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   294: checkcast       Ljava/lang/String;
        //   297: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   300: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   303: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   308: pop            
        //   309: iload           i
        //   311: iload           8
        //   313: if_icmpeq       326
        //   316: iload           i
        //   318: iload           9
        //   320: iadd           
        //   321: istore          i
        //   323: goto            185
        //   326: aload           $this$apply
        //   328: ldc             "kotlin/Unit"
        //   330: ldc             "V"
        //   332: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   337: pop            
        //   338: new             Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite$map$1$1;
        //   341: dup            
        //   342: aload           $this$apply
        //   344: invokespecial   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite$map$1$1.<init>:(Ljava/util/Map;)V
        //   347: astore          $fun$add$1
        //   349: aload           $fun$add$1
        //   351: ldc             "Any"
        //   353: ldc             "java/lang/Object"
        //   355: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite$map$1$1.invoke:(Ljava/lang/String;Ljava/lang/String;)V
        //   358: aload           $fun$add$1
        //   360: ldc             "Nothing"
        //   362: ldc             "java/lang/Void"
        //   364: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite$map$1$1.invoke:(Ljava/lang/String;Ljava/lang/String;)V
        //   367: aload           $fun$add$1
        //   369: ldc             "Annotation"
        //   371: ldc             "java/lang/annotation/Annotation"
        //   373: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite$map$1$1.invoke:(Ljava/lang/String;Ljava/lang/String;)V
        //   376: bipush          7
        //   378: anewarray       Ljava/lang/String;
        //   381: dup            
        //   382: iconst_0       
        //   383: ldc             "String"
        //   385: aastore        
        //   386: dup            
        //   387: iconst_1       
        //   388: ldc             "CharSequence"
        //   390: aastore        
        //   391: dup            
        //   392: iconst_2       
        //   393: ldc             "Throwable"
        //   395: aastore        
        //   396: dup            
        //   397: iconst_3       
        //   398: ldc             "Cloneable"
        //   400: aastore        
        //   401: dup            
        //   402: iconst_4       
        //   403: ldc             "Number"
        //   405: aastore        
        //   406: dup            
        //   407: iconst_5       
        //   408: ldc             "Comparable"
        //   410: aastore        
        //   411: dup            
        //   412: bipush          6
        //   414: ldc             "Enum"
        //   416: aastore        
        //   417: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   420: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   425: astore          9
        //   427: aload           9
        //   429: invokeinterface java/util/Iterator.hasNext:()Z
        //   434: ifeq            479
        //   437: aload           9
        //   439: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   444: checkcast       Ljava/lang/String;
        //   447: astore          klass
        //   449: aload           $fun$add$1
        //   451: aload           klass
        //   453: new             Ljava/lang/StringBuilder;
        //   456: dup            
        //   457: invokespecial   java/lang/StringBuilder.<init>:()V
        //   460: ldc             "java/lang/"
        //   462: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   465: aload           klass
        //   467: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   470: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   473: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite$map$1$1.invoke:(Ljava/lang/String;Ljava/lang/String;)V
        //   476: goto            427
        //   479: bipush          6
        //   481: anewarray       Ljava/lang/String;
        //   484: dup            
        //   485: iconst_0       
        //   486: ldc             "Iterator"
        //   488: aastore        
        //   489: dup            
        //   490: iconst_1       
        //   491: ldc             "Collection"
        //   493: aastore        
        //   494: dup            
        //   495: iconst_2       
        //   496: ldc             "List"
        //   498: aastore        
        //   499: dup            
        //   500: iconst_3       
        //   501: ldc             "Set"
        //   503: aastore        
        //   504: dup            
        //   505: iconst_4       
        //   506: ldc             "Map"
        //   508: aastore        
        //   509: dup            
        //   510: iconst_5       
        //   511: ldc             "ListIterator"
        //   513: aastore        
        //   514: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   517: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   522: astore          9
        //   524: aload           9
        //   526: invokeinterface java/util/Iterator.hasNext:()Z
        //   531: ifeq            639
        //   534: aload           9
        //   536: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   541: checkcast       Ljava/lang/String;
        //   544: astore          klass
        //   546: aload           $fun$add$1
        //   548: new             Ljava/lang/StringBuilder;
        //   551: dup            
        //   552: invokespecial   java/lang/StringBuilder.<init>:()V
        //   555: ldc             "collections/"
        //   557: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   560: aload           klass
        //   562: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   565: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   568: new             Ljava/lang/StringBuilder;
        //   571: dup            
        //   572: invokespecial   java/lang/StringBuilder.<init>:()V
        //   575: ldc             "java/util/"
        //   577: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   580: aload           klass
        //   582: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   585: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   588: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite$map$1$1.invoke:(Ljava/lang/String;Ljava/lang/String;)V
        //   591: aload           $fun$add$1
        //   593: new             Ljava/lang/StringBuilder;
        //   596: dup            
        //   597: invokespecial   java/lang/StringBuilder.<init>:()V
        //   600: ldc             "collections/Mutable"
        //   602: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   605: aload           klass
        //   607: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   610: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   613: new             Ljava/lang/StringBuilder;
        //   616: dup            
        //   617: invokespecial   java/lang/StringBuilder.<init>:()V
        //   620: ldc             "java/util/"
        //   622: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   625: aload           klass
        //   627: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   630: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   633: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite$map$1$1.invoke:(Ljava/lang/String;Ljava/lang/String;)V
        //   636: goto            524
        //   639: aload           $fun$add$1
        //   641: ldc             "collections/Iterable"
        //   643: ldc             "java/lang/Iterable"
        //   645: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite$map$1$1.invoke:(Ljava/lang/String;Ljava/lang/String;)V
        //   648: aload           $fun$add$1
        //   650: ldc             "collections/MutableIterable"
        //   652: ldc             "java/lang/Iterable"
        //   654: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite$map$1$1.invoke:(Ljava/lang/String;Ljava/lang/String;)V
        //   657: aload           $fun$add$1
        //   659: ldc             "collections/Map.Entry"
        //   661: ldc             "java/util/Map$Entry"
        //   663: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite$map$1$1.invoke:(Ljava/lang/String;Ljava/lang/String;)V
        //   666: aload           $fun$add$1
        //   668: ldc             "collections/MutableMap.MutableEntry"
        //   670: ldc             "java/util/Map$Entry"
        //   672: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite$map$1$1.invoke:(Ljava/lang/String;Ljava/lang/String;)V
        //   675: iconst_0       
        //   676: istore          8
        //   678: bipush          22
        //   680: istore          9
        //   682: iload           8
        //   684: iload           9
        //   686: if_icmpgt       767
        //   689: aload           $fun$add$1
        //   691: new             Ljava/lang/StringBuilder;
        //   694: dup            
        //   695: invokespecial   java/lang/StringBuilder.<init>:()V
        //   698: ldc             "Function"
        //   700: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   703: iload           i
        //   705: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   708: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   711: new             Ljava/lang/StringBuilder;
        //   714: dup            
        //   715: invokespecial   java/lang/StringBuilder.<init>:()V
        //   718: ldc             "kotlin/jvm/functions/Function"
        //   720: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   723: iload           i
        //   725: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   728: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   731: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite$map$1$1.invoke:(Ljava/lang/String;Ljava/lang/String;)V
        //   734: aload           $fun$add$1
        //   736: new             Ljava/lang/StringBuilder;
        //   739: dup            
        //   740: invokespecial   java/lang/StringBuilder.<init>:()V
        //   743: ldc             "reflect/KFunction"
        //   745: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   748: iload           i
        //   750: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   753: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   756: ldc             "kotlin/reflect/KFunction"
        //   758: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite$map$1$1.invoke:(Ljava/lang/String;Ljava/lang/String;)V
        //   761: iinc            i, 1
        //   764: goto            682
        //   767: bipush          9
        //   769: anewarray       Ljava/lang/String;
        //   772: dup            
        //   773: iconst_0       
        //   774: ldc             "Char"
        //   776: aastore        
        //   777: dup            
        //   778: iconst_1       
        //   779: ldc             "Byte"
        //   781: aastore        
        //   782: dup            
        //   783: iconst_2       
        //   784: ldc             "Short"
        //   786: aastore        
        //   787: dup            
        //   788: iconst_3       
        //   789: ldc             "Int"
        //   791: aastore        
        //   792: dup            
        //   793: iconst_4       
        //   794: ldc             "Float"
        //   796: aastore        
        //   797: dup            
        //   798: iconst_5       
        //   799: ldc             "Long"
        //   801: aastore        
        //   802: dup            
        //   803: bipush          6
        //   805: ldc             "Double"
        //   807: aastore        
        //   808: dup            
        //   809: bipush          7
        //   811: ldc             "String"
        //   813: aastore        
        //   814: dup            
        //   815: bipush          8
        //   817: ldc             "Enum"
        //   819: aastore        
        //   820: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   823: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   828: astore          9
        //   830: aload           9
        //   832: invokeinterface java/util/Iterator.hasNext:()Z
        //   837: ifeq            905
        //   840: aload           9
        //   842: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   847: checkcast       Ljava/lang/String;
        //   850: astore          klass
        //   852: aload           $fun$add$1
        //   854: new             Ljava/lang/StringBuilder;
        //   857: dup            
        //   858: invokespecial   java/lang/StringBuilder.<init>:()V
        //   861: aload           klass
        //   863: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   866: ldc             ".Companion"
        //   868: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   871: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   874: new             Ljava/lang/StringBuilder;
        //   877: dup            
        //   878: invokespecial   java/lang/StringBuilder.<init>:()V
        //   881: ldc             "kotlin/jvm/internal/"
        //   883: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   886: aload           klass
        //   888: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   891: ldc             "CompanionObject"
        //   893: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   896: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   899: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite$map$1$1.invoke:(Ljava/lang/String;Ljava/lang/String;)V
        //   902: goto            830
        //   905: nop            
        //   906: nop            
        //   907: aload_1        
        //   908: putstatic       kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ClassMapperLite.map:Ljava/util/Map;
        //   911: return         
        //    StackMapTable: 00 0B FF 00 B6 00 0A 00 07 00 1A 00 00 07 00 1A 00 07 00 81 01 01 01 00 02 01 01 02 FF 00 8C 00 05 00 07 00 1A 00 00 07 00 1A 00 00 FF 00 64 00 0A 00 07 00 1A 00 00 00 00 00 07 00 92 00 07 00 B8 00 00 F9 00 33 FD 00 2C 00 07 00 B8 F9 00 72 FD 00 2A 01 01 F9 00 54 FD 00 3E 00 07 00 B8 FF 00 4A 00 02 00 07 00 1A 00 00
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
}
