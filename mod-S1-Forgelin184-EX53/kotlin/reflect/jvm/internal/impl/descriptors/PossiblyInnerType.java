// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class PossiblyInnerType
{
    @NotNull
    private final ClassifierDescriptorWithTypeParameters classifierDescriptor;
    @NotNull
    private final List<TypeProjection> arguments;
    @Nullable
    private final PossiblyInnerType outerType;
    
    @NotNull
    public final ClassifierDescriptorWithTypeParameters getClassifierDescriptor() {
        return this.classifierDescriptor;
    }
    
    @NotNull
    public final List<TypeProjection> getArguments() {
        return this.arguments;
    }
    
    @Nullable
    public final PossiblyInnerType getOuterType() {
        return this.outerType;
    }
    
    public PossiblyInnerType(@NotNull final ClassifierDescriptorWithTypeParameters classifierDescriptor, @NotNull final List<? extends TypeProjection> arguments, @Nullable final PossiblyInnerType outerType) {
        Intrinsics.checkParameterIsNotNull(classifierDescriptor, "classifierDescriptor");
        Intrinsics.checkParameterIsNotNull(arguments, "arguments");
        this.classifierDescriptor = classifierDescriptor;
        this.arguments = (List<TypeProjection>)arguments;
        this.outerType = outerType;
    }
}
