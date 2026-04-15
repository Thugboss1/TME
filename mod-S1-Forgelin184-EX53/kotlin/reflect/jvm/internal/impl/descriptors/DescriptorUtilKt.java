// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

public final class DescriptorUtilKt
{
    @Nullable
    public static final ClassDescriptor resolveClassByFqName(@NotNull final ModuleDescriptor $this$resolveClassByFqName, @NotNull final FqName fqName, @NotNull final LookupLocation lookupLocation) {
        Intrinsics.checkParameterIsNotNull($this$resolveClassByFqName, "$this$resolveClassByFqName");
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        Intrinsics.checkParameterIsNotNull(lookupLocation, "lookupLocation");
        if (fqName.isRoot()) {
            return null;
        }
        final FqName parent = fqName.parent();
        Intrinsics.checkExpressionValueIsNotNull(parent, "fqName.parent()");
        final MemberScope memberScope = $this$resolveClassByFqName.getPackage(parent).getMemberScope();
        final Name shortName = fqName.shortName();
        Intrinsics.checkExpressionValueIsNotNull(shortName, "fqName.shortName()");
        ClassifierDescriptor contributedClassifier;
        if (!((contributedClassifier = memberScope.getContributedClassifier(shortName, lookupLocation)) instanceof ClassDescriptor)) {
            contributedClassifier = null;
        }
        final ClassDescriptor classDescriptor = (ClassDescriptor)contributedClassifier;
        if (classDescriptor != null) {
            final ClassDescriptor it = classDescriptor;
            final int n = 0;
            return it;
        }
        final FqName parent2 = fqName.parent();
        Intrinsics.checkExpressionValueIsNotNull(parent2, "fqName.parent()");
        final ClassDescriptor resolveClassByFqName = resolveClassByFqName($this$resolveClassByFqName, parent2, lookupLocation);
        ClassifierDescriptor contributedClassifier2 = null;
        ClassifierDescriptor classifierDescriptor = null;
        Label_0146: {
            if (resolveClassByFqName != null) {
                final MemberScope unsubstitutedInnerClassesScope = resolveClassByFqName.getUnsubstitutedInnerClassesScope();
                if (unsubstitutedInnerClassesScope != null) {
                    final Name shortName2 = fqName.shortName();
                    Intrinsics.checkExpressionValueIsNotNull(shortName2, "fqName.shortName()");
                    classifierDescriptor = (contributedClassifier2 = unsubstitutedInnerClassesScope.getContributedClassifier(shortName2, lookupLocation));
                    break Label_0146;
                }
            }
            classifierDescriptor = (contributedClassifier2 = null);
        }
        if (!(contributedClassifier2 instanceof ClassDescriptor)) {
            classifierDescriptor = null;
        }
        return (ClassDescriptor)classifierDescriptor;
    }
}
