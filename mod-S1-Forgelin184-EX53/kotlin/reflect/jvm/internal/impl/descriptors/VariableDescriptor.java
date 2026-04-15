// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;

public interface VariableDescriptor extends ValueDescriptor
{
    boolean isVar();
    
    @Nullable
    ConstantValue<?> getCompileTimeInitializer();
    
    boolean isConst();
    
    boolean isLateInit();
}
