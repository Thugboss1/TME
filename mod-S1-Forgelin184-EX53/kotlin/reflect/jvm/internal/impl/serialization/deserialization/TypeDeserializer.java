// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeBasedStarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.SuspendFunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.jvm.functions.Function1;

public final class TypeDeserializer
{
    private final Function1<Integer, ClassDescriptor> classDescriptors;
    private final Function1<Integer, ClassifierDescriptor> typeAliasDescriptors;
    private final Map<Integer, TypeParameterDescriptor> typeParameterDescriptors;
    private final DeserializationContext c;
    private final TypeDeserializer parent;
    private final String debugName;
    private final String containerPresentableName;
    private boolean experimentalSuspendFunctionTypeEncountered;
    
    @NotNull
    public final List<TypeParameterDescriptor> getOwnTypeParameters() {
        return CollectionsKt___CollectionsKt.toList((Iterable<? extends TypeParameterDescriptor>)this.typeParameterDescriptors.values());
    }
    
    @NotNull
    public final KotlinType type(@NotNull final ProtoBuf.Type proto) {
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        if (proto.hasFlexibleTypeCapabilitiesId()) {
            final String id = this.c.getNameResolver().getString(proto.getFlexibleTypeCapabilitiesId());
            final SimpleType lowerBound = this.simpleType(proto);
            final ProtoBuf.Type flexibleUpperBound = ProtoTypeTableUtilKt.flexibleUpperBound(proto, this.c.getTypeTable());
            if (flexibleUpperBound == null) {
                Intrinsics.throwNpe();
            }
            final SimpleType upperBound = this.simpleType(flexibleUpperBound);
            return this.c.getComponents().getFlexibleTypeDeserializer().create(proto, id, lowerBound, upperBound);
        }
        return this.simpleType(proto);
    }
    
    @NotNull
    public final SimpleType simpleType(@NotNull final ProtoBuf.Type proto) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "proto"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: nop            
        //     7: aload_1         /* proto */
        //     8: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.hasClassName:()Z
        //    11: ifeq            25
        //    14: aload_0         /* this */
        //    15: aload_1         /* proto */
        //    16: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.getClassName:()I
        //    19: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.computeLocalClassifierReplacementType:(I)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    22: goto            44
        //    25: aload_1         /* proto */
        //    26: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.hasTypeAliasName:()Z
        //    29: ifeq            43
        //    32: aload_0         /* this */
        //    33: aload_1         /* proto */
        //    34: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.getTypeAliasName:()I
        //    37: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.computeLocalClassifierReplacementType:(I)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    40: goto            44
        //    43: aconst_null    
        //    44: astore_2        /* localClassifierType */
        //    45: aload_2         /* localClassifierType */
        //    46: ifnull          51
        //    49: aload_2         /* localClassifierType */
        //    50: areturn        
        //    51: aload_0         /* this */
        //    52: aload_1         /* proto */
        //    53: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.typeConstructor:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    56: astore_3        /* constructor */
        //    57: aload_3         /* constructor */
        //    58: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //    63: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    66: invokestatic    kotlin/reflect/jvm/internal/impl/types/ErrorUtils.isError:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //    69: ifeq            87
        //    72: aload_3         /* constructor */
        //    73: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    76: aload_3         /* constructor */
        //    77: invokestatic    kotlin/reflect/jvm/internal/impl/types/ErrorUtils.createErrorTypeWithCustomConstructor:(Ljava/lang/String;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    80: dup            
        //    81: ldc             "ErrorUtils.createErrorTy\u2026.toString(), constructor)"
        //    83: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    86: areturn        
        //    87: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedAnnotations;
        //    90: dup            
        //    91: aload_0         /* this */
        //    92: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //    95: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //    98: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer$simpleType$annotations$1;
        //   101: dup            
        //   102: aload_0         /* this */
        //   103: aload_1         /* proto */
        //   104: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer$simpleType$annotations$1.<init>:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)V
        //   107: checkcast       Lkotlin/jvm/functions/Function0;
        //   110: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedAnnotations.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/jvm/functions/Function0;)V
        //   113: astore          annotations
        //   115: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer$simpleType$1;
        //   118: dup            
        //   119: aload_0         /* this */
        //   120: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer$simpleType$1.<init>:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;)V
        //   123: astore          $fun$collectAllArguments$1
        //   125: aload           $fun$collectAllArguments$1
        //   127: aload_1         /* proto */
        //   128: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer$simpleType$1.invoke:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Ljava/util/List;
        //   131: checkcast       Ljava/lang/Iterable;
        //   134: astore          $this$mapIndexed$iv
        //   136: iconst_0       
        //   137: istore          $i$f$mapIndexed
        //   139: aload           $this$mapIndexed$iv
        //   141: astore          9
        //   143: new             Ljava/util/ArrayList;
        //   146: dup            
        //   147: aload           $this$mapIndexed$iv
        //   149: bipush          10
        //   151: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   154: invokespecial   java/util/ArrayList.<init>:(I)V
        //   157: checkcast       Ljava/util/Collection;
        //   160: astore          destination$iv$iv
        //   162: iconst_0       
        //   163: istore          $i$f$mapIndexedTo
        //   165: iconst_0       
        //   166: istore          index$iv$iv
        //   168: aload           $this$mapIndexedTo$iv$iv
        //   170: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   175: astore          13
        //   177: aload           13
        //   179: invokeinterface java/util/Iterator.hasNext:()Z
        //   184: ifeq            281
        //   187: aload           13
        //   189: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   194: astore          item$iv$iv
        //   196: aload           destination$iv$iv
        //   198: iload           index$iv$iv
        //   200: iinc            index$iv$iv, 1
        //   203: istore          15
        //   205: astore          16
        //   207: iconst_0       
        //   208: istore          17
        //   210: iload           15
        //   212: ifge            218
        //   215: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   218: iload           15
        //   220: istore          18
        //   222: aload           16
        //   224: iload           18
        //   226: aload           item$iv$iv
        //   228: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument;
        //   231: astore          19
        //   233: istore          20
        //   235: astore          22
        //   237: iconst_0       
        //   238: istore          $i$a$-mapIndexed-TypeDeserializer$simpleType$arguments$1
        //   240: aload_0         /* this */
        //   241: aload_3         /* constructor */
        //   242: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   247: dup            
        //   248: ldc             "constructor.parameters"
        //   250: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   253: iload           index
        //   255: invokestatic    kotlin/collections/CollectionsKt.getOrNull:(Ljava/util/List;I)Ljava/lang/Object;
        //   258: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   261: aload           argumentProto
        //   263: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.typeArgument:(Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument;)Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   266: astore          23
        //   268: aload           22
        //   270: aload           23
        //   272: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   277: pop            
        //   278: goto            177
        //   281: aload           destination$iv$iv
        //   283: checkcast       Ljava/util/List;
        //   286: checkcast       Ljava/lang/Iterable;
        //   289: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   292: astore          arguments
        //   294: getstatic       kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.SUSPEND_TYPE:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   297: aload_1         /* proto */
        //   298: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.getFlags:()I
        //   301: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   304: dup            
        //   305: ldc_w           "Flags.SUSPEND_TYPE.get(proto.flags)"
        //   308: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   311: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   314: ifeq            336
        //   317: aload_0         /* this */
        //   318: aload           annotations
        //   320: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   323: aload_3         /* constructor */
        //   324: aload           arguments
        //   326: aload_1         /* proto */
        //   327: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.getNullable:()Z
        //   330: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.createSuspendFunctionType:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;Z)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   333: goto            351
        //   336: aload           annotations
        //   338: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   341: aload_3         /* constructor */
        //   342: aload           arguments
        //   344: aload_1         /* proto */
        //   345: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.getNullable:()Z
        //   348: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleType:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;Z)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   351: astore          simpleType
        //   353: aload_1         /* proto */
        //   354: aload_0         /* this */
        //   355: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   358: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   361: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.abbreviatedType:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   364: dup            
        //   365: ifnull          371
        //   368: goto            375
        //   371: pop            
        //   372: aload           simpleType
        //   374: areturn        
        //   375: astore          abbreviatedTypeProto
        //   377: aload           simpleType
        //   379: aload_0         /* this */
        //   380: aload           abbreviatedTypeProto
        //   382: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.simpleType:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   385: invokestatic    kotlin/reflect/jvm/internal/impl/types/SpecialTypesKt.withAbbreviation:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/types/SimpleType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   388: areturn        
        //    StackMapTable: 00 0C 19 11 40 07 00 6C 06 FD 00 23 00 07 00 99 FF 00 59 00 0E 07 00 02 07 00 40 00 07 00 99 07 00 B4 00 00 00 00 00 07 00 D3 00 01 07 00 D9 00 00 FE 00 28 07 00 04 01 07 00 D3 FF 00 3E 00 0B 07 00 02 07 00 40 00 07 00 99 07 00 B4 00 00 00 00 00 07 00 D3 00 00 FF 00 36 00 07 07 00 02 07 00 40 00 07 00 99 07 00 B4 00 07 00 FA 00 00 FF 00 0E 00 02 07 00 02 07 00 40 00 01 07 00 6C FF 00 13 00 08 00 00 00 00 00 00 00 07 00 6C 00 01 07 00 40 FF 00 03 00 08 07 00 02 00 00 00 00 00 00 07 00 6C 00 01 07 00 40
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
    
    private final TypeConstructor typeConstructor(final ProtoBuf.Type proto) {
        final TypeDeserializer$typeConstructor.TypeDeserializer$typeConstructor$1 $fun$notFoundClass$1 = new TypeDeserializer$typeConstructor.TypeDeserializer$typeConstructor$1(this, proto);
        TypeConstructor typeConstructor;
        if (proto.hasClassName()) {
            ClassDescriptor invoke;
            if ((invoke = this.classDescriptors.invoke(proto.getClassName())) == null) {
                invoke = $fun$notFoundClass$1.invoke(proto.getClassName());
            }
            Intrinsics.checkExpressionValueIsNotNull(typeConstructor = invoke.getTypeConstructor(), "(classDescriptors(proto.\u2026assName)).typeConstructor");
        }
        else if (proto.hasTypeParameter()) {
            if ((typeConstructor = this.typeParameterTypeConstructor(proto.getTypeParameter())) == null) {
                Intrinsics.checkExpressionValueIsNotNull(typeConstructor = ErrorUtils.createErrorTypeConstructor("Unknown type parameter " + proto.getTypeParameter() + ". Please try recompiling module containing \"" + this.containerPresentableName + '\"'), "ErrorUtils.createErrorTy\u2026\\\"\"\n                    )");
            }
        }
        else {
            if (proto.hasTypeParameterName()) {
                final DeclarationDescriptor container = this.c.getContainingDeclaration();
                final String name = this.c.getNameResolver().getString(proto.getTypeParameterName());
                while (true) {
                    for (final Object next : this.getOwnTypeParameters()) {
                        final TypeParameterDescriptor it = (TypeParameterDescriptor)next;
                        final int n = 0;
                        if (Intrinsics.areEqual(it.getName().asString(), name)) {
                            final TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor)next;
                            final TypeParameterDescriptor typeParameterDescriptor2;
                            final TypeParameterDescriptor parameter = typeParameterDescriptor2 = typeParameterDescriptor;
                            if (typeParameterDescriptor2 != null && (typeConstructor = typeParameterDescriptor2.getTypeConstructor()) != null) {
                                return typeConstructor;
                            }
                            Intrinsics.checkExpressionValueIsNotNull(typeConstructor = ErrorUtils.createErrorTypeConstructor("Deserialized type parameter " + name + " in " + container), "ErrorUtils.createErrorTy\u2026ter $name in $container\")");
                            return typeConstructor;
                        }
                    }
                    final TypeParameterDescriptor typeParameterDescriptor = null;
                    continue;
                }
            }
            if (proto.hasTypeAliasName()) {
                ClassifierDescriptor classifierDescriptor;
                if ((classifierDescriptor = this.typeAliasDescriptors.invoke(proto.getTypeAliasName())) == null) {
                    classifierDescriptor = $fun$notFoundClass$1.invoke(proto.getTypeAliasName());
                }
                Intrinsics.checkExpressionValueIsNotNull(typeConstructor = classifierDescriptor.getTypeConstructor(), "(typeAliasDescriptors(pr\u2026iasName)).typeConstructor");
            }
            else {
                Intrinsics.checkExpressionValueIsNotNull(typeConstructor = ErrorUtils.createErrorTypeConstructor("Unknown type"), "ErrorUtils.createErrorTy\u2026nstructor(\"Unknown type\")");
            }
        }
        return typeConstructor;
    }
    
    private final SimpleType createSuspendFunctionType(final Annotations annotations, final TypeConstructor functionTypeConstructor, final List<? extends TypeProjection> arguments, final boolean nullable) {
        final SimpleType result = switch (functionTypeConstructor.getParameters().size() - arguments.size()) {
            case 0 -> this.createSuspendFunctionTypeForBasicCase(annotations, functionTypeConstructor, arguments, nullable);
            case 1 -> {
                final int arity = arguments.size() - 1;
                if (arity >= 0) {
                    final ClassDescriptor suspendFunction = functionTypeConstructor.getBuiltIns().getSuspendFunction(arity);
                    Intrinsics.checkExpressionValueIsNotNull(suspendFunction, "functionTypeConstructor.\u2026getSuspendFunction(arity)");
                    final TypeConstructor typeConstructor = suspendFunction.getTypeConstructor();
                    Intrinsics.checkExpressionValueIsNotNull(typeConstructor, "functionTypeConstructor.\u2026on(arity).typeConstructor");
                    yield KotlinTypeFactory.simpleType(annotations, typeConstructor, arguments, nullable);
                }
                yield null;
            }
            default -> null;
        };
        SimpleType errorTypeWithArguments;
        if ((errorTypeWithArguments = result) == null) {
            Intrinsics.checkExpressionValueIsNotNull(errorTypeWithArguments = ErrorUtils.createErrorTypeWithArguments("Bad suspend function in metadata with constructor: " + functionTypeConstructor, (List<TypeProjection>)arguments), "ErrorUtils.createErrorTy\u2026      arguments\n        )");
        }
        return errorTypeWithArguments;
    }
    
    private final SimpleType createSuspendFunctionTypeForBasicCase(final Annotations annotations, final TypeConstructor functionTypeConstructor, final List<? extends TypeProjection> arguments, final boolean nullable) {
        final SimpleType functionType = KotlinTypeFactory.simpleType(annotations, functionTypeConstructor, arguments, nullable);
        return FunctionTypesKt.isFunctionType(functionType) ? this.transformRuntimeFunctionTypeToSuspendFunction(functionType) : null;
    }
    
    private final SimpleType transformRuntimeFunctionTypeToSuspendFunction(final KotlinType funType) {
        final boolean isReleaseCoroutines = this.c.getComponents().getConfiguration().getReleaseCoroutines();
        final TypeProjection typeProjection = CollectionsKt___CollectionsKt.lastOrNull((List<? extends TypeProjection>)FunctionTypesKt.getValueParameterTypesFromFunctionType(funType));
        if (typeProjection != null) {
            final KotlinType type = typeProjection.getType();
            if (type != null) {
                Intrinsics.checkExpressionValueIsNotNull(type, "funType.getValueParamete\u2026ll()?.type ?: return null");
                final KotlinType continuationArgumentType = type;
                final ClassifierDescriptor declarationDescriptor = continuationArgumentType.getConstructor().getDeclarationDescriptor();
                final FqName continuationArgumentFqName = (declarationDescriptor != null) ? DescriptorUtilsKt.getFqNameSafe(declarationDescriptor) : null;
                if (continuationArgumentType.getArguments().size() != 1 || (!SuspendFunctionTypesKt.isContinuation(continuationArgumentFqName, true) && !SuspendFunctionTypesKt.isContinuation(continuationArgumentFqName, false))) {
                    return (SimpleType)funType;
                }
                final KotlinType type2 = CollectionsKt___CollectionsKt.single((List<? extends TypeProjection>)continuationArgumentType.getArguments()).getType();
                Intrinsics.checkExpressionValueIsNotNull(type2, "continuationArgumentType.arguments.single().type");
                final KotlinType suspendReturnType = type2;
                final Object $this$safeAs$iv = this.c.getContainingDeclaration();
                final int $i$f$safeAs = 0;
                Object o;
                if (!((o = $this$safeAs$iv) instanceof CallableDescriptor)) {
                    o = null;
                }
                final CallableDescriptor callableDescriptor = (CallableDescriptor)o;
                if (Intrinsics.areEqual((callableDescriptor != null) ? DescriptorUtilsKt.fqNameOrNull(callableDescriptor) : null, SuspendFunctionTypeUtilKt.KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME)) {
                    return this.createSimpleSuspendFunctionType(funType, suspendReturnType);
                }
                this.experimentalSuspendFunctionTypeEncountered = (this.experimentalSuspendFunctionTypeEncountered || (isReleaseCoroutines && SuspendFunctionTypesKt.isContinuation(continuationArgumentFqName, !isReleaseCoroutines)));
                return this.createSimpleSuspendFunctionType(funType, suspendReturnType);
            }
        }
        return null;
    }
    
    private final SimpleType createSimpleSuspendFunctionType(final KotlinType funType, final KotlinType suspendReturnType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.getBuiltIns:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //     4: aload_1         /* funType */
        //     5: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //     8: aload_1         /* funType */
        //     9: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.getReceiverTypeFromFunctionType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    12: aload_1         /* funType */
        //    13: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.getValueParameterTypesFromFunctionType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/util/List;
        //    16: iconst_1       
        //    17: invokestatic    kotlin/collections/CollectionsKt.dropLast:(Ljava/util/List;I)Ljava/util/List;
        //    20: checkcast       Ljava/lang/Iterable;
        //    23: astore_3       
        //    24: astore          14
        //    26: astore          13
        //    28: astore          12
        //    30: iconst_0       
        //    31: istore          $i$f$map
        //    33: aload_3         /* $this$map$iv */
        //    34: astore          5
        //    36: new             Ljava/util/ArrayList;
        //    39: dup            
        //    40: aload_3         /* $this$map$iv */
        //    41: bipush          10
        //    43: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    46: invokespecial   java/util/ArrayList.<init>:(I)V
        //    49: checkcast       Ljava/util/Collection;
        //    52: astore          destination$iv$iv
        //    54: iconst_0       
        //    55: istore          $i$f$mapTo
        //    57: aload           $this$mapTo$iv$iv
        //    59: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    64: astore          8
        //    66: aload           8
        //    68: invokeinterface java/util/Iterator.hasNext:()Z
        //    73: ifeq            121
        //    76: aload           8
        //    78: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    83: astore          item$iv$iv
        //    85: aload           destination$iv$iv
        //    87: aload           item$iv$iv
        //    89: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //    92: astore          10
        //    94: astore          15
        //    96: iconst_0       
        //    97: istore          $i$a$-unknown-TypeDeserializer$createSimpleSuspendFunctionType$1
        //    99: aload           p1
        //   101: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   106: astore          16
        //   108: aload           15
        //   110: aload           16
        //   112: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   117: pop            
        //   118: goto            66
        //   121: aload           destination$iv$iv
        //   123: checkcast       Ljava/util/List;
        //   126: astore          15
        //   128: aload           12
        //   130: aload           13
        //   132: aload           14
        //   134: aload           15
        //   136: aconst_null    
        //   137: aload_2         /* suspendReturnType */
        //   138: iconst_1       
        //   139: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.createFunctionType:(Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Z)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   142: aload_1         /* funType */
        //   143: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.isMarkedNullable:()Z
        //   146: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.makeNullableAsSpecified:(Z)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   149: areturn        
        //    StackMapTable: 00 02 FF 00 42 00 0F 00 07 00 7E 07 00 7E 00 00 00 07 00 D3 00 07 00 D9 00 00 00 07 01 C0 07 01 12 07 00 7E 00 00 FF 00 36 00 0F 00 07 00 7E 07 00 7E 00 00 00 07 00 D3 00 00 00 00 00 07 01 C0 07 01 12 07 00 7E 00 00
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
    
    private final TypeConstructor typeParameterTypeConstructor(final int typeParameterId) {
        final TypeParameterDescriptor typeParameterDescriptor = this.typeParameterDescriptors.get(typeParameterId);
        TypeConstructor typeConstructor;
        if (typeParameterDescriptor == null || (typeConstructor = typeParameterDescriptor.getTypeConstructor()) == null) {
            final TypeDeserializer parent = this.parent;
            typeConstructor = ((parent != null) ? parent.typeParameterTypeConstructor(typeParameterId) : null);
        }
        return typeConstructor;
    }
    
    private final ClassDescriptor computeClassDescriptor(final int fqNameIndex) {
        final ClassId id = NameResolverUtilKt.getClassId(this.c.getNameResolver(), fqNameIndex);
        if (id.isLocal()) {
            return this.c.getComponents().deserializeClass(id);
        }
        return FindClassInModuleKt.findClassAcrossModuleDependencies(this.c.getComponents().getModuleDescriptor(), id);
    }
    
    private final SimpleType computeLocalClassifierReplacementType(final int className) {
        if (NameResolverUtilKt.getClassId(this.c.getNameResolver(), className).isLocal()) {
            return this.c.getComponents().getLocalClassifierTypeSettings().getReplacementTypeForLocalClassifiers();
        }
        return null;
    }
    
    private final ClassifierDescriptor computeTypeAliasDescriptor(final int fqNameIndex) {
        final ClassId id = NameResolverUtilKt.getClassId(this.c.getNameResolver(), fqNameIndex);
        if (id.isLocal()) {
            return null;
        }
        return FindClassInModuleKt.findTypeAliasAcrossModuleDependencies(this.c.getComponents().getModuleDescriptor(), id);
    }
    
    private final TypeProjection typeArgument(final TypeParameterDescriptor parameter, final ProtoBuf.Type.Argument typeArgumentProto) {
        if (typeArgumentProto.getProjection() == ProtoBuf.Type.Argument.Projection.STAR) {
            TypeProjection typeProjection;
            if (parameter == null) {
                final SimpleType nullableAnyType = this.c.getComponents().getModuleDescriptor().getBuiltIns().getNullableAnyType();
                Intrinsics.checkExpressionValueIsNotNull(nullableAnyType, "c.components.moduleDescr\u2026.builtIns.nullableAnyType");
                typeProjection = new TypeBasedStarProjectionImpl(nullableAnyType);
            }
            else {
                typeProjection = new StarProjectionImpl(parameter);
            }
            return typeProjection;
        }
        final ProtoEnumFlags instance = ProtoEnumFlags.INSTANCE;
        final ProtoBuf.Type.Argument.Projection projection2 = typeArgumentProto.getProjection();
        Intrinsics.checkExpressionValueIsNotNull(projection2, "typeArgumentProto.projection");
        final Variance projection = instance.variance(projection2);
        final ProtoBuf.Type type2 = ProtoTypeTableUtilKt.type(typeArgumentProto, this.c.getTypeTable());
        if (type2 != null) {
            final ProtoBuf.Type type = type2;
            return new TypeProjectionImpl(projection, this.type(type));
        }
        return new TypeProjectionImpl(ErrorUtils.createErrorType("No type recorded"));
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.debugName + ((this.parent == null) ? "" : (". Child of " + this.parent.debugName));
    }
    
    public final boolean getExperimentalSuspendFunctionTypeEncountered() {
        return this.experimentalSuspendFunctionTypeEncountered;
    }
    
    public TypeDeserializer(@NotNull final DeserializationContext c, @Nullable final TypeDeserializer parent, @NotNull final List<ProtoBuf.TypeParameter> typeParameterProtos, @NotNull final String debugName, @NotNull final String containerPresentableName, final boolean experimentalSuspendFunctionTypeEncountered) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "c"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_3         /* typeParameterProtos */
        //     8: ldc_w           "typeParameterProtos"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload           debugName
        //    16: ldc_w           "debugName"
        //    19: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    22: aload           containerPresentableName
        //    24: ldc_w           "containerPresentableName"
        //    27: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    30: aload_0         /* this */
        //    31: invokespecial   java/lang/Object.<init>:()V
        //    34: aload_0         /* this */
        //    35: aload_1         /* c */
        //    36: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //    39: aload_0         /* this */
        //    40: aload_2         /* parent */
        //    41: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.parent:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //    44: aload_0         /* this */
        //    45: aload           debugName
        //    47: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.debugName:Ljava/lang/String;
        //    50: aload_0         /* this */
        //    51: aload           containerPresentableName
        //    53: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.containerPresentableName:Ljava/lang/String;
        //    56: aload_0         /* this */
        //    57: iload           experimentalSuspendFunctionTypeEncountered
        //    59: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.experimentalSuspendFunctionTypeEncountered:Z
        //    62: aload_0         /* this */
        //    63: aload_0         /* this */
        //    64: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //    67: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //    70: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer$classDescriptors$1;
        //    73: dup            
        //    74: aload_0         /* this */
        //    75: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer$classDescriptors$1.<init>:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;)V
        //    78: checkcast       Lkotlin/jvm/functions/Function1;
        //    81: invokeinterface kotlin/reflect/jvm/internal/impl/storage/StorageManager.createMemoizedFunctionWithNullableValues:(Lkotlin/jvm/functions/Function1;)Lkotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNullable;
        //    86: checkcast       Lkotlin/jvm/functions/Function1;
        //    89: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.classDescriptors:Lkotlin/jvm/functions/Function1;
        //    92: aload_0         /* this */
        //    93: aload_0         /* this */
        //    94: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //    97: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   100: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer$typeAliasDescriptors$1;
        //   103: dup            
        //   104: aload_0         /* this */
        //   105: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer$typeAliasDescriptors$1.<init>:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;)V
        //   108: checkcast       Lkotlin/jvm/functions/Function1;
        //   111: invokeinterface kotlin/reflect/jvm/internal/impl/storage/StorageManager.createMemoizedFunctionWithNullableValues:(Lkotlin/jvm/functions/Function1;)Lkotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNullable;
        //   116: checkcast       Lkotlin/jvm/functions/Function1;
        //   119: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.typeAliasDescriptors:Lkotlin/jvm/functions/Function1;
        //   122: aload_0         /* this */
        //   123: aload_3         /* typeParameterProtos */
        //   124: invokeinterface java/util/List.isEmpty:()Z
        //   129: ifeq            149
        //   132: astore          11
        //   134: iconst_0       
        //   135: istore          7
        //   137: invokestatic    kotlin/collections/MapsKt.emptyMap:()Ljava/util/Map;
        //   140: astore          12
        //   142: aload           11
        //   144: aload           12
        //   146: goto            239
        //   149: new             Ljava/util/LinkedHashMap;
        //   152: dup            
        //   153: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   156: astore          result
        //   158: iconst_0       
        //   159: istore          8
        //   161: aload_3         /* typeParameterProtos */
        //   162: checkcast       Ljava/lang/Iterable;
        //   165: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   170: astore          10
        //   172: aload           10
        //   174: invokeinterface java/util/Iterator.hasNext:()Z
        //   179: ifeq            234
        //   182: aload           10
        //   184: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   189: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter;
        //   192: astore          proto
        //   194: aload           result
        //   196: checkcast       Ljava/util/Map;
        //   199: aload           proto
        //   201: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.getId:()I
        //   204: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   207: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedTypeParameterDescriptor;
        //   210: dup            
        //   211: aload_0         /* this */
        //   212: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   215: aload           proto
        //   217: iload           index
        //   219: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedTypeParameterDescriptor.<init>:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter;I)V
        //   222: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   227: pop            
        //   228: iinc            index, 1
        //   231: goto            172
        //   234: aload           result
        //   236: checkcast       Ljava/util/Map;
        //   239: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.typeParameterDescriptors:Ljava/util/Map;
        //   242: return         
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter;>;Ljava/lang/String;Ljava/lang/String;Z)V
        //    StackMapTable: 00 04 FF 00 95 00 04 07 00 02 00 00 07 00 FA 00 01 07 00 02 FF 00 16 00 0B 07 00 02 00 00 00 00 00 00 07 02 DF 01 00 07 00 D9 00 01 07 00 02 FF 00 3D 00 08 00 00 00 00 00 00 00 07 02 DF 00 01 07 00 02 FF 00 04 00 00 00 02 07 00 02 07 00 27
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
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
