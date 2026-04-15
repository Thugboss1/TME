// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;

public final class DescriptorEquivalenceForOverrides
{
    public static final DescriptorEquivalenceForOverrides INSTANCE;
    
    public final boolean areEquivalent(@Nullable final DeclarationDescriptor a, @Nullable final DeclarationDescriptor b) {
        return (a instanceof ClassDescriptor && b instanceof ClassDescriptor) ? this.areClassesEquivalent((ClassDescriptor)a, (ClassDescriptor)b) : ((a instanceof TypeParameterDescriptor && b instanceof TypeParameterDescriptor) ? areTypeParametersEquivalent$default(this, (TypeParameterDescriptor)a, (TypeParameterDescriptor)b, null, 4, null) : ((a instanceof CallableDescriptor && b instanceof CallableDescriptor) ? areCallableDescriptorsEquivalent$default(this, (CallableDescriptor)a, (CallableDescriptor)b, false, 4, null) : ((a instanceof PackageFragmentDescriptor && b instanceof PackageFragmentDescriptor) ? Intrinsics.areEqual(((PackageFragmentDescriptor)a).getFqName(), ((PackageFragmentDescriptor)b).getFqName()) : Intrinsics.areEqual(a, b))));
    }
    
    private final boolean areClassesEquivalent(final ClassDescriptor a, final ClassDescriptor b) {
        return Intrinsics.areEqual(a.getTypeConstructor(), b.getTypeConstructor());
    }
    
    private final boolean areTypeParametersEquivalent(final TypeParameterDescriptor a, final TypeParameterDescriptor b, final Function2<? super DeclarationDescriptor, ? super DeclarationDescriptor, Boolean> equivalentCallables) {
        return Intrinsics.areEqual(a, b) || (!Intrinsics.areEqual(a.getContainingDeclaration(), b.getContainingDeclaration()) && this.ownersEquivalent(a, b, equivalentCallables) && a.getIndex() == b.getIndex());
    }
    
    static /* synthetic */ boolean areTypeParametersEquivalent$default(final DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, final TypeParameterDescriptor a, final TypeParameterDescriptor b, Function2 equivalentCallables, final int n, final Object o) {
        if ((n & 0x4) != 0x0) {
            equivalentCallables = (Function2)DescriptorEquivalenceForOverrides$areTypeParametersEquivalent.DescriptorEquivalenceForOverrides$areTypeParametersEquivalent$1.INSTANCE;
        }
        return descriptorEquivalenceForOverrides.areTypeParametersEquivalent(a, b, equivalentCallables);
    }
    
    public final boolean areCallableDescriptorsEquivalent(@NotNull final CallableDescriptor a, @NotNull final CallableDescriptor b, final boolean ignoreReturnType) {
        Intrinsics.checkParameterIsNotNull(a, "a");
        Intrinsics.checkParameterIsNotNull(b, "b");
        if (Intrinsics.areEqual(a, b)) {
            return true;
        }
        if (Intrinsics.areEqual(a.getName(), b.getName()) ^ true) {
            return false;
        }
        if (Intrinsics.areEqual(a.getContainingDeclaration(), b.getContainingDeclaration())) {
            return false;
        }
        if (DescriptorUtils.isLocal(a) || DescriptorUtils.isLocal(b)) {
            return false;
        }
        if (!this.ownersEquivalent(a, b, (Function2<? super DeclarationDescriptor, ? super DeclarationDescriptor, Boolean>)DescriptorEquivalenceForOverrides$areCallableDescriptorsEquivalent.DescriptorEquivalenceForOverrides$areCallableDescriptorsEquivalent$1.INSTANCE)) {
            return false;
        }
        final OverridingUtil withEqualityAxioms = OverridingUtil.createWithEqualityAxioms((KotlinTypeChecker.TypeConstructorEquality)new DescriptorEquivalenceForOverrides$areCallableDescriptorsEquivalent$overridingUtil.DescriptorEquivalenceForOverrides$areCallableDescriptorsEquivalent$overridingUtil$1(a, b));
        Intrinsics.checkExpressionValueIsNotNull(withEqualityAxioms, "OverridingUtil.createWit\u2026= a && y == b})\n        }");
        final OverridingUtil overridingUtil = withEqualityAxioms;
        final OverridingUtil.OverrideCompatibilityInfo overridableBy = overridingUtil.isOverridableBy(a, b, null, !ignoreReturnType);
        Intrinsics.checkExpressionValueIsNotNull(overridableBy, "overridingUtil.isOverrid\u2026 null, !ignoreReturnType)");
        if (overridableBy.getResult() == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
            final OverridingUtil.OverrideCompatibilityInfo overridableBy2 = overridingUtil.isOverridableBy(b, a, null, !ignoreReturnType);
            Intrinsics.checkExpressionValueIsNotNull(overridableBy2, "overridingUtil.isOverrid\u2026 null, !ignoreReturnType)");
            if (overridableBy2.getResult() == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
                return true;
            }
        }
        return false;
    }
    
    public static /* synthetic */ boolean areCallableDescriptorsEquivalent$default(final DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, final CallableDescriptor a, final CallableDescriptor b, boolean ignoreReturnType, final int n, final Object o) {
        if ((n & 0x4) != 0x0) {
            ignoreReturnType = false;
        }
        return descriptorEquivalenceForOverrides.areCallableDescriptorsEquivalent(a, b, ignoreReturnType);
    }
    
    private final boolean ownersEquivalent(final DeclarationDescriptor a, final DeclarationDescriptor b, final Function2<? super DeclarationDescriptor, ? super DeclarationDescriptor, Boolean> equivalentCallables) {
        final DeclarationDescriptor aOwner = a.getContainingDeclaration();
        final DeclarationDescriptor bOwner = b.getContainingDeclaration();
        return (aOwner instanceof CallableMemberDescriptor || bOwner instanceof CallableMemberDescriptor) ? equivalentCallables.invoke(aOwner, bOwner) : this.areEquivalent(aOwner, bOwner);
    }
    
    private DescriptorEquivalenceForOverrides() {
    }
    
    static {
        INSTANCE = new DescriptorEquivalenceForOverrides();
    }
}
