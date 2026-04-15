// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.util;

import java.util.HashMap;
import stanhebben.zenscript.compiler.TypeRegistry;
import java.lang.reflect.Modifier;
import stanhebben.zenscript.type.ZenType;
import java.lang.reflect.Method;
import java.util.Map;
import stanhebben.zenscript.compiler.ITypeRegistry;

public class ZenTypeUtil
{
    public static final ITypeRegistry EMPTY_REGISTRY;
    private static final Map<String, String> SIGNATURE_MAP;
    
    public static String signature(final Class<?> cls) {
        if (ZenTypeUtil.SIGNATURE_MAP.containsKey(cls.getName())) {
            return ZenTypeUtil.SIGNATURE_MAP.get(cls.getName());
        }
        if (cls.isArray()) {
            return "[" + signature(cls.getComponentType());
        }
        final String signature = "L" + internal(cls) + ";";
        ZenTypeUtil.SIGNATURE_MAP.put(cls.getName(), signature);
        return signature;
    }
    
    public static String internal(final Class<?> cls) {
        return cls.getName().replace('.', '/');
    }
    
    public static String descriptor(final Method method) {
        final StringBuilder output = new StringBuilder();
        output.append('(');
        for (final Class param : method.getParameterTypes()) {
            output.append(signature(param));
        }
        output.append(')').append(signature(method.getReturnType()));
        return output.toString();
    }
    
    public static ZenType checkPrimitive(final ZenType type) {
        final Class javaClass = type.toJavaClass();
        if (javaClass == null) {
            return type;
        }
        if (javaClass.isPrimitive()) {
            if (type == ZenType.INT) {
                return ZenType.INTOBJECT;
            }
            if (type == ZenType.BOOL) {
                return ZenType.BOOLOBJECT;
            }
            if (type == ZenType.BYTE) {
                return ZenType.BYTEOBJECT;
            }
            if (type == ZenType.SHORT) {
                return ZenType.SHORTOBJECT;
            }
            if (type == ZenType.DOUBLE) {
                return ZenType.DOUBLEOBJECT;
            }
            if (type == ZenType.FLOAT) {
                return ZenType.FLOATOBJECT;
            }
            if (type == ZenType.LONG) {
                return ZenType.LONGOBJECT;
            }
        }
        return type;
    }
    
    public static boolean isPrimitive(final ZenType type) {
        return type != checkPrimitive(type);
    }
    
    public static Method findFunctionalInterfaceMethod(final Class<?> cls) {
        if (!cls.isInterface()) {
            return null;
        }
        Method foundMethod = null;
        for (final Method method : cls.getMethods()) {
            if (!method.isDefault()) {
                if (Modifier.isPublic(method.getModifiers())) {
                    if (Modifier.isAbstract(method.getModifiers())) {
                        if (foundMethod != null) {
                            return null;
                        }
                        foundMethod = method;
                    }
                }
            }
        }
        return foundMethod;
    }
    
    static {
        EMPTY_REGISTRY = new TypeRegistry();
        (SIGNATURE_MAP = new HashMap<String, String>()).put(Boolean.TYPE.getName(), "Z");
        ZenTypeUtil.SIGNATURE_MAP.put(Byte.TYPE.getName(), "B");
        ZenTypeUtil.SIGNATURE_MAP.put(Short.TYPE.getName(), "S");
        ZenTypeUtil.SIGNATURE_MAP.put(Integer.TYPE.getName(), "I");
        ZenTypeUtil.SIGNATURE_MAP.put(Long.TYPE.getName(), "J");
        ZenTypeUtil.SIGNATURE_MAP.put(Float.TYPE.getName(), "F");
        ZenTypeUtil.SIGNATURE_MAP.put(Double.TYPE.getName(), "D");
        ZenTypeUtil.SIGNATURE_MAP.put(Character.TYPE.getName(), "C");
        ZenTypeUtil.SIGNATURE_MAP.put(Void.TYPE.getName(), "V");
    }
}
