// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolverKt;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassObjectAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationAsAnnotationArgument;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaLiteralAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;

public final class LazyJavaAnnotationDescriptor implements AnnotationDescriptor, PossiblyExternalAnnotationDescriptor
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    @Nullable
    private final NullableLazyValue fqName$delegate;
    @NotNull
    private final NotNullLazyValue type$delegate;
    @NotNull
    private final JavaSourceElement source;
    @NotNull
    private final NotNullLazyValue allValueArguments$delegate;
    private final boolean isIdeExternalAnnotation;
    private final LazyJavaResolverContext c;
    private final JavaAnnotation javaAnnotation;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaAnnotationDescriptor.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;")) };
    }
    
    @Nullable
    @Override
    public FqName getFqName() {
        return StorageKt.getValue((NullableLazyValue<? extends FqName>)this.fqName$delegate, (Object)this, (KProperty<?>)LazyJavaAnnotationDescriptor.$$delegatedProperties[0]);
    }
    
    @NotNull
    @Override
    public SimpleType getType() {
        return StorageKt.getValue((NotNullLazyValue<? extends SimpleType>)this.type$delegate, (Object)this, (KProperty<?>)LazyJavaAnnotationDescriptor.$$delegatedProperties[1]);
    }
    
    @NotNull
    @Override
    public JavaSourceElement getSource() {
        return this.source;
    }
    
    @NotNull
    @Override
    public Map<Name, ConstantValue<?>> getAllValueArguments() {
        return StorageKt.getValue((NotNullLazyValue<? extends Map<Name, ConstantValue<?>>>)this.allValueArguments$delegate, (Object)this, (KProperty<?>)LazyJavaAnnotationDescriptor.$$delegatedProperties[2]);
    }
    
    private final ConstantValue<?> resolveAnnotationArgument(final JavaAnnotationArgument argument) {
        ConstantValue<?> constantValue;
        if (argument instanceof JavaLiteralAnnotationArgument) {
            constantValue = ConstantValueFactory.INSTANCE.createConstantValue(((JavaLiteralAnnotationArgument)argument).getValue());
        }
        else if (argument instanceof JavaEnumValueAnnotationArgument) {
            constantValue = this.resolveFromEnumValue(((JavaEnumValueAnnotationArgument)argument).getEnumClassId(), ((JavaEnumValueAnnotationArgument)argument).getEntryName());
        }
        else if (argument instanceof JavaArrayAnnotationArgument) {
            Name argumentName;
            if ((argumentName = argument.getName()) == null) {
                Intrinsics.checkExpressionValueIsNotNull(argumentName = JvmAnnotationNames.DEFAULT_ANNOTATION_MEMBER_NAME, "DEFAULT_ANNOTATION_MEMBER_NAME");
            }
            constantValue = this.resolveFromArray(argumentName, ((JavaArrayAnnotationArgument)argument).getElements());
        }
        else {
            constantValue = ((argument instanceof JavaAnnotationAsAnnotationArgument) ? this.resolveFromAnnotation(((JavaAnnotationAsAnnotationArgument)argument).getAnnotation()) : ((argument instanceof JavaClassObjectAnnotationArgument) ? this.resolveFromJavaClassObjectType(((JavaClassObjectAnnotationArgument)argument).getReferencedType()) : null));
        }
        return constantValue;
    }
    
    private final ConstantValue<?> resolveFromAnnotation(final JavaAnnotation javaAnnotation) {
        return new AnnotationValue(new LazyJavaAnnotationDescriptor(this.c, javaAnnotation));
    }
    
    private final ConstantValue<?> resolveFromArray(final Name argumentName, final List<? extends JavaAnnotationArgument> elements) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //     4: dup            
        //     5: ldc             "type"
        //     7: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    10: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    13: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeKt.isError:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //    16: ifeq            21
        //    19: aconst_null    
        //    20: areturn        
        //    21: aload_1         /* argumentName */
        //    22: aload_0         /* this */
        //    23: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getAnnotationClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    26: dup            
        //    27: ifnonnull       33
        //    30: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //    33: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils.getAnnotationParameterByName:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //    36: dup            
        //    37: ifnull          52
        //    40: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    45: dup            
        //    46: ifnull          52
        //    49: goto            86
        //    52: pop            
        //    53: aload_0         /* this */
        //    54: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor.c:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    57: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //    60: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getModule:()Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //    63: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getBuiltIns:()Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //    68: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //    71: ldc_w           "Unknown array element type"
        //    74: invokestatic    kotlin/reflect/jvm/internal/impl/types/ErrorUtils.createErrorType:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    77: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    80: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getArrayType:(Lkotlin/reflect/jvm/internal/impl/types/Variance;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    83: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    86: dup            
        //    87: ldc_w           "DescriptorResolverUtils.\u2026 type\")\n                )"
        //    90: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    93: astore_3        /* arrayType */
        //    94: aload_2         /* elements */
        //    95: checkcast       Ljava/lang/Iterable;
        //    98: astore          $this$map$iv
        //   100: iconst_0       
        //   101: istore          $i$f$map
        //   103: aload           $this$map$iv
        //   105: astore          7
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
        //   136: astore          10
        //   138: aload           10
        //   140: invokeinterface java/util/Iterator.hasNext:()Z
        //   145: ifeq            210
        //   148: aload           10
        //   150: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   155: astore          item$iv$iv
        //   157: aload           destination$iv$iv
        //   159: aload           item$iv$iv
        //   161: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationArgument;
        //   164: astore          12
        //   166: astore          14
        //   168: iconst_0       
        //   169: istore          $i$a$-map-LazyJavaAnnotationDescriptor$resolveFromArray$values$1
        //   171: aload_0         /* this */
        //   172: aload           argument
        //   174: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor.resolveAnnotationArgument:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationArgument;)Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   177: dup            
        //   178: ifnull          184
        //   181: goto            195
        //   184: pop            
        //   185: new             Lkotlin/reflect/jvm/internal/impl/resolve/constants/NullValue;
        //   188: dup            
        //   189: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/NullValue.<init>:()V
        //   192: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   195: astore          15
        //   197: aload           14
        //   199: aload           15
        //   201: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   206: pop            
        //   207: goto            138
        //   210: aload           destination$iv$iv
        //   212: checkcast       Ljava/util/List;
        //   215: astore          values
        //   217: getstatic       kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory.INSTANCE:Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory;
        //   220: aload           values
        //   222: aload_3         /* arrayType */
        //   223: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory.createArrayValue:(Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //   226: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   229: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/List<+Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationArgument;>;)Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue<*>;
        //    StackMapTable: 00 08 15 FF 00 0B 00 03 07 00 02 00 07 00 DD 00 02 07 00 95 07 00 DF 52 07 00 EB 61 07 00 5E FF 00 33 00 0B 07 00 02 00 00 07 00 5E 00 00 00 00 07 01 22 00 07 01 28 00 00 FF 00 2D 00 0F 07 00 02 00 00 07 00 5E 00 00 00 00 07 01 22 00 07 01 28 00 00 00 07 01 22 00 01 07 00 C0 4A 07 00 C0 FF 00 0E 00 09 00 00 00 07 00 5E 00 00 00 00 07 01 22 00 00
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
    
    private final ConstantValue<?> resolveFromEnumValue(final ClassId enumClassId, final Name entryName) {
        if (enumClassId == null || entryName == null) {
            return null;
        }
        return new EnumValue(enumClassId, entryName);
    }
    
    private final ConstantValue<?> resolveFromJavaClassObjectType(final JavaType javaType) {
        return KClassValue.Companion.create(this.c.getTypeResolver().transformJavaType(javaType, JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, null, 3, null)));
    }
    
    @NotNull
    @Override
    public String toString() {
        return DescriptorRenderer.renderAnnotation$default(DescriptorRenderer.FQ_NAMES_IN_TYPES, this, null, 2, null);
    }
    
    private final ClassDescriptor createTypeForMissingDependencies(final FqName fqName) {
        final ModuleDescriptor module = this.c.getModule();
        final ClassId topLevel = ClassId.topLevel(fqName);
        Intrinsics.checkExpressionValueIsNotNull(topLevel, "ClassId.topLevel(fqName)");
        return FindClassInModuleKt.findNonGenericClassAcrossDependencies(module, topLevel, this.c.getComponents().getDeserializedDescriptorResolver().getComponents().getNotFoundClasses());
    }
    
    @Override
    public boolean isIdeExternalAnnotation() {
        return this.isIdeExternalAnnotation;
    }
    
    public LazyJavaAnnotationDescriptor(@NotNull final LazyJavaResolverContext c, @NotNull final JavaAnnotation javaAnnotation) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        Intrinsics.checkParameterIsNotNull(javaAnnotation, "javaAnnotation");
        this.c = c;
        this.javaAnnotation = javaAnnotation;
        this.fqName$delegate = this.c.getStorageManager().createNullableLazyValue((Function0<?>)new LazyJavaAnnotationDescriptor$fqName.LazyJavaAnnotationDescriptor$fqName$2(this));
        this.type$delegate = this.c.getStorageManager().createLazyValue((Function0<?>)new LazyJavaAnnotationDescriptor$type.LazyJavaAnnotationDescriptor$type$2(this));
        this.source = this.c.getComponents().getSourceElementFactory().source(this.javaAnnotation);
        this.allValueArguments$delegate = this.c.getStorageManager().createLazyValue((Function0<?>)new LazyJavaAnnotationDescriptor$allValueArguments.LazyJavaAnnotationDescriptor$allValueArguments$2(this));
        this.isIdeExternalAnnotation = this.javaAnnotation.isIdeExternalAnnotation();
    }
}
