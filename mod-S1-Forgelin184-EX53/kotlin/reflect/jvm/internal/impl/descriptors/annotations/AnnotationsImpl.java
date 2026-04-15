// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import java.util.List;

public final class AnnotationsImpl implements Annotations
{
    private final List<AnnotationDescriptor> annotations;
    
    @Override
    public boolean isEmpty() {
        return this.annotations.isEmpty();
    }
    
    @NotNull
    @Override
    public Iterator<AnnotationDescriptor> iterator() {
        return this.annotations.iterator();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.annotations.toString();
    }
    
    public AnnotationsImpl(@NotNull final List<? extends AnnotationDescriptor> annotations) {
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        this.annotations = (List<AnnotationDescriptor>)annotations;
    }
    
    @Nullable
    @Override
    public AnnotationDescriptor findAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        return DefaultImpls.findAnnotation(this, fqName);
    }
    
    @Override
    public boolean hasAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        return DefaultImpls.hasAnnotation(this, fqName);
    }
}
