// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.structure;

import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.WildcardType;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e" }, d2 = { "Lkotlin/reflect/jvm/internal/structure/ReflectJavaWildcardType;", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaType;", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaWildcardType;", "reflectType", "Ljava/lang/reflect/WildcardType;", "(Ljava/lang/reflect/WildcardType;)V", "bound", "getBound", "()Lkotlin/reflect/jvm/internal/structure/ReflectJavaType;", "isExtends", "", "()Z", "getReflectType", "()Ljava/lang/reflect/WildcardType;", "descriptors.runtime" })
public final class ReflectJavaWildcardType extends ReflectJavaType implements JavaWildcardType
{
    @NotNull
    private final WildcardType reflectType;
    
    @Nullable
    @Override
    public ReflectJavaType getBound() {
        final Type[] upperBounds = this.getReflectType().getUpperBounds();
        final Type[] lowerBounds = this.getReflectType().getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + this.getReflectType());
        }
        ReflectJavaType reflectJavaType;
        if (lowerBounds.length == 1) {
            final Factory factory = ReflectJavaType.Factory;
            final Type[] array = lowerBounds;
            Intrinsics.checkExpressionValueIsNotNull(array, "lowerBounds");
            final Type single = ArraysKt___ArraysKt.single(array);
            Intrinsics.checkExpressionValueIsNotNull(single, "lowerBounds.single()");
            reflectJavaType = factory.create(single);
        }
        else if (upperBounds.length == 1) {
            final Type[] array2 = upperBounds;
            Intrinsics.checkExpressionValueIsNotNull(array2, "upperBounds");
            final Type ub = ArraysKt___ArraysKt.single(array2);
            final int n = 0;
            if (Intrinsics.areEqual(ub, Object.class) ^ true) {
                final Factory factory2 = ReflectJavaType.Factory;
                final Type type = ub;
                Intrinsics.checkExpressionValueIsNotNull(type, "ub");
                reflectJavaType = factory2.create(type);
            }
            else {
                reflectJavaType = null;
            }
        }
        else {
            reflectJavaType = null;
        }
        return reflectJavaType;
    }
    
    @Override
    public boolean isExtends() {
        final Type[] upperBounds = this.getReflectType().getUpperBounds();
        Intrinsics.checkExpressionValueIsNotNull(upperBounds, "reflectType.upperBounds");
        return Intrinsics.areEqual(ArraysKt___ArraysKt.firstOrNull(upperBounds), Object.class) ^ true;
    }
    
    @NotNull
    @Override
    protected WildcardType getReflectType() {
        return this.reflectType;
    }
    
    public ReflectJavaWildcardType(@NotNull final WildcardType reflectType) {
        Intrinsics.checkParameterIsNotNull(reflectType, "reflectType");
        this.reflectType = reflectType;
    }
}
