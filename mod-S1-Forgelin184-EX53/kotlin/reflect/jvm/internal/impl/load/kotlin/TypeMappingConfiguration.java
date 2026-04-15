// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Collection;

public interface TypeMappingConfiguration<T>
{
    @NotNull
    KotlinType commonSupertype(@NotNull final Collection<KotlinType> p0);
    
    @Nullable
    T getPredefinedTypeForClass(@NotNull final ClassDescriptor p0);
    
    @Nullable
    String getPredefinedInternalNameForClass(@NotNull final ClassDescriptor p0);
    
    void processErrorType(@NotNull final KotlinType p0, @NotNull final ClassDescriptor p1);
    
    @Nullable
    KotlinType preprocessType(@NotNull final KotlinType p0);
    
    boolean releaseCoroutines();
    
    public static final class DefaultImpls
    {
        @Nullable
        public static <T> KotlinType preprocessType(final TypeMappingConfiguration<? extends T> $this, @NotNull final KotlinType kotlinType) {
            Intrinsics.checkParameterIsNotNull(kotlinType, "kotlinType");
            return null;
        }
        
        public static <T> boolean releaseCoroutines(final TypeMappingConfiguration<? extends T> $this) {
            return true;
        }
    }
}
