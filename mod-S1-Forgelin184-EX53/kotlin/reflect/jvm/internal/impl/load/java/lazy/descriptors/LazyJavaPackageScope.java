// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;

public final class LazyJavaPackageScope extends LazyJavaStaticScope
{
    private final NullableLazyValue<Set<String>> knownClassNamesInPackage;
    private final MemoizedFunctionToNullable<FindClassRequest, ClassDescriptor> classes;
    private final JavaPackage jPackage;
    @NotNull
    private final LazyJavaPackageFragment ownerDescriptor;
    
    private final KotlinClassLookupResult resolveKotlinBinaryClass(final KotlinJvmBinaryClass kotlinClass) {
        KotlinClassLookupResult kotlinClassLookupResult;
        if (kotlinClass == null) {
            kotlinClassLookupResult = KotlinClassLookupResult.NotFound.INSTANCE;
        }
        else if (kotlinClass.getClassHeader().getKind() == KotlinClassHeader.Kind.CLASS) {
            final ClassDescriptor descriptor = this.getC().getComponents().getDeserializedDescriptorResolver().resolveClass(kotlinClass);
            kotlinClassLookupResult = ((descriptor != null) ? new KotlinClassLookupResult.Found(descriptor) : ((KotlinClassLookupResult)KotlinClassLookupResult.NotFound.INSTANCE));
        }
        else {
            kotlinClassLookupResult = KotlinClassLookupResult.SyntheticClass.INSTANCE;
        }
        return kotlinClassLookupResult;
    }
    
    @Nullable
    @Override
    public ClassDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        return this.findClassifier(name, null);
    }
    
    private final ClassDescriptor findClassifier(final Name name, final JavaClass javaClass) {
        if (!SpecialNames.isSafeIdentifier(name)) {
            return null;
        }
        final Set knownClassNamesInPackage = this.knownClassNamesInPackage.invoke();
        if (javaClass == null && knownClassNamesInPackage != null && !knownClassNamesInPackage.contains(name.asString())) {
            return null;
        }
        return this.classes.invoke(new FindClassRequest(name, javaClass));
    }
    
    @Nullable
    public final ClassDescriptor findClassifierByJavaClass$descriptors_jvm(@NotNull final JavaClass javaClass) {
        Intrinsics.checkParameterIsNotNull(javaClass, "javaClass");
        return this.findClassifier(javaClass.getName(), javaClass);
    }
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    protected DeclaredMemberIndex computeMemberIndex() {
        return DeclaredMemberIndex.Empty.INSTANCE;
    }
    
    @NotNull
    @Override
    protected Set<Name> computeClassNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "kindFilter"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* kindFilter */
        //     7: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    10: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.getNON_SINGLETON_CLASSIFIERS_MASK:()I
        //    13: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.acceptsKinds:(I)Z
        //    16: ifne            23
        //    19: invokestatic    kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //    22: areturn        
        //    23: aload_0         /* this */
        //    24: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope.knownClassNamesInPackage:Lkotlin/reflect/jvm/internal/impl/storage/NullableLazyValue;
        //    27: invokeinterface kotlin/reflect/jvm/internal/impl/storage/NullableLazyValue.invoke:()Ljava/lang/Object;
        //    32: checkcast       Ljava/util/Set;
        //    35: astore_3        /* knownClassNamesInPackage */
        //    36: aload_3         /* knownClassNamesInPackage */
        //    37: ifnull          129
        //    40: aload_3         /* knownClassNamesInPackage */
        //    41: checkcast       Ljava/lang/Iterable;
        //    44: astore          4
        //    46: new             Ljava/util/HashSet;
        //    49: dup            
        //    50: invokespecial   java/util/HashSet.<init>:()V
        //    53: checkcast       Ljava/util/Collection;
        //    56: astore          destination$iv
        //    58: iconst_0       
        //    59: istore          $i$f$mapTo
        //    61: aload           $this$mapTo$iv
        //    63: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    68: astore          7
        //    70: aload           7
        //    72: invokeinterface java/util/Iterator.hasNext:()Z
        //    77: ifeq            123
        //    80: aload           7
        //    82: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    87: astore          item$iv
        //    89: aload           destination$iv
        //    91: aload           item$iv
        //    93: checkcast       Ljava/lang/String;
        //    96: astore          9
        //    98: astore          20
        //   100: iconst_0       
        //   101: istore          $i$a$-mapTo-LazyJavaPackageScope$computeClassNames$1
        //   103: aload           it
        //   105: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   108: astore          21
        //   110: aload           20
        //   112: aload           21
        //   114: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   119: pop            
        //   120: goto            70
        //   123: aload           destination$iv
        //   125: checkcast       Ljava/util/Set;
        //   128: areturn        
        //   129: aload_0         /* this */
        //   130: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope.jPackage:Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaPackage;
        //   133: aload_2         /* nameFilter */
        //   134: dup            
        //   135: ifnull          141
        //   138: goto            145
        //   141: pop            
        //   142: invokestatic    kotlin/reflect/jvm/internal/impl/utils/FunctionsKt.alwaysTrue:()Lkotlin/jvm/functions/Function1;
        //   145: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaPackage.getClasses:(Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //   150: checkcast       Ljava/lang/Iterable;
        //   153: astore          4
        //   155: iconst_0       
        //   156: istore          5
        //   158: new             Ljava/util/LinkedHashSet;
        //   161: dup            
        //   162: invokespecial   java/util/LinkedHashSet.<init>:()V
        //   165: checkcast       Ljava/util/Collection;
        //   168: astore          destination$iv
        //   170: iconst_0       
        //   171: istore          $i$f$mapNotNullTo
        //   173: aload           $this$mapNotNullTo$iv
        //   175: astore          $this$forEach$iv$iv
        //   177: iconst_0       
        //   178: istore          $i$f$forEach
        //   180: aload           $this$forEach$iv$iv
        //   182: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   187: astore          9
        //   189: aload           9
        //   191: invokeinterface java/util/Iterator.hasNext:()Z
        //   196: ifeq            286
        //   199: aload           9
        //   201: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   206: astore          element$iv$iv
        //   208: aload           element$iv$iv
        //   210: astore          element$iv
        //   212: iconst_0       
        //   213: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv
        //   215: aload           element$iv
        //   217: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //   220: astore          klass
        //   222: iconst_0       
        //   223: istore          $i$a$-mapNotNullTo-LazyJavaPackageScope$computeClassNames$2
        //   225: aload           klass
        //   227: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getLightClassOriginKind:()Lkotlin/reflect/jvm/internal/impl/load/java/structure/LightClassOriginKind;
        //   232: getstatic       kotlin/reflect/jvm/internal/impl/load/java/structure/LightClassOriginKind.SOURCE:Lkotlin/reflect/jvm/internal/impl/load/java/structure/LightClassOriginKind;
        //   235: if_acmpne       242
        //   238: aconst_null    
        //   239: goto            249
        //   242: aload           klass
        //   244: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   249: dup            
        //   250: ifnull          281
        //   253: astore          15
        //   255: iconst_0       
        //   256: istore          16
        //   258: iconst_0       
        //   259: istore          17
        //   261: aload           15
        //   263: astore          it$iv
        //   265: iconst_0       
        //   266: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv
        //   268: aload           destination$iv
        //   270: aload           it$iv
        //   272: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   277: pop            
        //   278: goto            282
        //   281: pop            
        //   282: nop            
        //   283: goto            189
        //   286: nop            
        //   287: aload           destination$iv
        //   289: checkcast       Ljava/util/Set;
        //   292: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1<-Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/Boolean;>;)Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 0C FF 00 17 00 03 07 00 02 00 07 00 D4 00 00 FF 00 2E 00 08 00 00 00 00 00 07 00 AF 00 07 00 E1 00 00 F9 00 34 FF 00 05 00 03 07 00 02 00 07 00 D4 00 00 FF 00 0B 00 00 00 02 07 00 F5 07 00 D4 FF 00 03 00 00 00 02 07 00 F5 07 00 D4 FF 00 2B 00 0A 00 00 00 00 00 07 00 AF 00 00 00 07 00 E1 00 00 FF 00 34 00 0E 00 00 00 00 00 07 00 AF 00 00 00 07 00 E1 00 00 00 07 00 A1 00 00 FF 00 06 00 0A 00 00 00 00 00 07 00 AF 00 00 00 07 00 E1 00 01 07 00 85 5F 07 00 85 00 FF 00 03 00 06 00 00 00 00 00 07 00 AF 00 00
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
    @Override
    protected Set<Name> computeFunctionNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        return SetsKt__SetsKt.emptySet();
    }
    
    @Override
    protected void computeNonDeclaredFunctions(@NotNull final Collection<SimpleFunctionDescriptor> result, @NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(result, "result");
        Intrinsics.checkParameterIsNotNull(name, "name");
    }
    
    @NotNull
    @Override
    protected Set<Name> computePropertyNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        return SetsKt__SetsKt.emptySet();
    }
    
    @NotNull
    @Override
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        return this.computeDescriptors(kindFilter, nameFilter);
    }
    
    @NotNull
    @Override
    protected LazyJavaPackageFragment getOwnerDescriptor() {
        return this.ownerDescriptor;
    }
    
    public LazyJavaPackageScope(@NotNull final LazyJavaResolverContext c, @NotNull final JavaPackage jPackage, @NotNull final LazyJavaPackageFragment ownerDescriptor) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        Intrinsics.checkParameterIsNotNull(jPackage, "jPackage");
        Intrinsics.checkParameterIsNotNull(ownerDescriptor, "ownerDescriptor");
        super(c);
        this.jPackage = jPackage;
        this.ownerDescriptor = ownerDescriptor;
        this.knownClassNamesInPackage = c.getStorageManager().createNullableLazyValue((Function0<? extends Set<String>>)new LazyJavaPackageScope$knownClassNamesInPackage.LazyJavaPackageScope$knownClassNamesInPackage$1(this, c));
        this.classes = c.getStorageManager().createMemoizedFunctionWithNullableValues((Function1<? super FindClassRequest, ? extends ClassDescriptor>)new LazyJavaPackageScope$classes.LazyJavaPackageScope$classes$1(this, c));
    }
    
    private abstract static class KotlinClassLookupResult
    {
        public static final class Found extends KotlinClassLookupResult
        {
            @NotNull
            private final ClassDescriptor descriptor;
            
            @NotNull
            public final ClassDescriptor getDescriptor() {
                return this.descriptor;
            }
            
            public Found(@NotNull final ClassDescriptor descriptor) {
                Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
                super(null);
                this.descriptor = descriptor;
            }
        }
        
        public static final class NotFound extends KotlinClassLookupResult
        {
            public static final NotFound INSTANCE;
            
            private NotFound() {
                super(null);
            }
            
            static {
                INSTANCE = new NotFound();
            }
        }
        
        public static final class SyntheticClass extends KotlinClassLookupResult
        {
            public static final SyntheticClass INSTANCE;
            
            private SyntheticClass() {
                super(null);
            }
            
            static {
                INSTANCE = new SyntheticClass();
            }
        }
    }
    
    private static final class FindClassRequest
    {
        @NotNull
        private final Name name;
        @Nullable
        private final JavaClass javaClass;
        
        @Override
        public boolean equals(@Nullable final Object other) {
            return other instanceof FindClassRequest && Intrinsics.areEqual(this.name, ((FindClassRequest)other).name);
        }
        
        @Override
        public int hashCode() {
            return this.name.hashCode();
        }
        
        @NotNull
        public final Name getName() {
            return this.name;
        }
        
        @Nullable
        public final JavaClass getJavaClass() {
            return this.javaClass;
        }
        
        public FindClassRequest(@NotNull final Name name, @Nullable final JavaClass javaClass) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            this.name = name;
            this.javaClass = javaClass;
        }
    }
}
