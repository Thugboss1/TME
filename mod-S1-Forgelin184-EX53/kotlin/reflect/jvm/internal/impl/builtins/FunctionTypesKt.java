// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.JvmOverloads;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.BuiltInAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.builtins.functions.BuiltInFictitiousFunctionClassFactory;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class FunctionTypesKt
{
    public static final boolean isFunctionType(@NotNull final KotlinType $this$isFunctionType) {
        Intrinsics.checkParameterIsNotNull($this$isFunctionType, "$this$isFunctionType");
        final ClassifierDescriptor declarationDescriptor = $this$isFunctionType.getConstructor().getDeclarationDescriptor();
        return ((declarationDescriptor != null) ? getFunctionalClassKind(declarationDescriptor) : null) == FunctionClassDescriptor.Kind.Function;
    }
    
    public static final boolean isSuspendFunctionType(@NotNull final KotlinType $this$isSuspendFunctionType) {
        Intrinsics.checkParameterIsNotNull($this$isSuspendFunctionType, "$this$isSuspendFunctionType");
        final ClassifierDescriptor declarationDescriptor = $this$isSuspendFunctionType.getConstructor().getDeclarationDescriptor();
        return ((declarationDescriptor != null) ? getFunctionalClassKind(declarationDescriptor) : null) == FunctionClassDescriptor.Kind.SuspendFunction;
    }
    
    public static final boolean isBuiltinFunctionalType(@NotNull final KotlinType $this$isBuiltinFunctionalType) {
        Intrinsics.checkParameterIsNotNull($this$isBuiltinFunctionalType, "$this$isBuiltinFunctionalType");
        final ClassifierDescriptor declarationDescriptor = $this$isBuiltinFunctionalType.getConstructor().getDeclarationDescriptor();
        final FunctionClassDescriptor.Kind kind = (declarationDescriptor != null) ? getFunctionalClassKind(declarationDescriptor) : null;
        return kind == FunctionClassDescriptor.Kind.Function || kind == FunctionClassDescriptor.Kind.SuspendFunction;
    }
    
    public static final boolean isBuiltinExtensionFunctionalType(@NotNull final KotlinType $this$isBuiltinExtensionFunctionalType) {
        Intrinsics.checkParameterIsNotNull($this$isBuiltinExtensionFunctionalType, "$this$isBuiltinExtensionFunctionalType");
        return isBuiltinFunctionalType($this$isBuiltinExtensionFunctionalType) && isTypeAnnotatedWithExtensionFunctionType($this$isBuiltinExtensionFunctionalType);
    }
    
    private static final boolean isTypeAnnotatedWithExtensionFunctionType(@NotNull final KotlinType $this$isTypeAnnotatedWithExtensionFunctionType) {
        final Annotations annotations = $this$isTypeAnnotatedWithExtensionFunctionType.getAnnotations();
        final FqName extensionFunctionType = KotlinBuiltIns.FQ_NAMES.extensionFunctionType;
        Intrinsics.checkExpressionValueIsNotNull(extensionFunctionType, "KotlinBuiltIns.FQ_NAMES.extensionFunctionType");
        return annotations.findAnnotation(extensionFunctionType) != null;
    }
    
    @Nullable
    public static final FunctionClassDescriptor.Kind getFunctionalClassKind(@NotNull final DeclarationDescriptor $this$getFunctionalClassKind) {
        Intrinsics.checkParameterIsNotNull($this$getFunctionalClassKind, "$this$getFunctionalClassKind");
        if (!($this$getFunctionalClassKind instanceof ClassDescriptor)) {
            return null;
        }
        if (!KotlinBuiltIns.isUnderKotlinPackage($this$getFunctionalClassKind)) {
            return null;
        }
        return getFunctionalClassKind(DescriptorUtilsKt.getFqNameUnsafe($this$getFunctionalClassKind));
    }
    
    private static final FunctionClassDescriptor.Kind getFunctionalClassKind(@NotNull final FqNameUnsafe $this$getFunctionalClassKind) {
        if (!$this$getFunctionalClassKind.isSafe() || $this$getFunctionalClassKind.isRoot()) {
            return null;
        }
        final BuiltInFictitiousFunctionClassFactory.Companion companion = BuiltInFictitiousFunctionClassFactory.Companion;
        final String string = $this$getFunctionalClassKind.shortName().asString();
        Intrinsics.checkExpressionValueIsNotNull(string, "shortName().asString()");
        final FqName parent = $this$getFunctionalClassKind.toSafe().parent();
        Intrinsics.checkExpressionValueIsNotNull(parent, "toSafe().parent()");
        return companion.getFunctionalClassKind(string, parent);
    }
    
    @Nullable
    public static final KotlinType getReceiverTypeFromFunctionType(@NotNull final KotlinType $this$getReceiverTypeFromFunctionType) {
        Intrinsics.checkParameterIsNotNull($this$getReceiverTypeFromFunctionType, "$this$getReceiverTypeFromFunctionType");
        final boolean builtinFunctionalType = isBuiltinFunctionalType($this$getReceiverTypeFromFunctionType);
        if (_Assertions.ENABLED && !builtinFunctionalType) {
            final int n = 0;
            throw new AssertionError((Object)("Not a function type: " + $this$getReceiverTypeFromFunctionType));
        }
        return isTypeAnnotatedWithExtensionFunctionType($this$getReceiverTypeFromFunctionType) ? CollectionsKt___CollectionsKt.first((List<? extends TypeProjection>)$this$getReceiverTypeFromFunctionType.getArguments()).getType() : null;
    }
    
    @NotNull
    public static final KotlinType getReturnTypeFromFunctionType(@NotNull final KotlinType $this$getReturnTypeFromFunctionType) {
        Intrinsics.checkParameterIsNotNull($this$getReturnTypeFromFunctionType, "$this$getReturnTypeFromFunctionType");
        final boolean builtinFunctionalType = isBuiltinFunctionalType($this$getReturnTypeFromFunctionType);
        if (_Assertions.ENABLED && !builtinFunctionalType) {
            final int n = 0;
            throw new AssertionError((Object)("Not a function type: " + $this$getReturnTypeFromFunctionType));
        }
        final KotlinType type = CollectionsKt___CollectionsKt.last((List<? extends TypeProjection>)$this$getReturnTypeFromFunctionType.getArguments()).getType();
        Intrinsics.checkExpressionValueIsNotNull(type, "arguments.last().type");
        return type;
    }
    
    @NotNull
    public static final List<TypeProjection> getValueParameterTypesFromFunctionType(@NotNull final KotlinType $this$getValueParameterTypesFromFunctionType) {
        Intrinsics.checkParameterIsNotNull($this$getValueParameterTypesFromFunctionType, "$this$getValueParameterTypesFromFunctionType");
        final boolean builtinFunctionalType = isBuiltinFunctionalType($this$getValueParameterTypesFromFunctionType);
        if (_Assertions.ENABLED && !builtinFunctionalType) {
            final int n = 0;
            throw new AssertionError((Object)("Not a function type: " + $this$getValueParameterTypesFromFunctionType));
        }
        final List arguments = $this$getValueParameterTypesFromFunctionType.getArguments();
        final int first = isBuiltinExtensionFunctionalType($this$getValueParameterTypesFromFunctionType) ? 1 : 0;
        final int last = arguments.size() - 1;
        final boolean b = first <= last;
        if (_Assertions.ENABLED && !b) {
            final int n2 = 0;
            throw new AssertionError((Object)("Not an exact function type: " + $this$getValueParameterTypesFromFunctionType));
        }
        return arguments.subList(first, last);
    }
    
    @Nullable
    public static final Name extractParameterNameFromFunctionTypeArgument(@NotNull final KotlinType $this$extractParameterNameFromFunctionTypeArgument) {
        Intrinsics.checkParameterIsNotNull($this$extractParameterNameFromFunctionTypeArgument, "$this$extractParameterNameFromFunctionTypeArgument");
        final Annotations annotations = $this$extractParameterNameFromFunctionTypeArgument.getAnnotations();
        final FqName parameterName = KotlinBuiltIns.FQ_NAMES.parameterName;
        Intrinsics.checkExpressionValueIsNotNull(parameterName, "KotlinBuiltIns.FQ_NAMES.parameterName");
        final AnnotationDescriptor annotation2 = annotations.findAnnotation(parameterName);
        if (annotation2 != null) {
            final AnnotationDescriptor annotation = annotation2;
            StringValue singleOrNull;
            if (!((singleOrNull = CollectionsKt___CollectionsKt.singleOrNull((Iterable<? extends StringValue>)annotation.getAllValueArguments().values())) instanceof StringValue)) {
                singleOrNull = null;
            }
            final StringValue stringValue = singleOrNull;
            if (stringValue != null) {
                final String s = stringValue.getValue();
                if (s != null) {
                    final String it = s;
                    final int n = 0;
                    final String s2 = Name.isValidIdentifier(it) ? it : null;
                    if (s2 != null) {
                        final String name = s2;
                        return Name.identifier(name);
                    }
                }
            }
            return null;
        }
        return null;
    }
    
    @NotNull
    public static final List<TypeProjection> getFunctionTypeArgumentProjections(@Nullable final KotlinType receiverType, @NotNull final List<? extends KotlinType> parameterTypes, @Nullable final List<Name> parameterNames, @NotNull final KotlinType returnType, @NotNull final KotlinBuiltIns builtIns) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "parameterTypes"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_3         /* returnType */
        //     8: ldc_w           "returnType"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload           builtIns
        //    16: ldc_w           "builtIns"
        //    19: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    22: new             Ljava/util/ArrayList;
        //    25: dup            
        //    26: aload_1         /* parameterTypes */
        //    27: invokeinterface java/util/List.size:()I
        //    32: aload_0         /* receiverType */
        //    33: ifnull          40
        //    36: iconst_1       
        //    37: goto            41
        //    40: iconst_0       
        //    41: iadd           
        //    42: iconst_1       
        //    43: iadd           
        //    44: invokespecial   java/util/ArrayList.<init>:(I)V
        //    47: astore          arguments
        //    49: aload           arguments
        //    51: checkcast       Ljava/util/Collection;
        //    54: aload_0         /* receiverType */
        //    55: dup            
        //    56: ifnull          65
        //    59: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.asTypeProjection:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //    62: goto            67
        //    65: pop            
        //    66: aconst_null    
        //    67: invokestatic    kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.addIfNotNull:(Ljava/util/Collection;Ljava/lang/Object;)V
        //    70: aload_1         /* parameterTypes */
        //    71: checkcast       Ljava/lang/Iterable;
        //    74: astore          $this$mapIndexedTo$iv
        //    76: iconst_0       
        //    77: istore          $i$f$mapIndexedTo
        //    79: iconst_0       
        //    80: istore          index$iv
        //    82: aload           $this$mapIndexedTo$iv
        //    84: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    89: astore          9
        //    91: aload           9
        //    93: invokeinterface java/util/Iterator.hasNext:()Z
        //    98: ifeq            323
        //   101: aload           9
        //   103: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   108: astore          item$iv
        //   110: aload           arguments
        //   112: checkcast       Ljava/util/Collection;
        //   115: iload           index$iv
        //   117: iinc            index$iv, 1
        //   120: istore          11
        //   122: astore          12
        //   124: iconst_0       
        //   125: istore          13
        //   127: iload           11
        //   129: ifge            135
        //   132: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   135: iload           11
        //   137: istore          14
        //   139: aload           12
        //   141: iload           14
        //   143: aload           item$iv
        //   145: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   148: astore          15
        //   150: istore          16
        //   152: astore          24
        //   154: iconst_0       
        //   155: istore          $i$a$-mapIndexedTo-FunctionTypesKt$getFunctionTypeArgumentProjections$1
        //   157: aload_2         /* parameterNames */
        //   158: dup            
        //   159: ifnull          208
        //   162: iload           index
        //   164: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   169: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   172: dup            
        //   173: ifnull          208
        //   176: astore          18
        //   178: iconst_0       
        //   179: istore          19
        //   181: iconst_0       
        //   182: istore          20
        //   184: aload           18
        //   186: astore          it
        //   188: iconst_0       
        //   189: istore          $i$a$-takeUnless-FunctionTypesKt$getFunctionTypeArgumentProjections$1$name$1
        //   191: aload           it
        //   193: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.isSpecial:()Z
        //   196: ifne            204
        //   199: aload           18
        //   201: goto            205
        //   204: aconst_null    
        //   205: goto            210
        //   208: pop            
        //   209: aconst_null    
        //   210: astore          name
        //   212: aload           name
        //   214: ifnull          298
        //   217: new             Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/BuiltInAnnotationDescriptor;
        //   220: dup            
        //   221: aload           builtIns
        //   223: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.FQ_NAMES:Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames;
        //   226: getfield        kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames.parameterName:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   229: dup            
        //   230: ldc             "KotlinBuiltIns.FQ_NAMES.parameterName"
        //   232: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   235: ldc_w           "name"
        //   238: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   241: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/StringValue;
        //   244: dup            
        //   245: aload           name
        //   247: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   250: dup            
        //   251: ldc_w           "name.asString()"
        //   254: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   257: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/StringValue.<init>:(Ljava/lang/String;)V
        //   260: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   263: invokestatic    kotlin/collections/MapsKt.mapOf:(Lkotlin/Pair;)Ljava/util/Map;
        //   266: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/BuiltInAnnotationDescriptor.<init>:(Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;Lkotlin/reflect/jvm/internal/impl/name/FqName;Ljava/util/Map;)V
        //   269: astore          parameterNameAnnotation
        //   271: aload           type
        //   273: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //   276: aload           type
        //   278: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   281: checkcast       Ljava/lang/Iterable;
        //   284: aload           parameterNameAnnotation
        //   286: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;
        //   289: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.create:(Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   292: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.replaceAnnotations:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   295: goto            300
        //   298: aload           type
        //   300: astore          typeToUse
        //   302: aload           typeToUse
        //   304: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.asTypeProjection:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   307: nop            
        //   308: astore          25
        //   310: aload           24
        //   312: aload           25
        //   314: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   319: pop            
        //   320: goto            91
        //   323: aload           arguments
        //   325: checkcast       Ljava/util/Collection;
        //   328: pop            
        //   329: aload           arguments
        //   331: aload_3         /* returnType */
        //   332: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.asTypeProjection:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   335: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   338: pop            
        //   339: aload           arguments
        //   341: checkcast       Ljava/util/List;
        //   344: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List<+Lkotlin/reflect/jvm/internal/impl/types/KotlinType;>;Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/name/Name;>;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;>;
        //    StackMapTable: 00 0D FF 00 28 00 05 07 00 12 07 00 DE 07 00 DE 07 00 12 07 00 43 00 03 08 00 16 08 00 16 01 FF 00 00 00 05 07 00 12 07 00 DE 07 00 DE 07 00 12 07 00 43 00 04 08 00 16 08 00 16 01 01 FF 00 17 00 06 00 07 00 DE 07 00 DE 07 00 12 07 00 43 07 01 27 00 02 07 01 2C 07 00 12 FF 00 01 00 06 00 07 00 DE 07 00 DE 07 00 12 07 00 43 07 01 27 00 02 07 01 2C 07 00 C7 FF 00 17 00 0A 00 00 07 00 DE 07 00 12 07 00 43 07 01 27 00 00 01 07 01 3E 00 00 FE 00 2B 07 00 04 01 07 01 2C FF 00 44 00 19 00 00 07 00 DE 07 00 12 07 00 43 07 01 27 00 00 01 07 01 3E 00 00 00 00 00 07 00 12 00 00 00 00 00 00 00 00 07 01 2C 00 00 40 07 00 81 42 07 00 04 41 07 00 81 FB 00 57 FF 00 01 00 19 00 00 07 00 DE 07 00 12 07 00 43 07 01 27 00 00 01 07 01 3E 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 01 2C 00 01 07 00 12 FF 00 16 00 06 00 00 00 07 00 12 00 07 01 27 00 00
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
    
    @JvmOverloads
    @NotNull
    public static final SimpleType createFunctionType(@NotNull final KotlinBuiltIns builtIns, @NotNull final Annotations annotations, @Nullable final KotlinType receiverType, @NotNull final List<? extends KotlinType> parameterTypes, @Nullable final List<Name> parameterNames, @NotNull final KotlinType returnType, final boolean suspendFunction) {
        Intrinsics.checkParameterIsNotNull(builtIns, "builtIns");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Intrinsics.checkParameterIsNotNull(parameterTypes, "parameterTypes");
        Intrinsics.checkParameterIsNotNull(returnType, "returnType");
        final List arguments = getFunctionTypeArgumentProjections(receiverType, parameterTypes, parameterNames, returnType, builtIns);
        final int size = parameterTypes.size();
        final int parameterCount = (receiverType == null) ? size : (size + 1);
        final ClassDescriptor value = suspendFunction ? builtIns.getSuspendFunction(parameterCount) : builtIns.getFunction(parameterCount);
        Intrinsics.checkExpressionValueIsNotNull(value, "if (suspendFunction) bui\u2026tFunction(parameterCount)");
        final ClassDescriptor classDescriptor = value;
        Annotations create = null;
        Label_0158: {
            if (receiverType != null) {
                final FqName extensionFunctionType = KotlinBuiltIns.FQ_NAMES.extensionFunctionType;
                Intrinsics.checkExpressionValueIsNotNull(extensionFunctionType, "KotlinBuiltIns.FQ_NAMES.extensionFunctionType");
                if (annotations.findAnnotation(extensionFunctionType) == null) {
                    final Annotations.Companion companion = Annotations.Companion;
                    final Iterable $this$plus = annotations;
                    final FqName extensionFunctionType2 = KotlinBuiltIns.FQ_NAMES.extensionFunctionType;
                    Intrinsics.checkExpressionValueIsNotNull(extensionFunctionType2, "KotlinBuiltIns.FQ_NAMES.extensionFunctionType");
                    create = companion.create(CollectionsKt___CollectionsKt.plus($this$plus, new BuiltInAnnotationDescriptor(builtIns, extensionFunctionType2, MapsKt__MapsKt.emptyMap())));
                    break Label_0158;
                }
            }
            create = annotations;
        }
        final Annotations typeAnnotations = create;
        return KotlinTypeFactory.simpleNotNullType(typeAnnotations, classDescriptor, arguments);
    }
}
