// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.functions.Function1;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface PackageFragmentProvider
{
    @NotNull
    List<PackageFragmentDescriptor> getPackageFragments(@NotNull final FqName p0);
    
    @NotNull
    Collection<FqName> getSubPackagesOf(@NotNull final FqName p0, @NotNull final Function1<? super Name, Boolean> p1);
}
