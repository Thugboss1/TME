// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public interface PlatformDependentDeclarationFilter
{
    boolean isFunctionAvailable(@NotNull final ClassDescriptor p0, @NotNull final SimpleFunctionDescriptor p1);
    
    public static final class All implements PlatformDependentDeclarationFilter
    {
        public static final All INSTANCE;
        
        @Override
        public boolean isFunctionAvailable(@NotNull final ClassDescriptor classDescriptor, @NotNull final SimpleFunctionDescriptor functionDescriptor) {
            Intrinsics.checkParameterIsNotNull(classDescriptor, "classDescriptor");
            Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
            return true;
        }
        
        private All() {
        }
        
        static {
            INSTANCE = new All();
        }
    }
    
    public static final class NoPlatformDependent implements PlatformDependentDeclarationFilter
    {
        public static final NoPlatformDependent INSTANCE;
        
        @Override
        public boolean isFunctionAvailable(@NotNull final ClassDescriptor classDescriptor, @NotNull final SimpleFunctionDescriptor functionDescriptor) {
            Intrinsics.checkParameterIsNotNull(classDescriptor, "classDescriptor");
            Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
            return !functionDescriptor.getAnnotations().hasAnnotation(PlatformDependentDeclarationFilterKt.getPLATFORM_DEPENDENT_ANNOTATION_FQ_NAME());
        }
        
        private NoPlatformDependent() {
        }
        
        static {
            INSTANCE = new NoPlatformDependent();
        }
    }
}
