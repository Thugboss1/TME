// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.minidev.json.reader;

import java.io.IOException;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import de.keksuccino.konkrete.json.minidev.json.JSONUtil;
import de.keksuccino.konkrete.json.minidev.json.JSONStyle;

public class BeansWriter implements JsonWriterI<Object>
{
    @Override
    public <E> void writeJSONString(final E value, final Appendable out, final JSONStyle compression) throws IOException {
        try {
            Class<?> nextClass = value.getClass();
            boolean needSep = false;
            compression.objectStart(out);
            while (nextClass != Object.class) {
                final Field[] declaredFields;
                final Field[] fields = declaredFields = nextClass.getDeclaredFields();
                for (final Field field : declaredFields) {
                    final int m = field.getModifiers();
                    Label_0242: {
                        if ((m & 0x98) <= 0) {
                            Object v = null;
                            if ((m & 0x1) > 0) {
                                v = field.get(value);
                            }
                            else {
                                String g = JSONUtil.getGetterName(field.getName());
                                Method mtd = null;
                                try {
                                    mtd = nextClass.getDeclaredMethod(g, (Class<?>[])new Class[0]);
                                }
                                catch (final Exception ex) {}
                                if (mtd == null) {
                                    final Class<?> c2 = field.getType();
                                    if (c2 == Boolean.TYPE || c2 == Boolean.class) {
                                        g = JSONUtil.getIsName(field.getName());
                                        mtd = nextClass.getDeclaredMethod(g, (Class<?>[])new Class[0]);
                                    }
                                }
                                if (mtd == null) {
                                    break Label_0242;
                                }
                                v = mtd.invoke(value, new Object[0]);
                            }
                            if (v != null || !compression.ignoreNull()) {
                                if (needSep) {
                                    compression.objectNext(out);
                                }
                                else {
                                    needSep = true;
                                }
                                final String key = field.getName();
                                JsonWriter.writeJSONKV(key, v, out, compression);
                            }
                        }
                    }
                }
                nextClass = nextClass.getSuperclass();
            }
            compression.objectStop(out);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
}
