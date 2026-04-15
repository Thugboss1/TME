// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function1;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

public abstract class SimpleType extends UnwrappedType implements SimpleTypeMarker, TypeArgumentListMarker
{
    @NotNull
    @Override
    public abstract SimpleType replaceAnnotations(@NotNull final Annotations p0);
    
    @NotNull
    @Override
    public abstract SimpleType makeNullableAsSpecified(final boolean p0);
    
    @NotNull
    @Override
    public String toString() {
        final StringBuilder $this$buildString;
        final StringBuilder sb = $this$buildString = new StringBuilder();
        final int n = 0;
        for (final AnnotationDescriptor annotation : this.getAnnotations()) {
            StringsKt__StringBuilderKt.append($this$buildString, "[", DescriptorRenderer.renderAnnotation$default(DescriptorRenderer.DEBUG_TEXT, annotation, null, 2, null), "] ");
        }
        $this$buildString.append(this.getConstructor());
        if (!this.getArguments().isEmpty()) {
            CollectionsKt___CollectionsKt.joinTo$default(this.getArguments(), $this$buildString, ", ", "<", ">", 0, null, null, 112, null);
        }
        if (this.isMarkedNullable()) {
            $this$buildString.append("?");
        }
        final String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
    
    public SimpleType() {
        super(null);
    }
}
