// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public abstract class UnwrappedType extends KotlinType
{
    @NotNull
    public abstract UnwrappedType replaceAnnotations(@NotNull final Annotations p0);
    
    @NotNull
    public abstract UnwrappedType makeNullableAsSpecified(final boolean p0);
    
    @NotNull
    @Override
    public final UnwrappedType unwrap() {
        return this;
    }
    
    private UnwrappedType() {
        super(null);
    }
}
