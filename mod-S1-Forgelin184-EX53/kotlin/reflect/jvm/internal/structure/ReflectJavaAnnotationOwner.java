// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.structure;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import java.lang.annotation.Annotation;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.AnnotatedElement;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011" }, d2 = { "Lkotlin/reflect/jvm/internal/structure/ReflectJavaAnnotationOwner;", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationOwner;", "annotations", "", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaAnnotation;", "getAnnotations", "()Ljava/util/List;", "element", "Ljava/lang/reflect/AnnotatedElement;", "getElement", "()Ljava/lang/reflect/AnnotatedElement;", "isDeprecatedInJavaDoc", "", "()Z", "findAnnotation", "fqName", "Lkotlin/reflect/jvm/internal/impl/name/FqName;", "descriptors.runtime" })
public interface ReflectJavaAnnotationOwner extends JavaAnnotationOwner
{
    @Nullable
    AnnotatedElement getElement();
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 3)
    public static final class DefaultImpls
    {
        @NotNull
        public static List<ReflectJavaAnnotation> getAnnotations(final ReflectJavaAnnotationOwner $this) {
            final AnnotatedElement element = $this.getElement();
            if (element != null) {
                final Annotation[] declaredAnnotations = element.getDeclaredAnnotations();
                final Object o;
                if (declaredAnnotations != null && (o = ReflectJavaAnnotationOwnerKt.getAnnotations(declaredAnnotations)) != null) {
                    return (List<ReflectJavaAnnotation>)o;
                }
            }
            Object o = CollectionsKt__CollectionsKt.emptyList();
            return (List<ReflectJavaAnnotation>)o;
        }
        
        @Nullable
        public static ReflectJavaAnnotation findAnnotation(final ReflectJavaAnnotationOwner $this, @NotNull final FqName fqName) {
            Intrinsics.checkParameterIsNotNull(fqName, "fqName");
            final AnnotatedElement element = $this.getElement();
            if (element != null) {
                final Annotation[] declaredAnnotations = element.getDeclaredAnnotations();
                if (declaredAnnotations != null) {
                    return ReflectJavaAnnotationOwnerKt.findAnnotation(declaredAnnotations, fqName);
                }
            }
            return null;
        }
        
        public static boolean isDeprecatedInJavaDoc(final ReflectJavaAnnotationOwner $this) {
            return false;
        }
    }
}
