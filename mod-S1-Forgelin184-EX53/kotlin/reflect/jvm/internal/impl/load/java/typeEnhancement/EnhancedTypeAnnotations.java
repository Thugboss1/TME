// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

final class EnhancedTypeAnnotations implements Annotations
{
    private final FqName fqNameToMatch;
    
    @Override
    public boolean isEmpty() {
        return false;
    }
    
    @Nullable
    @Override
    public EnhancedTypeAnnotationDescriptor findAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        return Intrinsics.areEqual(fqName, this.fqNameToMatch) ? EnhancedTypeAnnotationDescriptor.INSTANCE : null;
    }
    
    @NotNull
    @Override
    public Iterator<AnnotationDescriptor> iterator() {
        return CollectionsKt__CollectionsKt.emptyList().iterator();
    }
    
    public EnhancedTypeAnnotations(@NotNull final FqName fqNameToMatch) {
        Intrinsics.checkParameterIsNotNull(fqNameToMatch, "fqNameToMatch");
        this.fqNameToMatch = fqNameToMatch;
    }
    
    @Override
    public boolean hasAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        return DefaultImpls.hasAnnotation(this, fqName);
    }
}
