// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.sequences.Sequence;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;

public final class FindClassInModuleKt
{
    @Nullable
    public static final ClassDescriptor findClassAcrossModuleDependencies(@NotNull final ModuleDescriptor $this$findClassAcrossModuleDependencies, @NotNull final ClassId classId) {
        Intrinsics.checkParameterIsNotNull($this$findClassAcrossModuleDependencies, "$this$findClassAcrossModuleDependencies");
        Intrinsics.checkParameterIsNotNull(classId, "classId");
        final FqName packageFqName = classId.getPackageFqName();
        Intrinsics.checkExpressionValueIsNotNull(packageFqName, "classId.packageFqName");
        final PackageViewDescriptor packageViewDescriptor = $this$findClassAcrossModuleDependencies.getPackage(packageFqName);
        final List<Name> pathSegments = classId.getRelativeClassName().pathSegments();
        Intrinsics.checkExpressionValueIsNotNull(pathSegments, "classId.relativeClassName.pathSegments()");
        final List segments = pathSegments;
        final MemberScope memberScope = packageViewDescriptor.getMemberScope();
        final Name first = CollectionsKt___CollectionsKt.first((List<? extends Name>)segments);
        Intrinsics.checkExpressionValueIsNotNull(first, "segments.first()");
        ClassifierDescriptor contributedClassifier;
        if (!((contributedClassifier = memberScope.getContributedClassifier(first, NoLookupLocation.FROM_DESERIALIZATION)) instanceof ClassDescriptor)) {
            contributedClassifier = null;
        }
        final ClassDescriptor classDescriptor = (ClassDescriptor)contributedClassifier;
        if (classDescriptor != null) {
            ClassDescriptor result;
            final ClassDescriptor topLevelClass = result = classDescriptor;
            for (final Name name : segments.subList(1, segments.size())) {
                final MemberScope unsubstitutedInnerClassesScope = result.getUnsubstitutedInnerClassesScope();
                final Name value = name;
                Intrinsics.checkExpressionValueIsNotNull(value, "name");
                ClassifierDescriptor contributedClassifier2;
                if (!((contributedClassifier2 = unsubstitutedInnerClassesScope.getContributedClassifier(value, NoLookupLocation.FROM_DESERIALIZATION)) instanceof ClassDescriptor)) {
                    contributedClassifier2 = null;
                }
                final ClassDescriptor classDescriptor2 = (ClassDescriptor)contributedClassifier2;
                if (classDescriptor2 == null) {
                    return null;
                }
                result = classDescriptor2;
            }
            return result;
        }
        return null;
    }
    
    @NotNull
    public static final ClassDescriptor findNonGenericClassAcrossDependencies(@NotNull final ModuleDescriptor $this$findNonGenericClassAcrossDependencies, @NotNull final ClassId classId, @NotNull final NotFoundClasses notFoundClasses) {
        Intrinsics.checkParameterIsNotNull($this$findNonGenericClassAcrossDependencies, "$this$findNonGenericClassAcrossDependencies");
        Intrinsics.checkParameterIsNotNull(classId, "classId");
        Intrinsics.checkParameterIsNotNull(notFoundClasses, "notFoundClasses");
        final ClassDescriptor existingClass = findClassAcrossModuleDependencies($this$findNonGenericClassAcrossDependencies, classId);
        if (existingClass != null) {
            return existingClass;
        }
        final List typeParametersCount = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map((Sequence<?>)SequencesKt__SequencesKt.generateSequence((T)classId, (Function1<? super T, ? extends T>)FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount.FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount$1.INSTANCE), (Function1<? super Object, ?>)FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount.FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount$2.INSTANCE));
        return notFoundClasses.getClass(classId, typeParametersCount);
    }
    
    @Nullable
    public static final TypeAliasDescriptor findTypeAliasAcrossModuleDependencies(@NotNull final ModuleDescriptor $this$findTypeAliasAcrossModuleDependencies, @NotNull final ClassId classId) {
        Intrinsics.checkParameterIsNotNull($this$findTypeAliasAcrossModuleDependencies, "$this$findTypeAliasAcrossModuleDependencies");
        Intrinsics.checkParameterIsNotNull(classId, "classId");
        final FqName packageFqName = classId.getPackageFqName();
        Intrinsics.checkExpressionValueIsNotNull(packageFqName, "classId.packageFqName");
        final PackageViewDescriptor packageViewDescriptor = $this$findTypeAliasAcrossModuleDependencies.getPackage(packageFqName);
        final List<Name> pathSegments = classId.getRelativeClassName().pathSegments();
        Intrinsics.checkExpressionValueIsNotNull(pathSegments, "classId.relativeClassName.pathSegments()");
        final List segments = pathSegments;
        final int lastNameIndex = segments.size() - 1;
        final MemberScope memberScope = packageViewDescriptor.getMemberScope();
        final Name first = CollectionsKt___CollectionsKt.first((List<? extends Name>)segments);
        Intrinsics.checkExpressionValueIsNotNull(first, "segments.first()");
        final ClassifierDescriptor topLevelClassifier = memberScope.getContributedClassifier(first, NoLookupLocation.FROM_DESERIALIZATION);
        if (lastNameIndex == 0) {
            ClassifierDescriptor classifierDescriptor;
            if (!((classifierDescriptor = topLevelClassifier) instanceof TypeAliasDescriptor)) {
                classifierDescriptor = null;
            }
            return (TypeAliasDescriptor)classifierDescriptor;
        }
        ClassifierDescriptor classifierDescriptor2;
        if (!((classifierDescriptor2 = topLevelClassifier) instanceof ClassDescriptor)) {
            classifierDescriptor2 = null;
        }
        final ClassDescriptor classDescriptor = (ClassDescriptor)classifierDescriptor2;
        if (classDescriptor != null) {
            ClassDescriptor currentClass = classDescriptor;
            for (final Name name : segments.subList(1, lastNameIndex)) {
                final MemberScope unsubstitutedInnerClassesScope = currentClass.getUnsubstitutedInnerClassesScope();
                final Name value = name;
                Intrinsics.checkExpressionValueIsNotNull(value, "name");
                ClassifierDescriptor contributedClassifier;
                if (!((contributedClassifier = unsubstitutedInnerClassesScope.getContributedClassifier(value, NoLookupLocation.FROM_DESERIALIZATION)) instanceof ClassDescriptor)) {
                    contributedClassifier = null;
                }
                final ClassDescriptor classDescriptor2 = (ClassDescriptor)contributedClassifier;
                if (classDescriptor2 == null) {
                    return null;
                }
                currentClass = classDescriptor2;
            }
            final Name lastName = segments.get(lastNameIndex);
            final MemberScope unsubstitutedMemberScope = currentClass.getUnsubstitutedMemberScope();
            final Name value2 = lastName;
            Intrinsics.checkExpressionValueIsNotNull(value2, "lastName");
            ClassifierDescriptor contributedClassifier2;
            if (!((contributedClassifier2 = unsubstitutedMemberScope.getContributedClassifier(value2, NoLookupLocation.FROM_DESERIALIZATION)) instanceof TypeAliasDescriptor)) {
                contributedClassifier2 = null;
            }
            return (TypeAliasDescriptor)contributedClassifier2;
        }
        return null;
    }
}
