// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

final class JvmTypeFactoryImpl implements JvmTypeFactory<JvmType>
{
    public static final JvmTypeFactoryImpl INSTANCE;
    
    @NotNull
    @Override
    public JvmType boxType(@NotNull final JvmType possiblyPrimitiveType) {
        Intrinsics.checkParameterIsNotNull(possiblyPrimitiveType, "possiblyPrimitiveType");
        JvmType jvmType;
        if (possiblyPrimitiveType instanceof JvmType.Primitive && ((JvmType.Primitive)possiblyPrimitiveType).getJvmPrimitiveType() != null) {
            final JvmClassName byFqNameWithoutInnerClasses = JvmClassName.byFqNameWithoutInnerClasses(((JvmType.Primitive)possiblyPrimitiveType).getJvmPrimitiveType().getWrapperFqName());
            Intrinsics.checkExpressionValueIsNotNull(byFqNameWithoutInnerClasses, "JvmClassName.byFqNameWit\u2026mitiveType.wrapperFqName)");
            final String internalName = byFqNameWithoutInnerClasses.getInternalName();
            Intrinsics.checkExpressionValueIsNotNull(internalName, "JvmClassName.byFqNameWit\u2026apperFqName).internalName");
            jvmType = this.createObjectType(internalName);
        }
        else {
            jvmType = possiblyPrimitiveType;
        }
        return jvmType;
    }
    
    @NotNull
    @Override
    public JvmType createFromString(@NotNull final String representation) {
        Intrinsics.checkParameterIsNotNull(representation, "representation");
        final boolean b = representation.length() > 0;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)"empty string as JvmType");
        }
        final char firstChar = representation.charAt(0);
        final Object[] $this$firstOrNull$iv = JvmPrimitiveType.values();
        final int $i$f$firstOrNull = 0;
        final Object[] array = $this$firstOrNull$iv;
        final int length = array.length;
        int i = 0;
        while (true) {
            while (i < length) {
                final JvmPrimitiveType it;
                final Object element$iv = it = (JvmPrimitiveType)array[i];
                final int n2 = 0;
                if (it.getDesc().charAt(0) == firstChar) {
                    final Object o2;
                    final Object o = o2 = element$iv;
                    if (o2 != null) {
                        final JvmPrimitiveType it2 = (JvmPrimitiveType)o;
                        final int n3 = 0;
                        return new JvmType.Primitive(it2);
                    }
                    return switch (firstChar) {
                        case 'V' -> new JvmType.Primitive((JvmPrimitiveType)null);
                        case '[' -> {
                            final String substring = representation.substring(1);
                            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.String).substring(startIndex)");
                            yield new JvmType.Array(this.createFromString(substring));
                        }
                        default -> {
                            final boolean b2 = firstChar == 'L' && StringsKt__StringsKt.endsWith$default(representation, ';', false, 2, null);
                            if (_Assertions.ENABLED && !b2) {
                                final int n4 = 0;
                                throw new AssertionError((Object)("Type that is not primitive nor array should be Object, but '" + representation + "' was found"));
                            }
                            final String substring2 = representation.substring(1, representation.length() - 1);
                            Intrinsics.checkExpressionValueIsNotNull(substring2, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)");
                            yield new JvmType.Object(substring2);
                        }
                    };
                }
                else {
                    ++i;
                }
            }
            Object o2;
            final Object o = o2 = null;
            continue;
        }
    }
    
    @NotNull
    @Override
    public JvmType.Object createObjectType(@NotNull final String internalName) {
        Intrinsics.checkParameterIsNotNull(internalName, "internalName");
        return new JvmType.Object(internalName);
    }
    
    @NotNull
    @Override
    public String toString(@NotNull final JvmType type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        String s;
        if (type instanceof JvmType.Array) {
            s = "[" + this.toString(((JvmType.Array)type).getElementType());
        }
        else if (type instanceof JvmType.Primitive) {
            final JvmPrimitiveType jvmPrimitiveType = ((JvmType.Primitive)type).getJvmPrimitiveType();
            if (jvmPrimitiveType == null || (s = jvmPrimitiveType.getDesc()) == null) {
                s = "V";
            }
        }
        else {
            if (!(type instanceof JvmType.Object)) {
                throw new NoWhenBranchMatchedException();
            }
            s = "L" + ((JvmType.Object)type).getInternalName() + ";";
        }
        return s;
    }
    
    @NotNull
    @Override
    public JvmType getJavaLangClassType() {
        return this.createObjectType("java/lang/Class");
    }
    
    private JvmTypeFactoryImpl() {
    }
    
    static {
        INSTANCE = new JvmTypeFactoryImpl();
    }
}
