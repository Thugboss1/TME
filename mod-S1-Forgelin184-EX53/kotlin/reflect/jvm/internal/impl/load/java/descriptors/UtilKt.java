// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;

public final class UtilKt
{
    @NotNull
    public static final List<ValueParameterDescriptor> copyValueParameters(@NotNull final Collection<ValueParameterData> newValueParametersTypes, @NotNull final Collection<? extends ValueParameterDescriptor> oldValueParameters, @NotNull final CallableDescriptor newOwner) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "newValueParametersTypes"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* oldValueParameters */
        //     7: ldc             "oldValueParameters"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* newOwner */
        //    13: ldc             "newOwner"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_0         /* newValueParametersTypes */
        //    19: invokeinterface java/util/Collection.size:()I
        //    24: aload_1         /* oldValueParameters */
        //    25: invokeinterface java/util/Collection.size:()I
        //    30: if_icmpne       37
        //    33: iconst_1       
        //    34: goto            38
        //    37: iconst_0       
        //    38: istore_3       
        //    39: iconst_0       
        //    40: istore          4
        //    42: getstatic       kotlin/_Assertions.ENABLED:Z
        //    45: ifeq            108
        //    48: iload_3        
        //    49: ifne            108
        //    52: iconst_0       
        //    53: istore          $i$a$-assert-UtilKt$copyValueParameters$1
        //    55: new             Ljava/lang/StringBuilder;
        //    58: dup            
        //    59: invokespecial   java/lang/StringBuilder.<init>:()V
        //    62: ldc             "Different value parameters sizes: Enhanced = "
        //    64: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    67: aload_0         /* newValueParametersTypes */
        //    68: invokeinterface java/util/Collection.size:()I
        //    73: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    76: ldc             ", Old = "
        //    78: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    81: aload_1         /* oldValueParameters */
        //    82: invokeinterface java/util/Collection.size:()I
        //    87: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    90: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    93: astore          null
        //    95: new             Ljava/lang/AssertionError;
        //    98: dup            
        //    99: aload           5
        //   101: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   104: checkcast       Ljava/lang/Throwable;
        //   107: athrow         
        //   108: aload_0         /* newValueParametersTypes */
        //   109: checkcast       Ljava/lang/Iterable;
        //   112: aload_1         /* oldValueParameters */
        //   113: checkcast       Ljava/lang/Iterable;
        //   116: invokestatic    kotlin/collections/CollectionsKt.zip:(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
        //   119: checkcast       Ljava/lang/Iterable;
        //   122: astore_3        /* $this$map$iv */
        //   123: iconst_0       
        //   124: istore          $i$f$map
        //   126: aload_3         /* $this$map$iv */
        //   127: astore          5
        //   129: new             Ljava/util/ArrayList;
        //   132: dup            
        //   133: aload_3         /* $this$map$iv */
        //   134: bipush          10
        //   136: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   139: invokespecial   java/util/ArrayList.<init>:(I)V
        //   142: checkcast       Ljava/util/Collection;
        //   145: astore          destination$iv$iv
        //   147: iconst_0       
        //   148: istore          $i$f$mapTo
        //   150: aload           $this$mapTo$iv$iv
        //   152: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   157: astore          8
        //   159: aload           8
        //   161: invokeinterface java/util/Iterator.hasNext:()Z
        //   166: ifeq            334
        //   169: aload           8
        //   171: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   176: astore          item$iv$iv
        //   178: aload           destination$iv$iv
        //   180: aload           item$iv$iv
        //   182: checkcast       Lkotlin/Pair;
        //   185: astore          10
        //   187: astore          14
        //   189: iconst_0       
        //   190: istore          $i$a$-map-UtilKt$copyValueParameters$2
        //   192: aload           $dstr$newParameter$oldParameter
        //   194: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   197: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/ValueParameterData;
        //   200: astore          newParameter
        //   202: aload           $dstr$newParameter$oldParameter
        //   204: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   207: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   210: astore          oldParameter
        //   212: new             Lkotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl;
        //   215: dup            
        //   216: aload_2         /* newOwner */
        //   217: aconst_null    
        //   218: aload           oldParameter
        //   220: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getIndex:()I
        //   225: aload           oldParameter
        //   227: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   232: aload           oldParameter
        //   234: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   239: dup            
        //   240: ldc             "oldParameter.name"
        //   242: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   245: aload           newParameter
        //   247: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/descriptors/ValueParameterData.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   250: aload           newParameter
        //   252: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/descriptors/ValueParameterData.getHasDefaultValue:()Z
        //   255: aload           oldParameter
        //   257: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.isCrossinline:()Z
        //   262: aload           oldParameter
        //   264: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.isNoinline:()Z
        //   269: aload           oldParameter
        //   271: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getVarargElementType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   276: ifnull          302
        //   279: aload_2         /* newOwner */
        //   280: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   283: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getModule:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //   286: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getBuiltIns:()Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   291: aload           newParameter
        //   293: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/descriptors/ValueParameterData.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   296: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getArrayElementType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   299: goto            303
        //   302: aconst_null    
        //   303: aload           oldParameter
        //   305: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getSource:()Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //   310: dup            
        //   311: ldc             "oldParameter.source"
        //   313: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   316: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;ILkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;ZZZLkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)V
        //   319: astore          15
        //   321: aload           14
        //   323: aload           15
        //   325: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   330: pop            
        //   331: goto            159
        //   334: aload           destination$iv$iv
        //   336: checkcast       Ljava/util/List;
        //   339: areturn        
        //    Signature:
        //  (Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/ValueParameterData;>;Ljava/util/Collection<+Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;>;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;>;
        //    StackMapTable: 00 07 25 40 01 FB 00 45 FF 00 32 00 09 00 00 07 00 53 00 00 00 07 00 16 00 07 00 55 00 00 FF 00 8E 00 0F 00 00 07 00 53 00 00 00 07 00 16 00 07 00 55 00 00 00 00 07 00 69 07 00 16 00 0B 08 00 D4 08 00 D4 07 00 53 05 01 07 00 A1 07 00 A3 07 00 A5 01 01 01 FF 00 00 00 0F 00 00 07 00 53 00 00 00 07 00 16 00 07 00 55 00 00 00 00 07 00 69 07 00 16 00 0C 08 00 D4 08 00 D4 07 00 53 05 01 07 00 A1 07 00 A3 07 00 A5 01 01 01 07 00 A5 FF 00 1E 00 07 00 00 00 00 00 00 07 00 16 00 00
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
    
    @Nullable
    public static final LazyJavaStaticClassScope getParentJavaStaticClassScope(@NotNull final ClassDescriptor $this$getParentJavaStaticClassScope) {
        Intrinsics.checkParameterIsNotNull($this$getParentJavaStaticClassScope, "$this$getParentJavaStaticClassScope");
        final ClassDescriptor superClassNotAny = DescriptorUtilsKt.getSuperClassNotAny($this$getParentJavaStaticClassScope);
        if (superClassNotAny != null) {
            final ClassDescriptor superClassDescriptor = superClassNotAny;
            MemberScope staticScope;
            if (!((staticScope = superClassDescriptor.getStaticScope()) instanceof LazyJavaStaticClassScope)) {
                staticScope = null;
            }
            LazyJavaStaticClassScope parentJavaStaticClassScope;
            if ((parentJavaStaticClassScope = (LazyJavaStaticClassScope)staticScope) == null) {
                parentJavaStaticClassScope = getParentJavaStaticClassScope(superClassDescriptor);
            }
            return parentJavaStaticClassScope;
        }
        return null;
    }
    
    @Nullable
    public static final AnnotationDefaultValue getDefaultValueFromAnnotation(@NotNull final ValueParameterDescriptor $this$getDefaultValueFromAnnotation) {
        Intrinsics.checkParameterIsNotNull($this$getDefaultValueFromAnnotation, "$this$getDefaultValueFromAnnotation");
        final Annotations annotations = $this$getDefaultValueFromAnnotation.getAnnotations();
        final FqName default_VALUE_FQ_NAME = JvmAnnotationNames.DEFAULT_VALUE_FQ_NAME;
        Intrinsics.checkExpressionValueIsNotNull(default_VALUE_FQ_NAME, "JvmAnnotationNames.DEFAULT_VALUE_FQ_NAME");
        final AnnotationDescriptor annotation = annotations.findAnnotation(default_VALUE_FQ_NAME);
        if (annotation != null) {
            final ConstantValue<?> firstArgument = DescriptorUtilsKt.firstArgument(annotation);
            if (firstArgument != null) {
                final Object $this$safeAs$iv = firstArgument;
                final int $i$f$safeAs = 0;
                Object o;
                if (!((o = $this$safeAs$iv) instanceof StringValue)) {
                    o = null;
                }
                final StringValue stringValue = (StringValue)o;
                if (stringValue != null) {
                    final String s = stringValue.getValue();
                    if (s != null) {
                        final String it = s;
                        final int n = 0;
                        return new StringDefaultValue(it);
                    }
                }
            }
        }
        final Annotations annotations2 = $this$getDefaultValueFromAnnotation.getAnnotations();
        final FqName default_NULL_FQ_NAME = JvmAnnotationNames.DEFAULT_NULL_FQ_NAME;
        Intrinsics.checkExpressionValueIsNotNull(default_NULL_FQ_NAME, "JvmAnnotationNames.DEFAULT_NULL_FQ_NAME");
        if (annotations2.hasAnnotation(default_NULL_FQ_NAME)) {
            return NullDefaultValue.INSTANCE;
        }
        return null;
    }
}
