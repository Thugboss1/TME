// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

class Util
{
    public static Object getEnumConstantByName(final Class<? extends Enum<?>> enumClass, final String name) {
        return Enum.valueOf((Class<Object>)enumClass, name);
    }
}
