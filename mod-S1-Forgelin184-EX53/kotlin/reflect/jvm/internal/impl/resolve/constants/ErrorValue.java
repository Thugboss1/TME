// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.Unit;

public abstract class ErrorValue extends ConstantValue<Unit>
{
    public static final Companion Companion;
    
    @NotNull
    @Override
    @Deprecated
    public Unit getValue() {
        throw new UnsupportedOperationException();
    }
    
    public ErrorValue() {
        super(Unit.INSTANCE);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class ErrorValueWithMessage extends ErrorValue
    {
        @NotNull
        private final String message;
        
        @NotNull
        @Override
        public SimpleType getType(@NotNull final ModuleDescriptor module) {
            Intrinsics.checkParameterIsNotNull(module, "module");
            final SimpleType errorType = ErrorUtils.createErrorType(this.message);
            Intrinsics.checkExpressionValueIsNotNull(errorType, "ErrorUtils.createErrorType(message)");
            return errorType;
        }
        
        @NotNull
        @Override
        public String toString() {
            return this.message;
        }
        
        public ErrorValueWithMessage(@NotNull final String message) {
            Intrinsics.checkParameterIsNotNull(message, "message");
            this.message = message;
        }
    }
    
    public static final class Companion
    {
        @NotNull
        public final ErrorValue create(@NotNull final String message) {
            Intrinsics.checkParameterIsNotNull(message, "message");
            return new ErrorValueWithMessage(message);
        }
        
        private Companion() {
        }
    }
}
