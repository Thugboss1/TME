// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.structure;

import java.lang.reflect.GenericArrayType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b" }, d2 = { "Lkotlin/reflect/jvm/internal/structure/ReflectJavaArrayType;", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaType;", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaArrayType;", "reflectType", "Ljava/lang/reflect/Type;", "(Ljava/lang/reflect/Type;)V", "componentType", "getComponentType", "()Lkotlin/reflect/jvm/internal/structure/ReflectJavaType;", "getReflectType", "()Ljava/lang/reflect/Type;", "descriptors.runtime" })
public final class ReflectJavaArrayType extends ReflectJavaType implements JavaArrayType
{
    @NotNull
    private final ReflectJavaType componentType;
    @NotNull
    private final Type reflectType;
    
    @NotNull
    @Override
    public ReflectJavaType getComponentType() {
        return this.componentType;
    }
    
    @NotNull
    @Override
    protected Type getReflectType() {
        return this.reflectType;
    }
    
    public ReflectJavaArrayType(@NotNull final Type reflectType) {
        Intrinsics.checkParameterIsNotNull(reflectType, "reflectType");
        this.reflectType = reflectType;
        final Type $this$with = this.getReflectType();
        final int n = 0;
        ReflectJavaType componentType;
        if ($this$with instanceof GenericArrayType) {
            final Factory factory = ReflectJavaType.Factory;
            final Type genericComponentType = ((GenericArrayType)$this$with).getGenericComponentType();
            Intrinsics.checkExpressionValueIsNotNull(genericComponentType, "genericComponentType");
            componentType = factory.create(genericComponentType);
        }
        else {
            if (!($this$with instanceof Class) || !((Class)$this$with).isArray()) {
                throw new IllegalArgumentException("Not an array type (" + this.getReflectType().getClass() + "): " + this.getReflectType());
            }
            final Factory factory2 = ReflectJavaType.Factory;
            final Class componentType2 = ((Class)$this$with).getComponentType();
            Intrinsics.checkExpressionValueIsNotNull(componentType2, "getComponentType()");
            componentType = factory2.create(componentType2);
        }
        this.componentType = componentType;
    }
}
