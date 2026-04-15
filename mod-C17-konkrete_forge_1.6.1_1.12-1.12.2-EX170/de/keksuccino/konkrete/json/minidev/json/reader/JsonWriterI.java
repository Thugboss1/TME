// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.minidev.json.reader;

import java.io.IOException;
import de.keksuccino.konkrete.json.minidev.json.JSONStyle;

public interface JsonWriterI<T>
{
     <E extends T> void writeJSONString(final E p0, final Appendable p1, final JSONStyle p2) throws IOException;
}
