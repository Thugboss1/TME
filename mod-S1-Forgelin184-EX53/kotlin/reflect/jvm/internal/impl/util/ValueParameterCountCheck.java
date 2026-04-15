// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import org.jetbrains.annotations.NotNull;

public abstract class ValueParameterCountCheck implements Check
{
    @NotNull
    private final String description;
    
    @NotNull
    @Override
    public String getDescription() {
        return this.description;
    }
    
    private ValueParameterCountCheck(final String description) {
        this.description = description;
    }
    
    @Nullable
    @Override
    public String invoke(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
        return DefaultImpls.invoke(this, functionDescriptor);
    }
    
    public static final class NoValueParameters extends ValueParameterCountCheck
    {
        public static final NoValueParameters INSTANCE;
        
        @Override
        public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
            Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
            return functionDescriptor.getValueParameters().isEmpty();
        }
        
        private NoValueParameters() {
            super("must have no value parameters", null);
        }
        
        static {
            INSTANCE = new NoValueParameters();
        }
    }
    
    public static final class SingleValueParameter extends ValueParameterCountCheck
    {
        public static final SingleValueParameter INSTANCE;
        
        @Override
        public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
            Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
            return functionDescriptor.getValueParameters().size() == 1;
        }
        
        private SingleValueParameter() {
            super("must have a single value parameter", null);
        }
        
        static {
            INSTANCE = new SingleValueParameter();
        }
    }
    
    public static final class AtLeast extends ValueParameterCountCheck
    {
        private final int n;
        
        @Override
        public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
            Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
            return functionDescriptor.getValueParameters().size() >= this.n;
        }
        
        public AtLeast(final int n) {
            super("must have at least " + n + " value parameter" + ((n > 1) ? "s" : ""), null);
            this.n = n;
        }
    }
    
    public static final class Equals extends ValueParameterCountCheck
    {
        private final int n;
        
        @Override
        public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
            Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
            return functionDescriptor.getValueParameters().size() == this.n;
        }
        
        public Equals(final int n) {
            super("must have exactly " + n + " value parameters", null);
            this.n = n;
        }
    }
}
