// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

public interface FlexibleTypeDeserializer
{
    @NotNull
    KotlinType create(@NotNull final ProtoBuf.Type p0, @NotNull final String p1, @NotNull final SimpleType p2, @NotNull final SimpleType p3);
    
    public static final class ThrowException implements FlexibleTypeDeserializer
    {
        public static final ThrowException INSTANCE;
        
        @NotNull
        @Override
        public KotlinType create(@NotNull final ProtoBuf.Type proto, @NotNull final String flexibleId, @NotNull final SimpleType lowerBound, @NotNull final SimpleType upperBound) {
            Intrinsics.checkParameterIsNotNull(proto, "proto");
            Intrinsics.checkParameterIsNotNull(flexibleId, "flexibleId");
            Intrinsics.checkParameterIsNotNull(lowerBound, "lowerBound");
            Intrinsics.checkParameterIsNotNull(upperBound, "upperBound");
            throw new IllegalArgumentException("This method should not be used.");
        }
        
        private ThrowException() {
        }
        
        static {
            INSTANCE = new ThrowException();
        }
    }
}
