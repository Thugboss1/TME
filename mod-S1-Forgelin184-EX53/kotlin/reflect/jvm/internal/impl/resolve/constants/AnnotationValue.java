// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;

public final class AnnotationValue extends ConstantValue<AnnotationDescriptor>
{
    @NotNull
    @Override
    public KotlinType getType(@NotNull final ModuleDescriptor module) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        return this.getValue().getType();
    }
    
    public AnnotationValue(@NotNull final AnnotationDescriptor value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        super(value);
    }
}
