// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;

public interface TypeParameterResolver
{
    @Nullable
    TypeParameterDescriptor resolveTypeParameter(@NotNull final JavaTypeParameter p0);
    
    public static final class EMPTY implements TypeParameterResolver
    {
        public static final EMPTY INSTANCE;
        
        @Nullable
        @Override
        public TypeParameterDescriptor resolveTypeParameter(@NotNull final JavaTypeParameter javaTypeParameter) {
            Intrinsics.checkParameterIsNotNull(javaTypeParameter, "javaTypeParameter");
            return null;
        }
        
        private EMPTY() {
        }
        
        static {
            INSTANCE = new EMPTY();
        }
    }
}
