// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.pcollections.HashPMap;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0005\u001a\u00020\u0006H\u0000\u001a&\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\t0\b\"\b\b\u0000\u0010\t*\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000bH\u0000\"*\u0010\u0000\u001a\u001e\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u00040\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "K_CLASS_CACHE", "Lkotlin/reflect/jvm/internal/pcollections/HashPMap;", "", "kotlin.jvm.PlatformType", "", "clearKClassCache", "", "getOrCreateKotlinClass", "Lkotlin/reflect/jvm/internal/KClassImpl;", "T", "jClass", "Ljava/lang/Class;", "kotlin-reflection" })
public final class KClassCacheKt
{
    private static HashPMap<String, Object> K_CLASS_CACHE;
    
    @NotNull
    public static final <T> KClassImpl<T> getOrCreateKotlinClass(@NotNull final Class<T> jClass) {
        Intrinsics.checkParameterIsNotNull(jClass, "jClass");
        final String name = jClass.getName();
        final Object cached = KClassCacheKt.K_CLASS_CACHE.get(name);
        if (cached instanceof WeakReference) {
            final KClassImpl kClassImpl;
            final KClassImpl kClass = kClassImpl = (KClassImpl)((WeakReference)cached).get();
            if (Intrinsics.areEqual((kClassImpl != null) ? kClassImpl.getJClass() : null, jClass)) {
                return kClass;
            }
        }
        else if (cached != null) {
            final WeakReference[] array = (WeakReference[])cached;
            for (final WeakReference ref : (WeakReference[])cached) {
                final KClassImpl kClassImpl2;
                final KClassImpl kClass2 = kClassImpl2 = (KClassImpl)ref.get();
                if (Intrinsics.areEqual((kClassImpl2 != null) ? kClassImpl2.getJClass() : null, jClass)) {
                    return kClass2;
                }
            }
            final int size = ((Object[])cached).length;
            final WeakReference[] newArray = new WeakReference[size + 1];
            System.arraycopy(cached, 0, newArray, 0, size);
            final KClassImpl newKClass = new KClassImpl((Class<T>)jClass);
            newArray[size] = new WeakReference((T)newKClass);
            final HashPMap<String, WeakReference[]> plus = KClassCacheKt.K_CLASS_CACHE.plus(name, newArray);
            Intrinsics.checkExpressionValueIsNotNull(plus, "K_CLASS_CACHE.plus(name, newArray)");
            KClassCacheKt.K_CLASS_CACHE = (HashPMap<String, Object>)plus;
            return newKClass;
        }
        final KClassImpl newKClass2 = new KClassImpl((Class<T>)jClass);
        final HashPMap<String, WeakReference> plus2 = KClassCacheKt.K_CLASS_CACHE.plus(name, new WeakReference(newKClass2));
        Intrinsics.checkExpressionValueIsNotNull(plus2, "K_CLASS_CACHE.plus(name, WeakReference(newKClass))");
        KClassCacheKt.K_CLASS_CACHE = (HashPMap<String, Object>)plus2;
        return newKClass2;
    }
    
    public static final void clearKClassCache() {
        final HashPMap<Object, Object> empty = (HashPMap<Object, Object>)HashPMap.empty();
        Intrinsics.checkExpressionValueIsNotNull(empty, "HashPMap.empty()");
        KClassCacheKt.K_CLASS_CACHE = (HashPMap<String, Object>)empty;
    }
    
    static {
        final HashPMap<Object, Object> empty = (HashPMap<Object, Object>)HashPMap.empty();
        Intrinsics.checkExpressionValueIsNotNull(empty, "HashPMap.empty<String, Any>()");
        KClassCacheKt.K_CLASS_CACHE = (HashPMap<String, Object>)empty;
    }
}
