// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import org.jetbrains.annotations.NotNull;
import java.util.Map;

public final class PredefinedEnhancementInfoKt
{
    private static final JavaTypeQualifiers NULLABLE;
    private static final JavaTypeQualifiers NOT_PLATFORM;
    private static final JavaTypeQualifiers NOT_NULLABLE;
    @NotNull
    private static final Map<String, PredefinedFunctionEnhancementInfo> PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE;
    
    @NotNull
    public static final Map<String, PredefinedFunctionEnhancementInfo> getPREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE() {
        return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE;
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NULLABLE:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //     7: aconst_null    
        //     8: iconst_0       
        //     9: iconst_0       
        //    10: bipush          8
        //    12: aconst_null    
        //    13: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    16: putstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt.NULLABLE:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    19: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    22: dup            
        //    23: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NOT_NULL:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //    26: aconst_null    
        //    27: iconst_0       
        //    28: iconst_0       
        //    29: bipush          8
        //    31: aconst_null    
        //    32: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    35: putstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt.NOT_PLATFORM:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    38: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    41: dup            
        //    42: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NOT_NULL:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //    45: aconst_null    
        //    46: iconst_1       
        //    47: iconst_0       
        //    48: bipush          8
        //    50: aconst_null    
        //    51: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    54: putstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt.NOT_NULLABLE:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    57: iconst_0       
        //    58: istore_0        /* $i$f$signatures */
        //    59: getstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
        //    62: astore_1       
        //    63: iconst_0       
        //    64: istore_2       
        //    65: iconst_0       
        //    66: istore_3       
        //    67: aload_1        
        //    68: astore          $this$signatures
        //    70: iconst_0       
        //    71: istore          $i$a$-signatures-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1
        //    73: aload           $this$signatures
        //    75: ldc             "Object"
        //    77: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //    80: astore          JLObject
        //    82: aload           $this$signatures
        //    84: ldc             "Predicate"
        //    86: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //    89: astore          JFPredicate
        //    91: aload           $this$signatures
        //    93: ldc             "Function"
        //    95: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //    98: astore          JFFunction
        //   100: aload           $this$signatures
        //   102: ldc             "Consumer"
        //   104: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //   107: astore          JFConsumer
        //   109: aload           $this$signatures
        //   111: ldc             "BiFunction"
        //   113: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //   116: astore          JFBiFunction
        //   118: aload           $this$signatures
        //   120: ldc             "BiConsumer"
        //   122: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //   125: astore          JFBiConsumer
        //   127: aload           $this$signatures
        //   129: ldc             "UnaryOperator"
        //   131: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //   134: astore          JFUnaryOperator
        //   136: aload           $this$signatures
        //   138: ldc             "stream/Stream"
        //   140: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   143: astore          JUStream
        //   145: aload           $this$signatures
        //   147: ldc             "Optional"
        //   149: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   152: astore          JUOptional
        //   154: iconst_0       
        //   155: istore          $i$f$enhancement
        //   157: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;
        //   160: dup            
        //   161: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder.<init>:()V
        //   164: astore          16
        //   166: iconst_0       
        //   167: istore          17
        //   169: iconst_0       
        //   170: istore          18
        //   172: aload           16
        //   174: astore          $this$enhancement
        //   176: iconst_0       
        //   177: istore          $i$a$-enhancement-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1
        //   179: aload           $this$enhancement
        //   181: astore          21
        //   183: aload           $this$signatures
        //   185: ldc             "Iterator"
        //   187: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   190: astore          internalName$iv
        //   192: iconst_0       
        //   193: istore          $i$f$forClass
        //   195: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   198: dup            
        //   199: aload           this_$iv
        //   201: aload           internalName$iv
        //   203: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   206: astore          $this$forClass
        //   208: iconst_0       
        //   209: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$1
        //   211: aload           $this$forClass
        //   213: ldc             "forEachRemaining"
        //   215: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$1;
        //   218: dup            
        //   219: aload           $this$signatures
        //   221: aload           JFConsumer
        //   223: aload           JFPredicate
        //   225: aload           JUStream
        //   227: aload           JFUnaryOperator
        //   229: aload           JFBiConsumer
        //   231: aload           JLObject
        //   233: aload           JFBiFunction
        //   235: aload           JFFunction
        //   237: aload           JUOptional
        //   239: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$1.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   242: checkcast       Lkotlin/jvm/functions/Function1;
        //   245: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   248: nop            
        //   249: aload           $this$enhancement
        //   251: astore          21
        //   253: aload           $this$signatures
        //   255: ldc             "Iterable"
        //   257: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //   260: astore          internalName$iv
        //   262: iconst_0       
        //   263: istore          $i$f$forClass
        //   265: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   268: dup            
        //   269: aload           this_$iv
        //   271: aload           internalName$iv
        //   273: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   276: astore          $this$forClass
        //   278: iconst_0       
        //   279: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$2
        //   281: aload           $this$forClass
        //   283: ldc             "spliterator"
        //   285: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$2;
        //   288: dup            
        //   289: aload           $this$signatures
        //   291: aload           JFConsumer
        //   293: aload           JFPredicate
        //   295: aload           JUStream
        //   297: aload           JFUnaryOperator
        //   299: aload           JFBiConsumer
        //   301: aload           JLObject
        //   303: aload           JFBiFunction
        //   305: aload           JFFunction
        //   307: aload           JUOptional
        //   309: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$2.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   312: checkcast       Lkotlin/jvm/functions/Function1;
        //   315: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   318: nop            
        //   319: aload           $this$enhancement
        //   321: astore          21
        //   323: aload           $this$signatures
        //   325: ldc             "Collection"
        //   327: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   330: astore          internalName$iv
        //   332: iconst_0       
        //   333: istore          $i$f$forClass
        //   335: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   338: dup            
        //   339: aload           this_$iv
        //   341: aload           internalName$iv
        //   343: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   346: astore          $this$forClass
        //   348: iconst_0       
        //   349: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$3
        //   351: aload           $this$forClass
        //   353: ldc             "removeIf"
        //   355: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$3;
        //   358: dup            
        //   359: aload           $this$signatures
        //   361: aload           JFConsumer
        //   363: aload           JFPredicate
        //   365: aload           JUStream
        //   367: aload           JFUnaryOperator
        //   369: aload           JFBiConsumer
        //   371: aload           JLObject
        //   373: aload           JFBiFunction
        //   375: aload           JFFunction
        //   377: aload           JUOptional
        //   379: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$3.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   382: checkcast       Lkotlin/jvm/functions/Function1;
        //   385: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   388: aload           $this$forClass
        //   390: ldc             "stream"
        //   392: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$4;
        //   395: dup            
        //   396: aload           $this$signatures
        //   398: aload           JFConsumer
        //   400: aload           JFPredicate
        //   402: aload           JUStream
        //   404: aload           JFUnaryOperator
        //   406: aload           JFBiConsumer
        //   408: aload           JLObject
        //   410: aload           JFBiFunction
        //   412: aload           JFFunction
        //   414: aload           JUOptional
        //   416: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$4.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   419: checkcast       Lkotlin/jvm/functions/Function1;
        //   422: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   425: aload           $this$forClass
        //   427: ldc             "parallelStream"
        //   429: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$5;
        //   432: dup            
        //   433: aload           $this$signatures
        //   435: aload           JFConsumer
        //   437: aload           JFPredicate
        //   439: aload           JUStream
        //   441: aload           JFUnaryOperator
        //   443: aload           JFBiConsumer
        //   445: aload           JLObject
        //   447: aload           JFBiFunction
        //   449: aload           JFFunction
        //   451: aload           JUOptional
        //   453: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$5.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   456: checkcast       Lkotlin/jvm/functions/Function1;
        //   459: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   462: nop            
        //   463: aload           $this$enhancement
        //   465: astore          21
        //   467: aload           $this$signatures
        //   469: ldc             "List"
        //   471: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   474: astore          internalName$iv
        //   476: iconst_0       
        //   477: istore          $i$f$forClass
        //   479: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   482: dup            
        //   483: aload           this_$iv
        //   485: aload           internalName$iv
        //   487: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   490: astore          $this$forClass
        //   492: iconst_0       
        //   493: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$4
        //   495: aload           $this$forClass
        //   497: ldc             "replaceAll"
        //   499: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$6;
        //   502: dup            
        //   503: aload           $this$signatures
        //   505: aload           JFConsumer
        //   507: aload           JFPredicate
        //   509: aload           JUStream
        //   511: aload           JFUnaryOperator
        //   513: aload           JFBiConsumer
        //   515: aload           JLObject
        //   517: aload           JFBiFunction
        //   519: aload           JFFunction
        //   521: aload           JUOptional
        //   523: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$6.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   526: checkcast       Lkotlin/jvm/functions/Function1;
        //   529: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   532: nop            
        //   533: aload           $this$enhancement
        //   535: astore          21
        //   537: aload           $this$signatures
        //   539: ldc             "Map"
        //   541: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   544: astore          internalName$iv
        //   546: iconst_0       
        //   547: istore          $i$f$forClass
        //   549: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   552: dup            
        //   553: aload           this_$iv
        //   555: aload           internalName$iv
        //   557: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   560: astore          $this$forClass
        //   562: iconst_0       
        //   563: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5
        //   565: aload           $this$forClass
        //   567: ldc             "forEach"
        //   569: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$7;
        //   572: dup            
        //   573: aload           $this$signatures
        //   575: aload           JFConsumer
        //   577: aload           JFPredicate
        //   579: aload           JUStream
        //   581: aload           JFUnaryOperator
        //   583: aload           JFBiConsumer
        //   585: aload           JLObject
        //   587: aload           JFBiFunction
        //   589: aload           JFFunction
        //   591: aload           JUOptional
        //   593: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$7.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   596: checkcast       Lkotlin/jvm/functions/Function1;
        //   599: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   602: aload           $this$forClass
        //   604: ldc             "putIfAbsent"
        //   606: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$8;
        //   609: dup            
        //   610: aload           $this$signatures
        //   612: aload           JFConsumer
        //   614: aload           JFPredicate
        //   616: aload           JUStream
        //   618: aload           JFUnaryOperator
        //   620: aload           JFBiConsumer
        //   622: aload           JLObject
        //   624: aload           JFBiFunction
        //   626: aload           JFFunction
        //   628: aload           JUOptional
        //   630: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$8.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   633: checkcast       Lkotlin/jvm/functions/Function1;
        //   636: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   639: aload           $this$forClass
        //   641: ldc             "replace"
        //   643: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$9;
        //   646: dup            
        //   647: aload           $this$signatures
        //   649: aload           JFConsumer
        //   651: aload           JFPredicate
        //   653: aload           JUStream
        //   655: aload           JFUnaryOperator
        //   657: aload           JFBiConsumer
        //   659: aload           JLObject
        //   661: aload           JFBiFunction
        //   663: aload           JFFunction
        //   665: aload           JUOptional
        //   667: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$9.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   670: checkcast       Lkotlin/jvm/functions/Function1;
        //   673: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   676: aload           $this$forClass
        //   678: ldc             "replace"
        //   680: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$10;
        //   683: dup            
        //   684: aload           $this$signatures
        //   686: aload           JFConsumer
        //   688: aload           JFPredicate
        //   690: aload           JUStream
        //   692: aload           JFUnaryOperator
        //   694: aload           JFBiConsumer
        //   696: aload           JLObject
        //   698: aload           JFBiFunction
        //   700: aload           JFFunction
        //   702: aload           JUOptional
        //   704: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$10.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   707: checkcast       Lkotlin/jvm/functions/Function1;
        //   710: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   713: aload           $this$forClass
        //   715: ldc             "replaceAll"
        //   717: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$11;
        //   720: dup            
        //   721: aload           $this$signatures
        //   723: aload           JFConsumer
        //   725: aload           JFPredicate
        //   727: aload           JUStream
        //   729: aload           JFUnaryOperator
        //   731: aload           JFBiConsumer
        //   733: aload           JLObject
        //   735: aload           JFBiFunction
        //   737: aload           JFFunction
        //   739: aload           JUOptional
        //   741: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$11.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   744: checkcast       Lkotlin/jvm/functions/Function1;
        //   747: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   750: aload           $this$forClass
        //   752: ldc             "compute"
        //   754: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$12;
        //   757: dup            
        //   758: aload           $this$signatures
        //   760: aload           JFConsumer
        //   762: aload           JFPredicate
        //   764: aload           JUStream
        //   766: aload           JFUnaryOperator
        //   768: aload           JFBiConsumer
        //   770: aload           JLObject
        //   772: aload           JFBiFunction
        //   774: aload           JFFunction
        //   776: aload           JUOptional
        //   778: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$12.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   781: checkcast       Lkotlin/jvm/functions/Function1;
        //   784: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   787: aload           $this$forClass
        //   789: ldc             "computeIfAbsent"
        //   791: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$13;
        //   794: dup            
        //   795: aload           $this$signatures
        //   797: aload           JFConsumer
        //   799: aload           JFPredicate
        //   801: aload           JUStream
        //   803: aload           JFUnaryOperator
        //   805: aload           JFBiConsumer
        //   807: aload           JLObject
        //   809: aload           JFBiFunction
        //   811: aload           JFFunction
        //   813: aload           JUOptional
        //   815: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$13.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   818: checkcast       Lkotlin/jvm/functions/Function1;
        //   821: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   824: aload           $this$forClass
        //   826: ldc             "computeIfPresent"
        //   828: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$14;
        //   831: dup            
        //   832: aload           $this$signatures
        //   834: aload           JFConsumer
        //   836: aload           JFPredicate
        //   838: aload           JUStream
        //   840: aload           JFUnaryOperator
        //   842: aload           JFBiConsumer
        //   844: aload           JLObject
        //   846: aload           JFBiFunction
        //   848: aload           JFFunction
        //   850: aload           JUOptional
        //   852: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$14.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   855: checkcast       Lkotlin/jvm/functions/Function1;
        //   858: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   861: aload           $this$forClass
        //   863: ldc             "merge"
        //   865: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$15;
        //   868: dup            
        //   869: aload           $this$signatures
        //   871: aload           JFConsumer
        //   873: aload           JFPredicate
        //   875: aload           JUStream
        //   877: aload           JFUnaryOperator
        //   879: aload           JFBiConsumer
        //   881: aload           JLObject
        //   883: aload           JFBiFunction
        //   885: aload           JFFunction
        //   887: aload           JUOptional
        //   889: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$15.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   892: checkcast       Lkotlin/jvm/functions/Function1;
        //   895: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   898: nop            
        //   899: aload           $this$enhancement
        //   901: astore          21
        //   903: aload           JUOptional
        //   905: astore          internalName$iv
        //   907: iconst_0       
        //   908: istore          $i$f$forClass
        //   910: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   913: dup            
        //   914: aload           this_$iv
        //   916: aload           internalName$iv
        //   918: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   921: astore          $this$forClass
        //   923: iconst_0       
        //   924: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$6
        //   926: aload           $this$forClass
        //   928: ldc             "empty"
        //   930: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$16;
        //   933: dup            
        //   934: aload           $this$signatures
        //   936: aload           JFConsumer
        //   938: aload           JFPredicate
        //   940: aload           JUStream
        //   942: aload           JFUnaryOperator
        //   944: aload           JFBiConsumer
        //   946: aload           JLObject
        //   948: aload           JFBiFunction
        //   950: aload           JFFunction
        //   952: aload           JUOptional
        //   954: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$16.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   957: checkcast       Lkotlin/jvm/functions/Function1;
        //   960: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   963: aload           $this$forClass
        //   965: ldc             "of"
        //   967: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$17;
        //   970: dup            
        //   971: aload           $this$signatures
        //   973: aload           JFConsumer
        //   975: aload           JFPredicate
        //   977: aload           JUStream
        //   979: aload           JFUnaryOperator
        //   981: aload           JFBiConsumer
        //   983: aload           JLObject
        //   985: aload           JFBiFunction
        //   987: aload           JFFunction
        //   989: aload           JUOptional
        //   991: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$17.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //   994: checkcast       Lkotlin/jvm/functions/Function1;
        //   997: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //  1000: aload           $this$forClass
        //  1002: ldc             "ofNullable"
        //  1004: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$18;
        //  1007: dup            
        //  1008: aload           $this$signatures
        //  1010: aload           JFConsumer
        //  1012: aload           JFPredicate
        //  1014: aload           JUStream
        //  1016: aload           JFUnaryOperator
        //  1018: aload           JFBiConsumer
        //  1020: aload           JLObject
        //  1022: aload           JFBiFunction
        //  1024: aload           JFFunction
        //  1026: aload           JUOptional
        //  1028: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$18.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //  1031: checkcast       Lkotlin/jvm/functions/Function1;
        //  1034: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //  1037: aload           $this$forClass
        //  1039: ldc             "get"
        //  1041: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$19;
        //  1044: dup            
        //  1045: aload           $this$signatures
        //  1047: aload           JFConsumer
        //  1049: aload           JFPredicate
        //  1051: aload           JUStream
        //  1053: aload           JFUnaryOperator
        //  1055: aload           JFBiConsumer
        //  1057: aload           JLObject
        //  1059: aload           JFBiFunction
        //  1061: aload           JFFunction
        //  1063: aload           JUOptional
        //  1065: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$19.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //  1068: checkcast       Lkotlin/jvm/functions/Function1;
        //  1071: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //  1074: aload           $this$forClass
        //  1076: ldc             "ifPresent"
        //  1078: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$20;
        //  1081: dup            
        //  1082: aload           $this$signatures
        //  1084: aload           JFConsumer
        //  1086: aload           JFPredicate
        //  1088: aload           JUStream
        //  1090: aload           JFUnaryOperator
        //  1092: aload           JFBiConsumer
        //  1094: aload           JLObject
        //  1096: aload           JFBiFunction
        //  1098: aload           JFFunction
        //  1100: aload           JUOptional
        //  1102: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$20.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //  1105: checkcast       Lkotlin/jvm/functions/Function1;
        //  1108: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //  1111: nop            
        //  1112: aload           $this$enhancement
        //  1114: astore          21
        //  1116: aload           $this$signatures
        //  1118: ldc             "ref/Reference"
        //  1120: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //  1123: astore          internalName$iv
        //  1125: iconst_0       
        //  1126: istore          $i$f$forClass
        //  1128: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1131: dup            
        //  1132: aload           this_$iv
        //  1134: aload           internalName$iv
        //  1136: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1139: astore          $this$forClass
        //  1141: iconst_0       
        //  1142: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$7
        //  1144: aload           $this$forClass
        //  1146: ldc             "get"
        //  1148: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$21;
        //  1151: dup            
        //  1152: aload           $this$signatures
        //  1154: aload           JFConsumer
        //  1156: aload           JFPredicate
        //  1158: aload           JUStream
        //  1160: aload           JFUnaryOperator
        //  1162: aload           JFBiConsumer
        //  1164: aload           JLObject
        //  1166: aload           JFBiFunction
        //  1168: aload           JFFunction
        //  1170: aload           JUOptional
        //  1172: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$21.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //  1175: checkcast       Lkotlin/jvm/functions/Function1;
        //  1178: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //  1181: nop            
        //  1182: aload           $this$enhancement
        //  1184: astore          21
        //  1186: aload           JFPredicate
        //  1188: astore          internalName$iv
        //  1190: iconst_0       
        //  1191: istore          $i$f$forClass
        //  1193: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1196: dup            
        //  1197: aload           this_$iv
        //  1199: aload           internalName$iv
        //  1201: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1204: astore          $this$forClass
        //  1206: iconst_0       
        //  1207: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$8
        //  1209: aload           $this$forClass
        //  1211: ldc             "test"
        //  1213: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$22;
        //  1216: dup            
        //  1217: aload           $this$signatures
        //  1219: aload           JFConsumer
        //  1221: aload           JFPredicate
        //  1223: aload           JUStream
        //  1225: aload           JFUnaryOperator
        //  1227: aload           JFBiConsumer
        //  1229: aload           JLObject
        //  1231: aload           JFBiFunction
        //  1233: aload           JFFunction
        //  1235: aload           JUOptional
        //  1237: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$22.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //  1240: checkcast       Lkotlin/jvm/functions/Function1;
        //  1243: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //  1246: nop            
        //  1247: aload           $this$enhancement
        //  1249: astore          21
        //  1251: aload           $this$signatures
        //  1253: ldc             "BiPredicate"
        //  1255: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //  1258: astore          internalName$iv
        //  1260: iconst_0       
        //  1261: istore          $i$f$forClass
        //  1263: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1266: dup            
        //  1267: aload           this_$iv
        //  1269: aload           internalName$iv
        //  1271: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1274: astore          $this$forClass
        //  1276: iconst_0       
        //  1277: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$9
        //  1279: aload           $this$forClass
        //  1281: ldc             "test"
        //  1283: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$23;
        //  1286: dup            
        //  1287: aload           $this$signatures
        //  1289: aload           JFConsumer
        //  1291: aload           JFPredicate
        //  1293: aload           JUStream
        //  1295: aload           JFUnaryOperator
        //  1297: aload           JFBiConsumer
        //  1299: aload           JLObject
        //  1301: aload           JFBiFunction
        //  1303: aload           JFFunction
        //  1305: aload           JUOptional
        //  1307: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$23.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //  1310: checkcast       Lkotlin/jvm/functions/Function1;
        //  1313: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //  1316: nop            
        //  1317: aload           $this$enhancement
        //  1319: astore          21
        //  1321: aload           JFConsumer
        //  1323: astore          internalName$iv
        //  1325: iconst_0       
        //  1326: istore          $i$f$forClass
        //  1328: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1331: dup            
        //  1332: aload           this_$iv
        //  1334: aload           internalName$iv
        //  1336: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1339: astore          $this$forClass
        //  1341: iconst_0       
        //  1342: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$10
        //  1344: aload           $this$forClass
        //  1346: ldc             "accept"
        //  1348: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$24;
        //  1351: dup            
        //  1352: aload           $this$signatures
        //  1354: aload           JFConsumer
        //  1356: aload           JFPredicate
        //  1358: aload           JUStream
        //  1360: aload           JFUnaryOperator
        //  1362: aload           JFBiConsumer
        //  1364: aload           JLObject
        //  1366: aload           JFBiFunction
        //  1368: aload           JFFunction
        //  1370: aload           JUOptional
        //  1372: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$24.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //  1375: checkcast       Lkotlin/jvm/functions/Function1;
        //  1378: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //  1381: nop            
        //  1382: aload           $this$enhancement
        //  1384: astore          21
        //  1386: aload           JFBiConsumer
        //  1388: astore          internalName$iv
        //  1390: iconst_0       
        //  1391: istore          $i$f$forClass
        //  1393: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1396: dup            
        //  1397: aload           this_$iv
        //  1399: aload           internalName$iv
        //  1401: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1404: astore          $this$forClass
        //  1406: iconst_0       
        //  1407: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$11
        //  1409: aload           $this$forClass
        //  1411: ldc             "accept"
        //  1413: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$25;
        //  1416: dup            
        //  1417: aload           $this$signatures
        //  1419: aload           JFConsumer
        //  1421: aload           JFPredicate
        //  1423: aload           JUStream
        //  1425: aload           JFUnaryOperator
        //  1427: aload           JFBiConsumer
        //  1429: aload           JLObject
        //  1431: aload           JFBiFunction
        //  1433: aload           JFFunction
        //  1435: aload           JUOptional
        //  1437: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$25.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //  1440: checkcast       Lkotlin/jvm/functions/Function1;
        //  1443: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //  1446: nop            
        //  1447: aload           $this$enhancement
        //  1449: astore          21
        //  1451: aload           JFFunction
        //  1453: astore          internalName$iv
        //  1455: iconst_0       
        //  1456: istore          $i$f$forClass
        //  1458: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1461: dup            
        //  1462: aload           this_$iv
        //  1464: aload           internalName$iv
        //  1466: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1469: astore          $this$forClass
        //  1471: iconst_0       
        //  1472: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$12
        //  1474: aload           $this$forClass
        //  1476: ldc             "apply"
        //  1478: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$26;
        //  1481: dup            
        //  1482: aload           $this$signatures
        //  1484: aload           JFConsumer
        //  1486: aload           JFPredicate
        //  1488: aload           JUStream
        //  1490: aload           JFUnaryOperator
        //  1492: aload           JFBiConsumer
        //  1494: aload           JLObject
        //  1496: aload           JFBiFunction
        //  1498: aload           JFFunction
        //  1500: aload           JUOptional
        //  1502: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$26.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //  1505: checkcast       Lkotlin/jvm/functions/Function1;
        //  1508: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //  1511: nop            
        //  1512: aload           $this$enhancement
        //  1514: astore          21
        //  1516: aload           JFBiFunction
        //  1518: astore          internalName$iv
        //  1520: iconst_0       
        //  1521: istore          $i$f$forClass
        //  1523: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1526: dup            
        //  1527: aload           this_$iv
        //  1529: aload           internalName$iv
        //  1531: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1534: astore          $this$forClass
        //  1536: iconst_0       
        //  1537: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$13
        //  1539: aload           $this$forClass
        //  1541: ldc             "apply"
        //  1543: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$27;
        //  1546: dup            
        //  1547: aload           $this$signatures
        //  1549: aload           JFConsumer
        //  1551: aload           JFPredicate
        //  1553: aload           JUStream
        //  1555: aload           JFUnaryOperator
        //  1557: aload           JFBiConsumer
        //  1559: aload           JLObject
        //  1561: aload           JFBiFunction
        //  1563: aload           JFFunction
        //  1565: aload           JUOptional
        //  1567: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$27.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //  1570: checkcast       Lkotlin/jvm/functions/Function1;
        //  1573: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //  1576: nop            
        //  1577: aload           $this$enhancement
        //  1579: astore          21
        //  1581: aload           $this$signatures
        //  1583: ldc             "Supplier"
        //  1585: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //  1588: astore          internalName$iv
        //  1590: iconst_0       
        //  1591: istore          $i$f$forClass
        //  1593: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1596: dup            
        //  1597: aload           this_$iv
        //  1599: aload           internalName$iv
        //  1601: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1604: astore          $this$forClass
        //  1606: iconst_0       
        //  1607: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$14
        //  1609: aload           $this$forClass
        //  1611: ldc             "get"
        //  1613: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$28;
        //  1616: dup            
        //  1617: aload           $this$signatures
        //  1619: aload           JFConsumer
        //  1621: aload           JFPredicate
        //  1623: aload           JUStream
        //  1625: aload           JFUnaryOperator
        //  1627: aload           JFBiConsumer
        //  1629: aload           JLObject
        //  1631: aload           JFBiFunction
        //  1633: aload           JFFunction
        //  1635: aload           JUOptional
        //  1637: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$special$$inlined$enhancement$lambda$28.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //  1640: checkcast       Lkotlin/jvm/functions/Function1;
        //  1643: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //  1646: nop            
        //  1647: nop            
        //  1648: aload           16
        //  1650: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder.build:()Ljava/util/Map;
        //  1653: nop            
        //  1654: nop            
        //  1655: putstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE:Ljava/util/Map;
        //  1658: return         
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
