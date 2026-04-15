// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal;

import java.net.URL;
import java.io.IOException;
import java.io.FileInputStream;
import java.io.File;
import java.io.Closeable;
import java.io.InputStream;
import de.keksuccino.konkrete.json.jsonpath.DocumentContext;
import de.keksuccino.konkrete.json.jsonpath.Configuration;
import de.keksuccino.konkrete.json.jsonpath.ParseContext;

public class ParseContextImpl implements ParseContext
{
    private final Configuration configuration;
    
    public ParseContextImpl() {
        this(Configuration.defaultConfiguration());
    }
    
    public ParseContextImpl(final Configuration configuration) {
        this.configuration = configuration;
    }
    
    @Override
    public DocumentContext parse(final Object json) {
        Utils.notNull(json, "json object can not be null");
        return new JsonContext(json, this.configuration);
    }
    
    @Override
    public DocumentContext parse(final String json) {
        Utils.notEmpty(json, "json string can not be null or empty");
        final Object obj = this.configuration.jsonProvider().parse(json);
        return new JsonContext(obj, this.configuration);
    }
    
    @Override
    public DocumentContext parseUtf8(final byte[] json) {
        Utils.notEmpty(json, "json bytes can not be null or empty");
        final Object obj = this.configuration.jsonProvider().parse(json);
        return new JsonContext(obj, this.configuration);
    }
    
    @Override
    public DocumentContext parse(final InputStream json) {
        return this.parse(json, "UTF-8");
    }
    
    @Override
    public DocumentContext parse(final InputStream json, final String charset) {
        Utils.notNull(json, "json input stream can not be null");
        Utils.notNull(charset, "charset can not be null");
        try {
            final Object obj = this.configuration.jsonProvider().parse(json, charset);
            return new JsonContext(obj, this.configuration);
        }
        finally {
            Utils.closeQuietly(json);
        }
    }
    
    @Override
    public DocumentContext parse(final File json) throws IOException {
        Utils.notNull(json, "json file can not be null");
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(json);
            return this.parse(fis);
        }
        finally {
            Utils.closeQuietly(fis);
        }
    }
    
    @Deprecated
    @Override
    public DocumentContext parse(final URL url) throws IOException {
        Utils.notNull(url, "url can not be null");
        InputStream fis = null;
        try {
            fis = url.openStream();
            return this.parse(fis);
        }
        finally {
            Utils.closeQuietly(fis);
        }
    }
}
