// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.List;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.jvm.internal.markers.KMappedMarker;

public interface Annotations extends Iterable<AnnotationDescriptor>, KMappedMarker
{
    public static final Companion Companion = Annotations.Companion.$$INSTANCE;
    
    boolean isEmpty();
    
    @Nullable
    AnnotationDescriptor findAnnotation(@NotNull final FqName p0);
    
    boolean hasAnnotation(@NotNull final FqName p0);
    
    public static final class DefaultImpls
    {
        @Nullable
        public static AnnotationDescriptor findAnnotation(final Annotations $this, @NotNull final FqName fqName) {
            Intrinsics.checkParameterIsNotNull(fqName, "fqName");
            final Iterable $this$firstOrNull$iv = $this;
            final int $i$f$firstOrNull = 0;
            for (final Object element$iv : $this$firstOrNull$iv) {
                final AnnotationDescriptor it = (AnnotationDescriptor)element$iv;
                final int n = 0;
                if (Intrinsics.areEqual(it.getFqName(), fqName)) {
                    final Object o = element$iv;
                    return (AnnotationDescriptor)o;
                }
            }
            final Object o = null;
            return (AnnotationDescriptor)o;
        }
        
        public static boolean hasAnnotation(final Annotations $this, @NotNull final FqName fqName) {
            Intrinsics.checkParameterIsNotNull(fqName, "fqName");
            return $this.findAnnotation(fqName) != null;
        }
    }
    
    public static final class Companion
    {
        @NotNull
        private static final Annotations EMPTY;
        static final /* synthetic */ Companion $$INSTANCE;
        
        @NotNull
        public final Annotations getEMPTY() {
            return Companion.EMPTY;
        }
        
        @NotNull
        public final Annotations create(@NotNull final List<? extends AnnotationDescriptor> annotations) {
            Intrinsics.checkParameterIsNotNull(annotations, "annotations");
            return annotations.isEmpty() ? Companion.EMPTY : new AnnotationsImpl(annotations);
        }
        
        private Companion() {
        }
        
        static {
            $$INSTANCE = new Companion();
            EMPTY = (Annotations)new Annotations$Companion$EMPTY.Annotations$Companion$EMPTY$1();
        }
    }
}
