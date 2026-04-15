// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import java.util.Iterator;
import kotlin.jvm.internal.Reflection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.TypeCastException;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KClassifier;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import kotlin.SinceKotlin;
import kotlin.reflect.KType;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001c\u0010\u0000\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\"\u0010\u0000\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0003\u0010\b¨\u0006\t" }, d2 = { "jvmErasure", "Lkotlin/reflect/KClass;", "Lkotlin/reflect/KClassifier;", "getJvmErasure", "(Lkotlin/reflect/KClassifier;)Lkotlin/reflect/KClass;", "Lkotlin/reflect/KType;", "jvmErasure$annotations", "(Lkotlin/reflect/KType;)V", "(Lkotlin/reflect/KType;)Lkotlin/reflect/KClass;", "kotlin-reflection" })
@JvmName(name = "KTypesJvm")
public final class KTypesJvm
{
    @NotNull
    public static final KClass<?> getJvmErasure(@NotNull final KType $this$jvmErasure) {
        Intrinsics.checkParameterIsNotNull($this$jvmErasure, "$this$jvmErasure");
        final KClassifier classifier = $this$jvmErasure.getClassifier();
        if (classifier != null) {
            final KClass<?> jvmErasure = getJvmErasure(classifier);
            if (jvmErasure != null) {
                return jvmErasure;
            }
        }
        throw new KotlinReflectionInternalError("Cannot calculate JVM erasure for type: " + $this$jvmErasure);
    }
    
    @NotNull
    public static final KClass<?> getJvmErasure(@NotNull final KClassifier $this$jvmErasure) {
        Intrinsics.checkParameterIsNotNull($this$jvmErasure, "$this$jvmErasure");
        KClass<?> kClass;
        if ($this$jvmErasure instanceof KClass) {
            kClass = (KClass)$this$jvmErasure;
        }
        else {
            if ($this$jvmErasure instanceof KTypeParameter) {
                final List bounds = ((KTypeParameter)$this$jvmErasure).getUpperBounds();
                final Iterable $this$firstOrNull$iv = bounds;
                final int $i$f$firstOrNull = 0;
                while (true) {
                    for (final Object element$iv : $this$firstOrNull$iv) {
                        final KType it = (KType)element$iv;
                        final int n = 0;
                        final KType kType = it;
                        if (kType == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
                        }
                        ClassifierDescriptor declarationDescriptor;
                        if (!((declarationDescriptor = ((KTypeImpl)kType).getType().getConstructor().getDeclarationDescriptor()) instanceof ClassDescriptor)) {
                            declarationDescriptor = null;
                        }
                        final ClassDescriptor classDescriptor = (ClassDescriptor)declarationDescriptor;
                        if (classDescriptor == null || classDescriptor.getKind() == ClassKind.INTERFACE || classDescriptor.getKind() == ClassKind.ANNOTATION_CLASS) {
                            continue;
                        }
                        final Object o = element$iv;
                        KType kType2;
                        if ((kType2 = (KType)o) == null) {
                            kType2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends KType>)bounds);
                        }
                        final KType $this$jvmErasure2;
                        final KType representativeBound = $this$jvmErasure2 = kType2;
                        if ($this$jvmErasure2 != null && (kClass = getJvmErasure($this$jvmErasure2)) != null) {
                            return kClass;
                        }
                        kClass = Reflection.getOrCreateKotlinClass(Object.class);
                        return kClass;
                    }
                    final Object o = null;
                    continue;
                }
            }
            throw new KotlinReflectionInternalError("Cannot calculate JVM erasure for type: " + $this$jvmErasure);
        }
        return kClass;
    }
}
