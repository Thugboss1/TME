// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;

public interface JavaPropertyInitializerEvaluator
{
    @Nullable
    ConstantValue<?> getInitializerConstant(@NotNull final JavaField p0, @NotNull final PropertyDescriptor p1);
    
    public static final class DoNothing implements JavaPropertyInitializerEvaluator
    {
        public static final DoNothing INSTANCE;
        
        @Nullable
        @Override
        public ConstantValue<?> getInitializerConstant(@NotNull final JavaField field, @NotNull final PropertyDescriptor descriptor) {
            Intrinsics.checkParameterIsNotNull(field, "field");
            Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
            return null;
        }
        
        private DoNothing() {
        }
        
        static {
            INSTANCE = new DoNothing();
        }
    }
}
