// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

public final class EmptyPackageFragmentDescriptor extends PackageFragmentDescriptorImpl
{
    @NotNull
    @Override
    public MemberScope.Empty getMemberScope() {
        return MemberScope.Empty.INSTANCE;
    }
    
    public EmptyPackageFragmentDescriptor(@NotNull final ModuleDescriptor module, @NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        super(module, fqName);
    }
}
