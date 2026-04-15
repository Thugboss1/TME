// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Map;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import kotlin.reflect.jvm.internal.impl.utils.ReportLevel;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.NullabilityQualifierWithApplicability;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.utils.Jsr305State;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;

public final class AnnotationTypeQualifierResolver
{
    private final MemoizedFunctionToNullable<ClassDescriptor, AnnotationDescriptor> resolvedNicknames;
    private final boolean disabled;
    private final Jsr305State jsr305State;
    
    private final AnnotationDescriptor computeTypeQualifierNickname(final ClassDescriptor classDescriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //     6: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolverKt.getTYPE_QUALIFIER_NICKNAME_FQNAME:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //     9: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.hasAnnotation:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Z
        //    14: ifne            19
        //    17: aconst_null    
        //    18: areturn        
        //    19: aload_1         /* classDescriptor */
        //    20: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    25: checkcast       Ljava/lang/Iterable;
        //    28: astore_2       
        //    29: aload_0         /* this */
        //    30: astore_3       
        //    31: iconst_0       
        //    32: istore          $i$f$firstNotNullResult
        //    34: aload_2         /* $this$firstNotNullResult$iv */
        //    35: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    40: astore          5
        //    42: aload           5
        //    44: invokeinterface java/util/Iterator.hasNext:()Z
        //    49: ifeq            95
        //    52: aload           5
        //    54: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    59: astore          element$iv
        //    61: aload           element$iv
        //    63: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //    66: astore          p1
        //    68: iconst_0       
        //    69: istore          $i$a$-unknown-AnnotationTypeQualifierResolver$computeTypeQualifierNickname$1
        //    71: aload_3        
        //    72: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver;
        //    75: aload           p1
        //    77: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver.resolveTypeQualifierAnnotation:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //    80: astore          result$iv
        //    82: aload           result$iv
        //    84: ifnull          92
        //    87: aload           result$iv
        //    89: goto            96
        //    92: goto            42
        //    95: aconst_null    
        //    96: areturn        
        //    StackMapTable: 00 05 13 FF 00 16 00 06 00 00 00 07 00 02 00 07 00 30 00 00 31 FF 00 02 00 00 00 00 40 07 00 3A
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
    
    private final AnnotationDescriptor resolveTypeQualifierNickname(final ClassDescriptor classDescriptor) {
        if (classDescriptor.getKind() != ClassKind.ANNOTATION_CLASS) {
            return null;
        }
        return this.resolvedNicknames.invoke(classDescriptor);
    }
    
    @Nullable
    public final AnnotationDescriptor resolveTypeQualifierAnnotation(@NotNull final AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkParameterIsNotNull(annotationDescriptor, "annotationDescriptor");
        if (this.jsr305State.getDisabled()) {
            return null;
        }
        final ClassDescriptor annotationClass2 = DescriptorUtilsKt.getAnnotationClass(annotationDescriptor);
        if (annotationClass2 == null) {
            return null;
        }
        final ClassDescriptor annotationClass = annotationClass2;
        if (AnnotationTypeQualifierResolverKt.access$isAnnotatedWithTypeQualifier$p(annotationClass)) {
            return annotationDescriptor;
        }
        return this.resolveTypeQualifierNickname(annotationClass);
    }
    
    @Nullable
    public final NullabilityQualifierWithApplicability resolveQualifierBuiltInDefaultAnnotation(@NotNull final AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkParameterIsNotNull(annotationDescriptor, "annotationDescriptor");
        if (this.jsr305State.getDisabled()) {
            return null;
        }
        final NullabilityQualifierWithApplicability nullabilityQualifierWithApplicability = AnnotationTypeQualifierResolverKt.getBUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS().get(annotationDescriptor.getFqName());
        if (nullabilityQualifierWithApplicability == null) {
            return null;
        }
        final NullabilityQualifierWithApplicability $dstr$qualifier$applicability = nullabilityQualifierWithApplicability;
        final int n = 0;
        final NullabilityQualifierWithMigrationStatus qualifier = $dstr$qualifier$applicability.component1();
        final Collection applicability = $dstr$qualifier$applicability.component2();
        final ReportLevel it = this.resolveJsr305AnnotationState(annotationDescriptor);
        final int n2 = 0;
        final ReportLevel reportLevel = (it != ReportLevel.IGNORE) ? it : null;
        if (reportLevel != null) {
            final ReportLevel state = reportLevel;
            return new NullabilityQualifierWithApplicability(NullabilityQualifierWithMigrationStatus.copy$default(qualifier, null, state.isWarning(), 1, null), applicability);
        }
        return null;
    }
    
    @Nullable
    public final TypeQualifierWithApplicability resolveTypeQualifierDefaultAnnotation(@NotNull final AnnotationDescriptor annotationDescriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "annotationDescriptor"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver.jsr305State:Lkotlin/reflect/jvm/internal/impl/utils/Jsr305State;
        //    10: invokevirtual   kotlin/reflect/jvm/internal/impl/utils/Jsr305State.getDisabled:()Z
        //    13: ifeq            18
        //    16: aconst_null    
        //    17: areturn        
        //    18: aload_1         /* annotationDescriptor */
        //    19: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getAnnotationClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    22: dup            
        //    23: ifnull          69
        //    26: astore_3       
        //    27: iconst_0       
        //    28: istore          4
        //    30: iconst_0       
        //    31: istore          5
        //    33: aload_3        
        //    34: astore          it
        //    36: iconst_0       
        //    37: istore          $i$a$-takeIf-AnnotationTypeQualifierResolver$resolveTypeQualifierDefaultAnnotation$typeQualifierDefaultAnnotatedClass$1
        //    39: aload           it
        //    41: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    46: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolverKt.getTYPE_QUALIFIER_DEFAULT_FQNAME:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    49: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.hasAnnotation:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Z
        //    54: ifeq            61
        //    57: aload_3        
        //    58: goto            62
        //    61: aconst_null    
        //    62: dup            
        //    63: ifnull          69
        //    66: goto            72
        //    69: pop            
        //    70: aconst_null    
        //    71: areturn        
        //    72: astore_2        /* typeQualifierDefaultAnnotatedClass */
        //    73: aload_1         /* annotationDescriptor */
        //    74: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getAnnotationClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    77: dup            
        //    78: ifnonnull       84
        //    81: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //    84: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    89: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolverKt.getTYPE_QUALIFIER_DEFAULT_FQNAME:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    92: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.findAnnotation:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //    97: dup            
        //    98: ifnonnull       104
        //   101: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   104: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor.getAllValueArguments:()Ljava/util/Map;
        //   109: astore          $this$flatMap$iv
        //   111: iconst_0       
        //   112: istore          $i$f$flatMap
        //   114: aload           $this$flatMap$iv
        //   116: astore          6
        //   118: new             Ljava/util/ArrayList;
        //   121: dup            
        //   122: invokespecial   java/util/ArrayList.<init>:()V
        //   125: checkcast       Ljava/util/Collection;
        //   128: astore          destination$iv$iv
        //   130: iconst_0       
        //   131: istore          $i$f$flatMapTo
        //   133: aload           $this$flatMapTo$iv$iv
        //   135: astore          9
        //   137: iconst_0       
        //   138: istore          10
        //   140: aload           9
        //   142: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   147: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   152: astore          11
        //   154: aload           11
        //   156: invokeinterface java/util/Iterator.hasNext:()Z
        //   161: ifeq            260
        //   164: aload           11
        //   166: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   171: checkcast       Ljava/util/Map$Entry;
        //   174: astore          element$iv$iv
        //   176: aload           element$iv$iv
        //   178: astore          $dstr$parameter$argument
        //   180: iconst_0       
        //   181: istore          $i$a$-flatMap-AnnotationTypeQualifierResolver$resolveTypeQualifierDefaultAnnotation$elementTypesMask$1
        //   183: aload           $dstr$parameter$argument
        //   185: astore          15
        //   187: iconst_0       
        //   188: istore          16
        //   190: aload           15
        //   192: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   197: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   200: astore          parameter
        //   202: aload           $dstr$parameter$argument
        //   204: astore          15
        //   206: iconst_0       
        //   207: istore          16
        //   209: aload           15
        //   211: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   216: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   219: astore          argument
        //   221: aload           parameter
        //   223: getstatic       kotlin/reflect/jvm/internal/impl/load/java/JvmAnnotationNames.DEFAULT_ANNOTATION_MEMBER_NAME:Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   226: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   229: ifeq            241
        //   232: aload_0         /* this */
        //   233: aload           argument
        //   235: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver.mapConstantToQualifierApplicabilityTypes:(Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;)Ljava/util/List;
        //   238: goto            244
        //   241: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   244: checkcast       Ljava/lang/Iterable;
        //   247: astore          list$iv$iv
        //   249: aload           destination$iv$iv
        //   251: aload           list$iv$iv
        //   253: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   256: pop            
        //   257: goto            154
        //   260: aload           destination$iv$iv
        //   262: checkcast       Ljava/util/List;
        //   265: checkcast       Ljava/lang/Iterable;
        //   268: astore          4
        //   270: iconst_0       
        //   271: istore          initial$iv
        //   273: iconst_0       
        //   274: istore          $i$f$fold
        //   276: iload           initial$iv
        //   278: istore          accumulator$iv
        //   280: aload           $this$fold$iv
        //   282: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   287: astore          8
        //   289: aload           8
        //   291: invokeinterface java/util/Iterator.hasNext:()Z
        //   296: ifeq            337
        //   299: aload           8
        //   301: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   306: astore          element$iv
        //   308: iload           accumulator$iv
        //   310: aload           element$iv
        //   312: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType;
        //   315: astore          10
        //   317: istore          acc
        //   319: iconst_0       
        //   320: istore          $i$a$-fold-AnnotationTypeQualifierResolver$resolveTypeQualifierDefaultAnnotation$elementTypesMask$2
        //   322: iload           acc
        //   324: iconst_1       
        //   325: aload           applicabilityType
        //   327: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType.ordinal:()I
        //   330: ishl           
        //   331: ior            
        //   332: istore          accumulator$iv
        //   334: goto            289
        //   337: iload           accumulator$iv
        //   339: istore_3        /* elementTypesMask */
        //   340: aload_2         /* typeQualifierDefaultAnnotatedClass */
        //   341: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   346: checkcast       Ljava/lang/Iterable;
        //   349: astore          $this$firstOrNull$iv
        //   351: iconst_0       
        //   352: istore          $i$f$firstOrNull
        //   354: aload           $this$firstOrNull$iv
        //   356: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   361: astore          7
        //   363: aload           7
        //   365: invokeinterface java/util/Iterator.hasNext:()Z
        //   370: ifeq            414
        //   373: aload           7
        //   375: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   380: astore          element$iv
        //   382: aload           element$iv
        //   384: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   387: astore          it
        //   389: iconst_0       
        //   390: istore          $i$a$-firstOrNull-AnnotationTypeQualifierResolver$resolveTypeQualifierDefaultAnnotation$typeQualifier$1
        //   392: aload_0         /* this */
        //   393: aload           it
        //   395: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver.resolveTypeQualifierAnnotation:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   398: ifnull          405
        //   401: iconst_1       
        //   402: goto            406
        //   405: iconst_0       
        //   406: ifeq            363
        //   409: aload           element$iv
        //   411: goto            415
        //   414: aconst_null    
        //   415: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   418: dup            
        //   419: ifnull          425
        //   422: goto            428
        //   425: pop            
        //   426: aconst_null    
        //   427: areturn        
        //   428: astore          typeQualifier
        //   430: new             Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$TypeQualifierWithApplicability;
        //   433: dup            
        //   434: aload           typeQualifier
        //   436: iload_3         /* elementTypesMask */
        //   437: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$TypeQualifierWithApplicability.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;I)V
        //   440: areturn        
        //    StackMapTable: 00 14 12 2A 40 07 00 18 FF 00 06 00 00 00 01 07 00 18 FF 00 02 00 02 07 00 02 07 00 3A 00 01 07 00 18 FF 00 0B 00 03 07 00 02 00 07 00 18 00 01 07 00 18 53 07 00 3A FF 00 31 00 0C 07 00 02 00 07 00 18 00 00 00 00 07 00 A3 00 00 00 07 00 30 00 00 FB 00 56 42 07 00 F5 FF 00 0F 00 08 07 00 02 00 07 00 18 00 00 00 00 07 00 A3 00 00 FF 00 1C 00 09 07 00 02 00 07 00 18 00 00 00 00 01 07 00 30 00 00 FA 00 2F FF 00 19 00 08 07 00 02 00 00 01 00 00 00 07 00 30 00 00 FC 00 29 07 00 04 40 01 FF 00 07 00 04 00 00 00 01 00 00 40 07 00 04 FF 00 09 00 00 00 01 07 00 3A FF 00 02 00 04 00 00 00 01 00 01 07 00 3A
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
    public final ReportLevel resolveJsr305AnnotationState(@NotNull final AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkParameterIsNotNull(annotationDescriptor, "annotationDescriptor");
        final ReportLevel resolveJsr305CustomState = this.resolveJsr305CustomState(annotationDescriptor);
        if (resolveJsr305CustomState != null) {
            final ReportLevel it = resolveJsr305CustomState;
            final int n = 0;
            return it;
        }
        return this.jsr305State.getGlobal();
    }
    
    @Nullable
    public final ReportLevel resolveJsr305CustomState(@NotNull final AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkParameterIsNotNull(annotationDescriptor, "annotationDescriptor");
        final Map<String, ReportLevel> user = this.jsr305State.getUser();
        final FqName fqName = annotationDescriptor.getFqName();
        final ReportLevel reportLevel = user.get((fqName != null) ? fqName.asString() : null);
        if (reportLevel != null) {
            final ReportLevel it = reportLevel;
            final int n = 0;
            return it;
        }
        final ClassDescriptor annotationClass = DescriptorUtilsKt.getAnnotationClass(annotationDescriptor);
        return (annotationClass != null) ? this.migrationAnnotationStatus(annotationClass) : null;
    }
    
    private final ReportLevel migrationAnnotationStatus(@NotNull final ClassDescriptor $this$migrationAnnotationStatus) {
        final AnnotationDescriptor annotation = $this$migrationAnnotationStatus.getAnnotations().findAnnotation(AnnotationTypeQualifierResolverKt.getMIGRATION_ANNOTATION_FQNAME());
        ConstantValue<?> constantValue = (annotation != null) ? DescriptorUtilsKt.firstArgument(annotation) : null;
        if (!(constantValue instanceof EnumValue)) {
            constantValue = null;
        }
        final EnumValue enumValue2 = (EnumValue)constantValue;
        if (enumValue2 == null) {
            return null;
        }
        final EnumValue enumValue = enumValue2;
        final ReportLevel migration = this.jsr305State.getMigration();
        if (migration != null) {
            final ReportLevel it = migration;
            final int n = 0;
            return it;
        }
        final String string = enumValue.getEnumEntryName().asString();
        switch (string.hashCode()) {
            case -1838656823: {
                if (string.equals("STRICT")) {
                    return ReportLevel.STRICT;
                }
                break;
            }
            case -2137067054: {
                if (string.equals("IGNORE")) {
                    return ReportLevel.IGNORE;
                }
                break;
            }
            case 2656902: {
                if (string.equals("WARN")) {
                    return ReportLevel.WARN;
                }
                break;
            }
        }
        return null;
    }
    
    private final List<QualifierApplicabilityType> mapConstantToQualifierApplicabilityTypes(@NotNull final ConstantValue<?> $this$mapConstantToQualifierApplicabilityTypes) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2       
        //     2: aload_2        
        //     3: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //     6: ifeq            109
        //     9: aload_1         /* $this$mapConstantToQualifierApplicabilityTypes */
        //    10: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //    13: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.getValue:()Ljava/lang/Object;
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_3        /* $this$flatMap$iv */
        //    20: iconst_0       
        //    21: istore          $i$f$flatMap
        //    23: aload_3         /* $this$flatMap$iv */
        //    24: astore          5
        //    26: new             Ljava/util/ArrayList;
        //    29: dup            
        //    30: invokespecial   java/util/ArrayList.<init>:()V
        //    33: checkcast       Ljava/util/Collection;
        //    36: astore          destination$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$flatMapTo
        //    41: aload           $this$flatMapTo$iv$iv
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          8
        //    50: aload           8
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            101
        //    60: aload           8
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          element$iv$iv
        //    69: aload           element$iv$iv
        //    71: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //    74: astore          it
        //    76: iconst_0       
        //    77: istore          $i$a$-flatMap-AnnotationTypeQualifierResolver$mapConstantToQualifierApplicabilityTypes$1
        //    79: aload_0         /* this */
        //    80: aload           it
        //    82: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver.mapConstantToQualifierApplicabilityTypes:(Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;)Ljava/util/List;
        //    85: checkcast       Ljava/lang/Iterable;
        //    88: astore          list$iv$iv
        //    90: aload           destination$iv$iv
        //    92: aload           list$iv$iv
        //    94: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //    97: pop            
        //    98: goto            50
        //   101: aload           destination$iv$iv
        //   103: checkcast       Ljava/util/List;
        //   106: goto            258
        //   109: aload_2        
        //   110: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/EnumValue;
        //   113: ifeq            255
        //   116: aload_1         /* $this$mapConstantToQualifierApplicabilityTypes */
        //   117: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/EnumValue;
        //   120: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/EnumValue.getEnumEntryName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   123: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.getIdentifier:()Ljava/lang/String;
        //   126: astore_3       
        //   127: aload_3        
        //   128: invokevirtual   java/lang/String.hashCode:()I
        //   131: lookupswitch {
        //          -2024225567: 185
        //          66889946: 172
        //          107598562: 198
        //          446088073: 211
        //          default: 248
        //        }
        //   172: aload_3        
        //   173: ldc_w           "FIELD"
        //   176: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   179: ifeq            248
        //   182: goto            230
        //   185: aload_3        
        //   186: ldc_w           "METHOD"
        //   189: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   192: ifeq            248
        //   195: goto            224
        //   198: aload_3        
        //   199: ldc_w           "TYPE_USE"
        //   202: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   205: ifeq            248
        //   208: goto            242
        //   211: aload_3        
        //   212: ldc_w           "PARAMETER"
        //   215: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   218: ifeq            248
        //   221: goto            236
        //   224: getstatic       kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType.METHOD_RETURN_TYPE:Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType;
        //   227: goto            249
        //   230: getstatic       kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType.FIELD:Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType;
        //   233: goto            249
        //   236: getstatic       kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType.VALUE_PARAMETER:Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType;
        //   239: goto            249
        //   242: getstatic       kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType.TYPE_USE:Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType;
        //   245: goto            249
        //   248: aconst_null    
        //   249: invokestatic    kotlin/collections/CollectionsKt.listOfNotNull:(Ljava/lang/Object;)Ljava/util/List;
        //   252: goto            258
        //   255: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   258: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue<*>;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType;>;
        //    StackMapTable: 00 0F FF 00 32 00 09 07 00 02 00 00 00 00 00 07 00 A3 00 07 00 30 00 00 FF 00 32 00 07 00 00 00 00 00 00 07 00 A3 00 00 FF 00 07 00 03 00 07 00 DF 07 00 DF 00 00 FF 00 3E 00 04 00 00 00 07 01 30 00 00 0C 0C 0C FF 00 0C 00 00 00 00 05 05 05 05 40 07 00 07 05 42 07 00 F5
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
    
    public final boolean getDisabled() {
        return this.disabled;
    }
    
    public AnnotationTypeQualifierResolver(@NotNull final StorageManager storageManager, @NotNull final Jsr305State jsr305State) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(jsr305State, "jsr305State");
        this.jsr305State = jsr305State;
        this.resolvedNicknames = storageManager.createMemoizedFunctionWithNullableValues((Function1<? super ClassDescriptor, ? extends AnnotationDescriptor>)new AnnotationTypeQualifierResolver$resolvedNicknames.AnnotationTypeQualifierResolver$resolvedNicknames$1((AnnotationTypeQualifierResolver)this));
        this.disabled = this.jsr305State.getDisabled();
    }
    
    public enum QualifierApplicabilityType
    {
        METHOD_RETURN_TYPE, 
        VALUE_PARAMETER, 
        FIELD, 
        TYPE_USE;
    }
    
    public static final class TypeQualifierWithApplicability
    {
        private final AnnotationDescriptor typeQualifier;
        private final int applicability;
        
        @NotNull
        public final AnnotationDescriptor component1() {
            return this.typeQualifier;
        }
        
        @NotNull
        public final List<QualifierApplicabilityType> component2() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     3: astore_1       
            //     4: aload_0         /* this */
            //     5: astore_2       
            //     6: iconst_0       
            //     7: istore_3        /* $i$f$filter */
            //     8: aload_1         /* $this$filter$iv */
            //     9: astore          4
            //    11: new             Ljava/util/ArrayList;
            //    14: dup            
            //    15: invokespecial   java/util/ArrayList.<init>:()V
            //    18: checkcast       Ljava/util/Collection;
            //    21: astore          destination$iv$iv
            //    23: iconst_0       
            //    24: istore          $i$f$filterTo
            //    26: aload           $this$filterTo$iv$iv
            //    28: astore          7
            //    30: aload           7
            //    32: arraylength    
            //    33: istore          8
            //    35: iconst_0       
            //    36: istore          9
            //    38: iload           9
            //    40: iload           8
            //    42: if_icmpge       87
            //    45: aload           7
            //    47: iload           9
            //    49: aaload         
            //    50: astore          element$iv$iv
            //    52: aload           element$iv$iv
            //    54: astore          p1
            //    56: iconst_0       
            //    57: istore          $i$a$-unknown-AnnotationTypeQualifierResolver$TypeQualifierWithApplicability$component2$1
            //    59: aload_2        
            //    60: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$TypeQualifierWithApplicability;
            //    63: aload           p1
            //    65: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$TypeQualifierWithApplicability.isApplicableTo:(Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType;)Z
            //    68: ifeq            81
            //    71: aload           destination$iv$iv
            //    73: aload           element$iv$iv
            //    75: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //    80: pop            
            //    81: iinc            9, 1
            //    84: goto            38
            //    87: aload           destination$iv$iv
            //    89: checkcast       Ljava/util/List;
            //    92: areturn        
            //    Signature:
            //  ()Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType;>;
            //    StackMapTable: 00 03 FF 00 26 00 0A 00 00 07 00 02 00 00 07 00 23 00 07 00 25 01 01 00 00 2A FF 00 05 00 06 00 00 00 00 00 07 00 23 00 00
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        
        private final boolean isApplicableTo(final QualifierApplicabilityType elementType) {
            return this.isApplicableConsideringMask(QualifierApplicabilityType.TYPE_USE) || this.isApplicableConsideringMask(elementType);
        }
        
        private final boolean isApplicableConsideringMask(final QualifierApplicabilityType elementType) {
            return (this.applicability & 1 << elementType.ordinal()) != 0x0;
        }
        
        public TypeQualifierWithApplicability(@NotNull final AnnotationDescriptor typeQualifier, final int applicability) {
            Intrinsics.checkParameterIsNotNull(typeQualifier, "typeQualifier");
            this.typeQualifier = typeQualifier;
            this.applicability = applicability;
        }
    }
}
