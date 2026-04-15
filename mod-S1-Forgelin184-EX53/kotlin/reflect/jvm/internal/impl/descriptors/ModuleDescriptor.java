// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;

public interface ModuleDescriptor extends DeclarationDescriptor
{
    @NotNull
    KotlinBuiltIns getBuiltIns();
    
    boolean shouldSeeInternalsOf(@NotNull final ModuleDescriptor p0);
    
    @NotNull
    PackageViewDescriptor getPackage(@NotNull final FqName p0);
    
    @NotNull
    Collection<FqName> getSubPackagesOf(@NotNull final FqName p0, @NotNull final Function1<? super Name, Boolean> p1);
    
    public static final class DefaultImpls
    {
        @Nullable
        public static DeclarationDescriptor getContainingDeclaration(final ModuleDescriptor $this) {
            return null;
        }
        
        public static <R, D> R accept(final ModuleDescriptor $this, @NotNull final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
            Intrinsics.checkParameterIsNotNull(visitor, "visitor");
            return visitor.visitModuleDeclaration($this, data);
        }
    }
}
