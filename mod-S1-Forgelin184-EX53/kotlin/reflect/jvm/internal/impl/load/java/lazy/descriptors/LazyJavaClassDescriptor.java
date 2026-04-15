// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassOrPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.load.java.JavaVisibilities;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InnerClassesScopeWrapper;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;

public final class LazyJavaClassDescriptor extends ClassDescriptorBase implements JavaClassDescriptor
{
    private final LazyJavaResolverContext c;
    private final ClassKind kind;
    private final Modality modality;
    private final Visibility visibility;
    private final boolean isInner;
    private final LazyJavaClassTypeConstructor typeConstructor;
    private final LazyJavaClassMemberScope unsubstitutedMemberScope;
    private final InnerClassesScopeWrapper innerClassesScope;
    private final LazyJavaStaticClassScope staticScope;
    @NotNull
    private final Annotations annotations;
    private final NotNullLazyValue<List<TypeParameterDescriptor>> declaredParameters;
    @NotNull
    private final LazyJavaResolverContext outerContext;
    @NotNull
    private final JavaClass jClass;
    private final ClassDescriptor additionalSupertypeClassDescriptor;
    private static final Set<String> PUBLIC_METHOD_NAMES_IN_OBJECT;
    public static final Companion Companion;
    
    @NotNull
    @Override
    public ClassKind getKind() {
        return this.kind;
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        return this.modality;
    }
    
    @NotNull
    @Override
    public Visibility getVisibility() {
        final Visibility value = (Intrinsics.areEqual(this.visibility, Visibilities.PRIVATE) && this.jClass.getOuterClass() == null) ? JavaVisibilities.PACKAGE_VISIBILITY : this.visibility;
        Intrinsics.checkExpressionValueIsNotNull(value, "if (visibility == Visibi\u2026ISIBILITY else visibility");
        return value;
    }
    
    @Override
    public boolean isInner() {
        return this.isInner;
    }
    
    @Override
    public boolean isData() {
        return false;
    }
    
    @Override
    public boolean isInline() {
        return false;
    }
    
    @Override
    public boolean isCompanionObject() {
        return false;
    }
    
    @Override
    public boolean isExpect() {
        return false;
    }
    
    @Override
    public boolean isActual() {
        return false;
    }
    
    @NotNull
    @Override
    public TypeConstructor getTypeConstructor() {
        return this.typeConstructor;
    }
    
    @NotNull
    @Override
    public LazyJavaClassMemberScope getUnsubstitutedMemberScope() {
        return this.unsubstitutedMemberScope;
    }
    
    @NotNull
    @Override
    public MemberScope getUnsubstitutedInnerClassesScope() {
        return this.innerClassesScope;
    }
    
    @NotNull
    @Override
    public MemberScope getStaticScope() {
        return this.staticScope;
    }
    
    @Nullable
    @Override
    public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
        return null;
    }
    
    @Nullable
    @Override
    public ClassDescriptor getCompanionObjectDescriptor() {
        return null;
    }
    
    @NotNull
    @Override
    public List<ClassConstructorDescriptor> getConstructors() {
        return this.unsubstitutedMemberScope.getConstructors$descriptors_jvm().invoke();
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        return this.annotations;
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
        return this.declaredParameters.invoke();
    }
    
    @NotNull
    @Override
    public Collection<ClassDescriptor> getSealedSubclasses() {
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Lazy Java class " + DescriptorUtilsKt.getFqNameUnsafe(this);
    }
    
    @NotNull
    public final LazyJavaClassDescriptor copy$descriptors_jvm(@NotNull final JavaResolverCache javaResolverCache, @Nullable final ClassDescriptor additionalSupertypeClassDescriptor) {
        Intrinsics.checkParameterIsNotNull(javaResolverCache, "javaResolverCache");
        final LazyJavaResolverContext replaceComponents = ContextKt.replaceComponents(this.c, this.c.getComponents().replace(javaResolverCache));
        final DeclarationDescriptor containingDeclaration = this.getContainingDeclaration();
        Intrinsics.checkExpressionValueIsNotNull(containingDeclaration, "containingDeclaration");
        return new LazyJavaClassDescriptor(replaceComponents, containingDeclaration, this.jClass, additionalSupertypeClassDescriptor);
    }
    
    @NotNull
    public final JavaClass getJClass() {
        return this.jClass;
    }
    
    public LazyJavaClassDescriptor(@NotNull final LazyJavaResolverContext outerContext, @NotNull final DeclarationDescriptor containingDeclaration, @NotNull final JavaClass jClass, @Nullable final ClassDescriptor additionalSupertypeClassDescriptor) {
        Intrinsics.checkParameterIsNotNull(outerContext, "outerContext");
        Intrinsics.checkParameterIsNotNull(containingDeclaration, "containingDeclaration");
        Intrinsics.checkParameterIsNotNull(jClass, "jClass");
        super(outerContext.getStorageManager(), containingDeclaration, jClass.getName(), outerContext.getComponents().getSourceElementFactory().source(jClass), false);
        this.outerContext = outerContext;
        this.jClass = jClass;
        this.additionalSupertypeClassDescriptor = additionalSupertypeClassDescriptor;
        this.c = ContextKt.childForClassOrPackage$default(this.outerContext, this, this.jClass, 0, 4, null);
        this.c.getComponents().getJavaResolverCache().recordClass(this.jClass, this);
        final boolean b = this.jClass.getLightClassOriginKind() == null;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Creating LazyJavaClassDescriptor for light class " + this.jClass));
        }
        this.kind = (this.jClass.isAnnotationType() ? ClassKind.ANNOTATION_CLASS : (this.jClass.isInterface() ? ClassKind.INTERFACE : (this.jClass.isEnum() ? ClassKind.ENUM_CLASS : ClassKind.CLASS)));
        this.modality = ((this.jClass.isAnnotationType() || this.jClass.isEnum()) ? Modality.FINAL : Modality.Companion.convertFromFlags(this.jClass.isAbstract() || this.jClass.isInterface(), !this.jClass.isFinal()));
        this.visibility = this.jClass.getVisibility();
        this.isInner = (this.jClass.getOuterClass() != null && !this.jClass.isStatic());
        this.typeConstructor = new LazyJavaClassTypeConstructor();
        this.unsubstitutedMemberScope = new LazyJavaClassMemberScope(this.c, this, this.jClass);
        this.innerClassesScope = new InnerClassesScopeWrapper(this.getUnsubstitutedMemberScope());
        this.staticScope = new LazyJavaStaticClassScope(this.c, this.jClass, this);
        this.annotations = LazyJavaAnnotationsKt.resolveAnnotations(this.c, this.jClass);
        this.declaredParameters = this.c.getStorageManager().createLazyValue((Function0<? extends List<TypeParameterDescriptor>>)new LazyJavaClassDescriptor$declaredParameters.LazyJavaClassDescriptor$declaredParameters$1(this));
    }
    
    static {
        Companion = new Companion(null);
        PUBLIC_METHOD_NAMES_IN_OBJECT = SetsKt__SetsKt.setOf(new String[] { "equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString" });
    }
    
    public static final /* synthetic */ LazyJavaResolverContext access$getC$p(final LazyJavaClassDescriptor $this) {
        return $this.c;
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
    
    private final class LazyJavaClassTypeConstructor extends AbstractClassTypeConstructor
    {
        private final NotNullLazyValue<List<TypeParameterDescriptor>> parameters;
        
        @NotNull
        @Override
        public List<TypeParameterDescriptor> getParameters() {
            return this.parameters.invoke();
        }
        
        @NotNull
        @Override
        protected Collection<KotlinType> computeSupertypes() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //     4: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.getJClass:()Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
            //     7: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getSupertypes:()Ljava/util/Collection;
            //    12: astore_1        /* javaTypes */
            //    13: new             Ljava/util/ArrayList;
            //    16: dup            
            //    17: aload_1         /* javaTypes */
            //    18: invokeinterface java/util/Collection.size:()I
            //    23: invokespecial   java/util/ArrayList.<init>:(I)V
            //    26: astore_2        /* result */
            //    27: new             Ljava/util/ArrayList;
            //    30: dup            
            //    31: iconst_0       
            //    32: invokespecial   java/util/ArrayList.<init>:(I)V
            //    35: astore_3        /* incomplete */
            //    36: aload_0         /* this */
            //    37: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.getPurelyImplementedSupertype:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    40: astore          purelyImplementedSupertype
            //    42: aload_1         /* javaTypes */
            //    43: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
            //    48: astore          6
            //    50: aload           6
            //    52: invokeinterface java/util/Iterator.hasNext:()Z
            //    57: ifeq            171
            //    60: aload           6
            //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    67: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType;
            //    70: astore          javaType
            //    72: aload_0         /* this */
            //    73: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //    76: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.access$getC$p:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
            //    79: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeResolver:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver;
            //    82: aload           javaType
            //    84: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;
            //    87: getstatic       kotlin/reflect/jvm/internal/impl/load/java/components/TypeUsage.SUPERTYPE:Lkotlin/reflect/jvm/internal/impl/load/java/components/TypeUsage;
            //    90: iconst_0       
            //    91: aconst_null    
            //    92: iconst_3       
            //    93: aconst_null    
            //    94: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolverKt.toAttributes$default:(Lkotlin/reflect/jvm/internal/impl/load/java/components/TypeUsage;ZLkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;
            //    97: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.transformJavaType:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   100: astore          kotlinType
            //   102: aload           kotlinType
            //   104: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   107: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
            //   112: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses$MockClassDescriptor;
            //   115: ifeq            125
            //   118: aload_3         /* incomplete */
            //   119: aload           javaType
            //   121: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
            //   124: pop            
            //   125: aload           kotlinType
            //   127: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   130: aload           purelyImplementedSupertype
            //   132: dup            
            //   133: ifnull          142
            //   136: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   139: goto            144
            //   142: pop            
            //   143: aconst_null    
            //   144: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //   147: ifeq            153
            //   150: goto            168
            //   153: aload           kotlinType
            //   155: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isAnyOrNullableAny:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
            //   158: ifne            168
            //   161: aload_2         /* result */
            //   162: aload           kotlinType
            //   164: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
            //   167: pop            
            //   168: goto            50
            //   171: aload_2         /* result */
            //   172: checkcast       Ljava/util/Collection;
            //   175: aload_0         /* this */
            //   176: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //   179: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.access$getAdditionalSupertypeClassDescriptor$p:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   182: dup            
            //   183: ifnull          243
            //   186: astore          5
            //   188: astore          14
            //   190: iconst_0       
            //   191: istore          6
            //   193: iconst_0       
            //   194: istore          7
            //   196: aload           5
            //   198: astore          it
            //   200: iconst_0       
            //   201: istore          $i$a$-let-LazyJavaClassDescriptor$LazyJavaClassTypeConstructor$computeSupertypes$1
            //   203: aload           it
            //   205: aload_0         /* this */
            //   206: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //   209: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   212: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/jvm/MappingUtilKt.createMappedTypeParametersSubstitution:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lkotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution;
            //   215: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution.buildSubstitutor:()Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
            //   218: aload           it
            //   220: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDefaultType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   225: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   228: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lkotlin/reflect/jvm/internal/impl/types/Variance;
            //   231: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.substitute:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/types/Variance;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   234: astore          15
            //   236: aload           14
            //   238: aload           15
            //   240: goto            245
            //   243: pop            
            //   244: aconst_null    
            //   245: invokestatic    kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.addIfNotNull:(Ljava/util/Collection;Ljava/lang/Object;)V
            //   248: aload_2         /* result */
            //   249: checkcast       Ljava/util/Collection;
            //   252: aload           purelyImplementedSupertype
            //   254: invokestatic    kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.addIfNotNull:(Ljava/util/Collection;Ljava/lang/Object;)V
            //   257: aload_3         /* incomplete */
            //   258: checkcast       Ljava/util/Collection;
            //   261: astore          5
            //   263: iconst_0       
            //   264: istore          6
            //   266: aload           5
            //   268: invokeinterface java/util/Collection.isEmpty:()Z
            //   273: ifne            280
            //   276: iconst_1       
            //   277: goto            281
            //   280: iconst_0       
            //   281: ifeq            439
            //   284: aload_0         /* this */
            //   285: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //   288: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.access$getC$p:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
            //   291: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
            //   294: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getErrorReporter:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;
            //   297: aload_0         /* this */
            //   298: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.getDeclarationDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   301: aload_3         /* incomplete */
            //   302: checkcast       Ljava/lang/Iterable;
            //   305: astore          5
            //   307: astore          15
            //   309: astore          14
            //   311: iconst_0       
            //   312: istore          $i$f$map
            //   314: aload           $this$map$iv
            //   316: astore          7
            //   318: new             Ljava/util/ArrayList;
            //   321: dup            
            //   322: aload           $this$map$iv
            //   324: bipush          10
            //   326: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   329: invokespecial   java/util/ArrayList.<init>:(I)V
            //   332: checkcast       Ljava/util/Collection;
            //   335: astore          destination$iv$iv
            //   337: iconst_0       
            //   338: istore          $i$f$mapTo
            //   340: aload           $this$mapTo$iv$iv
            //   342: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   347: astore          10
            //   349: aload           10
            //   351: invokeinterface java/util/Iterator.hasNext:()Z
            //   356: ifeq            421
            //   359: aload           10
            //   361: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   366: astore          item$iv$iv
            //   368: aload           destination$iv$iv
            //   370: aload           item$iv$iv
            //   372: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;
            //   375: astore          12
            //   377: astore          16
            //   379: iconst_0       
            //   380: istore          $i$a$-map-LazyJavaClassDescriptor$LazyJavaClassTypeConstructor$computeSupertypes$2
            //   382: aload           javaType
            //   384: dup            
            //   385: ifnonnull       398
            //   388: new             Lkotlin/TypeCastException;
            //   391: dup            
            //   392: ldc             "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType"
            //   394: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
            //   397: athrow         
            //   398: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType;
            //   401: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType.getPresentableText:()Ljava/lang/String;
            //   406: astore          17
            //   408: aload           16
            //   410: aload           17
            //   412: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   417: pop            
            //   418: goto            349
            //   421: aload           destination$iv$iv
            //   423: checkcast       Ljava/util/List;
            //   426: astore          16
            //   428: aload           14
            //   430: aload           15
            //   432: aload           16
            //   434: invokeinterface kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter.reportIncompleteHierarchy:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/util/List;)V
            //   439: aload_2         /* result */
            //   440: checkcast       Ljava/util/Collection;
            //   443: astore          5
            //   445: iconst_0       
            //   446: istore          6
            //   448: aload           5
            //   450: invokeinterface java/util/Collection.isEmpty:()Z
            //   455: ifne            462
            //   458: iconst_1       
            //   459: goto            463
            //   462: iconst_0       
            //   463: ifeq            479
            //   466: aload_2         /* result */
            //   467: checkcast       Ljava/lang/Iterable;
            //   470: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
            //   473: checkcast       Ljava/util/Collection;
            //   476: goto            503
            //   479: aload_0         /* this */
            //   480: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //   483: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.access$getC$p:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
            //   486: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getModule:()Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
            //   489: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getBuiltIns:()Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
            //   494: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getAnyType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   497: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
            //   500: checkcast       Ljava/util/Collection;
            //   503: areturn        
            //    Signature:
            //  ()Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/types/KotlinType;>;
            //    StackMapTable: 00 13 FF 00 32 00 07 07 00 02 00 07 00 2D 07 00 2D 07 00 41 00 07 00 43 00 00 FC 00 4A 07 00 41 FF 00 10 00 08 07 00 02 00 07 00 2D 07 00 2D 07 00 41 00 07 00 43 07 00 41 00 02 07 00 70 07 00 41 FF 00 01 00 08 07 00 02 00 07 00 2D 07 00 2D 07 00 41 00 07 00 43 07 00 41 00 02 07 00 70 07 00 70 08 FA 00 0E F9 00 02 FF 00 47 00 05 07 00 02 00 07 00 2D 07 00 2D 07 00 41 00 02 07 00 2F 07 00 8C FF 00 01 00 05 07 00 02 00 07 00 2D 07 00 2D 07 00 41 00 02 07 00 2F 07 00 41 FA 00 22 40 01 FF 00 43 00 10 07 00 02 00 07 00 2D 00 00 00 00 00 07 00 2F 00 07 00 43 00 00 00 07 00 C9 07 00 8C 00 00 FF 00 30 00 11 07 00 02 00 07 00 2D 00 00 00 00 00 07 00 2F 00 07 00 43 00 00 00 07 00 C9 07 00 8C 07 00 2F 00 01 07 00 58 FF 00 16 00 10 07 00 02 00 07 00 2D 00 00 00 00 00 07 00 2F 00 00 00 00 00 07 00 C9 07 00 8C 00 00 FF 00 11 00 03 07 00 02 00 07 00 2D 00 00 16 40 01 F9 00 0F FF 00 17 00 00 00 01 07 00 2F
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
        
        private final KotlinType getPurelyImplementedSupertype() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.getPurelyImplementsFqNameFromAnnotation:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //     4: dup            
            //     5: ifnull          55
            //     8: astore_2       
            //     9: iconst_0       
            //    10: istore_3       
            //    11: iconst_0       
            //    12: istore          4
            //    14: aload_2        
            //    15: astore          fqName
            //    17: iconst_0       
            //    18: istore          $i$a$-takeIf-LazyJavaClassDescriptor$LazyJavaClassTypeConstructor$getPurelyImplementedSupertype$annotatedPurelyImplementedFqName$1
            //    20: aload           fqName
            //    22: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.isRoot:()Z
            //    25: ifne            43
            //    28: aload           fqName
            //    30: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.BUILT_INS_PACKAGE_NAME:Lkotlin/reflect/jvm/internal/impl/name/Name;
            //    33: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.startsWith:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Z
            //    36: ifeq            43
            //    39: iconst_1       
            //    40: goto            44
            //    43: iconst_0       
            //    44: ifeq            51
            //    47: aload_2        
            //    48: goto            52
            //    51: aconst_null    
            //    52: goto            57
            //    55: pop            
            //    56: aconst_null    
            //    57: astore_1        /* annotatedPurelyImplementedFqName */
            //    58: aload_1         /* annotatedPurelyImplementedFqName */
            //    59: dup            
            //    60: ifnull          66
            //    63: goto            80
            //    66: pop            
            //    67: getstatic       kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider;
            //    70: aload_0         /* this */
            //    71: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //    74: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getFqNameSafe:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //    77: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.getPurelyImplementedInterface:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //    80: dup            
            //    81: ifnull          87
            //    84: goto            90
            //    87: pop            
            //    88: aconst_null    
            //    89: areturn        
            //    90: astore_2        /* purelyImplementedFqName */
            //    91: aload_0         /* this */
            //    92: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //    95: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.access$getC$p:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
            //    98: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getModule:()Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
            //   101: aload_2         /* purelyImplementedFqName */
            //   102: getstatic       kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation.FROM_JAVA_LOADER:Lkotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation;
            //   105: checkcast       Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;
            //   108: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.resolveTopLevelClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   111: dup            
            //   112: ifnull          118
            //   115: goto            121
            //   118: pop            
            //   119: aconst_null    
            //   120: areturn        
            //   121: astore_3        /* classDescriptor */
            //   122: aload_3         /* classDescriptor */
            //   123: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   128: dup            
            //   129: ldc_w           "classDescriptor.typeConstructor"
            //   132: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   135: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //   140: invokeinterface java/util/List.size:()I
            //   145: istore          supertypeParameterCount
            //   147: aload_0         /* this */
            //   148: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //   151: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   154: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //   159: dup            
            //   160: ldc_w           "getTypeConstructor().parameters"
            //   163: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   166: astore          typeParameters
            //   168: aload           typeParameters
            //   170: invokeinterface java/util/List.size:()I
            //   175: istore          typeParameterCount
            //   177: nop            
            //   178: iload           typeParameterCount
            //   180: iload           supertypeParameterCount
            //   182: if_icmpne       313
            //   185: aload           typeParameters
            //   187: checkcast       Ljava/lang/Iterable;
            //   190: astore          $this$map$iv
            //   192: iconst_0       
            //   193: istore          $i$f$map
            //   195: aload           $this$map$iv
            //   197: astore          10
            //   199: new             Ljava/util/ArrayList;
            //   202: dup            
            //   203: aload           $this$map$iv
            //   205: bipush          10
            //   207: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   210: invokespecial   java/util/ArrayList.<init>:(I)V
            //   213: checkcast       Ljava/util/Collection;
            //   216: astore          destination$iv$iv
            //   218: iconst_0       
            //   219: istore          $i$f$mapTo
            //   221: aload           $this$mapTo$iv$iv
            //   223: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   228: astore          13
            //   230: aload           13
            //   232: invokeinterface java/util/Iterator.hasNext:()Z
            //   237: ifeq            305
            //   240: aload           13
            //   242: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   247: astore          item$iv$iv
            //   249: aload           destination$iv$iv
            //   251: aload           item$iv$iv
            //   253: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   256: astore          15
            //   258: astore          18
            //   260: iconst_0       
            //   261: istore          $i$a$-map-LazyJavaClassDescriptor$LazyJavaClassTypeConstructor$getPurelyImplementedSupertype$parametersAsTypeProjections$1
            //   263: new             Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
            //   266: dup            
            //   267: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lkotlin/reflect/jvm/internal/impl/types/Variance;
            //   270: aload           parameter
            //   272: dup            
            //   273: ldc_w           "parameter"
            //   276: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   279: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getDefaultType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   284: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   287: invokespecial   kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/Variance;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
            //   290: astore          19
            //   292: aload           18
            //   294: aload           19
            //   296: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   301: pop            
            //   302: goto            230
            //   305: aload           destination$iv$iv
            //   307: checkcast       Ljava/util/List;
            //   310: goto            479
            //   313: iload           typeParameterCount
            //   315: iconst_1       
            //   316: if_icmpne       477
            //   319: iload           supertypeParameterCount
            //   321: iconst_1       
            //   322: if_icmple       477
            //   325: aload_1         /* annotatedPurelyImplementedFqName */
            //   326: ifnonnull       477
            //   329: new             Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
            //   332: dup            
            //   333: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lkotlin/reflect/jvm/internal/impl/types/Variance;
            //   336: aload           typeParameters
            //   338: invokestatic    kotlin/collections/CollectionsKt.single:(Ljava/util/List;)Ljava/lang/Object;
            //   341: dup            
            //   342: ldc_w           "typeParameters.single()"
            //   345: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   348: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   351: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getDefaultType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   356: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   359: invokespecial   kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/Variance;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
            //   362: astore          parameter
            //   364: iconst_1       
            //   365: istore          9
            //   367: new             Lkotlin/ranges/IntRange;
            //   370: dup            
            //   371: iload           9
            //   373: iload           supertypeParameterCount
            //   375: invokespecial   kotlin/ranges/IntRange.<init>:(II)V
            //   378: checkcast       Ljava/lang/Iterable;
            //   381: astore          $this$map$iv
            //   383: iconst_0       
            //   384: istore          $i$f$map
            //   386: aload           $this$map$iv
            //   388: astore          11
            //   390: new             Ljava/util/ArrayList;
            //   393: dup            
            //   394: aload           $this$map$iv
            //   396: bipush          10
            //   398: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   401: invokespecial   java/util/ArrayList.<init>:(I)V
            //   404: checkcast       Ljava/util/Collection;
            //   407: astore          destination$iv$iv
            //   409: iconst_0       
            //   410: istore          $i$f$mapTo
            //   412: aload           $this$mapTo$iv$iv
            //   414: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   419: astore          14
            //   421: aload           14
            //   423: invokeinterface java/util/Iterator.hasNext:()Z
            //   428: ifeq            469
            //   431: aload           14
            //   433: checkcast       Lkotlin/collections/IntIterator;
            //   436: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
            //   439: istore          item$iv$iv
            //   441: aload           destination$iv$iv
            //   443: iload           item$iv$iv
            //   445: istore          16
            //   447: astore          18
            //   449: iconst_0       
            //   450: istore          $i$a$-map-LazyJavaClassDescriptor$LazyJavaClassTypeConstructor$getPurelyImplementedSupertype$parametersAsTypeProjections$2
            //   452: aload           parameter
            //   454: astore          19
            //   456: aload           18
            //   458: aload           19
            //   460: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   465: pop            
            //   466: goto            421
            //   469: aload           destination$iv$iv
            //   471: checkcast       Ljava/util/List;
            //   474: goto            479
            //   477: aconst_null    
            //   478: areturn        
            //   479: astore          parametersAsTypeProjections
            //   481: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
            //   484: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
            //   487: aload_3         /* classDescriptor */
            //   488: aload           parametersAsTypeProjections
            //   490: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleNotNullType:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   493: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   496: areturn        
            //    StackMapTable: 00 13 FD 00 2B 00 07 01 0C 40 01 F9 00 06 40 07 01 0C 42 07 01 0C 41 07 01 0C FF 00 08 00 02 07 00 02 07 01 0C 00 01 07 01 0C 4D 07 01 0C FF 00 06 00 00 00 01 07 01 0C FF 00 02 00 02 07 00 02 07 01 0C 00 01 07 01 0C FF 00 1B 00 00 00 01 07 00 8C FF 00 02 00 02 07 00 02 07 01 0C 00 01 07 00 8C FF 00 6C 00 0E 00 00 00 07 00 8C 00 00 00 00 00 00 00 07 00 2F 00 07 00 43 00 00 F9 00 4A FF 00 07 00 07 00 07 01 0C 00 07 00 8C 01 07 00 1C 01 00 00 FF 00 6B 00 0F 00 00 00 07 00 8C 00 00 00 00 07 01 46 00 00 00 07 00 2F 00 07 00 43 00 00 FF 00 2F 00 0D 00 00 00 07 00 8C 00 00 00 00 00 00 00 00 07 00 2F 00 00 FF 00 07 00 00 00 00 FF 00 01 00 04 00 00 00 07 00 8C 00 01 07 00 1C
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
        
        private final FqName getPurelyImplementsFqNameFromAnnotation() {
            final Annotations annotations = LazyJavaClassDescriptor.this.getAnnotations();
            final FqName purely_IMPLEMENTS_ANNOTATION = JvmAnnotationNames.PURELY_IMPLEMENTS_ANNOTATION;
            Intrinsics.checkExpressionValueIsNotNull(purely_IMPLEMENTS_ANNOTATION, "JvmAnnotationNames.PURELY_IMPLEMENTS_ANNOTATION");
            final AnnotationDescriptor annotation2 = annotations.findAnnotation(purely_IMPLEMENTS_ANNOTATION);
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
                        final String fqNameString = s;
                        if (!FqNamesUtilKt.isValidJavaFqName(fqNameString)) {
                            return null;
                        }
                        return new FqName(fqNameString);
                    }
                }
                return null;
            }
            return null;
        }
        
        @NotNull
        @Override
        protected SupertypeLoopChecker getSupertypeLoopChecker() {
            return LazyJavaClassDescriptor.access$getC$p(LazyJavaClassDescriptor.this).getComponents().getSupertypeLoopChecker();
        }
        
        @Override
        public boolean isDenotable() {
            return true;
        }
        
        @NotNull
        @Override
        public ClassDescriptor getDeclarationDescriptor() {
            return LazyJavaClassDescriptor.this;
        }
        
        @NotNull
        @Override
        public String toString() {
            final String string = LazyJavaClassDescriptor.this.getName().asString();
            Intrinsics.checkExpressionValueIsNotNull(string, "name.asString()");
            return string;
        }
        
        public LazyJavaClassTypeConstructor() {
            super(LazyJavaClassDescriptor.access$getC$p(LazyJavaClassDescriptor.this).getStorageManager());
            this.parameters = LazyJavaClassDescriptor.access$getC$p(LazyJavaClassDescriptor.this).getStorageManager().createLazyValue((Function0<? extends List<TypeParameterDescriptor>>)new LazyJavaClassDescriptor$LazyJavaClassTypeConstructor$parameters.LazyJavaClassDescriptor$LazyJavaClassTypeConstructor$parameters$1(this));
        }
    }
}
