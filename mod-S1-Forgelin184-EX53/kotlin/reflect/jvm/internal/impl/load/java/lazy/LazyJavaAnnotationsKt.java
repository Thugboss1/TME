// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import org.jetbrains.annotations.NotNull;

public final class LazyJavaAnnotationsKt
{
    @NotNull
    public static final Annotations resolveAnnotations(@NotNull final LazyJavaResolverContext $this$resolveAnnotations, @NotNull final JavaAnnotationOwner annotationsOwner) {
        Intrinsics.checkParameterIsNotNull($this$resolveAnnotations, "$this$resolveAnnotations");
        Intrinsics.checkParameterIsNotNull(annotationsOwner, "annotationsOwner");
        return new LazyJavaAnnotations($this$resolveAnnotations, annotationsOwner);
    }
}
