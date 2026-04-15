// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath;

import java.net.URL;
import java.io.IOException;
import java.io.File;
import java.io.InputStream;

public interface ParseContext
{
    DocumentContext parse(final String p0);
    
    DocumentContext parse(final Object p0);
    
    DocumentContext parse(final InputStream p0);
    
    DocumentContext parse(final InputStream p0, final String p1);
    
    DocumentContext parse(final File p0) throws IOException;
    
    DocumentContext parseUtf8(final byte[] p0);
    
    @Deprecated
    DocumentContext parse(final URL p0) throws IOException;
}
