// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.AnnotationDefaultValue;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.NullDefaultValue;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.StringDefaultValue;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.UtilKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNamesKt;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.utils.ReportLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.Jsr305State;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;

public final class SignatureEnhancement
{
    private final AnnotationTypeQualifierResolver annotationTypeQualifierResolver;
    private final Jsr305State jsr305State;
    
    private final NullabilityQualifierWithMigrationStatus extractNullabilityTypeFromArgument(@NotNull final AnnotationDescriptor $this$extractNullabilityTypeFromArgument) {
        ConstantValue<?> firstArgument;
        if (!((firstArgument = DescriptorUtilsKt.firstArgument($this$extractNullabilityTypeFromArgument)) instanceof EnumValue)) {
            firstArgument = null;
        }
        final EnumValue enumValue2 = (EnumValue)firstArgument;
        if (enumValue2 != null) {
            final EnumValue enumValue = enumValue2;
            final String string = enumValue.getEnumEntryName().asString();
            switch (string.hashCode()) {
                case 73135176: {
                    if (string.equals("MAYBE")) {
                        break;
                    }
                    return null;
                }
                case 74175084: {
                    if (string.equals("NEVER")) {
                        break;
                    }
                    return null;
                }
                case 433141802: {
                    if (string.equals("UNKNOWN")) {
                        return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.FORCE_FLEXIBILITY, false, 2, null);
                    }
                    return null;
                }
                case 1933739535: {
                    if (string.equals("ALWAYS")) {
                        return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, false, 2, null);
                    }
                    return null;
                }
            }
            return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, false, 2, null);
            nullabilityQualifierWithMigrationStatus = null;
            return nullabilityQualifierWithMigrationStatus;
        }
        return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, false, 2, null);
    }
    
    @Nullable
    public final NullabilityQualifierWithMigrationStatus extractNullability(@NotNull final AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkParameterIsNotNull(annotationDescriptor, "annotationDescriptor");
        final NullabilityQualifierWithMigrationStatus nullabilityFromKnownAnnotations = this.extractNullabilityFromKnownAnnotations(annotationDescriptor);
        if (nullabilityFromKnownAnnotations != null) {
            final NullabilityQualifierWithMigrationStatus it = nullabilityFromKnownAnnotations;
            final int n = 0;
            return it;
        }
        final AnnotationDescriptor resolveTypeQualifierAnnotation = this.annotationTypeQualifierResolver.resolveTypeQualifierAnnotation(annotationDescriptor);
        if (resolveTypeQualifierAnnotation == null) {
            return null;
        }
        final AnnotationDescriptor typeQualifierAnnotation = resolveTypeQualifierAnnotation;
        final ReportLevel jsr305State = this.annotationTypeQualifierResolver.resolveJsr305AnnotationState(annotationDescriptor);
        if (jsr305State.isIgnore()) {
            return null;
        }
        final NullabilityQualifierWithMigrationStatus nullabilityFromKnownAnnotations2 = this.extractNullabilityFromKnownAnnotations(typeQualifierAnnotation);
        return (nullabilityFromKnownAnnotations2 != null) ? NullabilityQualifierWithMigrationStatus.copy$default(nullabilityFromKnownAnnotations2, null, jsr305State.isWarning(), 1, null) : null;
    }
    
    private final NullabilityQualifierWithMigrationStatus extractNullabilityFromKnownAnnotations(final AnnotationDescriptor annotationDescriptor) {
        final FqName fqName = annotationDescriptor.getFqName();
        if (fqName != null) {
            final FqName annotationFqName = fqName;
            NullabilityQualifierWithMigrationStatus nullabilityTypeFromArgument;
            final NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = JvmAnnotationNamesKt.getNULLABLE_ANNOTATIONS().contains(annotationFqName) ? (nullabilityTypeFromArgument = new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, false, 2, null)) : (JvmAnnotationNamesKt.getNOT_NULL_ANNOTATIONS().contains(annotationFqName) ? (nullabilityTypeFromArgument = new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, false, 2, null)) : (Intrinsics.areEqual(annotationFqName, JvmAnnotationNamesKt.getJAVAX_NONNULL_ANNOTATION()) ? (nullabilityTypeFromArgument = this.extractNullabilityTypeFromArgument(annotationDescriptor)) : ((Intrinsics.areEqual(annotationFqName, JvmAnnotationNamesKt.getCOMPATQUAL_NULLABLE_ANNOTATION()) && this.jsr305State.getEnableCompatqualCheckerFrameworkAnnotations()) ? (nullabilityTypeFromArgument = new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, false, 2, null)) : ((Intrinsics.areEqual(annotationFqName, JvmAnnotationNamesKt.getCOMPATQUAL_NONNULL_ANNOTATION()) && this.jsr305State.getEnableCompatqualCheckerFrameworkAnnotations()) ? (nullabilityTypeFromArgument = new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, false, 2, null)) : (Intrinsics.areEqual(annotationFqName, JvmAnnotationNamesKt.getANDROIDX_RECENTLY_NON_NULL_ANNOTATION()) ? (nullabilityTypeFromArgument = new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, true)) : (Intrinsics.areEqual(annotationFqName, JvmAnnotationNamesKt.getANDROIDX_RECENTLY_NULLABLE_ANNOTATION()) ? (nullabilityTypeFromArgument = new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, true)) : (nullabilityTypeFromArgument = null)))))));
            NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus2;
            if (nullabilityTypeFromArgument != null) {
                final NullabilityQualifierWithMigrationStatus migrationStatus = nullabilityQualifierWithMigrationStatus;
                final int n = 0;
                nullabilityQualifierWithMigrationStatus2 = ((!migrationStatus.isForWarningOnly() && annotationDescriptor instanceof PossiblyExternalAnnotationDescriptor && ((PossiblyExternalAnnotationDescriptor)annotationDescriptor).isIdeExternalAnnotation()) ? NullabilityQualifierWithMigrationStatus.copy$default(migrationStatus, null, true, 1, null) : migrationStatus);
            }
            else {
                nullabilityQualifierWithMigrationStatus2 = null;
            }
            return nullabilityQualifierWithMigrationStatus2;
        }
        return null;
    }
    
    @NotNull
    public final <D extends CallableMemberDescriptor> Collection<D> enhanceSignatures(@NotNull final LazyJavaResolverContext c, @NotNull final Collection<? extends D> platformSignatures) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "c"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* platformSignatures */
        //     7: ldc             "platformSignatures"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* platformSignatures */
        //    13: checkcast       Ljava/lang/Iterable;
        //    16: astore_3        /* $this$map$iv */
        //    17: iconst_0       
        //    18: istore          $i$f$map
        //    20: aload_3         /* $this$map$iv */
        //    21: astore          5
        //    23: new             Ljava/util/ArrayList;
        //    26: dup            
        //    27: aload_3         /* $this$map$iv */
        //    28: bipush          10
        //    30: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    33: invokespecial   java/util/ArrayList.<init>:(I)V
        //    36: checkcast       Ljava/util/Collection;
        //    39: astore          destination$iv$iv
        //    41: iconst_0       
        //    42: istore          $i$f$mapTo
        //    44: aload           $this$mapTo$iv$iv
        //    46: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    51: astore          8
        //    53: aload           8
        //    55: invokeinterface java/util/Iterator.hasNext:()Z
        //    60: ifeq            108
        //    63: aload           8
        //    65: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    70: astore          item$iv$iv
        //    72: aload           destination$iv$iv
        //    74: aload           item$iv$iv
        //    76: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    79: astore          10
        //    81: astore          12
        //    83: iconst_0       
        //    84: istore          $i$a$-map-SignatureEnhancement$enhanceSignatures$1
        //    86: aload_0         /* this */
        //    87: aload           it
        //    89: aload_1         /* c */
        //    90: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.enhanceSignature:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    93: astore          13
        //    95: aload           12
        //    97: aload           13
        //    99: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   104: pop            
        //   105: goto            53
        //   108: aload           destination$iv$iv
        //   110: checkcast       Ljava/util/List;
        //   113: checkcast       Ljava/util/Collection;
        //   116: areturn        
        //    Signature:
        //  <D::Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;>(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Ljava/util/Collection<+TD;>;)Ljava/util/Collection<TD;>;
        //    StackMapTable: 00 02 FF 00 35 00 09 07 00 02 07 00 DF 00 00 00 00 07 00 D9 00 07 00 E1 00 00 FF 00 36 00 07 00 00 00 00 00 00 07 00 D9 00 00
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
    
    private final <D extends CallableMemberDescriptor> D enhanceSignature(@NotNull final D $this$enhanceSignature, final LazyJavaResolverContext c) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: instanceof      Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor;
        //     4: ifne            9
        //     7: aload_1         /* $this$enhanceSignature */
        //     8: areturn        
        //     9: aload_1         /* $this$enhanceSignature */
        //    10: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor;
        //    13: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor.getKind:()Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //    18: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind.FAKE_OVERRIDE:Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //    21: if_acmpne       56
        //    24: aload_1         /* $this$enhanceSignature */
        //    25: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor;
        //    28: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor.getOriginal:()Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    33: dup            
        //    34: ldc_w           "original"
        //    37: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    40: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getOverriddenDescriptors:()Ljava/util/Collection;
        //    45: invokeinterface java/util/Collection.size:()I
        //    50: iconst_1       
        //    51: if_icmpne       56
        //    54: aload_1         /* $this$enhanceSignature */
        //    55: areturn        
        //    56: aload_2         /* c */
        //    57: aload_1         /* $this$enhanceSignature */
        //    58: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    63: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/ContextKt.copyWithNewDefaultTypeQualifiers:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    66: astore_3        /* memberContext */
        //    67: aload_1         /* $this$enhanceSignature */
        //    68: instanceof      Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor;
        //    71: ifeq            125
        //    74: aload_1         /* $this$enhanceSignature */
        //    75: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor;
        //    78: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor.getGetter:()Lkotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl;
        //    81: dup            
        //    82: ifnull          94
        //    85: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl.isDefault:()Z
        //    88: ifne            125
        //    91: goto            98
        //    94: pop            
        //    95: goto            125
        //    98: aload_1         /* $this$enhanceSignature */
        //    99: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor;
        //   102: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor.getGetter:()Lkotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl;
        //   105: dup            
        //   106: ifnonnull       112
        //   109: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   112: dup            
        //   113: ldc_w           "getter!!"
        //   116: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   119: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   122: goto            126
        //   125: aload_1         /* $this$enhanceSignature */
        //   126: astore          annotationOwnerForMember
        //   128: aload_1         /* $this$enhanceSignature */
        //   129: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor;
        //   132: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor.getExtensionReceiverParameter:()Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   137: ifnull          214
        //   140: aload_0         /* this */
        //   141: aload_1         /* $this$enhanceSignature */
        //   142: aload           annotationOwnerForMember
        //   144: astore          6
        //   146: astore          22
        //   148: astore          21
        //   150: iconst_0       
        //   151: istore          $i$f$safeAs
        //   153: aload           $this$safeAs$iv
        //   155: dup            
        //   156: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   159: ifne            164
        //   162: pop            
        //   163: aconst_null    
        //   164: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   167: astore          23
        //   169: aload           21
        //   171: aload           22
        //   173: aload           23
        //   175: dup            
        //   176: ifnull          193
        //   179: getstatic       kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER:Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor$UserDataKey;
        //   182: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getUserData:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor$UserDataKey;)Ljava/lang/Object;
        //   187: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   190: goto            195
        //   193: pop            
        //   194: aconst_null    
        //   195: aload_3         /* memberContext */
        //   196: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$enhanceSignature$receiverTypeEnhancement$1.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$enhanceSignature$receiverTypeEnhancement$1;
        //   199: checkcast       Lkotlin/jvm/functions/Function1;
        //   202: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.partsForValueParameter:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/jvm/functions/Function1;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts;
        //   205: aconst_null    
        //   206: iconst_1       
        //   207: aconst_null    
        //   208: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.enhance$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$PartEnhancementResult;
        //   211: goto            215
        //   214: aconst_null    
        //   215: astore          receiverTypeEnhancement
        //   217: aload_1         /* $this$enhanceSignature */
        //   218: dup            
        //   219: instanceof      Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor;
        //   222: ifne            227
        //   225: pop            
        //   226: aconst_null    
        //   227: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor;
        //   230: dup            
        //   231: ifnull          325
        //   234: astore          7
        //   236: iconst_0       
        //   237: istore          8
        //   239: iconst_0       
        //   240: istore          9
        //   242: aload           7
        //   244: astore          $this$run
        //   246: iconst_0       
        //   247: istore          $i$a$-run-SignatureEnhancement$enhanceSignature$predefinedEnhancementInfo$1
        //   249: getstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
        //   252: aload           $this$run
        //   254: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   257: dup            
        //   258: ifnonnull       272
        //   261: new             Lkotlin/TypeCastException;
        //   264: dup            
        //   265: ldc_w           "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
        //   268: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   271: athrow         
        //   272: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   275: aload           $this$run
        //   277: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   280: iconst_0       
        //   281: iconst_0       
        //   282: iconst_3       
        //   283: aconst_null    
        //   284: invokestatic    kotlin/reflect/jvm/internal/impl/load/kotlin/MethodSignatureMappingKt.computeJvmDescriptor$default:(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;ZZILjava/lang/Object;)Ljava/lang/String;
        //   287: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.signature:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/lang/String;)Ljava/lang/String;
        //   290: dup            
        //   291: ifnull          325
        //   294: astore          7
        //   296: iconst_0       
        //   297: istore          8
        //   299: iconst_0       
        //   300: istore          9
        //   302: aload           7
        //   304: astore          signature
        //   306: iconst_0       
        //   307: istore          $i$a$-let-SignatureEnhancement$enhanceSignature$predefinedEnhancementInfo$2
        //   309: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt.getPREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE:()Ljava/util/Map;
        //   312: aload           signature
        //   314: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   319: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo;
        //   322: goto            327
        //   325: pop            
        //   326: aconst_null    
        //   327: astore          predefinedEnhancementInfo
        //   329: aload           predefinedEnhancementInfo
        //   331: dup            
        //   332: ifnull          488
        //   335: astore          7
        //   337: iconst_0       
        //   338: istore          8
        //   340: iconst_0       
        //   341: istore          9
        //   343: aload           7
        //   345: astore          it
        //   347: iconst_0       
        //   348: istore          $i$a$-let-SignatureEnhancement$enhanceSignature$1
        //   350: aload           it
        //   352: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.getParametersInfo:()Ljava/util/List;
        //   355: invokeinterface java/util/List.size:()I
        //   360: aload_1         /* $this$enhanceSignature */
        //   361: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor;
        //   364: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor.getValueParameters:()Ljava/util/List;
        //   369: invokeinterface java/util/List.size:()I
        //   374: if_icmpne       381
        //   377: iconst_1       
        //   378: goto            382
        //   381: iconst_0       
        //   382: istore          12
        //   384: iconst_0       
        //   385: istore          13
        //   387: getstatic       kotlin/_Assertions.ENABLED:Z
        //   390: ifeq            484
        //   393: iload           12
        //   395: ifne            484
        //   398: iconst_0       
        //   399: istore          $i$a$-assert-SignatureEnhancement$enhanceSignature$1$1
        //   401: new             Ljava/lang/StringBuilder;
        //   404: dup            
        //   405: invokespecial   java/lang/StringBuilder.<init>:()V
        //   408: ldc_w           "Predefined enhancement info for "
        //   411: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   414: aload_1         /* $this$enhanceSignature */
        //   415: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   418: ldc_w           " has "
        //   421: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   424: aload           it
        //   426: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.getParametersInfo:()Ljava/util/List;
        //   429: invokeinterface java/util/List.size:()I
        //   434: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   437: ldc_w           ", but "
        //   440: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   443: aload_1         /* $this$enhanceSignature */
        //   444: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor;
        //   447: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor.getValueParameters:()Ljava/util/List;
        //   452: invokeinterface java/util/List.size:()I
        //   457: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   460: ldc_w           " expected"
        //   463: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   466: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   469: astore          null
        //   471: new             Ljava/lang/AssertionError;
        //   474: dup            
        //   475: aload           14
        //   477: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   480: checkcast       Ljava/lang/Throwable;
        //   483: athrow         
        //   484: nop            
        //   485: goto            489
        //   488: pop            
        //   489: aload           annotationOwnerForMember
        //   491: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getValueParameters:()Ljava/util/List;
        //   496: dup            
        //   497: ldc_w           "annotationOwnerForMember.valueParameters"
        //   500: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   503: checkcast       Ljava/lang/Iterable;
        //   506: astore          $this$map$iv
        //   508: iconst_0       
        //   509: istore          $i$f$map
        //   511: aload           $this$map$iv
        //   513: astore          10
        //   515: new             Ljava/util/ArrayList;
        //   518: dup            
        //   519: aload           $this$map$iv
        //   521: bipush          10
        //   523: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   526: invokespecial   java/util/ArrayList.<init>:(I)V
        //   529: checkcast       Ljava/util/Collection;
        //   532: astore          destination$iv$iv
        //   534: iconst_0       
        //   535: istore          $i$f$mapTo
        //   537: aload           $this$mapTo$iv$iv
        //   539: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   544: astore          13
        //   546: aload           13
        //   548: invokeinterface java/util/Iterator.hasNext:()Z
        //   553: ifeq            755
        //   556: aload           13
        //   558: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   563: astore          item$iv$iv
        //   565: aload           destination$iv$iv
        //   567: aload           item$iv$iv
        //   569: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   572: astore          15
        //   574: astore          21
        //   576: iconst_0       
        //   577: istore          $i$a$-map-SignatureEnhancement$enhanceSignature$valueParameterEnhancements$1
        //   579: aload_0         /* this */
        //   580: aload_1         /* $this$enhanceSignature */
        //   581: aload           p
        //   583: aload_3         /* memberContext */
        //   584: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$enhanceSignature$valueParameterEnhancements$1$enhancementResult$1;
        //   587: dup            
        //   588: aload           p
        //   590: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$enhanceSignature$valueParameterEnhancements$1$enhancementResult$1.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;)V
        //   593: checkcast       Lkotlin/jvm/functions/Function1;
        //   596: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.partsForValueParameter:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/jvm/functions/Function1;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts;
        //   599: aload           predefinedEnhancementInfo
        //   601: dup            
        //   602: ifnull          628
        //   605: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.getParametersInfo:()Ljava/util/List;
        //   608: dup            
        //   609: ifnull          628
        //   612: aload           p
        //   614: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getIndex:()I
        //   619: invokestatic    kotlin/collections/CollectionsKt.getOrNull:(Ljava/util/List;I)Ljava/lang/Object;
        //   622: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
        //   625: goto            630
        //   628: pop            
        //   629: aconst_null    
        //   630: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.enhance:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$PartEnhancementResult;
        //   633: astore          enhancementResult
        //   635: aload           enhancementResult
        //   637: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$PartEnhancementResult.getWereChanges:()Z
        //   640: ifeq            651
        //   643: aload           enhancementResult
        //   645: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$PartEnhancementResult.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   648: goto            672
        //   651: aload           p
        //   653: dup            
        //   654: ldc_w           "p"
        //   657: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   660: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   665: dup            
        //   666: ldc_w           "p.type"
        //   669: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   672: astore          actualType
        //   674: aload_0         /* this */
        //   675: aload           p
        //   677: dup            
        //   678: ldc_w           "p"
        //   681: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   684: aload           actualType
        //   686: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.hasDefaultValueInAnnotation:(Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   689: istore          hasDefaultValue
        //   691: aload           enhancementResult
        //   693: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$PartEnhancementResult.getWereChanges:()Z
        //   696: ifne            711
        //   699: iload           hasDefaultValue
        //   701: aload           p
        //   703: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.declaresDefaultValue:()Z
        //   708: if_icmpeq       715
        //   711: iconst_1       
        //   712: goto            716
        //   715: iconst_0       
        //   716: istore          wereChanges
        //   718: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$ValueParameterEnhancementResult;
        //   721: dup            
        //   722: aload           enhancementResult
        //   724: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$PartEnhancementResult.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   727: iload           hasDefaultValue
        //   729: iload           wereChanges
        //   731: aload           enhancementResult
        //   733: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$PartEnhancementResult.getContainsFunctionN:()Z
        //   736: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$ValueParameterEnhancementResult.<init>:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;ZZZ)V
        //   739: nop            
        //   740: astore          22
        //   742: aload           21
        //   744: aload           22
        //   746: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   751: pop            
        //   752: goto            546
        //   755: aload           destination$iv$iv
        //   757: checkcast       Ljava/util/List;
        //   760: astore          valueParameterEnhancements
        //   762: aload_0         /* this */
        //   763: aload_1         /* $this$enhanceSignature */
        //   764: aload           annotationOwnerForMember
        //   766: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;
        //   769: iconst_1       
        //   770: aload_3         /* memberContext */
        //   771: aload_1         /* $this$enhanceSignature */
        //   772: astore          9
        //   774: astore          25
        //   776: istore          24
        //   778: astore          23
        //   780: astore          22
        //   782: astore          21
        //   784: iconst_0       
        //   785: istore          $i$f$safeAs
        //   787: aload           $this$safeAs$iv
        //   789: dup            
        //   790: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   793: ifne            798
        //   796: pop            
        //   797: aconst_null    
        //   798: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   801: astore          26
        //   803: aload           21
        //   805: aload           22
        //   807: aload           23
        //   809: iload           24
        //   811: aload           25
        //   813: aload           26
        //   815: dup            
        //   816: ifnull          829
        //   819: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JavaDescriptorUtilKt.isJavaField:(Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)Z
        //   822: iconst_1       
        //   823: if_icmpne       839
        //   826: goto            833
        //   829: pop            
        //   830: goto            839
        //   833: getstatic       kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType.FIELD:Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType;
        //   836: goto            842
        //   839: getstatic       kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType.METHOD_RETURN_TYPE:Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType;
        //   842: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$enhanceSignature$returnTypeEnhancement$1.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$enhanceSignature$returnTypeEnhancement$1;
        //   845: checkcast       Lkotlin/jvm/functions/Function1;
        //   848: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.parts:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;ZLkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType;Lkotlin/jvm/functions/Function1;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts;
        //   851: aload           predefinedEnhancementInfo
        //   853: dup            
        //   854: ifnull          863
        //   857: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.getReturnTypeInfo:()Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
        //   860: goto            865
        //   863: pop            
        //   864: aconst_null    
        //   865: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.enhance:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$PartEnhancementResult;
        //   868: astore          returnTypeEnhancement
        //   870: aload           receiverTypeEnhancement
        //   872: dup            
        //   873: ifnull          886
        //   876: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$PartEnhancementResult.getContainsFunctionN:()Z
        //   879: iconst_1       
        //   880: if_icmpeq       984
        //   883: goto            887
        //   886: pop            
        //   887: aload           returnTypeEnhancement
        //   889: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$PartEnhancementResult.getContainsFunctionN:()Z
        //   892: ifne            984
        //   895: aload           valueParameterEnhancements
        //   897: checkcast       Ljava/lang/Iterable;
        //   900: astore          $this$any$iv
        //   902: iconst_0       
        //   903: istore          $i$f$any
        //   905: aload           $this$any$iv
        //   907: instanceof      Ljava/util/Collection;
        //   910: ifeq            930
        //   913: aload           $this$any$iv
        //   915: checkcast       Ljava/util/Collection;
        //   918: invokeinterface java/util/Collection.isEmpty:()Z
        //   923: ifeq            930
        //   926: iconst_0       
        //   927: goto            981
        //   930: aload           $this$any$iv
        //   932: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   937: astore          12
        //   939: aload           12
        //   941: invokeinterface java/util/Iterator.hasNext:()Z
        //   946: ifeq            980
        //   949: aload           12
        //   951: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   956: astore          element$iv
        //   958: aload           element$iv
        //   960: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$ValueParameterEnhancementResult;
        //   963: astore          it
        //   965: iconst_0       
        //   966: istore          $i$a$-any-SignatureEnhancement$enhanceSignature$containsFunctionN$1
        //   968: aload           it
        //   970: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$ValueParameterEnhancementResult.getContainsFunctionN:()Z
        //   973: ifeq            939
        //   976: iconst_1       
        //   977: goto            981
        //   980: iconst_0       
        //   981: ifeq            988
        //   984: iconst_1       
        //   985: goto            989
        //   988: iconst_0       
        //   989: istore          containsFunctionN
        //   991: aload           receiverTypeEnhancement
        //   993: dup            
        //   994: ifnull          1007
        //   997: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$PartEnhancementResult.getWereChanges:()Z
        //  1000: iconst_1       
        //  1001: if_icmpeq       1110
        //  1004: goto            1008
        //  1007: pop            
        //  1008: aload           returnTypeEnhancement
        //  1010: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$PartEnhancementResult.getWereChanges:()Z
        //  1013: ifne            1110
        //  1016: aload           valueParameterEnhancements
        //  1018: checkcast       Ljava/lang/Iterable;
        //  1021: astore          $this$any$iv
        //  1023: iconst_0       
        //  1024: istore          $i$f$any
        //  1026: aload           $this$any$iv
        //  1028: instanceof      Ljava/util/Collection;
        //  1031: ifeq            1051
        //  1034: aload           $this$any$iv
        //  1036: checkcast       Ljava/util/Collection;
        //  1039: invokeinterface java/util/Collection.isEmpty:()Z
        //  1044: ifeq            1051
        //  1047: iconst_0       
        //  1048: goto            1102
        //  1051: aload           $this$any$iv
        //  1053: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1058: astore          12
        //  1060: aload           12
        //  1062: invokeinterface java/util/Iterator.hasNext:()Z
        //  1067: ifeq            1101
        //  1070: aload           12
        //  1072: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1077: astore          element$iv
        //  1079: aload           element$iv
        //  1081: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$ValueParameterEnhancementResult;
        //  1084: astore          it
        //  1086: iconst_0       
        //  1087: istore          $i$a$-any-SignatureEnhancement$enhanceSignature$2
        //  1089: aload           it
        //  1091: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$ValueParameterEnhancementResult.getWereChanges:()Z
        //  1094: ifeq            1060
        //  1097: iconst_1       
        //  1098: goto            1102
        //  1101: iconst_0       
        //  1102: ifne            1110
        //  1105: iload           containsFunctionN
        //  1107: ifeq            1314
        //  1110: iload           containsFunctionN
        //  1112: ifeq            1135
        //  1115: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/deprecation/DeprecationKt.getDEPRECATED_FUNCTION_KEY:()Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor$UserDataKey;
        //  1118: new             Lkotlin/reflect/jvm/internal/impl/load/java/DeprecationCausedByFunctionN;
        //  1121: dup            
        //  1122: aload_1         /* $this$enhanceSignature */
        //  1123: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //  1126: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/DeprecationCausedByFunctionN.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)V
        //  1129: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1132: goto            1136
        //  1135: aconst_null    
        //  1136: astore          additionalUserData
        //  1138: aload_1         /* $this$enhanceSignature */
        //  1139: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor;
        //  1142: aload           receiverTypeEnhancement
        //  1144: dup            
        //  1145: ifnull          1154
        //  1148: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$PartEnhancementResult.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //  1151: goto            1156
        //  1154: pop            
        //  1155: aconst_null    
        //  1156: aload           valueParameterEnhancements
        //  1158: checkcast       Ljava/lang/Iterable;
        //  1161: astore          11
        //  1163: astore          22
        //  1165: astore          21
        //  1167: iconst_0       
        //  1168: istore          $i$f$map
        //  1170: aload           $this$map$iv
        //  1172: astore          13
        //  1174: new             Ljava/util/ArrayList;
        //  1177: dup            
        //  1178: aload           $this$map$iv
        //  1180: bipush          10
        //  1182: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //  1185: invokespecial   java/util/ArrayList.<init>:(I)V
        //  1188: checkcast       Ljava/util/Collection;
        //  1191: astore          destination$iv$iv
        //  1193: iconst_0       
        //  1194: istore          $i$f$mapTo
        //  1196: aload           $this$mapTo$iv$iv
        //  1198: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1203: astore          16
        //  1205: aload           16
        //  1207: invokeinterface java/util/Iterator.hasNext:()Z
        //  1212: ifeq            1270
        //  1215: aload           16
        //  1217: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1222: astore          item$iv$iv
        //  1224: aload           destination$iv$iv
        //  1226: aload           item$iv$iv
        //  1228: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$ValueParameterEnhancementResult;
        //  1231: astore          18
        //  1233: astore          23
        //  1235: iconst_0       
        //  1236: istore          $i$a$-map-SignatureEnhancement$enhanceSignature$3
        //  1238: new             Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/ValueParameterData;
        //  1241: dup            
        //  1242: aload           it
        //  1244: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$ValueParameterEnhancementResult.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //  1247: aload           it
        //  1249: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$ValueParameterEnhancementResult.getHasDefaultValue:()Z
        //  1252: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/descriptors/ValueParameterData.<init>:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Z)V
        //  1255: astore          24
        //  1257: aload           23
        //  1259: aload           24
        //  1261: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //  1266: pop            
        //  1267: goto            1205
        //  1270: aload           destination$iv$iv
        //  1272: checkcast       Ljava/util/List;
        //  1275: astore          23
        //  1277: aload           21
        //  1279: aload           22
        //  1281: aload           23
        //  1283: aload           returnTypeEnhancement
        //  1285: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$PartEnhancementResult.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //  1288: aload           additionalUserData
        //  1290: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor.enhance:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/Pair;)Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor;
        //  1295: dup            
        //  1296: ifnonnull       1310
        //  1299: new             Lkotlin/TypeCastException;
        //  1302: dup            
        //  1303: ldc_w           "null cannot be cast to non-null type D"
        //  1306: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //  1309: athrow         
        //  1310: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //  1313: areturn        
        //  1314: aload_1         /* $this$enhanceSignature */
        //  1315: areturn        
        //    Signature:
        //  <D::Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;>(TD;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)TD;
        //    StackMapTable: 00 3D 09 2E FF 00 25 00 04 07 00 02 07 00 EA 00 07 00 DF 00 01 07 01 2B 03 4D 07 01 2B 0C 40 07 00 EA FF 00 25 00 17 07 00 02 07 00 EA 00 07 00 DF 07 00 EA 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 07 00 EA 00 01 07 00 EA FF 00 1C 00 05 07 00 02 07 00 EA 00 07 00 DF 07 00 EA 00 03 07 00 02 07 00 EA 07 01 3A FF 00 01 00 05 07 00 02 07 00 EA 00 07 00 DF 07 00 EA 00 03 07 00 02 07 00 EA 07 01 46 12 40 07 00 0A FF 00 0B 00 06 07 00 02 07 00 EA 00 07 00 DF 07 00 EA 07 00 0A 00 01 07 00 EA FF 00 2C 00 0B 07 00 02 07 00 EA 00 07 00 DF 07 00 EA 07 00 0A 00 00 00 00 07 01 3C 00 02 07 01 56 07 01 66 FF 00 34 00 06 07 00 02 07 00 EA 00 07 00 DF 07 00 EA 07 00 0A 00 01 07 00 04 41 07 01 80 FF 00 35 00 0B 07 00 02 07 00 EA 00 07 00 DF 07 00 EA 07 00 0A 07 01 80 00 00 00 07 01 80 00 00 40 01 FF 00 65 00 07 07 00 02 07 00 EA 00 07 00 DF 07 00 EA 07 00 0A 07 01 80 00 00 43 07 01 80 00 FF 00 38 00 0E 07 00 02 07 00 EA 00 07 00 DF 07 00 EA 07 00 0A 07 01 80 00 00 00 00 07 00 D9 00 07 00 E1 00 00 FF 00 51 00 16 07 00 02 07 00 EA 00 07 00 DF 07 00 EA 07 00 0A 07 01 80 00 00 00 00 07 00 D9 00 07 00 E1 00 07 01 46 00 00 00 00 00 07 00 D9 00 02 07 00 07 07 00 04 FF 00 01 00 16 07 00 02 07 00 EA 00 07 00 DF 07 00 EA 07 00 0A 07 01 80 00 00 00 00 07 00 D9 00 07 00 E1 00 07 01 46 00 00 00 00 00 07 00 D9 00 02 07 00 07 07 01 BE FF 00 14 00 16 07 00 02 07 00 EA 00 07 00 DF 07 00 EA 07 00 0A 07 01 80 00 00 00 00 07 00 D9 00 07 00 E1 00 07 01 46 00 07 00 0A 00 00 00 07 00 D9 00 00 54 07 01 D0 FF 00 26 00 16 07 00 02 07 00 EA 00 07 00 DF 07 00 EA 07 00 0A 07 01 80 00 00 00 00 07 00 D9 00 07 00 E1 00 00 00 07 00 0A 00 01 00 07 00 D9 00 00 03 40 01 FF 00 26 00 0C 07 00 02 07 00 EA 00 07 00 DF 07 00 EA 07 00 0A 07 01 80 00 00 00 00 07 00 D9 00 00 FF 00 2A 00 1A 00 07 00 EA 00 00 00 07 00 0A 07 01 80 07 00 93 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 07 00 EA 07 01 DF 01 07 00 DF 00 01 07 00 EA FF 00 1E 00 08 00 07 00 EA 00 00 00 07 00 0A 07 01 80 07 00 93 00 06 07 00 02 07 00 EA 07 01 DF 01 07 00 DF 07 01 E1 FF 00 03 00 08 00 07 00 EA 00 00 00 07 00 0A 07 01 80 07 00 93 00 05 07 00 02 07 00 EA 07 01 DF 01 07 00 DF FF 00 05 00 08 00 07 00 EA 00 00 00 07 00 0A 07 01 80 07 00 93 00 05 07 00 02 07 00 EA 07 01 DF 01 07 00 DF FF 00 02 00 08 00 07 00 EA 00 00 00 07 00 0A 07 01 80 07 00 93 00 06 07 00 02 07 00 EA 07 01 DF 01 07 00 DF 07 01 E9 FF 00 14 00 08 00 07 00 EA 00 00 00 07 00 0A 00 07 00 93 00 02 07 00 07 07 01 80 FF 00 01 00 08 00 07 00 EA 00 00 00 07 00 0A 00 07 00 93 00 02 07 00 07 07 01 BE FF 00 14 00 09 00 07 00 EA 00 00 00 07 00 0A 00 07 00 93 07 00 0A 00 01 07 00 0A 00 FD 00 2A 00 07 00 CC FF 00 08 00 0D 00 07 00 EA 00 00 00 07 00 0A 00 07 00 93 07 00 0A 00 00 00 07 00 E1 00 00 FF 00 28 00 09 00 07 00 EA 00 00 00 07 00 0A 00 07 00 93 07 00 0A 00 00 40 01 02 03 40 01 FF 00 11 00 0A 00 07 00 EA 00 00 00 07 00 0A 00 07 00 93 07 00 0A 01 00 01 07 00 0A 00 FC 00 2A 07 00 CC FF 00 08 00 0D 00 07 00 EA 00 00 00 07 00 0A 00 07 00 93 07 00 0A 01 00 00 07 00 E1 00 00 F8 00 28 40 01 07 FA 00 18 40 07 02 13 FF 00 11 00 0B 00 00 00 00 00 00 00 07 00 93 07 00 0A 00 07 02 13 00 02 07 00 FF 07 00 0A FF 00 01 00 0B 00 00 00 00 00 00 00 07 00 93 07 00 0A 00 07 02 13 00 02 07 00 FF 07 01 D0 FF 00 30 00 17 00 00 00 00 00 00 00 00 07 00 0A 00 07 02 13 00 00 00 07 00 D9 00 07 00 E1 00 00 00 00 07 00 FF 07 01 D0 00 00 FF 00 40 00 17 00 00 00 00 00 00 00 00 07 00 0A 00 07 02 13 00 00 00 07 00 D9 00 00 00 00 00 00 07 00 FF 07 01 D0 00 00 FF 00 27 00 00 00 01 07 00 FF FD 00 03 00 07 00 EA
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
    
    private final boolean hasDefaultValueInAnnotation(@NotNull final ValueParameterDescriptor $this$hasDefaultValueInAnnotation, final KotlinType type) {
        final AnnotationDefaultValue defaultValueFromAnnotation;
        final AnnotationDefaultValue defaultValue = defaultValueFromAnnotation = UtilKt.getDefaultValueFromAnnotation($this$hasDefaultValueInAnnotation);
        boolean b;
        if (defaultValueFromAnnotation instanceof StringDefaultValue) {
            b = (UtilsKt.lexicalCastFrom(type, ((StringDefaultValue)defaultValue).getValue()) != null);
        }
        else if (Intrinsics.areEqual(defaultValueFromAnnotation, NullDefaultValue.INSTANCE)) {
            b = TypeUtils.acceptsNullable(type);
        }
        else {
            if (defaultValueFromAnnotation != null) {
                throw new NoWhenBranchMatchedException();
            }
            b = $this$hasDefaultValueInAnnotation.declaresDefaultValue();
        }
        return b && $this$hasDefaultValueInAnnotation.getOverriddenDescriptors().isEmpty();
    }
    
    private final SignatureParts partsForValueParameter(@NotNull final CallableMemberDescriptor $this$partsForValueParameter, final ValueParameterDescriptor parameterDescriptor, final LazyJavaResolverContext methodContext, final Function1<? super CallableMemberDescriptor, ? extends KotlinType> collector) {
        SignatureEnhancement signatureEnhancement = this;
        CallableMemberDescriptor callableMemberDescriptor = $this$partsForValueParameter;
        final Annotated annotated = parameterDescriptor;
        final boolean b = false;
        if (parameterDescriptor != null) {
            final ValueParameterDescriptor it = parameterDescriptor;
            final int n = 0;
            final LazyJavaResolverContext copyWithNewDefaultTypeQualifiers = ContextKt.copyWithNewDefaultTypeQualifiers(methodContext, it.getAnnotations());
            signatureEnhancement = this;
            callableMemberDescriptor = $this$partsForValueParameter;
            final LazyJavaResolverContext lazyJavaResolverContext;
            if ((lazyJavaResolverContext = copyWithNewDefaultTypeQualifiers) != null) {
                return signatureEnhancement.parts(callableMemberDescriptor, annotated, b, lazyJavaResolverContext, AnnotationTypeQualifierResolver.QualifierApplicabilityType.VALUE_PARAMETER, collector);
            }
        }
        LazyJavaResolverContext lazyJavaResolverContext = methodContext;
        return signatureEnhancement.parts(callableMemberDescriptor, annotated, b, lazyJavaResolverContext, AnnotationTypeQualifierResolver.QualifierApplicabilityType.VALUE_PARAMETER, collector);
    }
    
    private final SignatureParts parts(@NotNull final CallableMemberDescriptor $this$parts, final Annotated typeContainer, final boolean isCovariant, final LazyJavaResolverContext containerContext, final AnnotationTypeQualifierResolver.QualifierApplicabilityType containerApplicabilityType, final Function1<? super CallableMemberDescriptor, ? extends KotlinType> collector) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_2         /* typeContainer */
        //     2: aload           collector
        //     4: aload_1         /* $this$parts */
        //     5: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    10: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    13: aload_1         /* $this$parts */
        //    14: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getOverriddenDescriptors:()Ljava/util/Collection;
        //    19: dup            
        //    20: ldc_w           "this.overriddenDescriptors"
        //    23: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    26: checkcast       Ljava/lang/Iterable;
        //    29: astore          7
        //    31: astore          20
        //    33: astore          19
        //    35: astore          18
        //    37: iconst_0       
        //    38: istore          $i$f$map
        //    40: aload           $this$map$iv
        //    42: astore          9
        //    44: new             Ljava/util/ArrayList;
        //    47: dup            
        //    48: aload           $this$map$iv
        //    50: bipush          10
        //    52: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    55: invokespecial   java/util/ArrayList.<init>:(I)V
        //    58: checkcast       Ljava/util/Collection;
        //    61: astore          destination$iv$iv
        //    63: iconst_0       
        //    64: istore          $i$f$mapTo
        //    66: aload           $this$mapTo$iv$iv
        //    68: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    73: astore          12
        //    75: aload           12
        //    77: invokeinterface java/util/Iterator.hasNext:()Z
        //    82: ifeq            142
        //    85: aload           12
        //    87: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    92: astore          item$iv$iv
        //    94: aload           destination$iv$iv
        //    96: aload           item$iv$iv
        //    98: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   101: astore          14
        //   103: astore          21
        //   105: iconst_0       
        //   106: istore          $i$a$-map-SignatureEnhancement$parts$1
        //   108: aload           collector
        //   110: aload           it
        //   112: dup            
        //   113: ldc_w           "it"
        //   116: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   119: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   124: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   127: astore          22
        //   129: aload           21
        //   131: aload           22
        //   133: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   138: pop            
        //   139: goto            75
        //   142: aload           destination$iv$iv
        //   144: checkcast       Ljava/util/List;
        //   147: astore          21
        //   149: aload           18
        //   151: aload           19
        //   153: aload           20
        //   155: aload           21
        //   157: checkcast       Ljava/util/Collection;
        //   160: iload_3         /* isCovariant */
        //   161: aload           containerContext
        //   163: aload           collector
        //   165: aload_1         /* $this$parts */
        //   166: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   171: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   174: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   177: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/ContextKt.copyWithNewDefaultTypeQualifiers:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   180: aload           containerApplicabilityType
        //   182: astore          23
        //   184: astore          24
        //   186: istore          25
        //   188: astore          26
        //   190: astore          27
        //   192: astore          28
        //   194: astore          29
        //   196: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts;
        //   199: dup            
        //   200: aload           29
        //   202: aload           28
        //   204: aload           27
        //   206: aload           26
        //   208: iload           25
        //   210: aload           24
        //   212: aload           23
        //   214: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/Collection;ZLkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType;)V
        //   217: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;ZLkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver$QualifierApplicabilityType;Lkotlin/jvm/functions/Function1<-Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;+Lkotlin/reflect/jvm/internal/impl/types/KotlinType;>;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts;
        //    StackMapTable: 00 02 FF 00 4B 00 15 00 07 00 EA 00 01 07 00 DF 07 01 E9 07 01 4C 00 00 00 07 00 D9 00 07 00 E1 00 00 00 00 00 07 00 02 07 01 DF 07 01 D0 00 00 FF 00 42 00 15 00 07 00 EA 00 01 07 00 DF 07 01 E9 07 01 4C 00 00 00 07 00 D9 00 00 00 00 00 00 00 07 00 02 07 01 DF 07 01 D0 00 00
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
    
    public SignatureEnhancement(@NotNull final AnnotationTypeQualifierResolver annotationTypeQualifierResolver, @NotNull final Jsr305State jsr305State) {
        Intrinsics.checkParameterIsNotNull(annotationTypeQualifierResolver, "annotationTypeQualifierResolver");
        Intrinsics.checkParameterIsNotNull(jsr305State, "jsr305State");
        this.annotationTypeQualifierResolver = annotationTypeQualifierResolver;
        this.jsr305State = jsr305State;
    }
    
    private final class SignatureParts
    {
        private final Annotated typeContainer;
        private final KotlinType fromOverride;
        private final Collection<KotlinType> fromOverridden;
        private final boolean isCovariant;
        private final LazyJavaResolverContext containerContext;
        private final AnnotationTypeQualifierResolver.QualifierApplicabilityType containerApplicabilityType;
        
        private final boolean isForVarargParameter() {
            final Object $this$safeAs$iv = this.typeContainer;
            final int $i$f$safeAs = 0;
            Object o;
            if (!((o = $this$safeAs$iv) instanceof ValueParameterDescriptor)) {
                o = null;
            }
            final ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor)o;
            return ((valueParameterDescriptor != null) ? valueParameterDescriptor.getVarargElementType() : null) != null;
        }
        
        @NotNull
        public final PartEnhancementResult enhance(@Nullable final TypeEnhancementInfo predefined) {
            final Function1 qualifiers = this.computeIndexedQualifiersForOverride();
            Function1 function1;
            if (predefined != null) {
                final TypeEnhancementInfo it = predefined;
                final int n = 0;
                function1 = new Function1<Integer, JavaTypeQualifiers>(predefined, qualifiers) {
                    @NotNull
                    public final JavaTypeQualifiers invoke(final int index) {
                        JavaTypeQualifiers javaTypeQualifiers;
                        if ((javaTypeQualifiers = this.$predefined$inlined.getMap().get(index)) == null) {
                            javaTypeQualifiers = this.$qualifiers$inlined.invoke(index);
                        }
                        return javaTypeQualifiers;
                    }
                };
            }
            else {
                function1 = null;
            }
            final Function1 qualifiersWithPredefined = function1;
            final boolean containsFunctionN = TypeUtils.contains(this.fromOverride, (Function1<UnwrappedType, Boolean>)SignatureEnhancement$SignatureParts$enhance$containsFunctionN.SignatureEnhancement$SignatureParts$enhance$containsFunctionN$1.INSTANCE);
            final KotlinType fromOverride = this.fromOverride;
            Function1 qualifiers2;
            if ((qualifiers2 = qualifiersWithPredefined) == null) {
                qualifiers2 = qualifiers;
            }
            final KotlinType enhance = TypeEnhancementKt.enhance(fromOverride, qualifiers2);
            PartEnhancementResult partEnhancementResult;
            if (enhance != null) {
                final KotlinType enhanced = enhance;
                final int n2 = 0;
                partEnhancementResult = new PartEnhancementResult(enhanced, true, containsFunctionN);
            }
            else {
                partEnhancementResult = new PartEnhancementResult(this.fromOverride, false, containsFunctionN);
            }
            return partEnhancementResult;
        }
        
        private final JavaTypeQualifiers extractQualifiers(@NotNull final KotlinType $this$extractQualifiers) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokestatic    kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.isFlexible:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
            //     4: ifeq            46
            //     7: aload_1         /* $this$extractQualifiers */
            //     8: invokestatic    kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.asFlexibleType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/FlexibleType;
            //    11: astore          5
            //    13: iconst_0       
            //    14: istore          6
            //    16: iconst_0       
            //    17: istore          7
            //    19: aload           5
            //    21: astore          it
            //    23: iconst_0       
            //    24: istore          $i$a$-let-SignatureEnhancement$SignatureParts$extractQualifiers$1
            //    26: new             Lkotlin/Pair;
            //    29: dup            
            //    30: aload           it
            //    32: invokevirtual   kotlin/reflect/jvm/internal/impl/types/FlexibleType.getLowerBound:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //    35: aload           it
            //    37: invokevirtual   kotlin/reflect/jvm/internal/impl/types/FlexibleType.getUpperBound:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //    40: invokespecial   kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
            //    43: goto            55
            //    46: new             Lkotlin/Pair;
            //    49: dup            
            //    50: aload_1         /* $this$extractQualifiers */
            //    51: aload_1         /* $this$extractQualifiers */
            //    52: invokespecial   kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
            //    55: astore          4
            //    57: aload           4
            //    59: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
            //    62: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    65: astore_2       
            //    66: aload           4
            //    68: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
            //    71: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    74: astore_3        /* upper */
            //    75: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
            //    78: astore          mapping
            //    80: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
            //    83: dup            
            //    84: nop            
            //    85: aload_2         /* lower */
            //    86: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.isMarkedNullable:()Z
            //    89: ifeq            98
            //    92: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NULLABLE:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
            //    95: goto            112
            //    98: aload_3         /* upper */
            //    99: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.isMarkedNullable:()Z
            //   102: ifne            111
            //   105: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NOT_NULL:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
            //   108: goto            112
            //   111: aconst_null    
            //   112: nop            
            //   113: aload           mapping
            //   115: aload_2         /* lower */
            //   116: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.isReadOnly:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
            //   119: ifeq            128
            //   122: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier.READ_ONLY:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;
            //   125: goto            144
            //   128: aload           mapping
            //   130: aload_3         /* upper */
            //   131: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.isMutable:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
            //   134: ifeq            143
            //   137: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier.MUTABLE:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;
            //   140: goto            144
            //   143: aconst_null    
            //   144: aload_1         /* $this$extractQualifiers */
            //   145: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
            //   148: instanceof      Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NotNullTypeParameter;
            //   151: iconst_0       
            //   152: bipush          8
            //   154: aconst_null    
            //   155: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
            //   158: areturn        
            //    StackMapTable: 00 08 FF 00 2E 00 02 00 07 00 2F 00 00 48 07 00 79 FF 00 2A 00 05 00 07 00 2F 07 00 2F 07 00 2F 07 00 8E 00 02 08 00 50 08 00 50 FF 00 0C 00 05 00 07 00 2F 07 00 2F 07 00 2F 07 00 8E 00 02 08 00 50 08 00 50 FF 00 00 00 05 00 07 00 2F 07 00 2F 07 00 2F 07 00 8E 00 03 08 00 50 08 00 50 07 00 98 FF 00 0F 00 05 00 07 00 2F 00 07 00 2F 07 00 8E 00 03 08 00 50 08 00 50 07 00 98 FF 00 0E 00 02 00 07 00 2F 00 03 08 00 50 08 00 50 07 00 98 FF 00 00 00 02 00 07 00 2F 00 04 08 00 50 08 00 50 07 00 98 07 00 A4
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
        
        private final JavaTypeQualifiers extractQualifiersFromAnnotations(@NotNull final KotlinType $this$extractQualifiersFromAnnotations, final boolean isHeadTypeConstructor, final JavaTypeQualifiers defaultQualifiersForType) {
            final Annotations composedAnnotation = (isHeadTypeConstructor && this.typeContainer != null) ? AnnotationsKt.composeAnnotations(this.typeContainer.getAnnotations(), $this$extractQualifiersFromAnnotations.getAnnotations()) : $this$extractQualifiersFromAnnotations.getAnnotations();
            final SignatureEnhancement$SignatureParts$extractQualifiersFromAnnotations.SignatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$1 $fun$ifPresent$1 = new SignatureEnhancement$SignatureParts$extractQualifiersFromAnnotations.SignatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$1(composedAnnotation);
            final SignatureEnhancement$SignatureParts$extractQualifiersFromAnnotations.SignatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$2 $fun$uniqueNotNull$2 = SignatureEnhancement$SignatureParts$extractQualifiersFromAnnotations.SignatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$2.INSTANCE;
            JavaTypeQualifiers javaTypeQualifiers;
            if (isHeadTypeConstructor) {
                final JavaTypeQualifiersByElementType defaultTypeQualifiers = this.containerContext.getDefaultTypeQualifiers();
                javaTypeQualifiers = ((defaultTypeQualifiers != null) ? defaultTypeQualifiers.get(this.containerApplicabilityType) : null);
            }
            else {
                javaTypeQualifiers = defaultQualifiersForType;
            }
            final JavaTypeQualifiers defaultTypeQualifier = javaTypeQualifiers;
            NullabilityQualifierWithMigrationStatus nullability = null;
            Label_0150: {
                if ((nullability = this.extractNullability(composedAnnotation)) == null) {
                    final JavaTypeQualifiers javaTypeQualifiers2 = defaultTypeQualifier;
                    if (javaTypeQualifiers2 != null) {
                        final NullabilityQualifier nullability2 = javaTypeQualifiers2.getNullability();
                        if (nullability2 != null) {
                            final NullabilityQualifier it = nullability2;
                            final int n = 0;
                            nullability = new NullabilityQualifierWithMigrationStatus(defaultTypeQualifier.getNullability(), defaultTypeQualifier.isNullabilityQualifierForWarning());
                            break Label_0150;
                        }
                    }
                    nullability = null;
                }
            }
            final NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus;
            final NullabilityQualifierWithMigrationStatus nullabilityInfo = nullabilityQualifierWithMigrationStatus = nullability;
            final NullabilityQualifier nullabilityQualifier = (nullabilityQualifierWithMigrationStatus != null) ? nullabilityQualifierWithMigrationStatus.getQualifier() : null;
            final MutabilityQualifier mutabilityQualifier = (MutabilityQualifier)$fun$uniqueNotNull$2.invoke($fun$ifPresent$1.invoke((List)JvmAnnotationNamesKt.getREAD_ONLY_ANNOTATIONS(), (Object)MutabilityQualifier.READ_ONLY), $fun$ifPresent$1.invoke((List)JvmAnnotationNamesKt.getMUTABLE_ANNOTATIONS(), (Object)MutabilityQualifier.MUTABLE));
            final NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus2 = nullabilityInfo;
            final boolean b = ((nullabilityQualifierWithMigrationStatus2 != null) ? nullabilityQualifierWithMigrationStatus2.getQualifier() : null) == NullabilityQualifier.NOT_NULL && TypeUtilsKt.isTypeParameter($this$extractQualifiersFromAnnotations);
            final NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus3 = nullabilityInfo;
            if (nullabilityQualifierWithMigrationStatus3 != null) {
                if (nullabilityQualifierWithMigrationStatus3.isForWarningOnly()) {
                    final boolean b2 = true;
                    return new JavaTypeQualifiers(nullabilityQualifier, mutabilityQualifier, b, b2);
                }
            }
            final boolean b2 = false;
            return new JavaTypeQualifiers(nullabilityQualifier, mutabilityQualifier, b, b2);
        }
        
        private final NullabilityQualifierWithMigrationStatus extractNullability(@NotNull final Annotations $this$extractNullability) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: checkcast       Ljava/lang/Iterable;
            //     4: astore_2       
            //     5: aload_0         /* this */
            //     6: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.this$0:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement;
            //     9: astore_3       
            //    10: iconst_0       
            //    11: istore          $i$f$firstNotNullResult
            //    13: aload_2         /* $this$firstNotNullResult$iv */
            //    14: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    19: astore          5
            //    21: aload           5
            //    23: invokeinterface java/util/Iterator.hasNext:()Z
            //    28: ifeq            71
            //    31: aload           5
            //    33: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    38: astore          element$iv
            //    40: aload           element$iv
            //    42: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
            //    45: astore          p1
            //    47: iconst_0       
            //    48: istore          $i$a$-unknown-SignatureEnhancement$SignatureParts$extractNullability$1
            //    50: aload_3        
            //    51: aload           p1
            //    53: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.extractNullability:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;
            //    56: astore          result$iv
            //    58: aload           result$iv
            //    60: ifnull          68
            //    63: aload           result$iv
            //    65: goto            72
            //    68: goto            21
            //    71: aconst_null    
            //    72: areturn        
            //    StackMapTable: 00 04 FF 00 15 00 06 00 00 00 07 00 11 00 07 01 27 00 00 2E FF 00 02 00 00 00 00 40 07 00 E8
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
        
        private final Function1<Integer, JavaTypeQualifiers> computeIndexedQualifiersForOverride() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.fromOverridden:Ljava/util/Collection;
            //     4: checkcast       Ljava/lang/Iterable;
            //     7: astore_2        /* $this$map$iv */
            //     8: iconst_0       
            //     9: istore_3        /* $i$f$map */
            //    10: aload_2         /* $this$map$iv */
            //    11: astore          4
            //    13: new             Ljava/util/ArrayList;
            //    16: dup            
            //    17: aload_2         /* $this$map$iv */
            //    18: bipush          10
            //    20: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    23: invokespecial   java/util/ArrayList.<init>:(I)V
            //    26: checkcast       Ljava/util/Collection;
            //    29: astore          destination$iv$iv
            //    31: iconst_0       
            //    32: istore          $i$f$mapTo
            //    34: aload           $this$mapTo$iv$iv
            //    36: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    41: astore          7
            //    43: aload           7
            //    45: invokeinterface java/util/Iterator.hasNext:()Z
            //    50: ifeq            97
            //    53: aload           7
            //    55: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    60: astore          item$iv$iv
            //    62: aload           destination$iv$iv
            //    64: aload           item$iv$iv
            //    66: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    69: astore          9
            //    71: astore          32
            //    73: iconst_0       
            //    74: istore          $i$a$-map-SignatureEnhancement$SignatureParts$computeIndexedQualifiersForOverride$indexedFromSupertypes$1
            //    76: aload_0         /* this */
            //    77: aload           it
            //    79: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.toIndexed:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/util/List;
            //    82: astore          33
            //    84: aload           32
            //    86: aload           33
            //    88: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //    93: pop            
            //    94: goto            43
            //    97: aload           destination$iv$iv
            //    99: checkcast       Ljava/util/List;
            //   102: astore_1        /* indexedFromSupertypes */
            //   103: aload_0         /* this */
            //   104: aload_0         /* this */
            //   105: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.fromOverride:Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   108: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.toIndexed:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/util/List;
            //   111: astore_2        /* indexedThisType */
            //   112: aload_0         /* this */
            //   113: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.isCovariant:Z
            //   116: ifeq            231
            //   119: aload_0         /* this */
            //   120: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.fromOverridden:Ljava/util/Collection;
            //   123: checkcast       Ljava/lang/Iterable;
            //   126: astore          $this$any$iv
            //   128: iconst_0       
            //   129: istore          $i$f$any
            //   131: aload           $this$any$iv
            //   133: instanceof      Ljava/util/Collection;
            //   136: ifeq            156
            //   139: aload           $this$any$iv
            //   141: checkcast       Ljava/util/Collection;
            //   144: invokeinterface java/util/Collection.isEmpty:()Z
            //   149: ifeq            156
            //   152: iconst_0       
            //   153: goto            224
            //   156: aload           $this$any$iv
            //   158: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   163: astore          6
            //   165: aload           6
            //   167: invokeinterface java/util/Iterator.hasNext:()Z
            //   172: ifeq            223
            //   175: aload           6
            //   177: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   182: astore          element$iv
            //   184: aload           element$iv
            //   186: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   189: astore          it
            //   191: iconst_0       
            //   192: istore          $i$a$-any-SignatureEnhancement$SignatureParts$computeIndexedQualifiersForOverride$onlyHeadTypeConstructor$1
            //   194: getstatic       kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeChecker.DEFAULT:Lkotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeChecker;
            //   197: aload           it
            //   199: aload_0         /* this */
            //   200: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.fromOverride:Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   203: invokeinterface kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeChecker.equalTypes:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
            //   208: ifne            215
            //   211: iconst_1       
            //   212: goto            216
            //   215: iconst_0       
            //   216: ifeq            165
            //   219: iconst_1       
            //   220: goto            224
            //   223: iconst_0       
            //   224: ifeq            231
            //   227: iconst_1       
            //   228: goto            232
            //   231: iconst_0       
            //   232: istore_3        /* onlyHeadTypeConstructor */
            //   233: iload_3         /* onlyHeadTypeConstructor */
            //   234: ifeq            241
            //   237: iconst_1       
            //   238: goto            247
            //   241: aload_2         /* indexedThisType */
            //   242: invokeinterface java/util/List.size:()I
            //   247: istore          treeSize
            //   249: iload           treeSize
            //   251: anewarray       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
            //   254: astore          6
            //   256: iconst_0       
            //   257: istore          7
            //   259: iload           7
            //   261: iload           treeSize
            //   263: if_icmpge       549
            //   266: aload           6
            //   268: iload           7
            //   270: iload           7
            //   272: istore          8
            //   274: istore          33
            //   276: astore          32
            //   278: iconst_0       
            //   279: istore          $i$a$-<init>-SignatureEnhancement$SignatureParts$computeIndexedQualifiersForOverride$computedResult$1
            //   281: iload           index
            //   283: ifne            290
            //   286: iconst_1       
            //   287: goto            291
            //   290: iconst_0       
            //   291: istore          isHeadTypeConstructor
            //   293: iload           isHeadTypeConstructor
            //   295: ifne            302
            //   298: iload_3         /* onlyHeadTypeConstructor */
            //   299: ifne            306
            //   302: iconst_1       
            //   303: goto            307
            //   306: iconst_0       
            //   307: istore          11
            //   309: iconst_0       
            //   310: istore          12
            //   312: getstatic       kotlin/_Assertions.ENABLED:Z
            //   315: ifeq            344
            //   318: iload           11
            //   320: ifne            344
            //   323: iconst_0       
            //   324: istore          $i$a$-assert-SignatureEnhancement$SignatureParts$computeIndexedQualifiersForOverride$computedResult$1$1
            //   326: ldc_w           "Only head type constructors should be computed"
            //   329: astore          null
            //   331: new             Ljava/lang/AssertionError;
            //   334: dup            
            //   335: aload           13
            //   337: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
            //   340: checkcast       Ljava/lang/Throwable;
            //   343: athrow         
            //   344: aload_2         /* indexedThisType */
            //   345: iload           index
            //   347: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   352: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeAndDefaultQualifiers;
            //   355: astore          13
            //   357: aload           13
            //   359: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeAndDefaultQualifiers.component1:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   362: astore          11
            //   364: aload           13
            //   366: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeAndDefaultQualifiers.component2:()Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
            //   369: astore          defaultQualifiers
            //   371: aload_1         /* indexedFromSupertypes */
            //   372: checkcast       Ljava/lang/Iterable;
            //   375: astore          $this$mapNotNull$iv
            //   377: iconst_0       
            //   378: istore          $i$f$mapNotNull
            //   380: aload           $this$mapNotNull$iv
            //   382: astore          16
            //   384: new             Ljava/util/ArrayList;
            //   387: dup            
            //   388: invokespecial   java/util/ArrayList.<init>:()V
            //   391: checkcast       Ljava/util/Collection;
            //   394: astore          destination$iv$iv
            //   396: iconst_0       
            //   397: istore          $i$f$mapNotNullTo
            //   399: aload           $this$mapNotNullTo$iv$iv
            //   401: astore          $this$forEach$iv$iv$iv
            //   403: iconst_0       
            //   404: istore          $i$f$forEach
            //   406: aload           $this$forEach$iv$iv$iv
            //   408: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   413: astore          21
            //   415: aload           21
            //   417: invokeinterface java/util/Iterator.hasNext:()Z
            //   422: ifeq            510
            //   425: aload           21
            //   427: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   432: astore          element$iv$iv$iv
            //   434: aload           element$iv$iv$iv
            //   436: astore          element$iv$iv
            //   438: iconst_0       
            //   439: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
            //   441: aload           element$iv$iv
            //   443: checkcast       Ljava/util/List;
            //   446: astore          it
            //   448: iconst_0       
            //   449: istore          $i$a$-mapNotNull-SignatureEnhancement$SignatureParts$computeIndexedQualifiersForOverride$computedResult$1$verticalSlice$1
            //   451: aload           it
            //   453: iload           index
            //   455: invokestatic    kotlin/collections/CollectionsKt.getOrNull:(Ljava/util/List;I)Ljava/lang/Object;
            //   458: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeAndDefaultQualifiers;
            //   461: dup            
            //   462: ifnull          471
            //   465: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeAndDefaultQualifiers.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   468: goto            473
            //   471: pop            
            //   472: aconst_null    
            //   473: dup            
            //   474: ifnull          505
            //   477: astore          27
            //   479: iconst_0       
            //   480: istore          28
            //   482: iconst_0       
            //   483: istore          29
            //   485: aload           27
            //   487: astore          it$iv$iv
            //   489: iconst_0       
            //   490: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
            //   492: aload           destination$iv$iv
            //   494: aload           it$iv$iv
            //   496: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   501: pop            
            //   502: goto            506
            //   505: pop            
            //   506: nop            
            //   507: goto            415
            //   510: nop            
            //   511: aload           destination$iv$iv
            //   513: checkcast       Ljava/util/List;
            //   516: astore          verticalSlice
            //   518: aload_0         /* this */
            //   519: aload           qualifiers
            //   521: aload           verticalSlice
            //   523: checkcast       Ljava/util/Collection;
            //   526: aload           defaultQualifiers
            //   528: iload           isHeadTypeConstructor
            //   530: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.computeQualifiersForOverride:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/Collection;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;Z)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
            //   533: nop            
            //   534: astore          34
            //   536: aload           32
            //   538: iload           33
            //   540: aload           34
            //   542: aastore        
            //   543: iinc            7, 1
            //   546: goto            259
            //   549: aload           6
            //   551: astore          computedResult
            //   553: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts$computeIndexedQualifiersForOverride$1;
            //   556: dup            
            //   557: aload           computedResult
            //   559: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts$computeIndexedQualifiersForOverride$1.<init>:([Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;)V
            //   562: checkcast       Lkotlin/jvm/functions/Function1;
            //   565: areturn        
            //    Signature:
            //  ()Lkotlin/jvm/functions/Function1<Ljava/lang/Integer;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;>;
            //    StackMapTable: 00 1A FF 00 2B 00 08 07 00 02 00 00 00 00 07 01 4A 00 07 01 27 00 00 F9 00 35 FF 00 3A 00 05 07 00 02 07 01 54 07 01 54 00 07 01 1F 00 00 FF 00 08 00 07 07 00 02 07 01 54 07 01 54 00 00 00 07 01 27 00 00 31 40 01 FF 00 06 00 03 07 00 02 07 01 54 07 01 54 00 00 40 01 06 40 01 FC 00 08 01 45 01 FF 00 0B 00 08 07 00 02 07 01 54 07 01 54 01 01 00 07 01 69 01 00 00 FF 00 1E 00 22 07 00 02 07 01 54 07 01 54 01 01 00 07 01 69 01 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 01 69 01 00 00 40 01 FF 00 0A 00 22 07 00 02 07 01 54 07 01 54 01 01 00 07 01 69 01 01 00 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 01 69 01 00 00 03 40 01 24 FF 00 46 00 22 07 00 02 07 01 54 07 01 54 01 01 00 07 01 69 01 01 00 01 07 00 2F 07 00 93 00 00 00 00 07 01 4A 00 00 00 07 01 27 00 00 00 00 00 00 00 00 00 00 07 01 69 01 00 00 77 07 01 7C 41 07 00 2F 5F 07 00 2F 00 FF 00 03 00 22 07 00 02 07 01 54 07 01 54 01 01 00 07 01 69 01 00 00 01 07 00 2F 07 00 93 00 00 00 00 07 01 4A 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 01 69 01 00 00 FF 00 26 00 07 00 00 00 00 00 00 07 01 69 00 00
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
        
        private final List<TypeAndDefaultQualifiers> toIndexed(@NotNull final KotlinType $this$toIndexed) {
            final ArrayList list = new ArrayList(1);
            final SignatureEnhancement$SignatureParts$toIndexed.SignatureEnhancement$SignatureParts$toIndexed$1 $fun$add$1 = new SignatureEnhancement$SignatureParts$toIndexed.SignatureEnhancement$SignatureParts$toIndexed$1(list);
            $fun$add$1.invoke($this$toIndexed, this.containerContext);
            return list;
        }
        
        private final JavaTypeQualifiers computeQualifiersForOverride(@NotNull final KotlinType $this$computeQualifiersForOverride, final Collection<? extends KotlinType> fromSupertypes, final JavaTypeQualifiers defaultQualifiersForType, final boolean isHeadTypeConstructor) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: checkcast       Ljava/lang/Iterable;
            //     4: astore          $this$map$iv
            //     6: iconst_0       
            //     7: istore          $i$f$map
            //     9: aload           $this$map$iv
            //    11: astore          8
            //    13: new             Ljava/util/ArrayList;
            //    16: dup            
            //    17: aload           $this$map$iv
            //    19: bipush          10
            //    21: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    24: invokespecial   java/util/ArrayList.<init>:(I)V
            //    27: checkcast       Ljava/util/Collection;
            //    30: astore          destination$iv$iv
            //    32: iconst_0       
            //    33: istore          $i$f$mapTo
            //    35: aload           $this$mapTo$iv$iv
            //    37: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    42: astore          11
            //    44: aload           11
            //    46: invokeinterface java/util/Iterator.hasNext:()Z
            //    51: ifeq            98
            //    54: aload           11
            //    56: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    61: astore          item$iv$iv
            //    63: aload           destination$iv$iv
            //    65: aload           item$iv$iv
            //    67: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    70: astore          13
            //    72: astore          27
            //    74: iconst_0       
            //    75: istore          $i$a$-map-SignatureEnhancement$SignatureParts$computeQualifiersForOverride$superQualifiers$1
            //    77: aload_0         /* this */
            //    78: aload           it
            //    80: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.extractQualifiers:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
            //    83: astore          28
            //    85: aload           27
            //    87: aload           28
            //    89: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //    94: pop            
            //    95: goto            44
            //    98: aload           destination$iv$iv
            //   100: checkcast       Ljava/util/List;
            //   103: astore          superQualifiers
            //   105: aload           superQualifiers
            //   107: checkcast       Ljava/lang/Iterable;
            //   110: astore          $this$mapNotNull$iv
            //   112: iconst_0       
            //   113: istore          $i$f$mapNotNull
            //   115: aload           $this$mapNotNull$iv
            //   117: astore          9
            //   119: new             Ljava/util/ArrayList;
            //   122: dup            
            //   123: invokespecial   java/util/ArrayList.<init>:()V
            //   126: checkcast       Ljava/util/Collection;
            //   129: astore          destination$iv$iv
            //   131: iconst_0       
            //   132: istore          $i$f$mapNotNullTo
            //   134: aload           $this$mapNotNullTo$iv$iv
            //   136: astore          $this$forEach$iv$iv$iv
            //   138: iconst_0       
            //   139: istore          $i$f$forEach
            //   141: aload           $this$forEach$iv$iv$iv
            //   143: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   148: astore          14
            //   150: aload           14
            //   152: invokeinterface java/util/Iterator.hasNext:()Z
            //   157: ifeq            228
            //   160: aload           14
            //   162: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   167: astore          element$iv$iv$iv
            //   169: aload           element$iv$iv$iv
            //   171: astore          element$iv$iv
            //   173: iconst_0       
            //   174: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
            //   176: aload           element$iv$iv
            //   178: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
            //   181: astore          it
            //   183: iconst_0       
            //   184: istore          $i$a$-mapNotNull-SignatureEnhancement$SignatureParts$computeQualifiersForOverride$mutabilityFromSupertypes$1
            //   186: aload           it
            //   188: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.getMutability:()Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;
            //   191: dup            
            //   192: ifnull          223
            //   195: astore          20
            //   197: iconst_0       
            //   198: istore          21
            //   200: iconst_0       
            //   201: istore          22
            //   203: aload           20
            //   205: astore          it$iv$iv
            //   207: iconst_0       
            //   208: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
            //   210: aload           destination$iv$iv
            //   212: aload           it$iv$iv
            //   214: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   219: pop            
            //   220: goto            224
            //   223: pop            
            //   224: nop            
            //   225: goto            150
            //   228: nop            
            //   229: aload           destination$iv$iv
            //   231: checkcast       Ljava/util/List;
            //   234: checkcast       Ljava/lang/Iterable;
            //   237: invokestatic    kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
            //   240: astore          mutabilityFromSupertypes
            //   242: aload           superQualifiers
            //   244: checkcast       Ljava/lang/Iterable;
            //   247: astore          $this$mapNotNull$iv
            //   249: iconst_0       
            //   250: istore          $i$f$mapNotNull
            //   252: aload           $this$mapNotNull$iv
            //   254: astore          10
            //   256: new             Ljava/util/ArrayList;
            //   259: dup            
            //   260: invokespecial   java/util/ArrayList.<init>:()V
            //   263: checkcast       Ljava/util/Collection;
            //   266: astore          destination$iv$iv
            //   268: iconst_0       
            //   269: istore          $i$f$mapNotNullTo
            //   271: aload           $this$mapNotNullTo$iv$iv
            //   273: astore          $this$forEach$iv$iv$iv
            //   275: iconst_0       
            //   276: istore          $i$f$forEach
            //   278: aload           $this$forEach$iv$iv$iv
            //   280: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   285: astore          15
            //   287: aload           15
            //   289: invokeinterface java/util/Iterator.hasNext:()Z
            //   294: ifeq            365
            //   297: aload           15
            //   299: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   304: astore          element$iv$iv$iv
            //   306: aload           element$iv$iv$iv
            //   308: astore          element$iv$iv
            //   310: iconst_0       
            //   311: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
            //   313: aload           element$iv$iv
            //   315: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
            //   318: astore          it
            //   320: iconst_0       
            //   321: istore          $i$a$-mapNotNull-SignatureEnhancement$SignatureParts$computeQualifiersForOverride$nullabilityFromSupertypes$1
            //   323: aload           it
            //   325: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.getNullability:()Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
            //   328: dup            
            //   329: ifnull          360
            //   332: astore          21
            //   334: iconst_0       
            //   335: istore          22
            //   337: iconst_0       
            //   338: istore          23
            //   340: aload           21
            //   342: astore          it$iv$iv
            //   344: iconst_0       
            //   345: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
            //   347: aload           destination$iv$iv
            //   349: aload           it$iv$iv
            //   351: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   356: pop            
            //   357: goto            361
            //   360: pop            
            //   361: nop            
            //   362: goto            287
            //   365: nop            
            //   366: aload           destination$iv$iv
            //   368: checkcast       Ljava/util/List;
            //   371: checkcast       Ljava/lang/Iterable;
            //   374: invokestatic    kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
            //   377: astore          nullabilityFromSupertypes
            //   379: aload_2         /* fromSupertypes */
            //   380: checkcast       Ljava/lang/Iterable;
            //   383: astore          $this$mapNotNull$iv
            //   385: iconst_0       
            //   386: istore          $i$f$mapNotNull
            //   388: aload           $this$mapNotNull$iv
            //   390: astore          11
            //   392: new             Ljava/util/ArrayList;
            //   395: dup            
            //   396: invokespecial   java/util/ArrayList.<init>:()V
            //   399: checkcast       Ljava/util/Collection;
            //   402: astore          destination$iv$iv
            //   404: iconst_0       
            //   405: istore          $i$f$mapNotNullTo
            //   407: aload           $this$mapNotNullTo$iv$iv
            //   409: astore          $this$forEach$iv$iv$iv
            //   411: iconst_0       
            //   412: istore          $i$f$forEach
            //   414: aload           $this$forEach$iv$iv$iv
            //   416: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   421: astore          16
            //   423: aload           16
            //   425: invokeinterface java/util/Iterator.hasNext:()Z
            //   430: ifeq            508
            //   433: aload           16
            //   435: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   440: astore          element$iv$iv$iv
            //   442: aload           element$iv$iv$iv
            //   444: astore          element$iv$iv
            //   446: iconst_0       
            //   447: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
            //   449: aload           element$iv$iv
            //   451: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   454: astore          it
            //   456: iconst_0       
            //   457: istore          $i$a$-mapNotNull-SignatureEnhancement$SignatureParts$computeQualifiersForOverride$nullabilityFromSupertypesWithWarning$1
            //   459: aload_0         /* this */
            //   460: aload           it
            //   462: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeWithEnhancementKt.unwrapEnhancement:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   465: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.extractQualifiers:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
            //   468: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.getNullability:()Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
            //   471: dup            
            //   472: ifnull          503
            //   475: astore          22
            //   477: iconst_0       
            //   478: istore          23
            //   480: iconst_0       
            //   481: istore          24
            //   483: aload           22
            //   485: astore          it$iv$iv
            //   487: iconst_0       
            //   488: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
            //   490: aload           destination$iv$iv
            //   492: aload           it$iv$iv
            //   494: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   499: pop            
            //   500: goto            504
            //   503: pop            
            //   504: nop            
            //   505: goto            423
            //   508: nop            
            //   509: aload           destination$iv$iv
            //   511: checkcast       Ljava/util/List;
            //   514: checkcast       Ljava/lang/Iterable;
            //   517: invokestatic    kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
            //   520: astore          nullabilityFromSupertypesWithWarning
            //   522: aload_0         /* this */
            //   523: aload_1         /* $this$computeQualifiersForOverride */
            //   524: iload           isHeadTypeConstructor
            //   526: aload_3         /* defaultQualifiersForType */
            //   527: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.extractQualifiersFromAnnotations:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;ZLkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
            //   530: astore          own
            //   532: aload           own
            //   534: astore          11
            //   536: iconst_0       
            //   537: istore          12
            //   539: iconst_0       
            //   540: istore          13
            //   542: aload           11
            //   544: astore          it
            //   546: iconst_0       
            //   547: istore          $i$a$-takeIf-SignatureEnhancement$SignatureParts$computeQualifiersForOverride$ownNullability$1
            //   549: aload           it
            //   551: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.isNullabilityQualifierForWarning:()Z
            //   554: ifne            561
            //   557: iconst_1       
            //   558: goto            562
            //   561: iconst_0       
            //   562: ifeq            570
            //   565: aload           11
            //   567: goto            571
            //   570: aconst_null    
            //   571: dup            
            //   572: ifnull          581
            //   575: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.getNullability:()Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
            //   578: goto            583
            //   581: pop            
            //   582: aconst_null    
            //   583: astore          ownNullability
            //   585: aload           own
            //   587: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.getNullability:()Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
            //   590: astore          ownNullabilityForWarning
            //   592: aload_0         /* this */
            //   593: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.isCovariant:Z
            //   596: ifeq            608
            //   599: iload           isHeadTypeConstructor
            //   601: ifeq            608
            //   604: iconst_1       
            //   605: goto            609
            //   608: iconst_0       
            //   609: istore          isCovariantPosition
            //   611: aload           nullabilityFromSupertypes
            //   613: aload           ownNullability
            //   615: iload           isCovariantPosition
            //   617: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementKt.select:(Ljava/util/Set;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Z)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
            //   620: dup            
            //   621: ifnull          676
            //   624: astore          14
            //   626: iconst_0       
            //   627: istore          15
            //   629: iconst_0       
            //   630: istore          16
            //   632: aload           14
            //   634: astore          it
            //   636: iconst_0       
            //   637: istore          $i$a$-takeUnless-SignatureEnhancement$SignatureParts$computeQualifiersForOverride$nullability$1
            //   639: aload_0         /* this */
            //   640: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$SignatureParts.isForVarargParameter:()Z
            //   643: ifeq            663
            //   646: iload           isHeadTypeConstructor
            //   648: ifeq            663
            //   651: aload           it
            //   653: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NULLABLE:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
            //   656: if_acmpne       663
            //   659: iconst_1       
            //   660: goto            664
            //   663: iconst_0       
            //   664: ifne            672
            //   667: aload           14
            //   669: goto            673
            //   672: aconst_null    
            //   673: goto            678
            //   676: pop            
            //   677: aconst_null    
            //   678: astore          nullability
            //   680: aload           mutabilityFromSupertypes
            //   682: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier.MUTABLE:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;
            //   685: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier.READ_ONLY:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;
            //   688: aload           own
            //   690: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.getMutability:()Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;
            //   693: iload           isCovariantPosition
            //   695: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementKt.select:(Ljava/util/Set;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;
            //   698: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;
            //   701: astore          mutability
            //   703: aload           ownNullabilityForWarning
            //   705: aload           ownNullability
            //   707: if_acmpne       722
            //   710: aload           nullabilityFromSupertypesWithWarning
            //   712: aload           nullabilityFromSupertypes
            //   714: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //   717: iconst_1       
            //   718: ixor           
            //   719: ifeq            726
            //   722: iconst_1       
            //   723: goto            727
            //   726: iconst_0       
            //   727: istore          canChange
            //   729: aload           own
            //   731: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.isNotNullTypeParameter:()Z
            //   734: ifne            826
            //   737: aload           superQualifiers
            //   739: checkcast       Ljava/lang/Iterable;
            //   742: astore          $this$any$iv
            //   744: iconst_0       
            //   745: istore          $i$f$any
            //   747: aload           $this$any$iv
            //   749: instanceof      Ljava/util/Collection;
            //   752: ifeq            772
            //   755: aload           $this$any$iv
            //   757: checkcast       Ljava/util/Collection;
            //   760: invokeinterface java/util/Collection.isEmpty:()Z
            //   765: ifeq            772
            //   768: iconst_0       
            //   769: goto            823
            //   772: aload           $this$any$iv
            //   774: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   779: astore          19
            //   781: aload           19
            //   783: invokeinterface java/util/Iterator.hasNext:()Z
            //   788: ifeq            822
            //   791: aload           19
            //   793: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   798: astore          element$iv
            //   800: aload           element$iv
            //   802: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
            //   805: astore          it
            //   807: iconst_0       
            //   808: istore          $i$a$-any-SignatureEnhancement$SignatureParts$computeQualifiersForOverride$isAnyNonNullTypeParameter$1
            //   810: aload           it
            //   812: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.isNotNullTypeParameter:()Z
            //   815: ifeq            781
            //   818: iconst_1       
            //   819: goto            823
            //   822: iconst_0       
            //   823: ifeq            830
            //   826: iconst_1       
            //   827: goto            831
            //   830: iconst_0       
            //   831: istore          isAnyNonNullTypeParameter
            //   833: aload           nullability
            //   835: ifnonnull       865
            //   838: iload           canChange
            //   840: ifeq            865
            //   843: aload           nullabilityFromSupertypesWithWarning
            //   845: aload           ownNullabilityForWarning
            //   847: iload           isCovariantPosition
            //   849: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementKt.select:(Ljava/util/Set;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Z)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
            //   852: astore          nullabilityWithWarning
            //   854: aload           nullabilityWithWarning
            //   856: aload           mutability
            //   858: iconst_1       
            //   859: iload           isAnyNonNullTypeParameter
            //   861: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementKt.createJavaTypeQualifiers:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;ZZ)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
            //   864: areturn        
            //   865: aload           nullability
            //   867: aload           mutability
            //   869: aload           nullability
            //   871: ifnonnull       878
            //   874: iconst_1       
            //   875: goto            879
            //   878: iconst_0       
            //   879: iload           isAnyNonNullTypeParameter
            //   881: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementKt.createJavaTypeQualifiers:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;ZZ)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
            //   884: areturn        
            //    Signature:
            //  (Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/Collection<+Lkotlin/reflect/jvm/internal/impl/types/KotlinType;>;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;Z)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
            //    StackMapTable: 00 29 FF 00 2C 00 0C 07 00 02 07 00 2F 07 01 4A 07 00 93 01 00 00 00 00 07 01 4A 00 07 01 27 00 00 F9 00 35 FF 00 33 00 0F 07 00 02 07 00 2F 07 01 4A 07 00 93 01 07 01 54 00 00 00 00 07 01 4A 00 00 00 07 01 27 00 00 F7 00 48 07 00 A4 00 FF 00 03 00 0B 07 00 02 07 00 2F 07 01 4A 07 00 93 01 07 01 54 00 00 00 00 07 01 4A 00 00 FF 00 3A 00 10 07 00 02 07 00 2F 07 01 4A 07 00 93 01 07 01 54 07 01 CA 00 00 00 00 07 01 4A 00 00 00 07 01 27 00 00 F7 00 48 07 00 98 00 FF 00 03 00 0C 07 00 02 07 00 2F 07 01 4A 07 00 93 01 07 01 54 07 01 CA 00 00 00 00 07 01 4A 00 00 FF 00 39 00 11 07 00 02 07 00 2F 00 07 00 93 01 07 01 54 07 01 CA 07 01 CA 00 00 00 00 07 01 4A 00 00 00 07 01 27 00 00 F7 00 4F 07 00 98 00 FF 00 03 00 0D 07 00 02 07 00 2F 00 07 00 93 01 07 01 54 07 01 CA 07 01 CA 00 00 00 00 07 01 4A 00 00 FF 00 34 00 0C 07 00 02 00 00 00 01 07 01 54 07 01 CA 07 01 CA 07 01 CA 07 00 93 00 07 00 93 00 00 40 01 F9 00 07 40 07 00 93 49 07 00 93 41 07 00 98 FD 00 18 07 00 98 07 00 98 40 01 FF 00 35 00 0F 00 00 00 00 00 07 01 54 07 01 CA 07 01 CA 07 01 CA 07 00 93 07 00 98 07 00 98 01 00 07 00 98 00 00 40 01 F9 00 07 40 07 00 98 42 07 00 98 41 07 00 98 FF 00 2B 00 0F 00 00 00 00 00 07 01 54 00 00 07 01 CA 07 00 93 00 07 00 98 01 07 00 98 07 00 A4 00 00 03 40 01 FF 00 2C 00 12 00 00 00 00 00 00 00 00 07 01 CA 00 00 07 00 98 01 07 00 98 07 00 A4 01 00 07 01 1F 00 00 FF 00 08 00 14 00 00 00 00 00 00 00 00 07 01 CA 00 00 07 00 98 01 07 00 98 07 00 A4 01 00 00 00 07 01 27 00 00 FF 00 28 00 10 00 00 00 00 00 00 00 00 07 01 CA 00 00 07 00 98 01 07 00 98 07 00 A4 01 00 00 40 01 02 03 40 01 FF 00 21 00 11 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 98 07 00 A4 00 01 00 00 FF 00 0C 00 11 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 01 00 02 07 00 98 07 00 A4 FF 00 00 00 11 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 01 00 03 07 00 98 07 00 A4 01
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
        
        public SignatureParts(@NotNull final Annotated typeContainer, @NotNull final KotlinType fromOverride, final Collection<? extends KotlinType> fromOverridden, @NotNull final boolean isCovariant, @NotNull final LazyJavaResolverContext containerContext, final AnnotationTypeQualifierResolver.QualifierApplicabilityType containerApplicabilityType) {
            Intrinsics.checkParameterIsNotNull(fromOverride, "fromOverride");
            Intrinsics.checkParameterIsNotNull(fromOverridden, "fromOverridden");
            Intrinsics.checkParameterIsNotNull(containerContext, "containerContext");
            Intrinsics.checkParameterIsNotNull(containerApplicabilityType, "containerApplicabilityType");
            this.typeContainer = typeContainer;
            this.fromOverride = fromOverride;
            this.fromOverridden = (Collection<KotlinType>)fromOverridden;
            this.isCovariant = isCovariant;
            this.containerContext = containerContext;
            this.containerApplicabilityType = containerApplicabilityType;
        }
    }
    
    private static class PartEnhancementResult
    {
        @NotNull
        private final KotlinType type;
        private final boolean wereChanges;
        private final boolean containsFunctionN;
        
        @NotNull
        public final KotlinType getType() {
            return this.type;
        }
        
        public final boolean getWereChanges() {
            return this.wereChanges;
        }
        
        public final boolean getContainsFunctionN() {
            return this.containsFunctionN;
        }
        
        public PartEnhancementResult(@NotNull final KotlinType type, final boolean wereChanges, final boolean containsFunctionN) {
            Intrinsics.checkParameterIsNotNull(type, "type");
            this.type = type;
            this.wereChanges = wereChanges;
            this.containsFunctionN = containsFunctionN;
        }
    }
    
    private static final class ValueParameterEnhancementResult extends PartEnhancementResult
    {
        private final boolean hasDefaultValue;
        
        public final boolean getHasDefaultValue() {
            return this.hasDefaultValue;
        }
        
        public ValueParameterEnhancementResult(@NotNull final KotlinType type, final boolean hasDefaultValue, final boolean wereChanges, final boolean containsFunctionN) {
            Intrinsics.checkParameterIsNotNull(type, "type");
            super(type, wereChanges, containsFunctionN);
            this.hasDefaultValue = hasDefaultValue;
        }
    }
}
