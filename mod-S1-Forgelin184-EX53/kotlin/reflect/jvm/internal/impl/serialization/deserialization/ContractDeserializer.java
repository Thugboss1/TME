// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

public interface ContractDeserializer
{
    public static final Companion Companion = ContractDeserializer.Companion.$$INSTANCE;
    
    @Nullable
    Pair<CallableDescriptor.UserDataKey<?>, Object> deserializeContractFromFunction(@NotNull final ProtoBuf.Function p0, @NotNull final FunctionDescriptor p1, @NotNull final TypeTable p2, @NotNull final TypeDeserializer p3);
    
    public static final class Companion
    {
        @NotNull
        private static final ContractDeserializer DEFAULT;
        static final /* synthetic */ Companion $$INSTANCE;
        
        @NotNull
        public final ContractDeserializer getDEFAULT() {
            return Companion.DEFAULT;
        }
        
        private Companion() {
        }
        
        static {
            $$INSTANCE = new Companion();
            DEFAULT = (ContractDeserializer)new ContractDeserializer$Companion$DEFAULT.ContractDeserializer$Companion$DEFAULT$1();
        }
    }
}
