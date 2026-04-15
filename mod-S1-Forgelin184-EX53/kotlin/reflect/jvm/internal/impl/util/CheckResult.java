// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public abstract class CheckResult
{
    private final boolean isSuccess;
    
    public final boolean isSuccess() {
        return this.isSuccess;
    }
    
    private CheckResult(final boolean isSuccess) {
        this.isSuccess = isSuccess;
    }
    
    public static final class IllegalSignature extends CheckResult
    {
        @NotNull
        private final String error;
        
        public IllegalSignature(@NotNull final String error) {
            Intrinsics.checkParameterIsNotNull(error, "error");
            super(false, null);
            this.error = error;
        }
    }
    
    public static final class IllegalFunctionName extends CheckResult
    {
        public static final IllegalFunctionName INSTANCE;
        
        private IllegalFunctionName() {
            super(false, null);
        }
        
        static {
            INSTANCE = new IllegalFunctionName();
        }
    }
    
    public static final class SuccessCheck extends CheckResult
    {
        public static final SuccessCheck INSTANCE;
        
        private SuccessCheck() {
            super(true, null);
        }
        
        static {
            INSTANCE = new SuccessCheck();
        }
    }
}
