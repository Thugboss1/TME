// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.nashorn;

import java.util.List;
import java.util.ArrayList;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import java.util.function.BiPredicate;
import com.zeitheron.hammercore.lib.zlib.utils.Joiner;

public class JSImporter
{
    public static final Joiner PARAM_JOINER;
    static final BiPredicate<String, Method> alwaysTrue;
    
    public static String createJSWrap(final Class<?> type, final BiPredicate<String, Method> include) {
        final StringBuilder sb = new StringBuilder();
        for (final Method m : type.getMethods()) {
            if (Modifier.isPublic(m.getModifiers()) && Modifier.isStatic(m.getModifiers()) && include.test(m.getName(), m)) {
                final List<String> params = new ArrayList<String>();
                for (int i = 0; i < m.getParameterCount(); ++i) {
                    params.add("par" + i);
                }
                final String parmsStr = JSImporter.PARAM_JOINER.join(params);
                sb.append("function ").append(m.getName()).append("(").append(parmsStr).append(") { return Java.type(\"").append(type.getCanonicalName()).append("\").").append(m.getName()).append("(").append(parmsStr).append("); }");
            }
        }
        return sb.toString();
    }
    
    public static String createJSWrap(final Class<?> type) {
        return createJSWrap(type, JSImporter.alwaysTrue);
    }
    
    static {
        PARAM_JOINER = Joiner.on(", ");
        alwaysTrue = ((s, m) -> true);
    }
}
