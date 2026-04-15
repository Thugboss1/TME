// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.sequences.Sequence;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import java.util.Iterator;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationMapper;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public final class LazyJavaAnnotations implements Annotations
{
    private final MemoizedFunctionToNullable<JavaAnnotation, AnnotationDescriptor> annotationDescriptors;
    private final LazyJavaResolverContext c;
    private final JavaAnnotationOwner annotationOwner;
    
    @Nullable
    @Override
    public AnnotationDescriptor findAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        final JavaAnnotation annotation = this.annotationOwner.findAnnotation(fqName);
        AnnotationDescriptor mappedJavaAnnotation;
        if (annotation == null || (mappedJavaAnnotation = this.annotationDescriptors.invoke(annotation)) == null) {
            mappedJavaAnnotation = JavaAnnotationMapper.INSTANCE.findMappedJavaAnnotation(fqName, this.annotationOwner, this.c);
        }
        return mappedJavaAnnotation;
    }
    
    @NotNull
    @Override
    public Iterator<AnnotationDescriptor> iterator() {
        final Sequence<? extends T> map = SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence((Iterable<?>)this.annotationOwner.getAnnotations()), (Function1<? super Object, ? extends T>)this.annotationDescriptors);
        final JavaAnnotationMapper instance = JavaAnnotationMapper.INSTANCE;
        final FqName deprecated = KotlinBuiltIns.FQ_NAMES.deprecated;
        Intrinsics.checkExpressionValueIsNotNull(deprecated, "KotlinBuiltIns.FQ_NAMES.deprecated");
        return SequencesKt___SequencesKt.filterNotNull((Sequence<?>)SequencesKt___SequencesKt.plus(map, (T)instance.findMappedJavaAnnotation(deprecated, this.annotationOwner, this.c))).iterator();
    }
    
    @Override
    public boolean isEmpty() {
        return this.annotationOwner.getAnnotations().isEmpty() && !this.annotationOwner.isDeprecatedInJavaDoc();
    }
    
    public LazyJavaAnnotations(@NotNull final LazyJavaResolverContext c, @NotNull final JavaAnnotationOwner annotationOwner) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        Intrinsics.checkParameterIsNotNull(annotationOwner, "annotationOwner");
        this.c = c;
        this.annotationOwner = annotationOwner;
        this.annotationDescriptors = this.c.getComponents().getStorageManager().createMemoizedFunctionWithNullableValues((Function1<? super JavaAnnotation, ? extends AnnotationDescriptor>)new LazyJavaAnnotations$annotationDescriptors.LazyJavaAnnotations$annotationDescriptors$1(this));
    }
    
    @Override
    public boolean hasAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        return DefaultImpls.hasAnnotation(this, fqName);
    }
}
