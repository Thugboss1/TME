// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.minidev.json.reader;

import java.io.IOException;
import de.keksuccino.konkrete.json.minidev.json.JSONValue;
import de.keksuccino.konkrete.json.minidev.json.JSONStyle;

public class ArrayWriter implements JsonWriterI<Object>
{
    @Override
    public <E> void writeJSONString(final E value, final Appendable out, final JSONStyle compression) throws IOException {
        compression.arrayStart(out);
        boolean needSep = false;
        for (final Object o : (Object[])(Object)value) {
            if (needSep) {
                compression.objectNext(out);
            }
            else {
                needSep = true;
            }
            JSONValue.writeJSONString(o, out, compression);
        }
        compression.arrayStop(out);
    }
}
