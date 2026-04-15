// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.structure;

import java.lang.reflect.Type;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPrimitiveType;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0002\u0010\u0005R\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f" }, d2 = { "Lkotlin/reflect/jvm/internal/structure/ReflectJavaPrimitiveType;", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaType;", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaPrimitiveType;", "reflectType", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "getReflectType", "()Ljava/lang/Class;", "type", "Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;", "getType", "()Lorg/jetbrains/kotlin/builtins/PrimitiveType;", "descriptors.runtime" })
public final class ReflectJavaPrimitiveType extends ReflectJavaType implements JavaPrimitiveType
{
    @NotNull
    private final Class<?> reflectType;
    
    @Nullable
    @Override
    public PrimitiveType getType() {
        PrimitiveType primitiveType;
        if (Intrinsics.areEqual(this.getReflectType(), Void.TYPE)) {
            primitiveType = null;
        }
        else {
            final JvmPrimitiveType value = JvmPrimitiveType.get(this.getReflectType().getName());
            Intrinsics.checkExpressionValueIsNotNull(value, "JvmPrimitiveType.get(reflectType.name)");
            primitiveType = value.getPrimitiveType();
        }
        return primitiveType;
    }
    
    @NotNull
    @Override
    protected Class<?> getReflectType() {
        return this.reflectType;
    }
    
    public ReflectJavaPrimitiveType(@NotNull final Class<?> reflectType) {
        Intrinsics.checkParameterIsNotNull(reflectType, "reflectType");
        this.reflectType = reflectType;
    }
}
