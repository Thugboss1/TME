// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JavaDescriptorResolver;

public final class SingleModuleClassResolver implements ModuleClassResolver
{
    @NotNull
    public JavaDescriptorResolver resolver;
    
    @Nullable
    @Override
    public ClassDescriptor resolveClass(@NotNull final JavaClass javaClass) {
        Intrinsics.checkParameterIsNotNull(javaClass, "javaClass");
        final JavaDescriptorResolver resolver = this.resolver;
        if (resolver == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resolver");
        }
        return resolver.resolveClass(javaClass);
    }
    
    public final void setResolver(@NotNull final JavaDescriptorResolver <set-?>) {
        Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
        this.resolver = <set-?>;
    }
}
