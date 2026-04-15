// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public class DelegatedTypeSubstitution extends TypeSubstitution
{
    @NotNull
    private final TypeSubstitution substitution;
    
    @Nullable
    @Override
    public TypeProjection get(@NotNull final KotlinType key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return this.substitution.get(key);
    }
    
    @NotNull
    @Override
    public KotlinType prepareTopLevelType(@NotNull final KotlinType topLevelType, @NotNull final Variance position) {
        Intrinsics.checkParameterIsNotNull(topLevelType, "topLevelType");
        Intrinsics.checkParameterIsNotNull(position, "position");
        return this.substitution.prepareTopLevelType(topLevelType, position);
    }
    
    @Override
    public boolean isEmpty() {
        return this.substitution.isEmpty();
    }
    
    @Override
    public boolean approximateCapturedTypes() {
        return this.substitution.approximateCapturedTypes();
    }
    
    @Override
    public boolean approximateContravariantCapturedTypes() {
        return this.substitution.approximateContravariantCapturedTypes();
    }
    
    @NotNull
    @Override
    public Annotations filterAnnotations(@NotNull final Annotations annotations) {
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        return this.substitution.filterAnnotations(annotations);
    }
    
    public DelegatedTypeSubstitution(@NotNull final TypeSubstitution substitution) {
        Intrinsics.checkParameterIsNotNull(substitution, "substitution");
        this.substitution = substitution;
    }
}
