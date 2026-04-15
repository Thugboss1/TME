// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.Iterator;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;

public final class JvmNameResolver implements NameResolver
{
    private final Set<Integer> localNameIndices;
    @NotNull
    private final List<JvmProtoBuf.StringTableTypes.Record> records;
    @NotNull
    private final JvmProtoBuf.StringTableTypes types;
    @NotNull
    private final String[] strings;
    @NotNull
    private static final List<String> PREDEFINED_STRINGS;
    private static final Map<String, Integer> PREDEFINED_STRINGS_MAP;
    public static final Companion Companion;
    
    @NotNull
    @Override
    public String getString(final int index) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver.records:Ljava/util/List;
        //     4: iload_1         /* index */
        //     5: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //    10: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record;
        //    13: astore_2        /* record */
        //    14: nop            
        //    15: aload_2         /* record */
        //    16: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.hasString:()Z
        //    19: ifeq            29
        //    22: aload_2         /* record */
        //    23: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.getString:()Ljava/lang/String;
        //    26: goto            92
        //    29: aload_2         /* record */
        //    30: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.hasPredefinedIndex:()Z
        //    33: ifeq            86
        //    36: getstatic       kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver.PREDEFINED_STRINGS:Ljava/util/List;
        //    39: checkcast       Ljava/util/Collection;
        //    42: invokeinterface java/util/Collection.size:()I
        //    47: iconst_0       
        //    48: aload_2         /* record */
        //    49: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.getPredefinedIndex:()I
        //    52: istore          4
        //    54: iload           4
        //    56: if_icmple       63
        //    59: pop            
        //    60: goto            86
        //    63: iload           4
        //    65: if_icmple       86
        //    68: getstatic       kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver.PREDEFINED_STRINGS:Ljava/util/List;
        //    71: aload_2         /* record */
        //    72: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.getPredefinedIndex:()I
        //    75: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //    80: checkcast       Ljava/lang/String;
        //    83: goto            92
        //    86: aload_0         /* this */
        //    87: getfield        kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver.strings:[Ljava/lang/String;
        //    90: iload_1         /* index */
        //    91: aaload         
        //    92: astore_3        /* string */
        //    93: aload_2         /* record */
        //    94: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.getSubstringIndexCount:()I
        //    97: iconst_2       
        //    98: if_icmplt       258
        //   101: aload_2         /* record */
        //   102: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.getSubstringIndexList:()Ljava/util/List;
        //   105: astore          6
        //   107: aload           6
        //   109: astore          7
        //   111: iconst_0       
        //   112: istore          8
        //   114: aload           7
        //   116: iconst_0       
        //   117: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   122: checkcast       Ljava/lang/Integer;
        //   125: astore          4
        //   127: aload           6
        //   129: astore          7
        //   131: iconst_0       
        //   132: istore          8
        //   134: aload           7
        //   136: iconst_1       
        //   137: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   142: checkcast       Ljava/lang/Integer;
        //   145: astore          end
        //   147: iconst_0       
        //   148: aload           begin
        //   150: dup            
        //   151: ldc             "begin"
        //   153: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   156: invokevirtual   java/lang/Integer.intValue:()I
        //   159: invokestatic    kotlin/jvm/internal/Intrinsics.compare:(II)I
        //   162: ifgt            258
        //   165: aload           begin
        //   167: invokevirtual   java/lang/Integer.intValue:()I
        //   170: aload           end
        //   172: dup            
        //   173: ldc             "end"
        //   175: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   178: invokevirtual   java/lang/Integer.intValue:()I
        //   181: invokestatic    kotlin/jvm/internal/Intrinsics.compare:(II)I
        //   184: ifgt            258
        //   187: aload           end
        //   189: invokevirtual   java/lang/Integer.intValue:()I
        //   192: aload_3         /* string */
        //   193: invokevirtual   java/lang/String.length:()I
        //   196: invokestatic    kotlin/jvm/internal/Intrinsics.compare:(II)I
        //   199: ifgt            258
        //   202: aload_3         /* string */
        //   203: dup            
        //   204: ldc             "string"
        //   206: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   209: astore          6
        //   211: aload           begin
        //   213: invokevirtual   java/lang/Integer.intValue:()I
        //   216: istore          7
        //   218: aload           end
        //   220: invokevirtual   java/lang/Integer.intValue:()I
        //   223: istore          8
        //   225: iconst_0       
        //   226: istore          9
        //   228: aload           6
        //   230: dup            
        //   231: ifnonnull       244
        //   234: new             Lkotlin/TypeCastException;
        //   237: dup            
        //   238: ldc             "null cannot be cast to non-null type java.lang.String"
        //   240: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   243: athrow         
        //   244: iload           7
        //   246: iload           8
        //   248: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   251: dup            
        //   252: ldc             "(this as java.lang.Strin\u2026ing(startIndex, endIndex)"
        //   254: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   257: astore_3        /* string */
        //   258: aload_2         /* record */
        //   259: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.getReplaceCharCount:()I
        //   262: iconst_2       
        //   263: if_icmplt       338
        //   266: aload_2         /* record */
        //   267: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.getReplaceCharList:()Ljava/util/List;
        //   270: astore          6
        //   272: aload           6
        //   274: astore          7
        //   276: iconst_0       
        //   277: istore          8
        //   279: aload           7
        //   281: iconst_0       
        //   282: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   287: checkcast       Ljava/lang/Integer;
        //   290: astore          4
        //   292: aload           6
        //   294: astore          7
        //   296: iconst_0       
        //   297: istore          8
        //   299: aload           7
        //   301: iconst_1       
        //   302: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   307: checkcast       Ljava/lang/Integer;
        //   310: astore          to
        //   312: aload_3         /* string */
        //   313: dup            
        //   314: ldc             "string"
        //   316: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   319: aload           from
        //   321: invokevirtual   java/lang/Integer.intValue:()I
        //   324: i2c            
        //   325: aload           to
        //   327: invokevirtual   java/lang/Integer.intValue:()I
        //   330: i2c            
        //   331: iconst_0       
        //   332: iconst_4       
        //   333: aconst_null    
        //   334: invokestatic    kotlin/text/StringsKt.replace$default:(Ljava/lang/String;CCZILjava/lang/Object;)Ljava/lang/String;
        //   337: astore_3        /* string */
        //   338: aload_2         /* record */
        //   339: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.getOperation:()Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record$Operation;
        //   342: dup            
        //   343: ifnull          349
        //   346: goto            353
        //   349: pop            
        //   350: getstatic       kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record$Operation.NONE:Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record$Operation;
        //   353: getstatic       kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver$WhenMappings.$EnumSwitchMapping$0:[I
        //   356: swap           
        //   357: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record$Operation.ordinal:()I
        //   360: iaload         
        //   361: tableswitch {
        //                2: 388
        //                3: 391
        //                4: 412
        //          default: 491
        //        }
        //   388: goto            491
        //   391: aload_3         /* string */
        //   392: dup            
        //   393: ldc             "string"
        //   395: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   398: bipush          36
        //   400: bipush          46
        //   402: iconst_0       
        //   403: iconst_4       
        //   404: aconst_null    
        //   405: invokestatic    kotlin/text/StringsKt.replace$default:(Ljava/lang/String;CCZILjava/lang/Object;)Ljava/lang/String;
        //   408: astore_3        /* string */
        //   409: goto            491
        //   412: aload_3         /* string */
        //   413: invokevirtual   java/lang/String.length:()I
        //   416: iconst_2       
        //   417: if_icmplt       473
        //   420: aload_3         /* string */
        //   421: dup            
        //   422: ldc             "string"
        //   424: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   427: astore          4
        //   429: iconst_1       
        //   430: istore          5
        //   432: aload_3         /* string */
        //   433: invokevirtual   java/lang/String.length:()I
        //   436: iconst_1       
        //   437: isub           
        //   438: istore          6
        //   440: iconst_0       
        //   441: istore          7
        //   443: aload           4
        //   445: dup            
        //   446: ifnonnull       459
        //   449: new             Lkotlin/TypeCastException;
        //   452: dup            
        //   453: ldc             "null cannot be cast to non-null type java.lang.String"
        //   455: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   458: athrow         
        //   459: iload           5
        //   461: iload           6
        //   463: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   466: dup            
        //   467: ldc             "(this as java.lang.Strin\u2026ing(startIndex, endIndex)"
        //   469: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   472: astore_3        /* string */
        //   473: aload_3         /* string */
        //   474: dup            
        //   475: ldc             "string"
        //   477: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   480: bipush          36
        //   482: bipush          46
        //   484: iconst_0       
        //   485: iconst_4       
        //   486: aconst_null    
        //   487: invokestatic    kotlin/text/StringsKt.replace$default:(Ljava/lang/String;CCZILjava/lang/Object;)Ljava/lang/String;
        //   490: astore_3        /* string */
        //   491: aload_3         /* string */
        //   492: dup            
        //   493: ldc             "string"
        //   495: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   498: areturn        
        //    StackMapTable: 00 0F FC 00 1D 07 00 27 FF 00 21 00 05 07 00 02 01 07 00 27 00 01 00 01 01 F9 00 16 FF 00 05 00 03 00 00 07 00 27 00 01 07 00 3E FF 00 97 00 09 00 00 07 00 27 00 00 00 00 01 01 00 01 07 00 3E FF 00 0D 00 04 00 00 07 00 27 07 00 3E 00 00 FB 00 4F FF 00 0A 00 04 00 00 00 07 00 3E 00 01 07 00 7F 43 07 00 7F 22 02 14 FF 00 2E 00 07 00 00 00 00 00 01 01 00 01 07 00 3E FF 00 0D 00 04 00 00 00 07 00 3E 00 00 11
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
    @Override
    public String getQualifiedClassName(final int index) {
        return this.getString(index);
    }
    
    @Override
    public boolean isLocalClassName(final int index) {
        return this.localNameIndices.contains(index);
    }
    
    public JvmNameResolver(@NotNull final JvmProtoBuf.StringTableTypes types, @NotNull final String[] strings) {
        Intrinsics.checkParameterIsNotNull(types, "types");
        Intrinsics.checkParameterIsNotNull(strings, "strings");
        this.types = types;
        this.strings = strings;
        final List $this$run = this.types.getLocalNameList();
        final int n = 0;
        this.localNameIndices = ($this$run.isEmpty() ? SetsKt__SetsKt.emptySet() : CollectionsKt___CollectionsKt.toSet((Iterable<? extends Integer>)$this$run));
        final ArrayList $this$apply;
        final ArrayList list = $this$apply = new ArrayList();
        final int n2 = 0;
        final List records = this.types.getRecordList();
        $this$apply.ensureCapacity(records.size());
        for (final JvmProtoBuf.StringTableTypes.Record value : records) {
            final JvmProtoBuf.StringTableTypes.Record record = value;
            Intrinsics.checkExpressionValueIsNotNull(value, "record");
            for (int range = value.getRange(), i = 0; i < range; ++i) {
                final int it = i;
                final int n3 = 0;
                $this$apply.add(record);
            }
        }
        $this$apply.trimToSize();
        this.records = list;
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aconst_null    
        //     5: invokespecial   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver$Companion.<init>:(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
        //     8: putstatic       kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver.Companion:Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver$Companion;
        //    11: bipush          44
        //    13: anewarray       Ljava/lang/String;
        //    16: dup            
        //    17: iconst_0       
        //    18: ldc             "kotlin/Any"
        //    20: aastore        
        //    21: dup            
        //    22: iconst_1       
        //    23: ldc             "kotlin/Nothing"
        //    25: aastore        
        //    26: dup            
        //    27: iconst_2       
        //    28: ldc             "kotlin/Unit"
        //    30: aastore        
        //    31: dup            
        //    32: iconst_3       
        //    33: ldc             "kotlin/Throwable"
        //    35: aastore        
        //    36: dup            
        //    37: iconst_4       
        //    38: ldc_w           "kotlin/Number"
        //    41: aastore        
        //    42: dup            
        //    43: iconst_5       
        //    44: ldc_w           "kotlin/Byte"
        //    47: aastore        
        //    48: dup            
        //    49: bipush          6
        //    51: ldc_w           "kotlin/Double"
        //    54: aastore        
        //    55: dup            
        //    56: bipush          7
        //    58: ldc_w           "kotlin/Float"
        //    61: aastore        
        //    62: dup            
        //    63: bipush          8
        //    65: ldc_w           "kotlin/Int"
        //    68: aastore        
        //    69: dup            
        //    70: bipush          9
        //    72: ldc_w           "kotlin/Long"
        //    75: aastore        
        //    76: dup            
        //    77: bipush          10
        //    79: ldc_w           "kotlin/Short"
        //    82: aastore        
        //    83: dup            
        //    84: bipush          11
        //    86: ldc_w           "kotlin/Boolean"
        //    89: aastore        
        //    90: dup            
        //    91: bipush          12
        //    93: ldc_w           "kotlin/Char"
        //    96: aastore        
        //    97: dup            
        //    98: bipush          13
        //   100: ldc_w           "kotlin/CharSequence"
        //   103: aastore        
        //   104: dup            
        //   105: bipush          14
        //   107: ldc_w           "kotlin/String"
        //   110: aastore        
        //   111: dup            
        //   112: bipush          15
        //   114: ldc_w           "kotlin/Comparable"
        //   117: aastore        
        //   118: dup            
        //   119: bipush          16
        //   121: ldc_w           "kotlin/Enum"
        //   124: aastore        
        //   125: dup            
        //   126: bipush          17
        //   128: ldc_w           "kotlin/Array"
        //   131: aastore        
        //   132: dup            
        //   133: bipush          18
        //   135: ldc_w           "kotlin/ByteArray"
        //   138: aastore        
        //   139: dup            
        //   140: bipush          19
        //   142: ldc_w           "kotlin/DoubleArray"
        //   145: aastore        
        //   146: dup            
        //   147: bipush          20
        //   149: ldc_w           "kotlin/FloatArray"
        //   152: aastore        
        //   153: dup            
        //   154: bipush          21
        //   156: ldc_w           "kotlin/IntArray"
        //   159: aastore        
        //   160: dup            
        //   161: bipush          22
        //   163: ldc_w           "kotlin/LongArray"
        //   166: aastore        
        //   167: dup            
        //   168: bipush          23
        //   170: ldc_w           "kotlin/ShortArray"
        //   173: aastore        
        //   174: dup            
        //   175: bipush          24
        //   177: ldc_w           "kotlin/BooleanArray"
        //   180: aastore        
        //   181: dup            
        //   182: bipush          25
        //   184: ldc_w           "kotlin/CharArray"
        //   187: aastore        
        //   188: dup            
        //   189: bipush          26
        //   191: ldc_w           "kotlin/Cloneable"
        //   194: aastore        
        //   195: dup            
        //   196: bipush          27
        //   198: ldc_w           "kotlin/Annotation"
        //   201: aastore        
        //   202: dup            
        //   203: bipush          28
        //   205: ldc_w           "kotlin/collections/Iterable"
        //   208: aastore        
        //   209: dup            
        //   210: bipush          29
        //   212: ldc_w           "kotlin/collections/MutableIterable"
        //   215: aastore        
        //   216: dup            
        //   217: bipush          30
        //   219: ldc_w           "kotlin/collections/Collection"
        //   222: aastore        
        //   223: dup            
        //   224: bipush          31
        //   226: ldc_w           "kotlin/collections/MutableCollection"
        //   229: aastore        
        //   230: dup            
        //   231: bipush          32
        //   233: ldc_w           "kotlin/collections/List"
        //   236: aastore        
        //   237: dup            
        //   238: bipush          33
        //   240: ldc_w           "kotlin/collections/MutableList"
        //   243: aastore        
        //   244: dup            
        //   245: bipush          34
        //   247: ldc_w           "kotlin/collections/Set"
        //   250: aastore        
        //   251: dup            
        //   252: bipush          35
        //   254: ldc_w           "kotlin/collections/MutableSet"
        //   257: aastore        
        //   258: dup            
        //   259: bipush          36
        //   261: ldc_w           "kotlin/collections/Map"
        //   264: aastore        
        //   265: dup            
        //   266: bipush          37
        //   268: ldc_w           "kotlin/collections/MutableMap"
        //   271: aastore        
        //   272: dup            
        //   273: bipush          38
        //   275: ldc_w           "kotlin/collections/Map.Entry"
        //   278: aastore        
        //   279: dup            
        //   280: bipush          39
        //   282: ldc_w           "kotlin/collections/MutableMap.MutableEntry"
        //   285: aastore        
        //   286: dup            
        //   287: bipush          40
        //   289: ldc_w           "kotlin/collections/Iterator"
        //   292: aastore        
        //   293: dup            
        //   294: bipush          41
        //   296: ldc_w           "kotlin/collections/MutableIterator"
        //   299: aastore        
        //   300: dup            
        //   301: bipush          42
        //   303: ldc_w           "kotlin/collections/ListIterator"
        //   306: aastore        
        //   307: dup            
        //   308: bipush          43
        //   310: ldc_w           "kotlin/collections/MutableListIterator"
        //   313: aastore        
        //   314: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   317: putstatic       kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver.PREDEFINED_STRINGS:Ljava/util/List;
        //   320: getstatic       kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver.PREDEFINED_STRINGS:Ljava/util/List;
        //   323: checkcast       Ljava/lang/Iterable;
        //   326: invokestatic    kotlin/collections/CollectionsKt.withIndex:(Ljava/lang/Iterable;)Ljava/lang/Iterable;
        //   329: astore_0        /* $this$associateBy$iv */
        //   330: iconst_0       
        //   331: istore_1        /* $i$f$associateBy */
        //   332: aload_0         /* $this$associateBy$iv */
        //   333: bipush          10
        //   335: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   338: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //   341: bipush          16
        //   343: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //   346: istore_2        /* capacity$iv */
        //   347: aload_0         /* $this$associateBy$iv */
        //   348: astore_3       
        //   349: new             Ljava/util/LinkedHashMap;
        //   352: dup            
        //   353: iload_2         /* capacity$iv */
        //   354: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //   357: checkcast       Ljava/util/Map;
        //   360: astore          destination$iv$iv
        //   362: iconst_0       
        //   363: istore          $i$f$associateByTo
        //   365: aload_3         /* $this$associateByTo$iv$iv */
        //   366: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   371: astore          6
        //   373: aload           6
        //   375: invokeinterface java/util/Iterator.hasNext:()Z
        //   380: ifeq            459
        //   383: aload           6
        //   385: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   390: astore          element$iv$iv
        //   392: aload           destination$iv$iv
        //   394: aload           element$iv$iv
        //   396: checkcast       Lkotlin/collections/IndexedValue;
        //   399: astore          8
        //   401: astore          10
        //   403: iconst_0       
        //   404: istore          $i$a$-associateBy-JvmNameResolver$Companion$PREDEFINED_STRINGS_MAP$1
        //   406: aload           it
        //   408: invokevirtual   kotlin/collections/IndexedValue.getValue:()Ljava/lang/Object;
        //   411: checkcast       Ljava/lang/String;
        //   414: astore          11
        //   416: aload           10
        //   418: aload           11
        //   420: aload           element$iv$iv
        //   422: checkcast       Lkotlin/collections/IndexedValue;
        //   425: astore          8
        //   427: astore          11
        //   429: astore          10
        //   431: iconst_0       
        //   432: istore          $i$a$-associateBy-JvmNameResolver$Companion$PREDEFINED_STRINGS_MAP$2
        //   434: aload           it
        //   436: invokevirtual   kotlin/collections/IndexedValue.getIndex:()I
        //   439: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   442: astore          12
        //   444: aload           10
        //   446: aload           11
        //   448: aload           12
        //   450: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   455: pop            
        //   456: goto            373
        //   459: aload           destination$iv$iv
        //   461: nop            
        //   462: putstatic       kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver.PREDEFINED_STRINGS_MAP:Ljava/util/Map;
        //   465: return         
        //    StackMapTable: 00 02 FF 01 75 00 07 00 00 00 00 07 01 6C 00 07 00 D9 00 00 F9 00 55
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
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
