// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import java.util.LinkedHashSet;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.sequences.Sequence;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class DescriptorUtilsKt
{
    private static final Name RETENTION_PARAMETER_NAME;
    
    @NotNull
    public static final FqNameUnsafe getFqNameUnsafe(@NotNull final DeclarationDescriptor $this$fqNameUnsafe) {
        Intrinsics.checkParameterIsNotNull($this$fqNameUnsafe, "$this$fqNameUnsafe");
        final FqNameUnsafe fqName = DescriptorUtils.getFqName($this$fqNameUnsafe);
        Intrinsics.checkExpressionValueIsNotNull(fqName, "DescriptorUtils.getFqName(this)");
        return fqName;
    }
    
    @NotNull
    public static final FqName getFqNameSafe(@NotNull final DeclarationDescriptor $this$fqNameSafe) {
        Intrinsics.checkParameterIsNotNull($this$fqNameSafe, "$this$fqNameSafe");
        final FqName fqNameSafe = DescriptorUtils.getFqNameSafe($this$fqNameSafe);
        Intrinsics.checkExpressionValueIsNotNull(fqNameSafe, "DescriptorUtils.getFqNameSafe(this)");
        return fqNameSafe;
    }
    
    @NotNull
    public static final ModuleDescriptor getModule(@NotNull final DeclarationDescriptor $this$module) {
        Intrinsics.checkParameterIsNotNull($this$module, "$this$module");
        final ModuleDescriptor containingModule = DescriptorUtils.getContainingModule($this$module);
        Intrinsics.checkExpressionValueIsNotNull(containingModule, "DescriptorUtils.getContainingModule(this)");
        return containingModule;
    }
    
    @Nullable
    public static final ClassDescriptor resolveTopLevelClass(@NotNull final ModuleDescriptor $this$resolveTopLevelClass, @NotNull final FqName topLevelClassFqName, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull($this$resolveTopLevelClass, "$this$resolveTopLevelClass");
        Intrinsics.checkParameterIsNotNull(topLevelClassFqName, "topLevelClassFqName");
        Intrinsics.checkParameterIsNotNull(location, "location");
        final boolean b = !topLevelClassFqName.isRoot();
        if (_Assertions.ENABLED && !b) {
            throw new AssertionError((Object)"Assertion failed");
        }
        final FqName parent = topLevelClassFqName.parent();
        Intrinsics.checkExpressionValueIsNotNull(parent, "topLevelClassFqName.parent()");
        final MemberScope memberScope = $this$resolveTopLevelClass.getPackage(parent).getMemberScope();
        final Name shortName = topLevelClassFqName.shortName();
        Intrinsics.checkExpressionValueIsNotNull(shortName, "topLevelClassFqName.shortName()");
        ClassifierDescriptor contributedClassifier;
        if (!((contributedClassifier = memberScope.getContributedClassifier(shortName, location)) instanceof ClassDescriptor)) {
            contributedClassifier = null;
        }
        return (ClassDescriptor)contributedClassifier;
    }
    
    @Nullable
    public static final ClassId getClassId(@Nullable final ClassifierDescriptor $this$classId) {
        if ($this$classId != null) {
            final DeclarationDescriptor containingDeclaration = $this$classId.getContainingDeclaration();
            if (containingDeclaration != null) {
                final DeclarationDescriptor owner = containingDeclaration;
                final int n = 0;
                final DeclarationDescriptor declarationDescriptor = owner;
                ClassId classId;
                if (declarationDescriptor instanceof PackageFragmentDescriptor) {
                    classId = new ClassId(((PackageFragmentDescriptor)owner).getFqName(), $this$classId.getName());
                }
                else if (declarationDescriptor instanceof ClassifierDescriptorWithTypeParameters) {
                    final ClassId classId2 = getClassId((ClassifierDescriptor)owner);
                    classId = ((classId2 != null) ? classId2.createNestedClassId($this$classId.getName()) : null);
                }
                else {
                    classId = null;
                }
                return classId;
            }
        }
        return null;
    }
    
    @Nullable
    public static final ClassDescriptor getSuperClassNotAny(@NotNull final ClassDescriptor $this$getSuperClassNotAny) {
        Intrinsics.checkParameterIsNotNull($this$getSuperClassNotAny, "$this$getSuperClassNotAny");
        for (final KotlinType supertype : $this$getSuperClassNotAny.getDefaultType().getConstructor().getSupertypes()) {
            if (!KotlinBuiltIns.isAnyOrNullableAny(supertype)) {
                final ClassifierDescriptor superClassifier = supertype.getConstructor().getDeclarationDescriptor();
                if (!DescriptorUtils.isClassOrEnumClass(superClassifier)) {
                    continue;
                }
                final ClassifierDescriptor classifierDescriptor = superClassifier;
                if (classifierDescriptor == null) {
                    throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                }
                return (ClassDescriptor)classifierDescriptor;
            }
        }
        return null;
    }
    
    @NotNull
    public static final KotlinBuiltIns getBuiltIns(@NotNull final DeclarationDescriptor $this$builtIns) {
        Intrinsics.checkParameterIsNotNull($this$builtIns, "$this$builtIns");
        return getModule($this$builtIns).getBuiltIns();
    }
    
    public static final boolean declaresOrInheritsDefaultValue(@NotNull final ValueParameterDescriptor $this$declaresOrInheritsDefaultValue) {
        Intrinsics.checkParameterIsNotNull($this$declaresOrInheritsDefaultValue, "$this$declaresOrInheritsDefaultValue");
        final Boolean ifAny = DFS.ifAny((Collection<Object>)CollectionsKt__CollectionsJVMKt.listOf($this$declaresOrInheritsDefaultValue), (DFS.Neighbors<Object>)DescriptorUtilsKt$declaresOrInheritsDefaultValue.DescriptorUtilsKt$declaresOrInheritsDefaultValue$1.INSTANCE, (Function1<Object, Boolean>)DescriptorUtilsKt$declaresOrInheritsDefaultValue.DescriptorUtilsKt$declaresOrInheritsDefaultValue$2.INSTANCE);
        Intrinsics.checkExpressionValueIsNotNull(ifAny, "DFS.ifAny(\n        listO\u2026eclaresDefaultValue\n    )");
        return ifAny;
    }
    
    @NotNull
    public static final Sequence<DeclarationDescriptor> getParentsWithSelf(@NotNull final DeclarationDescriptor $this$parentsWithSelf) {
        Intrinsics.checkParameterIsNotNull($this$parentsWithSelf, "$this$parentsWithSelf");
        return SequencesKt__SequencesKt.generateSequence($this$parentsWithSelf, (Function1<? super DeclarationDescriptor, ? extends DeclarationDescriptor>)DescriptorUtilsKt$parentsWithSelf.DescriptorUtilsKt$parentsWithSelf$1.INSTANCE);
    }
    
    @NotNull
    public static final Sequence<DeclarationDescriptor> getParents(@NotNull final DeclarationDescriptor $this$parents) {
        Intrinsics.checkParameterIsNotNull($this$parents, "$this$parents");
        return SequencesKt___SequencesKt.drop((Sequence<? extends DeclarationDescriptor>)getParentsWithSelf($this$parents), 1);
    }
    
    @NotNull
    public static final CallableMemberDescriptor getPropertyIfAccessor(@NotNull final CallableMemberDescriptor $this$propertyIfAccessor) {
        Intrinsics.checkParameterIsNotNull($this$propertyIfAccessor, "$this$propertyIfAccessor");
        CallableMemberDescriptor callableMemberDescriptor;
        if ($this$propertyIfAccessor instanceof PropertyAccessorDescriptor) {
            final PropertyDescriptor correspondingProperty = ((PropertyAccessorDescriptor)$this$propertyIfAccessor).getCorrespondingProperty();
            Intrinsics.checkExpressionValueIsNotNull(correspondingProperty, "correspondingProperty");
            callableMemberDescriptor = correspondingProperty;
        }
        else {
            callableMemberDescriptor = $this$propertyIfAccessor;
        }
        return callableMemberDescriptor;
    }
    
    @Nullable
    public static final FqName fqNameOrNull(@NotNull final DeclarationDescriptor $this$fqNameOrNull) {
        Intrinsics.checkParameterIsNotNull($this$fqNameOrNull, "$this$fqNameOrNull");
        final FqNameUnsafe it = getFqNameUnsafe($this$fqNameOrNull);
        final int n = 0;
        final FqNameUnsafe fqNameUnsafe = it.isSafe() ? it : null;
        return (fqNameUnsafe != null) ? fqNameUnsafe.toSafe() : null;
    }
    
    @Nullable
    public static final CallableMemberDescriptor firstOverridden(@NotNull final CallableMemberDescriptor $this$firstOverridden, final boolean useOriginal, @NotNull final Function1<? super CallableMemberDescriptor, Boolean> predicate) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$firstOverridden"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* predicate */
        //     8: ldc_w           "predicate"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: new             Lkotlin/jvm/internal/Ref$ObjectRef;
        //    17: dup            
        //    18: invokespecial   kotlin/jvm/internal/Ref$ObjectRef.<init>:()V
        //    21: astore_3       
        //    22: aload_3        
        //    23: aconst_null    
        //    24: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    27: putfield        kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
        //    30: aload_0         /* $this$firstOverridden */
        //    31: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //    34: checkcast       Ljava/util/Collection;
        //    37: new             Lkotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt$firstOverridden$1;
        //    40: dup            
        //    41: iload_1         /* useOriginal */
        //    42: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt$firstOverridden$1.<init>:(Z)V
        //    45: checkcast       Lkotlin/reflect/jvm/internal/impl/utils/DFS$Neighbors;
        //    48: new             Lkotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt$firstOverridden$2;
        //    51: dup            
        //    52: aload_3         /* result */
        //    53: aload_2         /* predicate */
        //    54: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt$firstOverridden$2.<init>:(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function1;)V
        //    57: checkcast       Lkotlin/reflect/jvm/internal/impl/utils/DFS$NodeHandler;
        //    60: invokestatic    kotlin/reflect/jvm/internal/impl/utils/DFS.dfs:(Ljava/util/Collection;Lkotlin/reflect/jvm/internal/impl/utils/DFS$Neighbors;Lkotlin/reflect/jvm/internal/impl/utils/DFS$NodeHandler;)Ljava/lang/Object;
        //    63: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    66: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;ZLkotlin/jvm/functions/Function1<-Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Ljava/lang/Boolean;>;)Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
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
    public static final Collection<ClassDescriptor> computeSealedSubclasses(@NotNull final ClassDescriptor sealedClass) {
        Intrinsics.checkParameterIsNotNull(sealedClass, "sealedClass");
        if (sealedClass.getModality() != Modality.SEALED) {
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        final LinkedHashSet result = new LinkedHashSet();
        final DescriptorUtilsKt$computeSealedSubclasses.DescriptorUtilsKt$computeSealedSubclasses$1 $fun$collectSubclasses$1 = new DescriptorUtilsKt$computeSealedSubclasses.DescriptorUtilsKt$computeSealedSubclasses$1(sealedClass, result);
        final DeclarationDescriptor containingDeclaration = sealedClass.getContainingDeclaration();
        Intrinsics.checkExpressionValueIsNotNull(containingDeclaration, "sealedClass.containingDeclaration");
        final DeclarationDescriptor container = containingDeclaration;
        if (container instanceof PackageFragmentDescriptor) {
            $fun$collectSubclasses$1.invoke(((PackageFragmentDescriptor)container).getMemberScope(), false);
        }
        final DescriptorUtilsKt$computeSealedSubclasses.DescriptorUtilsKt$computeSealedSubclasses$1 descriptorUtilsKt$computeSealedSubclasses$1 = $fun$collectSubclasses$1;
        final MemberScope unsubstitutedInnerClassesScope = sealedClass.getUnsubstitutedInnerClassesScope();
        Intrinsics.checkExpressionValueIsNotNull(unsubstitutedInnerClassesScope, "sealedClass.unsubstitutedInnerClassesScope");
        descriptorUtilsKt$computeSealedSubclasses$1.invoke(unsubstitutedInnerClassesScope, true);
        return result;
    }
    
    @Nullable
    public static final ClassDescriptor getAnnotationClass(@NotNull final AnnotationDescriptor $this$annotationClass) {
        Intrinsics.checkParameterIsNotNull($this$annotationClass, "$this$annotationClass");
        ClassifierDescriptor declarationDescriptor;
        if (!((declarationDescriptor = $this$annotationClass.getType().getConstructor().getDeclarationDescriptor()) instanceof ClassDescriptor)) {
            declarationDescriptor = null;
        }
        return (ClassDescriptor)declarationDescriptor;
    }
    
    @Nullable
    public static final ConstantValue<?> firstArgument(@NotNull final AnnotationDescriptor $this$firstArgument) {
        Intrinsics.checkParameterIsNotNull($this$firstArgument, "$this$firstArgument");
        return CollectionsKt___CollectionsKt.firstOrNull((Iterable<? extends ConstantValue<?>>)$this$firstArgument.getAllValueArguments().values());
    }
    
    static {
        final Name identifier = Name.identifier("value");
        Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(\"value\")");
        RETENTION_PARAMETER_NAME = identifier;
    }
}
