// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import org.jetbrains.annotations.NotNull;

public abstract class MemberKindCheck implements Check
{
    @NotNull
    private final String description;
    
    @NotNull
    @Override
    public String getDescription() {
        return this.description;
    }
    
    private MemberKindCheck(final String description) {
        this.description = description;
    }
    
    @Nullable
    @Override
    public String invoke(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
        return DefaultImpls.invoke(this, functionDescriptor);
    }
    
    public static final class MemberOrExtension extends MemberKindCheck
    {
        public static final MemberOrExtension INSTANCE;
        
        @Override
        public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
            Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
            return functionDescriptor.getDispatchReceiverParameter() != null || functionDescriptor.getExtensionReceiverParameter() != null;
        }
        
        private MemberOrExtension() {
            super("must be a member or an extension function", null);
        }
        
        static {
            INSTANCE = new MemberOrExtension();
        }
    }
    
    public static final class Member extends MemberKindCheck
    {
        public static final Member INSTANCE;
        
        @Override
        public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
            Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
            return functionDescriptor.getDispatchReceiverParameter() != null;
        }
        
        private Member() {
            super("must be a member function", null);
        }
        
        static {
            INSTANCE = new Member();
        }
    }
}
