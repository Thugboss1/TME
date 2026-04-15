// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;

public final class NotFoundClasses
{
    private final MemoizedFunctionToNotNull<FqName, PackageFragmentDescriptor> packageFragments;
    private final MemoizedFunctionToNotNull<ClassRequest, ClassDescriptor> classes;
    private final StorageManager storageManager;
    private final ModuleDescriptor module;
    
    @NotNull
    public final ClassDescriptor getClass(@NotNull final ClassId classId, @NotNull final List<Integer> typeParametersCount) {
        Intrinsics.checkParameterIsNotNull(classId, "classId");
        Intrinsics.checkParameterIsNotNull(typeParametersCount, "typeParametersCount");
        return this.classes.invoke(new ClassRequest(classId, typeParametersCount));
    }
    
    public NotFoundClasses(@NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor module) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(module, "module");
        this.storageManager = storageManager;
        this.module = module;
        this.packageFragments = this.storageManager.createMemoizedFunction((Function1<? super FqName, ? extends PackageFragmentDescriptor>)new NotFoundClasses$packageFragments.NotFoundClasses$packageFragments$1(this));
        this.classes = this.storageManager.createMemoizedFunction((Function1<? super ClassRequest, ? extends ClassDescriptor>)new NotFoundClasses$classes.NotFoundClasses$classes$1(this));
    }
    
    private static final class ClassRequest
    {
        @NotNull
        private final ClassId classId;
        @NotNull
        private final List<Integer> typeParametersCount;
        
        public ClassRequest(@NotNull final ClassId classId, @NotNull final List<Integer> typeParametersCount) {
            Intrinsics.checkParameterIsNotNull(classId, "classId");
            Intrinsics.checkParameterIsNotNull(typeParametersCount, "typeParametersCount");
            this.classId = classId;
            this.typeParametersCount = typeParametersCount;
        }
        
        @NotNull
        public final ClassId component1() {
            return this.classId;
        }
        
        @NotNull
        public final List<Integer> component2() {
            return this.typeParametersCount;
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ClassRequest(classId=" + this.classId + ", typeParametersCount=" + this.typeParametersCount + ")";
        }
        
        @Override
        public int hashCode() {
            final ClassId classId = this.classId;
            final int n = ((classId != null) ? classId.hashCode() : 0) * 31;
            final List<Integer> typeParametersCount = this.typeParametersCount;
            return n + ((typeParametersCount != null) ? typeParametersCount.hashCode() : 0);
        }
        
        @Override
        public boolean equals(@Nullable final Object o) {
            if (this != o) {
                if (o instanceof ClassRequest) {
                    final ClassRequest classRequest = (ClassRequest)o;
                    if (Intrinsics.areEqual(this.classId, classRequest.classId) && Intrinsics.areEqual(this.typeParametersCount, classRequest.typeParametersCount)) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
    }
    
    public static final class MockClassDescriptor extends ClassDescriptorBase
    {
        private final List<TypeParameterDescriptor> typeParameters;
        private final ClassTypeConstructorImpl typeConstructor;
        private final boolean isInner;
        
        @NotNull
        @Override
        public ClassKind getKind() {
            return ClassKind.CLASS;
        }
        
        @NotNull
        @Override
        public Modality getModality() {
            return Modality.FINAL;
        }
        
        @NotNull
        @Override
        public Visibility getVisibility() {
            final Visibility public1 = Visibilities.PUBLIC;
            Intrinsics.checkExpressionValueIsNotNull(public1, "Visibilities.PUBLIC");
            return public1;
        }
        
        @NotNull
        @Override
        public ClassTypeConstructorImpl getTypeConstructor() {
            return this.typeConstructor;
        }
        
        @NotNull
        @Override
        public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
            return this.typeParameters;
        }
        
        @Override
        public boolean isInner() {
            return this.isInner;
        }
        
        @Override
        public boolean isCompanionObject() {
            return false;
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
        public boolean isExpect() {
            return false;
        }
        
        @Override
        public boolean isActual() {
            return false;
        }
        
        @Override
        public boolean isExternal() {
            return false;
        }
        
        @NotNull
        @Override
        public Annotations getAnnotations() {
            return Annotations.Companion.getEMPTY();
        }
        
        @NotNull
        @Override
        public MemberScope.Empty getUnsubstitutedMemberScope() {
            return MemberScope.Empty.INSTANCE;
        }
        
        @NotNull
        @Override
        public MemberScope.Empty getStaticScope() {
            return MemberScope.Empty.INSTANCE;
        }
        
        @NotNull
        @Override
        public Collection<ClassConstructorDescriptor> getConstructors() {
            return (Collection)SetsKt__SetsKt.emptySet();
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
        public Collection<ClassDescriptor> getSealedSubclasses() {
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        
        @NotNull
        @Override
        public String toString() {
            return "class " + this.getName() + " (not found)";
        }
        
        public MockClassDescriptor(@NotNull final StorageManager storageManager, @NotNull final DeclarationDescriptor container, @NotNull final Name name, final boolean isInner, final int numberOfDeclaredTypeParameters) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "storageManager"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* container */
            //     7: ldc             "container"
            //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload_3         /* name */
            //    13: ldc             "name"
            //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    18: aload_0         /* this */
            //    19: aload_1         /* storageManager */
            //    20: aload_2         /* container */
            //    21: aload_3         /* name */
            //    22: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/SourceElement.NO_SOURCE:Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
            //    25: iconst_0       
            //    26: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;Z)V
            //    29: aload_0         /* this */
            //    30: iload           isInner
            //    32: putfield        kotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses$MockClassDescriptor.isInner:Z
            //    35: aload_0         /* this */
            //    36: iconst_0       
            //    37: iload           numberOfDeclaredTypeParameters
            //    39: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
            //    42: checkcast       Ljava/lang/Iterable;
            //    45: astore          6
            //    47: astore          15
            //    49: iconst_0       
            //    50: istore          $i$f$map
            //    52: aload           $this$map$iv
            //    54: astore          8
            //    56: new             Ljava/util/ArrayList;
            //    59: dup            
            //    60: aload           $this$map$iv
            //    62: bipush          10
            //    64: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    67: invokespecial   java/util/ArrayList.<init>:(I)V
            //    70: checkcast       Ljava/util/Collection;
            //    73: astore          destination$iv$iv
            //    75: iconst_0       
            //    76: istore          $i$f$mapTo
            //    78: aload           $this$mapTo$iv$iv
            //    80: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    85: astore          11
            //    87: aload           11
            //    89: invokeinterface java/util/Iterator.hasNext:()Z
            //    94: ifeq            175
            //    97: aload           11
            //    99: checkcast       Lkotlin/collections/IntIterator;
            //   102: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
            //   105: istore          item$iv$iv
            //   107: aload           destination$iv$iv
            //   109: iload           item$iv$iv
            //   111: istore          13
            //   113: astore          16
            //   115: iconst_0       
            //   116: istore          $i$a$-map-NotFoundClasses$MockClassDescriptor$typeParameters$1
            //   118: aload_0         /* this */
            //   119: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
            //   122: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
            //   125: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
            //   128: iconst_0       
            //   129: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lkotlin/reflect/jvm/internal/impl/types/Variance;
            //   132: new             Ljava/lang/StringBuilder;
            //   135: dup            
            //   136: invokespecial   java/lang/StringBuilder.<init>:()V
            //   139: bipush          84
            //   141: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
            //   144: iload           index
            //   146: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
            //   149: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   152: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
            //   155: iload           index
            //   157: invokestatic    kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl.createWithDefaultBound:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;ZLkotlin/reflect/jvm/internal/impl/types/Variance;Lkotlin/reflect/jvm/internal/impl/name/Name;I)Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   160: astore          17
            //   162: aload           16
            //   164: aload           17
            //   166: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   171: pop            
            //   172: goto            87
            //   175: aload           destination$iv$iv
            //   177: checkcast       Ljava/util/List;
            //   180: astore          16
            //   182: aload           15
            //   184: aload           16
            //   186: putfield        kotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses$MockClassDescriptor.typeParameters:Ljava/util/List;
            //   189: aload_0         /* this */
            //   190: new             Lkotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl;
            //   193: dup            
            //   194: aload_0         /* this */
            //   195: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   198: aload_0         /* this */
            //   199: getfield        kotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses$MockClassDescriptor.typeParameters:Ljava/util/List;
            //   202: aload_0         /* this */
            //   203: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getModule:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
            //   206: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getBuiltIns:()Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
            //   211: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getAnyType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   214: invokestatic    kotlin/collections/SetsKt.setOf:(Ljava/lang/Object;)Ljava/util/Set;
            //   217: checkcast       Ljava/util/Collection;
            //   220: aload_1         /* storageManager */
            //   221: invokespecial   kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/util/List;Ljava/util/Collection;Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;)V
            //   224: putfield        kotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses$MockClassDescriptor.typeConstructor:Lkotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl;
            //   227: return         
            //    StackMapTable: 00 02 FF 00 57 00 10 07 00 02 07 00 BD 00 00 00 00 00 00 00 07 00 6F 00 07 00 BF 00 00 00 07 00 02 00 00 FF 00 57 00 10 07 00 02 07 00 BD 00 00 00 00 00 00 00 07 00 6F 00 00 00 00 00 07 00 02 00 00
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
    }
}
