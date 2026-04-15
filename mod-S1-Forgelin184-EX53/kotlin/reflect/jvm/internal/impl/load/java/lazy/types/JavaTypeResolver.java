// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifier;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPrimitiveType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.TypeParameterResolver;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;

public final class JavaTypeResolver
{
    private final LazyJavaResolverContext c;
    private final TypeParameterResolver typeParameterResolver;
    
    @NotNull
    public final KotlinType transformJavaType(@Nullable final JavaType javaType, @NotNull final JavaTypeAttributes attr) {
        Intrinsics.checkParameterIsNotNull(attr, "attr");
        KotlinType kotlinType;
        if (javaType instanceof JavaPrimitiveType) {
            final PrimitiveType primitiveType = ((JavaPrimitiveType)javaType).getType();
            final SimpleType value = (primitiveType != null) ? this.c.getModule().getBuiltIns().getPrimitiveKotlinType(primitiveType) : this.c.getModule().getBuiltIns().getUnitType();
            Intrinsics.checkExpressionValueIsNotNull(value, "if (primitiveType != nul\u2026.module.builtIns.unitType");
            kotlinType = value;
        }
        else if (javaType instanceof JavaClassifierType) {
            kotlinType = this.transformJavaClassifierType((JavaClassifierType)javaType, attr);
        }
        else if (javaType instanceof JavaArrayType) {
            kotlinType = transformArrayType$default(this, (JavaArrayType)javaType, attr, false, 4, null);
        }
        else if (javaType instanceof JavaWildcardType) {
            final JavaType bound = ((JavaWildcardType)javaType).getBound();
            if (bound != null) {
                final JavaType it = bound;
                final int n = 0;
                if ((kotlinType = this.transformJavaType(it, attr)) != null) {
                    return kotlinType;
                }
            }
            final SimpleType defaultBound = this.c.getModule().getBuiltIns().getDefaultBound();
            Intrinsics.checkExpressionValueIsNotNull(defaultBound, "c.module.builtIns.defaultBound");
            kotlinType = defaultBound;
        }
        else {
            if (javaType != null) {
                throw new UnsupportedOperationException("Unsupported type: " + javaType);
            }
            final SimpleType defaultBound2 = this.c.getModule().getBuiltIns().getDefaultBound();
            Intrinsics.checkExpressionValueIsNotNull(defaultBound2, "c.module.builtIns.defaultBound");
            kotlinType = defaultBound2;
        }
        return kotlinType;
    }
    
    @NotNull
    public final KotlinType transformArrayType(@NotNull final JavaArrayType arrayType, @NotNull final JavaTypeAttributes attr, final boolean isVararg) {
        Intrinsics.checkParameterIsNotNull(arrayType, "arrayType");
        Intrinsics.checkParameterIsNotNull(attr, "attr");
        final JavaType javaComponentType = arrayType.getComponentType();
        JavaType javaType;
        if (!((javaType = javaComponentType) instanceof JavaPrimitiveType)) {
            javaType = null;
        }
        final JavaPrimitiveType javaPrimitiveType = (JavaPrimitiveType)javaType;
        final PrimitiveType primitiveType = (javaPrimitiveType != null) ? javaPrimitiveType.getType() : null;
        if (primitiveType != null) {
            final SimpleType primitiveArrayKotlinType = this.c.getModule().getBuiltIns().getPrimitiveArrayKotlinType(primitiveType);
            Intrinsics.checkExpressionValueIsNotNull(primitiveArrayKotlinType, "c.module.builtIns.getPri\u2026KotlinType(primitiveType)");
            final SimpleType jetType = primitiveArrayKotlinType;
            return attr.isForAnnotationParameter() ? jetType : ((KotlinType)KotlinTypeFactory.flexibleType(jetType, jetType.makeNullableAsSpecified(true)));
        }
        final KotlinType componentType = this.transformJavaType(javaComponentType, JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, attr.isForAnnotationParameter(), null, 2, null));
        if (attr.isForAnnotationParameter()) {
            final Variance projectionKind = isVararg ? Variance.OUT_VARIANCE : Variance.INVARIANT;
            final SimpleType arrayType2 = this.c.getModule().getBuiltIns().getArrayType(projectionKind, componentType);
            Intrinsics.checkExpressionValueIsNotNull(arrayType2, "c.module.builtIns.getArr\u2026ctionKind, componentType)");
            return arrayType2;
        }
        final SimpleType arrayType3 = this.c.getModule().getBuiltIns().getArrayType(Variance.INVARIANT, componentType);
        Intrinsics.checkExpressionValueIsNotNull(arrayType3, "c.module.builtIns.getArr\u2026INVARIANT, componentType)");
        return KotlinTypeFactory.flexibleType(arrayType3, this.c.getModule().getBuiltIns().getArrayType(Variance.OUT_VARIANCE, componentType).makeNullableAsSpecified(true));
    }
    
    public static /* synthetic */ KotlinType transformArrayType$default(final JavaTypeResolver javaTypeResolver, final JavaArrayType arrayType, final JavaTypeAttributes attr, boolean isVararg, final int n, final Object o) {
        if ((n & 0x4) != 0x0) {
            isVararg = false;
        }
        return javaTypeResolver.transformArrayType(arrayType, attr, isVararg);
    }
    
    private final KotlinType transformJavaClassifierType(final JavaClassifierType javaType, final JavaTypeAttributes attr) {
        final JavaTypeResolver$transformJavaClassifierType.JavaTypeResolver$transformJavaClassifierType$1 $fun$errorType$1 = new JavaTypeResolver$transformJavaClassifierType.JavaTypeResolver$transformJavaClassifierType$1(javaType);
        final boolean useFlexible = !attr.isForAnnotationParameter() && attr.getHowThisTypeIsUsed() != TypeUsage.SUPERTYPE;
        final boolean isRaw = javaType.isRaw();
        if (!isRaw && !useFlexible) {
            final SimpleType computeSimpleJavaClassifierType = this.computeSimpleJavaClassifierType(javaType, attr, null);
            return (computeSimpleJavaClassifierType != null) ? computeSimpleJavaClassifierType : ((KotlinType)$fun$errorType$1.invoke());
        }
        final SimpleType computeSimpleJavaClassifierType2 = this.computeSimpleJavaClassifierType(javaType, attr.withFlexibility(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND), null);
        if (computeSimpleJavaClassifierType2 == null) {
            return $fun$errorType$1.invoke();
        }
        final SimpleType lower = computeSimpleJavaClassifierType2;
        final SimpleType computeSimpleJavaClassifierType3 = this.computeSimpleJavaClassifierType(javaType, attr.withFlexibility(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND), lower);
        if (computeSimpleJavaClassifierType3 != null) {
            final SimpleType upper = computeSimpleJavaClassifierType3;
            return isRaw ? new RawTypeImpl(lower, upper) : ((KotlinType)KotlinTypeFactory.flexibleType(lower, upper));
        }
        return $fun$errorType$1.invoke();
    }
    
    private final SimpleType computeSimpleJavaClassifierType(final JavaClassifierType javaType, final JavaTypeAttributes attr, final SimpleType lowerResult) {
        Annotations annotations2;
        if (lowerResult == null || (annotations2 = lowerResult.getAnnotations()) == null) {
            annotations2 = new LazyJavaAnnotations(this.c, javaType);
        }
        final Annotations annotations = annotations2;
        final TypeConstructor computeTypeConstructor = this.computeTypeConstructor(javaType, attr);
        if (computeTypeConstructor == null) {
            return null;
        }
        final TypeConstructor constructor = computeTypeConstructor;
        final boolean isNullable = this.isNullable(attr);
        if (Intrinsics.areEqual((lowerResult != null) ? lowerResult.getConstructor() : null, constructor) && !javaType.isRaw() && isNullable) {
            return lowerResult.makeNullableAsSpecified(true);
        }
        final List arguments = this.computeArguments(javaType, attr, constructor);
        return KotlinTypeFactory.simpleType(annotations, constructor, arguments, isNullable);
    }
    
    private final TypeConstructor computeTypeConstructor(final JavaClassifierType javaType, final JavaTypeAttributes attr) {
        final JavaClassifier classifier2 = javaType.getClassifier();
        if (classifier2 != null) {
            final JavaClassifier javaClassifier;
            final JavaClassifier classifier = javaClassifier = classifier2;
            TypeConstructor typeConstructor;
            if (javaClassifier instanceof JavaClass) {
                final Object $this$sure$iv = ((JavaClass)classifier).getFqName();
                final int $i$f$sure = 0;
                final Object o = $this$sure$iv;
                if (o == null) {
                    final int n = 0;
                    throw new AssertionError((Object)("Class type should have a FQ name: " + classifier));
                }
                final FqName fqName = (FqName)o;
                ClassDescriptor classDescriptor;
                if ((classDescriptor = this.mapKotlinClass(javaType, attr, fqName)) == null) {
                    classDescriptor = this.c.getComponents().getModuleClassResolver().resolveClass((JavaClass)classifier);
                }
                final ClassDescriptor classDescriptor2;
                final ClassDescriptor classData = classDescriptor2 = classDescriptor;
                if (classDescriptor2 == null || (typeConstructor = classDescriptor2.getTypeConstructor()) == null) {
                    typeConstructor = this.createNotFoundClass(javaType);
                }
            }
            else {
                if (!(javaClassifier instanceof JavaTypeParameter)) {
                    throw new IllegalStateException("Unknown classifier kind: " + classifier);
                }
                final TypeParameterDescriptor resolveTypeParameter = this.typeParameterResolver.resolveTypeParameter((JavaTypeParameter)classifier);
                typeConstructor = ((resolveTypeParameter != null) ? resolveTypeParameter.getTypeConstructor() : null);
            }
            return typeConstructor;
        }
        return this.createNotFoundClass(javaType);
    }
    
    private final TypeConstructor createNotFoundClass(final JavaClassifierType javaType) {
        final ClassId topLevel = ClassId.topLevel(new FqName(javaType.getClassifierQualifiedName()));
        Intrinsics.checkExpressionValueIsNotNull(topLevel, "ClassId.topLevel(FqName(\u2026classifierQualifiedName))");
        final ClassId classId = topLevel;
        final TypeConstructor typeConstructor = this.c.getComponents().getDeserializedDescriptorResolver().getComponents().getNotFoundClasses().getClass(classId, CollectionsKt__CollectionsJVMKt.listOf(0)).getTypeConstructor();
        Intrinsics.checkExpressionValueIsNotNull(typeConstructor, "c.components.deserialize\u2026istOf(0)).typeConstructor");
        return typeConstructor;
    }
    
    private final ClassDescriptor mapKotlinClass(final JavaClassifierType javaType, final JavaTypeAttributes attr, final FqName fqName) {
        if (attr.isForAnnotationParameter() && Intrinsics.areEqual(fqName, JavaTypeResolverKt.access$getJAVA_LANG_CLASS_FQ_NAME$p())) {
            return this.c.getComponents().getReflectionTypes().getKClass();
        }
        final JavaToKotlinClassMap javaToKotlin = JavaToKotlinClassMap.INSTANCE;
        final ClassDescriptor mapJavaToKotlin$default = JavaToKotlinClassMap.mapJavaToKotlin$default(javaToKotlin, fqName, this.c.getModule().getBuiltIns(), null, 4, null);
        if (mapJavaToKotlin$default == null) {
            return null;
        }
        final ClassDescriptor kotlinDescriptor = mapJavaToKotlin$default;
        if (javaToKotlin.isReadOnly(kotlinDescriptor) && (attr.getFlexibility() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || attr.getHowThisTypeIsUsed() == TypeUsage.SUPERTYPE || this.argumentsMakeSenseOnlyForMutableContainer(javaType, kotlinDescriptor))) {
            return javaToKotlin.convertReadOnlyToMutable(kotlinDescriptor);
        }
        return kotlinDescriptor;
    }
    
    private final boolean argumentsMakeSenseOnlyForMutableContainer(@NotNull final JavaClassifierType $this$argumentsMakeSenseOnlyForMutableContainer, final ClassDescriptor readOnlyContainer) {
        final JavaTypeResolver$argumentsMakeSenseOnlyForMutableContainer.JavaTypeResolver$argumentsMakeSenseOnlyForMutableContainer$1 $fun$isSuperWildcard$1 = JavaTypeResolver$argumentsMakeSenseOnlyForMutableContainer.JavaTypeResolver$argumentsMakeSenseOnlyForMutableContainer$1.INSTANCE;
        if (!$fun$isSuperWildcard$1.invoke((JavaType)CollectionsKt___CollectionsKt.lastOrNull((List<? extends JavaType>)$this$argumentsMakeSenseOnlyForMutableContainer.getTypeArguments()))) {
            return false;
        }
        final TypeConstructor typeConstructor = JavaToKotlinClassMap.INSTANCE.convertReadOnlyToMutable(readOnlyContainer).getTypeConstructor();
        Intrinsics.checkExpressionValueIsNotNull(typeConstructor, "JavaToKotlinClassMap.con\u2026         .typeConstructor");
        final List<TypeParameterDescriptor> parameters = typeConstructor.getParameters();
        Intrinsics.checkExpressionValueIsNotNull(parameters, "JavaToKotlinClassMap.con\u2026ypeConstructor.parameters");
        final TypeParameterDescriptor typeParameterDescriptor = CollectionsKt___CollectionsKt.lastOrNull((List<? extends TypeParameterDescriptor>)parameters);
        if (typeParameterDescriptor != null) {
            final Variance variance = typeParameterDescriptor.getVariance();
            if (variance != null) {
                Intrinsics.checkExpressionValueIsNotNull(variance, "JavaToKotlinClassMap.con\u2026.variance ?: return false");
                final Variance mutableLastParameterVariance = variance;
                return mutableLastParameterVariance != Variance.OUT_VARIANCE;
            }
        }
        return false;
    }
    
    private final List<TypeProjection> computeArguments(final JavaClassifierType javaType, final JavaTypeAttributes attr, final TypeConstructor constructor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType.isRaw:()Z
        //     6: istore          isRaw
        //     8: iload           isRaw
        //    10: ifne            66
        //    13: aload_1         /* javaType */
        //    14: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType.getTypeArguments:()Ljava/util/List;
        //    19: invokeinterface java/util/List.isEmpty:()Z
        //    24: ifeq            70
        //    27: aload_3         /* constructor */
        //    28: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //    33: dup            
        //    34: ldc_w           "constructor.parameters"
        //    37: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    40: checkcast       Ljava/util/Collection;
        //    43: astore          6
        //    45: iconst_0       
        //    46: istore          7
        //    48: aload           6
        //    50: invokeinterface java/util/Collection.isEmpty:()Z
        //    55: ifne            62
        //    58: iconst_1       
        //    59: goto            63
        //    62: iconst_0       
        //    63: ifeq            70
        //    66: iconst_1       
        //    67: goto            71
        //    70: iconst_0       
        //    71: istore          eraseTypeParameters
        //    73: aload_3         /* constructor */
        //    74: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //    79: dup            
        //    80: ldc_w           "constructor.parameters"
        //    83: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    86: astore          typeParameters
        //    88: iload           eraseTypeParameters
        //    90: ifeq            268
        //    93: aload           typeParameters
        //    95: checkcast       Ljava/lang/Iterable;
        //    98: astore          $this$map$iv
        //   100: iconst_0       
        //   101: istore          $i$f$map
        //   103: aload           $this$map$iv
        //   105: astore          9
        //   107: new             Ljava/util/ArrayList;
        //   110: dup            
        //   111: aload           $this$map$iv
        //   113: bipush          10
        //   115: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   118: invokespecial   java/util/ArrayList.<init>:(I)V
        //   121: checkcast       Ljava/util/Collection;
        //   124: astore          destination$iv$iv
        //   126: iconst_0       
        //   127: istore          $i$f$mapTo
        //   129: aload           $this$mapTo$iv$iv
        //   131: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   136: astore          12
        //   138: aload           12
        //   140: invokeinterface java/util/Iterator.hasNext:()Z
        //   145: ifeq            256
        //   148: aload           12
        //   150: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   155: astore          item$iv$iv
        //   157: aload           destination$iv$iv
        //   159: aload           item$iv$iv
        //   161: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   164: astore          14
        //   166: astore          21
        //   168: iconst_0       
        //   169: istore          $i$a$-map-JavaTypeResolver$computeArguments$1
        //   171: new             Lkotlin/reflect/jvm/internal/impl/types/LazyWrappedType;
        //   174: dup            
        //   175: aload_0         /* this */
        //   176: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.c:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   179: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getStorageManager:()Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   182: new             Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver$computeArguments$$inlined$map$lambda$1;
        //   185: dup            
        //   186: aload           parameter
        //   188: aload_0         /* this */
        //   189: aload_2         /* attr */
        //   190: aload_3         /* constructor */
        //   191: iload           isRaw
        //   193: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver$computeArguments$$inlined$map$lambda$1.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Z)V
        //   196: checkcast       Lkotlin/jvm/functions/Function0;
        //   199: invokespecial   kotlin/reflect/jvm/internal/impl/types/LazyWrappedType.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/jvm/functions/Function0;)V
        //   202: astore          erasedUpperBound
        //   204: getstatic       kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution;
        //   207: aload           parameter
        //   209: dup            
        //   210: ldc_w           "parameter"
        //   213: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   216: iload           isRaw
        //   218: ifeq            225
        //   221: aload_2         /* attr */
        //   222: goto            232
        //   225: aload_2         /* attr */
        //   226: getstatic       kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeFlexibility.INFLEXIBLE:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeFlexibility;
        //   229: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes.withFlexibility:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeFlexibility;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;
        //   232: aload           erasedUpperBound
        //   234: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   237: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution.computeProjection:(Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   240: nop            
        //   241: astore          22
        //   243: aload           21
        //   245: aload           22
        //   247: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   252: pop            
        //   253: goto            138
        //   256: aload           destination$iv$iv
        //   258: checkcast       Ljava/util/List;
        //   261: checkcast       Ljava/lang/Iterable;
        //   264: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   267: areturn        
        //   268: aload           typeParameters
        //   270: invokeinterface java/util/List.size:()I
        //   275: aload_1         /* javaType */
        //   276: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType.getTypeArguments:()Ljava/util/List;
        //   281: invokeinterface java/util/List.size:()I
        //   286: if_icmpeq       424
        //   289: aload           typeParameters
        //   291: checkcast       Ljava/lang/Iterable;
        //   294: astore          $this$map$iv
        //   296: iconst_0       
        //   297: istore          $i$f$map
        //   299: aload           $this$map$iv
        //   301: astore          9
        //   303: new             Ljava/util/ArrayList;
        //   306: dup            
        //   307: aload           $this$map$iv
        //   309: bipush          10
        //   311: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   314: invokespecial   java/util/ArrayList.<init>:(I)V
        //   317: checkcast       Ljava/util/Collection;
        //   320: astore          destination$iv$iv
        //   322: iconst_0       
        //   323: istore          $i$f$mapTo
        //   325: aload           $this$mapTo$iv$iv
        //   327: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   332: astore          12
        //   334: aload           12
        //   336: invokeinterface java/util/Iterator.hasNext:()Z
        //   341: ifeq            412
        //   344: aload           12
        //   346: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   351: astore          item$iv$iv
        //   353: aload           destination$iv$iv
        //   355: aload           item$iv$iv
        //   357: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   360: astore          14
        //   362: astore          21
        //   364: iconst_0       
        //   365: istore          $i$a$-map-JavaTypeResolver$computeArguments$2
        //   367: new             Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
        //   370: dup            
        //   371: aload           p
        //   373: dup            
        //   374: ldc_w           "p"
        //   377: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   380: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   385: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   388: invokestatic    kotlin/reflect/jvm/internal/impl/types/ErrorUtils.createErrorType:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   391: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   394: invokespecial   kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   397: astore          22
        //   399: aload           21
        //   401: aload           22
        //   403: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   408: pop            
        //   409: goto            334
        //   412: aload           destination$iv$iv
        //   414: checkcast       Ljava/util/List;
        //   417: checkcast       Ljava/lang/Iterable;
        //   420: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   423: areturn        
        //   424: aload_1         /* javaType */
        //   425: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType.getTypeArguments:()Ljava/util/List;
        //   430: checkcast       Ljava/lang/Iterable;
        //   433: invokestatic    kotlin/collections/CollectionsKt.withIndex:(Ljava/lang/Iterable;)Ljava/lang/Iterable;
        //   436: astore          $this$map$iv
        //   438: iconst_0       
        //   439: istore          $i$f$map
        //   441: aload           $this$map$iv
        //   443: astore          9
        //   445: new             Ljava/util/ArrayList;
        //   448: dup            
        //   449: aload           $this$map$iv
        //   451: bipush          10
        //   453: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   456: invokespecial   java/util/ArrayList.<init>:(I)V
        //   459: checkcast       Ljava/util/Collection;
        //   462: astore          destination$iv$iv
        //   464: iconst_0       
        //   465: istore          $i$f$mapTo
        //   467: aload           $this$mapTo$iv$iv
        //   469: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   474: astore          12
        //   476: aload           12
        //   478: invokeinterface java/util/Iterator.hasNext:()Z
        //   483: ifeq            673
        //   486: aload           12
        //   488: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   493: astore          item$iv$iv
        //   495: aload           destination$iv$iv
        //   497: aload           item$iv$iv
        //   499: checkcast       Lkotlin/collections/IndexedValue;
        //   502: astore          14
        //   504: astore          21
        //   506: iconst_0       
        //   507: istore          $i$a$-map-JavaTypeResolver$computeArguments$3
        //   509: aload           indexedArgument
        //   511: astore          16
        //   513: aload           16
        //   515: invokevirtual   kotlin/collections/IndexedValue.component1:()I
        //   518: istore          17
        //   520: aload           16
        //   522: invokevirtual   kotlin/collections/IndexedValue.component2:()Ljava/lang/Object;
        //   525: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;
        //   528: astore          javaTypeArgument
        //   530: iload           i
        //   532: aload           typeParameters
        //   534: invokeinterface java/util/List.size:()I
        //   539: if_icmpge       546
        //   542: iconst_1       
        //   543: goto            547
        //   546: iconst_0       
        //   547: istore          16
        //   549: iconst_0       
        //   550: istore          19
        //   552: getstatic       kotlin/_Assertions.ENABLED:Z
        //   555: ifeq            618
        //   558: iload           16
        //   560: ifne            618
        //   563: iconst_0       
        //   564: istore          $i$a$-assert-JavaTypeResolver$computeArguments$3$1
        //   566: new             Ljava/lang/StringBuilder;
        //   569: dup            
        //   570: invokespecial   java/lang/StringBuilder.<init>:()V
        //   573: ldc_w           "Argument index should be less then type parameters count, but "
        //   576: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   579: iload           i
        //   581: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   584: ldc_w           " > "
        //   587: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   590: aload           typeParameters
        //   592: invokeinterface java/util/List.size:()I
        //   597: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   600: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   603: astore          null
        //   605: new             Ljava/lang/AssertionError;
        //   608: dup            
        //   609: aload           20
        //   611: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   614: checkcast       Ljava/lang/Throwable;
        //   617: athrow         
        //   618: aload           typeParameters
        //   620: iload           i
        //   622: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   627: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   630: astore          parameter
        //   632: aload_0         /* this */
        //   633: aload           javaTypeArgument
        //   635: getstatic       kotlin/reflect/jvm/internal/impl/load/java/components/TypeUsage.COMMON:Lkotlin/reflect/jvm/internal/impl/load/java/components/TypeUsage;
        //   638: iconst_0       
        //   639: aconst_null    
        //   640: iconst_3       
        //   641: aconst_null    
        //   642: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolverKt.toAttributes$default:(Lkotlin/reflect/jvm/internal/impl/load/java/components/TypeUsage;ZLkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;
        //   645: aload           parameter
        //   647: dup            
        //   648: ldc_w           "parameter"
        //   651: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   654: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.transformToTypeProjection:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   657: nop            
        //   658: astore          22
        //   660: aload           21
        //   662: aload           22
        //   664: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   669: pop            
        //   670: goto            476
        //   673: aload           destination$iv$iv
        //   675: checkcast       Ljava/util/List;
        //   678: checkcast       Ljava/lang/Iterable;
        //   681: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   684: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;>;
        //    StackMapTable: 00 12 FC 00 3E 01 40 01 02 03 40 01 FF 00 42 00 0D 07 00 02 00 07 00 44 07 01 04 01 00 00 00 00 00 07 01 EF 00 07 02 01 00 00 FF 00 56 00 16 07 00 02 00 07 00 44 07 01 04 01 00 00 00 00 00 07 01 EF 00 07 02 01 00 00 00 07 02 0A 00 00 00 00 07 01 EF 00 02 07 02 1A 07 01 5D FF 00 06 00 16 07 00 02 00 07 00 44 07 01 04 01 00 00 00 00 00 07 01 EF 00 07 02 01 00 00 00 07 02 0A 00 00 00 00 07 01 EF 00 03 07 02 1A 07 01 5D 07 00 44 FF 00 17 00 0B 00 00 00 00 00 00 00 00 00 00 07 01 EF 00 00 FF 00 0B 00 07 07 00 02 07 00 46 00 00 00 00 07 01 E8 00 00 FF 00 41 00 0D 00 00 00 00 00 00 00 00 00 00 07 01 EF 00 07 02 01 00 00 F9 00 4D FF 00 0B 00 07 07 00 02 07 00 46 00 00 00 00 07 01 E8 00 00 FF 00 33 00 0D 07 00 02 00 00 00 00 00 07 01 E8 00 00 00 07 01 EF 00 07 02 01 00 00 FF 00 45 00 16 07 00 02 00 00 00 00 00 07 01 E8 00 00 00 07 01 EF 00 07 02 01 00 00 00 00 01 07 00 42 00 00 07 01 EF 00 00 40 01 FB 00 46 FF 00 36 00 0B 00 00 00 00 00 00 00 00 00 00 07 01 EF 00 00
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
    
    private final TypeProjection transformToTypeProjection(final JavaType javaType, final JavaTypeAttributes attr, final TypeParameterDescriptor typeParameter) {
        TypeProjection typeProjection;
        if (javaType instanceof JavaWildcardType) {
            final JavaType bound = ((JavaWildcardType)javaType).getBound();
            final Variance projectionKind = ((JavaWildcardType)javaType).isExtends() ? Variance.OUT_VARIANCE : Variance.IN_VARIANCE;
            typeProjection = ((bound == null || this.isConflictingArgumentFor(projectionKind, typeParameter)) ? JavaTypeResolverKt.makeStarProjection(typeParameter, attr) : TypeUtilsKt.createProjection(this.transformJavaType(bound, JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, null, 3, null)), projectionKind, typeParameter));
        }
        else {
            typeProjection = new TypeProjectionImpl(Variance.INVARIANT, this.transformJavaType(javaType, attr));
        }
        return typeProjection;
    }
    
    private final boolean isConflictingArgumentFor(@NotNull final Variance $this$isConflictingArgumentFor, final TypeParameterDescriptor typeParameter) {
        return typeParameter.getVariance() != Variance.INVARIANT && $this$isConflictingArgumentFor != typeParameter.getVariance();
    }
    
    private final boolean isNullable(@NotNull final JavaTypeAttributes $this$isNullable) {
        return $this$isNullable.getFlexibility() != JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND && !$this$isNullable.isForAnnotationParameter() && $this$isNullable.getHowThisTypeIsUsed() != TypeUsage.SUPERTYPE;
    }
    
    public JavaTypeResolver(@NotNull final LazyJavaResolverContext c, @NotNull final TypeParameterResolver typeParameterResolver) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        Intrinsics.checkParameterIsNotNull(typeParameterResolver, "typeParameterResolver");
        this.c = c;
        this.typeParameterResolver = typeParameterResolver;
    }
}
