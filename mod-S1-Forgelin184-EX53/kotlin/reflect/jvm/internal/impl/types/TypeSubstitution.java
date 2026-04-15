// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;

public abstract class TypeSubstitution
{
    @JvmField
    @NotNull
    public static final TypeSubstitution EMPTY;
    public static final Companion Companion;
    
    @Nullable
    public abstract TypeProjection get(@NotNull final KotlinType p0);
    
    @NotNull
    public KotlinType prepareTopLevelType(@NotNull final KotlinType topLevelType, @NotNull final Variance position) {
        Intrinsics.checkParameterIsNotNull(topLevelType, "topLevelType");
        Intrinsics.checkParameterIsNotNull(position, "position");
        return topLevelType;
    }
    
    public boolean isEmpty() {
        return false;
    }
    
    public boolean approximateCapturedTypes() {
        return false;
    }
    
    public boolean approximateContravariantCapturedTypes() {
        return false;
    }
    
    @NotNull
    public Annotations filterAnnotations(@NotNull final Annotations annotations) {
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        return annotations;
    }
    
    @NotNull
    public final TypeSubstitutor buildSubstitutor() {
        final TypeSubstitutor create = TypeSubstitutor.create(this);
        Intrinsics.checkExpressionValueIsNotNull(create, "TypeSubstitutor.create(this)");
        return create;
    }
    
    static {
        Companion = new Companion(null);
        EMPTY = (TypeSubstitution)new TypeSubstitution$Companion$EMPTY.TypeSubstitution$Companion$EMPTY$1();
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
