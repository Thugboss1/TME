// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.JvmStatic;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class DisjointKeysUnionTypeSubstitution extends TypeSubstitution
{
    private final TypeSubstitution first;
    private final TypeSubstitution second;
    public static final Companion Companion;
    
    @Nullable
    @Override
    public TypeProjection get(@NotNull final KotlinType key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        TypeProjection typeProjection;
        if ((typeProjection = this.first.get(key)) == null) {
            typeProjection = this.second.get(key);
        }
        return typeProjection;
    }
    
    @NotNull
    @Override
    public KotlinType prepareTopLevelType(@NotNull final KotlinType topLevelType, @NotNull final Variance position) {
        Intrinsics.checkParameterIsNotNull(topLevelType, "topLevelType");
        Intrinsics.checkParameterIsNotNull(position, "position");
        return this.second.prepareTopLevelType(this.first.prepareTopLevelType(topLevelType, position), position);
    }
    
    @Override
    public boolean isEmpty() {
        return false;
    }
    
    @Override
    public boolean approximateCapturedTypes() {
        return this.first.approximateCapturedTypes() || this.second.approximateCapturedTypes();
    }
    
    @Override
    public boolean approximateContravariantCapturedTypes() {
        return this.first.approximateContravariantCapturedTypes() || this.second.approximateContravariantCapturedTypes();
    }
    
    @NotNull
    @Override
    public Annotations filterAnnotations(@NotNull final Annotations annotations) {
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        return this.second.filterAnnotations(this.first.filterAnnotations(annotations));
    }
    
    private DisjointKeysUnionTypeSubstitution(final TypeSubstitution first, final TypeSubstitution second) {
        this.first = first;
        this.second = second;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @JvmStatic
    @NotNull
    public static final TypeSubstitution create(@NotNull final TypeSubstitution first, @NotNull final TypeSubstitution second) {
        return DisjointKeysUnionTypeSubstitution.Companion.create(first, second);
    }
    
    public static final class Companion
    {
        @JvmStatic
        @NotNull
        public final TypeSubstitution create(@NotNull final TypeSubstitution first, @NotNull final TypeSubstitution second) {
            Intrinsics.checkParameterIsNotNull(first, "first");
            Intrinsics.checkParameterIsNotNull(second, "second");
            if (first.isEmpty()) {
                return second;
            }
            if (second.isEmpty()) {
                return first;
            }
            return new DisjointKeysUnionTypeSubstitution(first, second, null);
        }
        
        private Companion() {
        }
    }
}
