// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

public interface PackageFragmentDescriptor extends ClassOrPackageFragmentDescriptor
{
    @NotNull
    ModuleDescriptor getContainingDeclaration();
    
    @NotNull
    FqName getFqName();
    
    @NotNull
    MemberScope getMemberScope();
}
