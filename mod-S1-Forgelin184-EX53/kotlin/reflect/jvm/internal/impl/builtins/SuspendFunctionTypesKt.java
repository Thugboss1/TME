// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.MutableClassDescriptor;

public final class SuspendFunctionTypesKt
{
    private static final MutableClassDescriptor FAKE_CONTINUATION_CLASS_DESCRIPTOR_EXPERIMENTAL;
    private static final MutableClassDescriptor FAKE_CONTINUATION_CLASS_DESCRIPTOR_RELEASE;
    
    @NotNull
    public static final SimpleType transformSuspendFunctionToRuntimeFunctionType(@NotNull final KotlinType suspendFunType, final boolean isReleaseCoroutines) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "suspendFunType"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* suspendFunType */
        //     7: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.isSuspendFunctionType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //    10: istore_2       
        //    11: iconst_0       
        //    12: istore_3       
        //    13: getstatic       kotlin/_Assertions.ENABLED:Z
        //    16: ifeq            60
        //    19: iload_2        
        //    20: ifne            60
        //    23: iconst_0       
        //    24: istore          $i$a$-assert-SuspendFunctionTypesKt$transformSuspendFunctionToRuntimeFunctionType$1
        //    26: new             Ljava/lang/StringBuilder;
        //    29: dup            
        //    30: invokespecial   java/lang/StringBuilder.<init>:()V
        //    33: ldc             "This type should be suspend function type: "
        //    35: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    38: aload_0         /* suspendFunType */
        //    39: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    42: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    45: astore          null
        //    47: new             Ljava/lang/AssertionError;
        //    50: dup            
        //    51: aload           4
        //    53: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //    56: checkcast       Ljava/lang/Throwable;
        //    59: athrow         
        //    60: aload_0         /* suspendFunType */
        //    61: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.getBuiltIns:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //    64: aload_0         /* suspendFunType */
        //    65: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    68: aload_0         /* suspendFunType */
        //    69: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.getReceiverTypeFromFunctionType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    72: aload_0         /* suspendFunType */
        //    73: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.getValueParameterTypesFromFunctionType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/util/List;
        //    76: checkcast       Ljava/lang/Iterable;
        //    79: astore_2       
        //    80: astore          13
        //    82: astore          12
        //    84: astore          11
        //    86: iconst_0       
        //    87: istore_3        /* $i$f$map */
        //    88: aload_2         /* $this$map$iv */
        //    89: astore          4
        //    91: new             Ljava/util/ArrayList;
        //    94: dup            
        //    95: aload_2         /* $this$map$iv */
        //    96: bipush          10
        //    98: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   101: invokespecial   java/util/ArrayList.<init>:(I)V
        //   104: checkcast       Ljava/util/Collection;
        //   107: astore          destination$iv$iv
        //   109: iconst_0       
        //   110: istore          $i$f$mapTo
        //   112: aload           $this$mapTo$iv$iv
        //   114: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   119: astore          7
        //   121: aload           7
        //   123: invokeinterface java/util/Iterator.hasNext:()Z
        //   128: ifeq            176
        //   131: aload           7
        //   133: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   138: astore          item$iv$iv
        //   140: aload           destination$iv$iv
        //   142: aload           item$iv$iv
        //   144: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   147: astore          9
        //   149: astore          14
        //   151: iconst_0       
        //   152: istore          $i$a$-unknown-SuspendFunctionTypesKt$transformSuspendFunctionToRuntimeFunctionType$2
        //   154: aload           p1
        //   156: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   161: astore          15
        //   163: aload           14
        //   165: aload           15
        //   167: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   172: pop            
        //   173: goto            121
        //   176: aload           destination$iv$iv
        //   178: checkcast       Ljava/util/List;
        //   181: astore          14
        //   183: aload           11
        //   185: aload           12
        //   187: aload           13
        //   189: aload           14
        //   191: checkcast       Ljava/util/Collection;
        //   194: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //   197: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   200: iload_1         /* isReleaseCoroutines */
        //   201: ifeq            213
        //   204: getstatic       kotlin/reflect/jvm/internal/impl/builtins/SuspendFunctionTypesKt.FAKE_CONTINUATION_CLASS_DESCRIPTOR_RELEASE:Lkotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor;
        //   207: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   210: goto            219
        //   213: getstatic       kotlin/reflect/jvm/internal/impl/builtins/SuspendFunctionTypesKt.FAKE_CONTINUATION_CLASS_DESCRIPTOR_EXPERIMENTAL:Lkotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor;
        //   216: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   219: dup            
        //   220: ldc             "if (isReleaseCoroutines)\u2026ERIMENTAL.typeConstructor"
        //   222: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   225: aload_0         /* suspendFunType */
        //   226: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.getReturnTypeFromFunctionType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   229: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.asTypeProjection:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   232: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //   235: iconst_0       
        //   236: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleType:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;Z)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   239: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;
        //   242: aconst_null    
        //   243: aload_0         /* suspendFunType */
        //   244: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.getBuiltIns:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   247: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getNullableAnyType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   250: dup            
        //   251: ldc             "suspendFunType.builtIns.nullableAnyType"
        //   253: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   256: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   259: iconst_0       
        //   260: bipush          64
        //   262: aconst_null    
        //   263: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.createFunctionType$default:(Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;ZILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   266: aload_0         /* suspendFunType */
        //   267: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.isMarkedNullable:()Z
        //   270: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.makeNullableAsSpecified:(Z)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   273: areturn        
        //    StackMapTable: 00 05 3C FF 00 3C 00 0E 07 00 41 01 00 00 00 07 00 5C 00 07 00 62 00 00 00 07 00 64 07 00 66 07 00 41 00 00 FF 00 36 00 0E 07 00 41 01 00 00 00 07 00 5C 00 00 00 00 00 07 00 64 07 00 66 07 00 41 00 00 FF 00 24 00 01 07 00 41 00 05 07 00 64 07 00 66 07 00 41 07 00 5C 07 00 66 FF 00 05 00 01 07 00 41 00 06 07 00 64 07 00 66 07 00 41 07 00 5C 07 00 66 07 00 8F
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
    
    public static final boolean isContinuation(@Nullable final FqName name, final boolean isReleaseCoroutines) {
        return isReleaseCoroutines ? Intrinsics.areEqual(name, DescriptorUtils.CONTINUATION_INTERFACE_FQ_NAME_RELEASE) : Intrinsics.areEqual(name, DescriptorUtils.CONTINUATION_INTERFACE_FQ_NAME_EXPERIMENTAL);
    }
    
    static {
        final ModuleDescriptor errorModule = ErrorUtils.getErrorModule();
        Intrinsics.checkExpressionValueIsNotNull(errorModule, "ErrorUtils.getErrorModule()");
        final FqName coroutines_PACKAGE_FQ_NAME_EXPERIMENTAL = DescriptorUtils.COROUTINES_PACKAGE_FQ_NAME_EXPERIMENTAL;
        Intrinsics.checkExpressionValueIsNotNull(coroutines_PACKAGE_FQ_NAME_EXPERIMENTAL, "DescriptorUtils.COROUTIN\u2026KAGE_FQ_NAME_EXPERIMENTAL");
        MutableClassDescriptor $this$apply;
        final MutableClassDescriptor fake_CONTINUATION_CLASS_DESCRIPTOR_EXPERIMENTAL = $this$apply = new MutableClassDescriptor(new EmptyPackageFragmentDescriptor(errorModule, coroutines_PACKAGE_FQ_NAME_EXPERIMENTAL), ClassKind.INTERFACE, (boolean)(0 != 0), (boolean)(0 != 0), DescriptorUtils.CONTINUATION_INTERFACE_FQ_NAME_EXPERIMENTAL.shortName(), SourceElement.NO_SOURCE, LockBasedStorageManager.NO_LOCKS);
        final int n = 0;
        $this$apply.setModality(Modality.ABSTRACT);
        $this$apply.setVisibility(Visibilities.PUBLIC);
        final MutableClassDescriptor mutableClassDescriptor = $this$apply;
        final TypeParameterDescriptor withDefaultBound = TypeParameterDescriptorImpl.createWithDefaultBound($this$apply, Annotations.Companion.getEMPTY(), false, Variance.IN_VARIANCE, Name.identifier("T"), 0);
        final MutableClassDescriptor mutableClassDescriptor2 = mutableClassDescriptor;
        TypeParameterDescriptor p1 = withDefaultBound;
        final int n2 = 0;
        mutableClassDescriptor2.setTypeParameterDescriptors(CollectionsKt__CollectionsJVMKt.listOf(p1));
        $this$apply.createTypeConstructor();
        FAKE_CONTINUATION_CLASS_DESCRIPTOR_EXPERIMENTAL = fake_CONTINUATION_CLASS_DESCRIPTOR_EXPERIMENTAL;
        final ModuleDescriptor errorModule2 = ErrorUtils.getErrorModule();
        Intrinsics.checkExpressionValueIsNotNull(errorModule2, "ErrorUtils.getErrorModule()");
        final FqName coroutines_PACKAGE_FQ_NAME_RELEASE = DescriptorUtils.COROUTINES_PACKAGE_FQ_NAME_RELEASE;
        Intrinsics.checkExpressionValueIsNotNull(coroutines_PACKAGE_FQ_NAME_RELEASE, "DescriptorUtils.COROUTINES_PACKAGE_FQ_NAME_RELEASE");
        final MutableClassDescriptor fake_CONTINUATION_CLASS_DESCRIPTOR_RELEASE = $this$apply = new MutableClassDescriptor(new EmptyPackageFragmentDescriptor(errorModule2, coroutines_PACKAGE_FQ_NAME_RELEASE), ClassKind.INTERFACE, (boolean)(0 != 0), (boolean)(0 != 0), DescriptorUtils.CONTINUATION_INTERFACE_FQ_NAME_RELEASE.shortName(), SourceElement.NO_SOURCE, LockBasedStorageManager.NO_LOCKS);
        final int n3 = 0;
        $this$apply.setModality(Modality.ABSTRACT);
        $this$apply.setVisibility(Visibilities.PUBLIC);
        final MutableClassDescriptor mutableClassDescriptor3 = $this$apply;
        final TypeParameterDescriptor withDefaultBound2 = TypeParameterDescriptorImpl.createWithDefaultBound($this$apply, Annotations.Companion.getEMPTY(), false, Variance.IN_VARIANCE, Name.identifier("T"), 0);
        final MutableClassDescriptor mutableClassDescriptor4 = mutableClassDescriptor3;
        p1 = withDefaultBound2;
        final int n4 = 0;
        mutableClassDescriptor4.setTypeParameterDescriptors(CollectionsKt__CollectionsJVMKt.listOf(p1));
        $this$apply.createTypeConstructor();
        FAKE_CONTINUATION_CLASS_DESCRIPTOR_RELEASE = fake_CONTINUATION_CLASS_DESCRIPTOR_RELEASE;
    }
}
