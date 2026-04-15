// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.functions.Function0;
import kotlin.LazyThreadSafetyMode;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassOrPackageFragmentDescriptor;
import kotlin.Lazy;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class ContextKt
{
    @NotNull
    public static final LazyJavaResolverContext child(@NotNull final LazyJavaResolverContext $this$child, @NotNull final TypeParameterResolver typeParameterResolver) {
        Intrinsics.checkParameterIsNotNull($this$child, "$this$child");
        Intrinsics.checkParameterIsNotNull(typeParameterResolver, "typeParameterResolver");
        return new LazyJavaResolverContext($this$child.getComponents(), typeParameterResolver, $this$child.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
    }
    
    @Nullable
    public static final JavaTypeQualifiersByElementType computeNewDefaultTypeQualifiers(@NotNull final LazyJavaResolverContext $this$computeNewDefaultTypeQualifiers, @NotNull final Annotations additionalAnnotations) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$computeNewDefaultTypeQualifiers"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* additionalAnnotations */
        //     7: ldc             "additionalAnnotations"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$computeNewDefaultTypeQualifiers */
        //    13: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //    16: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getAnnotationTypeQualifierResolver:()Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver;
        //    19: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver.getDisabled:()Z
        //    22: ifeq            30
        //    25: aload_0         /* $this$computeNewDefaultTypeQualifiers */
        //    26: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getDefaultTypeQualifiers:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaTypeQualifiersByElementType;
        //    29: areturn        
        //    30: aload_1         /* additionalAnnotations */
        //    31: checkcast       Ljava/lang/Iterable;
        //    34: astore_3        /* $this$mapNotNull$iv */
        //    35: iconst_0       
        //    36: istore          $i$f$mapNotNull
        //    38: aload_3         /* $this$mapNotNull$iv */
        //    39: astore          5
        //    41: new             Ljava/util/ArrayList;
        //    44: dup            
        //    45: invokespecial   java/util/ArrayList.<init>:()V
        //    48: checkcast       Ljava/util/Collection;
        //    51: astore          destination$iv$iv
        //    53: iconst_0       
        //    54: istore          $i$f$mapNotNullTo
        //    56: aload           $this$mapNotNullTo$iv$iv
        //    58: astore          $this$forEach$iv$iv$iv
        //    60: iconst_0       
        //    61: istore          $i$f$forEach
        //    63: aload           $this$forEach$iv$iv$iv
        //    65: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    70: astore          10
        //    72: aload           10
        //    74: invokeinterface java/util/Iterator.hasNext:()Z
        //    79: ifeq            151
        //    82: aload           10
        //    84: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    89: astore          element$iv$iv$iv
        //    91: aload           element$iv$iv$iv
        //    93: astore          element$iv$iv
        //    95: iconst_0       
        //    96: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //    98: aload           element$iv$iv
        //   100: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   103: astore          p1
        //   105: iconst_0       
        //   106: istore          $i$a$-unknown-ContextKt$computeNewDefaultTypeQualifiers$nullabilityQualifiersWithApplicability$1
        //   108: aload_0         /* $this$computeNewDefaultTypeQualifiers */
        //   109: aload           p1
        //   111: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/ContextKt.extractDefaultNullabilityQualifier:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/NullabilityQualifierWithApplicability;
        //   114: dup            
        //   115: ifnull          146
        //   118: astore          16
        //   120: iconst_0       
        //   121: istore          17
        //   123: iconst_0       
        //   124: istore          18
        //   126: aload           16
        //   128: astore          it$iv$iv
        //   130: iconst_0       
        //   131: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   133: aload           destination$iv$iv
        //   135: aload           it$iv$iv
        //   137: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   142: pop            
        //   143: goto            147
        //   146: pop            
        //   147: nop            
        //   148: goto            72
        //   151: nop            
        //   152: aload           destination$iv$iv
        //   154: checkcast       Ljava/util/List;
        //   157: astore_2        /* nullabilityQualifiersWithApplicability */
        //   158: aload_2         /* nullabilityQualifiersWithApplicability */
        //   159: invokeinterface java/util/List.isEmpty:()Z
        //   164: ifeq            172
        //   167: aload_0         /* $this$computeNewDefaultTypeQualifiers */
        //   168: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getDefaultTypeQualifiers:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaTypeQualifiersByElementType;
        //   171: areturn        
        //   172: aload_0         /* $this$computeNewDefaultTypeQualifiers */
        //   173: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getDefaultTypeQualifiers:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaTypeQualifiersByElementType;
        //   176: dup            
        //   177: ifnull          214
        //   180: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaTypeQualifiersByElementType.getNullabilityQualifiers:()Ljava/util/EnumMap;
        //   183: dup            
        //   184: ifnull          214
        //   187: astore          4
        //   189: iconst_0       
        //   190: istore          5
        //   192: iconst_0       
        //   193: istore          6
        //   195: aload           4
        //   197: astore          p1
        //   199: iconst_0       
        //   200: istore          $i$a$-unknown-ContextKt$computeNewDefaultTypeQualifiers$nullabilityQualifiersByType$1
        //   202: new             Ljava/util/EnumMap;
        //   205: dup            
        //   206: aload           p1
        //   208: invokespecial   java/util/EnumMap.<init>:(Ljava/util/EnumMap;)V
        //   211: goto            224
        //   214: pop            
        //   215: new             Ljava/util/EnumMap;
        //   218: dup            
        //   219: ldc             Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType;.class
        //   221: invokespecial   java/util/EnumMap.<init>:(Ljava/lang/Class;)V
        //   224: astore_3        /* nullabilityQualifiersByType */
        //   225: iconst_0       
        //   226: istore          wasUpdate
        //   228: aload_2         /* nullabilityQualifiersWithApplicability */
        //   229: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   234: astore          6
        //   236: aload           6
        //   238: invokeinterface java/util/Iterator.hasNext:()Z
        //   243: ifeq            326
        //   246: aload           6
        //   248: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   253: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/lazy/NullabilityQualifierWithApplicability;
        //   256: astore          5
        //   258: aload           5
        //   260: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/NullabilityQualifierWithApplicability.component1:()Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;
        //   263: astore          nullability
        //   265: aload           5
        //   267: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/NullabilityQualifierWithApplicability.component2:()Ljava/util/Collection;
        //   270: astore          applicableTo
        //   272: aload           applicableTo
        //   274: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //   279: astore          10
        //   281: aload           10
        //   283: invokeinterface java/util/Iterator.hasNext:()Z
        //   288: ifeq            323
        //   291: aload           10
        //   293: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   298: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType;
        //   301: astore          applicabilityType
        //   303: aload_3         /* nullabilityQualifiersByType */
        //   304: checkcast       Ljava/util/Map;
        //   307: aload           applicabilityType
        //   309: aload           nullability
        //   311: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   316: pop            
        //   317: iconst_1       
        //   318: istore          wasUpdate
        //   320: goto            281
        //   323: goto            236
        //   326: iload           wasUpdate
        //   328: ifne            338
        //   331: aload_0         /* $this$computeNewDefaultTypeQualifiers */
        //   332: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getDefaultTypeQualifiers:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaTypeQualifiersByElementType;
        //   335: goto            346
        //   338: new             Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaTypeQualifiersByElementType;
        //   341: dup            
        //   342: aload_3         /* nullabilityQualifiersByType */
        //   343: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaTypeQualifiersByElementType.<init>:(Ljava/util/EnumMap;)V
        //   346: areturn        
        //    StackMapTable: 00 0E 1E FF 00 29 00 0B 07 00 18 00 00 00 00 00 07 00 46 00 00 00 07 00 4C 00 00 F7 00 49 07 00 5F 00 FF 00 03 00 07 07 00 18 00 00 00 00 00 07 00 46 00 00 FF 00 14 00 03 07 00 18 00 07 00 61 00 00 69 07 00 04 49 07 00 6C FF 00 0B 00 07 07 00 18 00 00 07 00 6C 01 00 07 00 4C 00 00 FF 00 2C 00 0B 07 00 18 00 00 07 00 6C 01 00 07 00 4C 07 00 80 00 00 07 00 4C 00 00 FF 00 29 00 07 07 00 18 00 00 07 00 6C 01 00 07 00 4C 00 00 F9 00 02 FF 00 0B 00 04 00 00 00 07 00 6C 00 00 FF 00 07 00 00 00 01 07 00 66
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
    
    private static final NullabilityQualifierWithApplicability extractDefaultNullabilityQualifier(@NotNull final LazyJavaResolverContext $this$extractDefaultNullabilityQualifier, final AnnotationDescriptor annotationDescriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //     4: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getAnnotationTypeQualifierResolver:()Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver;
        //     7: astore_2        /* typeQualifierResolver */
        //     8: aload_2         /* typeQualifierResolver */
        //     9: aload_1         /* annotationDescriptor */
        //    10: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver.resolveQualifierBuiltInDefaultAnnotation:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/NullabilityQualifierWithApplicability;
        //    13: dup            
        //    14: ifnull          33
        //    17: astore_3       
        //    18: iconst_0       
        //    19: istore          4
        //    21: iconst_0       
        //    22: istore          5
        //    24: aload_3        
        //    25: astore          it
        //    27: iconst_0       
        //    28: istore          $i$a$-let-ContextKt$extractDefaultNullabilityQualifier$1
        //    30: aload           it
        //    32: areturn        
        //    33: pop            
        //    34: aload_2         /* typeQualifierResolver */
        //    35: aload_1         /* annotationDescriptor */
        //    36: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver.resolveTypeQualifierDefaultAnnotation:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$TypeQualifierWithApplicability;
        //    39: dup            
        //    40: ifnull          46
        //    43: goto            49
        //    46: pop            
        //    47: aconst_null    
        //    48: areturn        
        //    49: astore          5
        //    51: aload           5
        //    53: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$TypeQualifierWithApplicability.component1:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //    56: astore_3       
        //    57: aload           5
        //    59: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$TypeQualifierWithApplicability.component2:()Ljava/util/List;
        //    62: astore          applicability
        //    64: aload_2         /* typeQualifierResolver */
        //    65: aload_1         /* annotationDescriptor */
        //    66: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver.resolveJsr305CustomState:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lkotlin/reflect/jvm/internal/impl/utils/ReportLevel;
        //    69: dup            
        //    70: ifnull          76
        //    73: goto            82
        //    76: pop            
        //    77: aload_2         /* typeQualifierResolver */
        //    78: aload_3         /* typeQualifier */
        //    79: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver.resolveJsr305AnnotationState:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lkotlin/reflect/jvm/internal/impl/utils/ReportLevel;
        //    82: astore          jsr305State
        //    84: aload           jsr305State
        //    86: invokevirtual   kotlin/reflect/jvm/internal/impl/utils/ReportLevel.isIgnore:()Z
        //    89: ifeq            94
        //    92: aconst_null    
        //    93: areturn        
        //    94: aload_0         /* $this$extractDefaultNullabilityQualifier */
        //    95: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //    98: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getSignatureEnhancement:()Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement;
        //   101: aload_3         /* typeQualifier */
        //   102: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.extractNullability:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;
        //   105: dup            
        //   106: ifnull          127
        //   109: aconst_null    
        //   110: aload           jsr305State
        //   112: invokevirtual   kotlin/reflect/jvm/internal/impl/utils/ReportLevel.isWarning:()Z
        //   115: iconst_1       
        //   116: aconst_null    
        //   117: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus.copy$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;ZILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;
        //   120: dup            
        //   121: ifnull          127
        //   124: goto            130
        //   127: pop            
        //   128: aconst_null    
        //   129: areturn        
        //   130: astore          nullabilityQualifier
        //   132: new             Lkotlin/reflect/jvm/internal/impl/load/java/lazy/NullabilityQualifierWithApplicability;
        //   135: dup            
        //   136: aload           nullabilityQualifier
        //   138: aload           applicability
        //   140: checkcast       Ljava/util/Collection;
        //   143: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/NullabilityQualifierWithApplicability.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;Ljava/util/Collection;)V
        //   146: areturn        
        //    StackMapTable: 00 08 FF 00 21 00 03 07 00 18 07 00 55 07 00 35 00 01 07 00 5F FF 00 0C 00 00 00 01 07 00 B1 FF 00 02 00 03 07 00 18 07 00 55 07 00 35 00 01 07 00 B1 FF 00 1A 00 05 07 00 18 00 07 00 35 07 00 55 07 00 61 00 01 07 00 BD FF 00 05 00 05 07 00 18 00 00 07 00 55 07 00 61 00 01 07 00 BD FC 00 0B 07 00 BD FF 00 20 00 00 00 01 07 00 80 FF 00 02 00 05 00 00 00 00 07 00 61 00 01 07 00 80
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
    public static final LazyJavaResolverContext replaceComponents(@NotNull final LazyJavaResolverContext $this$replaceComponents, @NotNull final JavaResolverComponents components) {
        Intrinsics.checkParameterIsNotNull($this$replaceComponents, "$this$replaceComponents");
        Intrinsics.checkParameterIsNotNull(components, "components");
        return new LazyJavaResolverContext(components, $this$replaceComponents.getTypeParameterResolver(), $this$replaceComponents.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
    }
    
    private static final LazyJavaResolverContext child(@NotNull final LazyJavaResolverContext $this$child, final DeclarationDescriptor containingDeclaration, final JavaTypeParameterListOwner typeParameterOwner, final int typeParametersIndexOffset, final Lazy<JavaTypeQualifiersByElementType> delegateForTypeQualifiers) {
        final JavaResolverComponents components = $this$child.getComponents();
        TypeParameterResolver typeParameterResolver;
        if (typeParameterOwner != null) {
            final JavaTypeParameterListOwner it = typeParameterOwner;
            final int n = 0;
            typeParameterResolver = new LazyJavaTypeParameterResolver($this$child, containingDeclaration, it, typeParametersIndexOffset);
        }
        else {
            typeParameterResolver = $this$child.getTypeParameterResolver();
        }
        return new LazyJavaResolverContext(components, typeParameterResolver, delegateForTypeQualifiers);
    }
    
    @NotNull
    public static final LazyJavaResolverContext childForMethod(@NotNull final LazyJavaResolverContext $this$childForMethod, @NotNull final DeclarationDescriptor containingDeclaration, @NotNull final JavaTypeParameterListOwner typeParameterOwner, final int typeParametersIndexOffset) {
        Intrinsics.checkParameterIsNotNull($this$childForMethod, "$this$childForMethod");
        Intrinsics.checkParameterIsNotNull(containingDeclaration, "containingDeclaration");
        Intrinsics.checkParameterIsNotNull(typeParameterOwner, "typeParameterOwner");
        return child($this$childForMethod, containingDeclaration, typeParameterOwner, typeParametersIndexOffset, $this$childForMethod.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
    }
    
    @NotNull
    public static final LazyJavaResolverContext childForClassOrPackage(@NotNull final LazyJavaResolverContext $this$childForClassOrPackage, @NotNull final ClassOrPackageFragmentDescriptor containingDeclaration, @Nullable final JavaTypeParameterListOwner typeParameterOwner, final int typeParametersIndexOffset) {
        Intrinsics.checkParameterIsNotNull($this$childForClassOrPackage, "$this$childForClassOrPackage");
        Intrinsics.checkParameterIsNotNull(containingDeclaration, "containingDeclaration");
        return child($this$childForClassOrPackage, containingDeclaration, typeParameterOwner, typeParametersIndexOffset, LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0<? extends JavaTypeQualifiersByElementType>)new ContextKt$childForClassOrPackage.ContextKt$childForClassOrPackage$1($this$childForClassOrPackage, containingDeclaration)));
    }
    
    @NotNull
    public static final LazyJavaResolverContext copyWithNewDefaultTypeQualifiers(@NotNull final LazyJavaResolverContext $this$copyWithNewDefaultTypeQualifiers, @NotNull final Annotations additionalAnnotations) {
        Intrinsics.checkParameterIsNotNull($this$copyWithNewDefaultTypeQualifiers, "$this$copyWithNewDefaultTypeQualifiers");
        Intrinsics.checkParameterIsNotNull(additionalAnnotations, "additionalAnnotations");
        return additionalAnnotations.isEmpty() ? $this$copyWithNewDefaultTypeQualifiers : new LazyJavaResolverContext($this$copyWithNewDefaultTypeQualifiers.getComponents(), $this$copyWithNewDefaultTypeQualifiers.getTypeParameterResolver(), LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0<? extends JavaTypeQualifiersByElementType>)new ContextKt$copyWithNewDefaultTypeQualifiers.ContextKt$copyWithNewDefaultTypeQualifiers$1($this$copyWithNewDefaultTypeQualifiers, additionalAnnotations)));
    }
}
