// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.components;

import java.lang.reflect.Field;
import java.lang.reflect.Constructor;
import kotlin.reflect.jvm.internal.structure.ReflectClassUtilKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Method;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c2\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r" }, d2 = { "Lkotlin/reflect/jvm/internal/components/SignatureSerializer;", "", "()V", "constructorDesc", "", "constructor", "Ljava/lang/reflect/Constructor;", "fieldDesc", "field", "Ljava/lang/reflect/Field;", "methodDesc", "method", "Ljava/lang/reflect/Method;", "descriptors.runtime" })
final class SignatureSerializer
{
    public static final SignatureSerializer INSTANCE;
    
    @NotNull
    public final String methodDesc(@NotNull final Method method) {
        Intrinsics.checkParameterIsNotNull(method, "method");
        final StringBuilder sb = new StringBuilder();
        sb.append("(");
        for (final Class parameterType : method.getParameterTypes()) {
            final StringBuilder sb2 = sb;
            final Class clazz = parameterType;
            Intrinsics.checkExpressionValueIsNotNull(clazz, "parameterType");
            sb2.append(ReflectClassUtilKt.getDesc(clazz));
        }
        sb.append(")");
        final StringBuilder sb3 = sb;
        final Class<?> returnType = method.getReturnType();
        Intrinsics.checkExpressionValueIsNotNull(returnType, "method.returnType");
        sb3.append(ReflectClassUtilKt.getDesc(returnType));
        final String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        return string;
    }
    
    @NotNull
    public final String constructorDesc(@NotNull final Constructor<?> constructor) {
        Intrinsics.checkParameterIsNotNull(constructor, "constructor");
        final StringBuilder sb = new StringBuilder();
        sb.append("(");
        for (final Class parameterType : constructor.getParameterTypes()) {
            final StringBuilder sb2 = sb;
            final Class clazz = parameterType;
            Intrinsics.checkExpressionValueIsNotNull(clazz, "parameterType");
            sb2.append(ReflectClassUtilKt.getDesc(clazz));
        }
        sb.append(")V");
        final String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        return string;
    }
    
    @NotNull
    public final String fieldDesc(@NotNull final Field field) {
        Intrinsics.checkParameterIsNotNull(field, "field");
        final Class<?> type = field.getType();
        Intrinsics.checkExpressionValueIsNotNull(type, "field.type");
        return ReflectClassUtilKt.getDesc(type);
    }
    
    private SignatureSerializer() {
    }
    
    static {
        INSTANCE = new SignatureSerializer();
    }
}
