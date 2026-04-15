// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface PackageViewDescriptor extends DeclarationDescriptor
{
    @NotNull
    FqName getFqName();
    
    @NotNull
    MemberScope getMemberScope();
    
    @NotNull
    ModuleDescriptor getModule();
    
    @NotNull
    List<PackageFragmentDescriptor> getFragments();
    
    boolean isEmpty();
    
    public static final class DefaultImpls
    {
        public static boolean isEmpty(final PackageViewDescriptor $this) {
            return $this.getFragments().isEmpty();
        }
    }
}
