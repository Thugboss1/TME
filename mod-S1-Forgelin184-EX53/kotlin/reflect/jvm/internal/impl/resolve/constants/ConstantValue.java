// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

public abstract class ConstantValue<T>
{
    private final T value;
    
    @NotNull
    public abstract KotlinType getType(@NotNull final ModuleDescriptor p0);
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this != other) {
            final T value = this.getValue();
            Object o = other;
            if (!(other instanceof ConstantValue)) {
                o = null;
            }
            final ConstantValue<Object> constantValue = (ConstantValue<Object>)o;
            if (!Intrinsics.areEqual(value, (constantValue != null) ? constantValue.getValue() : null)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        final T value = this.getValue();
        return (value != null) ? value.hashCode() : 0;
    }
    
    @NotNull
    @Override
    public String toString() {
        return String.valueOf(this.getValue());
    }
    
    public T getValue() {
        return this.value;
    }
    
    public ConstantValue(final T value) {
        this.value = value;
    }
}
