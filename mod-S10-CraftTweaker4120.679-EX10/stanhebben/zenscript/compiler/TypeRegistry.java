// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.compiler;

import stanhebben.zenscript.type.ZenTypeEntry;
import stanhebben.zenscript.type.ZenTypeAssociative;
import stanhebben.zenscript.type.ZenTypeArrayList;
import java.lang.reflect.ParameterizedType;
import stanhebben.zenscript.type.ZenTypeNative;
import java.lang.reflect.Type;
import stanhebben.zenscript.type.ZenTypeArrayBasic;
import java.util.List;
import stanhebben.zenscript.type.ZenTypeString;
import stanhebben.zenscript.type.ZenTypeAny;
import stanhebben.zenscript.value.IAny;
import stanhebben.zenscript.type.ZenTypeDoubleObject;
import stanhebben.zenscript.type.ZenTypeFloatObject;
import stanhebben.zenscript.type.ZenTypeLongObject;
import stanhebben.zenscript.type.ZenTypeIntObject;
import stanhebben.zenscript.type.ZenTypeShortObject;
import stanhebben.zenscript.type.ZenTypeByteObject;
import stanhebben.zenscript.type.ZenTypeBoolObject;
import stanhebben.zenscript.type.ZenTypeVoid;
import stanhebben.zenscript.type.ZenTypeDouble;
import stanhebben.zenscript.type.ZenTypeFloat;
import stanhebben.zenscript.type.ZenTypeLong;
import stanhebben.zenscript.type.ZenTypeInt;
import stanhebben.zenscript.type.ZenTypeShort;
import stanhebben.zenscript.type.ZenTypeByte;
import java.util.HashMap;
import stanhebben.zenscript.type.ZenType;
import java.util.Map;

public class TypeRegistry implements ITypeRegistry
{
    private final Map<Class, ZenType> types;
    
    public TypeRegistry() {
        (this.types = new HashMap<Class, ZenType>()).put(Boolean.TYPE, ZenType.BOOL);
        this.types.put(Byte.TYPE, ZenTypeByte.INSTANCE);
        this.types.put(Short.TYPE, ZenTypeShort.INSTANCE);
        this.types.put(Integer.TYPE, ZenTypeInt.INSTANCE);
        this.types.put(Long.TYPE, ZenTypeLong.INSTANCE);
        this.types.put(Float.TYPE, ZenTypeFloat.INSTANCE);
        this.types.put(Double.TYPE, ZenTypeDouble.INSTANCE);
        this.types.put(Void.TYPE, ZenTypeVoid.INSTANCE);
        this.types.put(Boolean.class, ZenTypeBoolObject.INSTANCE);
        this.types.put(Byte.class, ZenTypeByteObject.INSTANCE);
        this.types.put(Short.class, ZenTypeShortObject.INSTANCE);
        this.types.put(Integer.class, ZenTypeIntObject.INSTANCE);
        this.types.put(Long.class, ZenTypeLongObject.INSTANCE);
        this.types.put(Float.class, ZenTypeFloatObject.INSTANCE);
        this.types.put(Double.class, ZenTypeDoubleObject.INSTANCE);
        this.types.put(IAny.class, ZenTypeAny.INSTANCE);
        this.types.put(String.class, ZenTypeString.INSTANCE);
        this.types.put(List.class, new ZenTypeArrayBasic(ZenTypeAny.INSTANCE));
    }
    
    public ZenType getClassType(final Class cls) {
        if (this.types.containsKey(cls)) {
            return this.types.get(cls);
        }
        if (cls.isArray()) {
            final ZenType result = new ZenTypeArrayBasic(this.getType(cls.getComponentType()));
            this.types.put(cls, result);
            return result;
        }
        final ZenTypeNative result2 = new ZenTypeNative(cls);
        this.types.put(cls, result2);
        result2.complete(this);
        return result2;
    }
    
    @Override
    public ZenType getType(final Type type) {
        if (type instanceof ParameterizedType) {
            final ParameterizedType pType = (ParameterizedType)type;
            final Type raw = pType.getRawType();
            if (!(raw instanceof Class)) {
                return this.getType(raw);
            }
            final Class rawClass = (Class)raw;
            if (List.class.isAssignableFrom(rawClass)) {
                return this.getListType(pType);
            }
            if (Map.class.isAssignableFrom(rawClass)) {
                return this.getMapType(pType);
            }
            if (Map.Entry.class.isAssignableFrom(rawClass)) {
                return this.getMapEntryType(pType);
            }
            return this.getClassType(rawClass);
        }
        else {
            if (type instanceof Class) {
                return this.getClassType((Class)type);
            }
            return null;
        }
    }
    
    private ZenType getListType(final ParameterizedType type) {
        if (type.getRawType() == List.class) {
            return new ZenTypeArrayList(this.getType(type.getActualTypeArguments()[0]));
        }
        return null;
    }
    
    private ZenType getMapType(final ParameterizedType type) {
        if (type.getRawType() == Map.class) {
            return new ZenTypeAssociative(this.getType(type.getActualTypeArguments()[1]), this.getType(type.getActualTypeArguments()[0]));
        }
        return null;
    }
    
    private ZenTypeEntry getMapEntryType(final ParameterizedType type) {
        if (type.getRawType() == Map.Entry.class) {
            return new ZenTypeEntry(this.getType(type.getActualTypeArguments()[0]), this.getType(type.getActualTypeArguments()[1]));
        }
        return null;
    }
    
    public Map<Class, ZenType> getTypeMap() {
        return this.types;
    }
}
