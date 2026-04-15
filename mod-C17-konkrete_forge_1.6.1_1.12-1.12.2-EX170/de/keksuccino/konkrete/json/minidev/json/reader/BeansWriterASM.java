// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.minidev.json.reader;

import de.keksuccino.konkrete.json.minidev.asm.Accessor;
import java.io.IOException;
import de.keksuccino.konkrete.json.minidev.json.JSONObject;
import de.keksuccino.konkrete.json.minidev.asm.FieldFilter;
import de.keksuccino.konkrete.json.minidev.asm.BeansAccess;
import de.keksuccino.konkrete.json.minidev.json.JSONUtil;
import de.keksuccino.konkrete.json.minidev.json.JSONStyle;

public class BeansWriterASM implements JsonWriterI<Object>
{
    @Override
    public <E> void writeJSONString(final E value, final Appendable out, final JSONStyle compression) throws IOException {
        try {
            final Class<?> cls = value.getClass();
            boolean needSep = false;
            final BeansAccess fields = BeansAccess.get(cls, JSONUtil.JSON_SMART_FIELD_FILTER);
            out.append('{');
            for (final Accessor field : fields.getAccessors()) {
                final Object v = fields.get(value, field.getIndex());
                if (v != null || !compression.ignoreNull()) {
                    if (needSep) {
                        out.append(',');
                    }
                    else {
                        needSep = true;
                    }
                    final String key = field.getName();
                    JSONObject.writeJSONKV(key, v, out, compression);
                }
            }
            out.append('}');
        }
        catch (final IOException e) {
            throw e;
        }
    }
}
