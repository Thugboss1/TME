// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Set;

public enum JvmPrimitiveType
{
    BOOLEAN(PrimitiveType.BOOLEAN, "boolean", "Z", "java.lang.Boolean"), 
    CHAR(PrimitiveType.CHAR, "char", "C", "java.lang.Character"), 
    BYTE(PrimitiveType.BYTE, "byte", "B", "java.lang.Byte"), 
    SHORT(PrimitiveType.SHORT, "short", "S", "java.lang.Short"), 
    INT(PrimitiveType.INT, "int", "I", "java.lang.Integer"), 
    FLOAT(PrimitiveType.FLOAT, "float", "F", "java.lang.Float"), 
    LONG(PrimitiveType.LONG, "long", "J", "java.lang.Long"), 
    DOUBLE(PrimitiveType.DOUBLE, "double", "D", "java.lang.Double");
    
    private static final Set<FqName> WRAPPERS_CLASS_NAMES;
    private static final Map<String, JvmPrimitiveType> TYPE_BY_NAME;
    private static final Map<PrimitiveType, JvmPrimitiveType> TYPE_BY_PRIMITIVE_TYPE;
    private static final Map<String, JvmPrimitiveType> TYPE_BY_DESC;
    private final PrimitiveType primitiveType;
    private final String name;
    private final String desc;
    private final FqName wrapperFqName;
    
    @NotNull
    public static JvmPrimitiveType get(@NotNull final String name) {
        if (name == null) {
            $$$reportNull$$$0(1);
        }
        final JvmPrimitiveType result = JvmPrimitiveType.TYPE_BY_NAME.get(name);
        if (result == null) {
            throw new AssertionError((Object)("Non-primitive type name passed: " + name));
        }
        final JvmPrimitiveType jvmPrimitiveType = result;
        if (jvmPrimitiveType == null) {
            $$$reportNull$$$0(2);
        }
        return jvmPrimitiveType;
    }
    
    @NotNull
    public static JvmPrimitiveType get(@NotNull final PrimitiveType type) {
        if (type == null) {
            $$$reportNull$$$0(3);
        }
        final JvmPrimitiveType jvmPrimitiveType = JvmPrimitiveType.TYPE_BY_PRIMITIVE_TYPE.get(type);
        if (jvmPrimitiveType == null) {
            $$$reportNull$$$0(4);
        }
        return jvmPrimitiveType;
    }
    
    private JvmPrimitiveType(@NotNull final PrimitiveType primitiveType, @NotNull final String name, final String desc, final String wrapperClassName) {
        if (primitiveType == null) {
            $$$reportNull$$$0(6);
        }
        if (name == null) {
            $$$reportNull$$$0(7);
        }
        if (desc == null) {
            $$$reportNull$$$0(8);
        }
        if (wrapperClassName == null) {
            $$$reportNull$$$0(9);
        }
        super(s, n);
        this.primitiveType = primitiveType;
        this.name = name;
        this.desc = desc;
        this.wrapperFqName = new FqName(wrapperClassName);
    }
    
    @NotNull
    public PrimitiveType getPrimitiveType() {
        final PrimitiveType primitiveType = this.primitiveType;
        if (primitiveType == null) {
            $$$reportNull$$$0(10);
        }
        return primitiveType;
    }
    
    @NotNull
    public String getJavaKeywordName() {
        final String name = this.name;
        if (name == null) {
            $$$reportNull$$$0(11);
        }
        return name;
    }
    
    @NotNull
    public String getDesc() {
        final String desc = this.desc;
        if (desc == null) {
            $$$reportNull$$$0(12);
        }
        return desc;
    }
    
    @NotNull
    public FqName getWrapperFqName() {
        final FqName wrapperFqName = this.wrapperFqName;
        if (wrapperFqName == null) {
            $$$reportNull$$$0(13);
        }
        return wrapperFqName;
    }
    
    static {
        WRAPPERS_CLASS_NAMES = new HashSet<FqName>();
        TYPE_BY_NAME = new HashMap<String, JvmPrimitiveType>();
        TYPE_BY_PRIMITIVE_TYPE = new EnumMap<PrimitiveType, JvmPrimitiveType>(PrimitiveType.class);
        TYPE_BY_DESC = new HashMap<String, JvmPrimitiveType>();
        for (final JvmPrimitiveType type : values()) {
            JvmPrimitiveType.WRAPPERS_CLASS_NAMES.add(type.getWrapperFqName());
            JvmPrimitiveType.TYPE_BY_NAME.put(type.getJavaKeywordName(), type);
            JvmPrimitiveType.TYPE_BY_PRIMITIVE_TYPE.put(type.getPrimitiveType(), type);
            JvmPrimitiveType.TYPE_BY_DESC.put(type.getDesc(), type);
        }
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 2,  4,  10,  11,  12,  13 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "className";
                break;
            }
            case 1:
            case 7: {
                array[0] = "name";
                break;
            }
            case 2:
            case 4:
            case 10:
            case 11:
            case 12:
            case 13: {
                array[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                break;
            }
            case 3: {
                array[0] = "type";
                break;
            }
            case 5:
            case 8: {
                array[0] = "desc";
                break;
            }
            case 6: {
                array[0] = "primitiveType";
                break;
            }
            case 9: {
                array[0] = "wrapperClassName";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                break;
            }
            case 2:
            case 4: {
                array[1] = "get";
                break;
            }
            case 10: {
                array[1] = "getPrimitiveType";
                break;
            }
            case 11: {
                array[1] = "getJavaKeywordName";
                break;
            }
            case 12: {
                array[1] = "getDesc";
                break;
            }
            case 13: {
                array[1] = "getWrapperFqName";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "isWrapperClassName";
                break;
            }
            case 1:
            case 3: {
                array[2] = "get";
                break;
            }
            case 2:
            case 4:
            case 10:
            case 11:
            case 12:
            case 13: {
                break;
            }
            case 5: {
                array[2] = "getByDesc";
                break;
            }
            case 6:
            case 7:
            case 8:
            case 9: {
                array[2] = "<init>";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 2,  4,  10,  11,  12,  13 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 2,  4,  10,  11,  12,  13 -> new IllegalStateException(format);
        };
    }
}
