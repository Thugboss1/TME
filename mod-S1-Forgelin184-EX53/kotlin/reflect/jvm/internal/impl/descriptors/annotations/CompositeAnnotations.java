// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Iterator;
import java.util.Collection;
import java.util.List;

public final class CompositeAnnotations implements Annotations
{
    private final List<Annotations> delegates;
    
    @Override
    public boolean isEmpty() {
        final Iterable $this$all$iv = this.delegates;
        final int $i$f$all = 0;
        boolean b;
        if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
            b = true;
        }
        else {
            for (final Object element$iv : $this$all$iv) {
                final Annotations it = (Annotations)element$iv;
                final int n = 0;
                if (!it.isEmpty()) {
                    b = false;
                    return b;
                }
            }
            b = true;
        }
        return b;
    }
    
    @Override
    public boolean hasAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        final Sequence $this$any$iv = CollectionsKt___CollectionsKt.asSequence((Iterable<?>)this.delegates);
        final int $i$f$any = 0;
        for (final Object element$iv : $this$any$iv) {
            final Annotations it = (Annotations)element$iv;
            final int n = 0;
            if (it.hasAnnotation(fqName)) {
                return true;
            }
        }
        return false;
    }
    
    @Nullable
    @Override
    public AnnotationDescriptor findAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        return SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence((Iterable<?>)this.delegates), (Function1<? super Object, ? extends AnnotationDescriptor>)new CompositeAnnotations$findAnnotation.CompositeAnnotations$findAnnotation$1(fqName)));
    }
    
    @NotNull
    @Override
    public Iterator<AnnotationDescriptor> iterator() {
        return SequencesKt___SequencesKt.flatMap(CollectionsKt___CollectionsKt.asSequence((Iterable<?>)this.delegates), (Function1<? super Object, ? extends Sequence<? extends AnnotationDescriptor>>)CompositeAnnotations$iterator.CompositeAnnotations$iterator$1.INSTANCE).iterator();
    }
    
    public CompositeAnnotations(@NotNull final List<? extends Annotations> delegates) {
        Intrinsics.checkParameterIsNotNull(delegates, "delegates");
        this.delegates = (List<Annotations>)delegates;
    }
    
    public CompositeAnnotations(@NotNull final Annotations... delegates) {
        Intrinsics.checkParameterIsNotNull(delegates, "delegates");
        this(ArraysKt___ArraysKt.toList(delegates));
    }
}
