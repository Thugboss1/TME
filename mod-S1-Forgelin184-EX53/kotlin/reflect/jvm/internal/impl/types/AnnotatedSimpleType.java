// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

final class AnnotatedSimpleType extends DelegatingSimpleTypeImpl
{
    @NotNull
    private final Annotations annotations;
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        return this.annotations;
    }
    
    public AnnotatedSimpleType(@NotNull final SimpleType delegate, @NotNull final Annotations annotations) {
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        super(delegate);
        this.annotations = annotations;
    }
}
