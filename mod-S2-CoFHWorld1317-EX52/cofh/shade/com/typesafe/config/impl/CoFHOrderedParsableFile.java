// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config.impl;

import java.util.Iterator;
import cofh.shade.com.typesafe.config.ConfigOrigin;
import javax.annotation.Nullable;
import cofh.shade.com.typesafe.config.ConfigParseable;
import cofh.shade.com.typesafe.config.ConfigSyntax;
import java.io.IOException;
import java.io.InputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.io.Reader;
import cofh.shade.com.typesafe.config.ConfigParseOptions;
import java.io.File;

public class CoFHOrderedParsableFile extends Parseable
{
    private final File input;
    
    public CoFHOrderedParsableFile(final File input, final ConfigParseOptions options) {
        this.input = input;
        this.postConstruct(options);
    }
    
    @Override
    protected Reader reader() throws IOException {
        if (ConfigImpl.traceLoadsEnabled()) {
            Parseable.trace("Loading config from a file: " + this.input);
        }
        final InputStream stream = new FileInputStream(this.input);
        final Reader reader = new InputStreamReader(stream, "UTF-8");
        return new BufferedReader(reader);
    }
    
    @Override
    ConfigSyntax guessSyntax() {
        return ConfigSyntax.CONF;
    }
    
    @Nullable
    @Override
    ConfigParseable relativeTo(final String filename) {
        File sibling;
        if (new File(filename).isAbsolute()) {
            sibling = new File(filename);
        }
        else {
            sibling = Parseable.relativeTo(this.input, filename);
        }
        if (sibling == null) {
            return null;
        }
        if (sibling.exists()) {
            return new CoFHOrderedParsableFile(sibling, this.options().setOriginDescription(null));
        }
        return super.relativeTo(filename);
    }
    
    @Override
    protected ConfigOrigin createOrigin() {
        return SimpleConfigOrigin.newFile(this.input.getPath());
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.input.getPath() + ")";
    }
    
    @Override
    protected AbstractConfigValue rawParseValue(final Reader reader, final ConfigOrigin origin, final ConfigParseOptions finalOptions) throws IOException {
        if (finalOptions.getSyntax() == ConfigSyntax.PROPERTIES) {
            return PropertiesParser.parse(reader, origin);
        }
        final Iterator<Token> tokens = Tokenizer.tokenize(origin, reader, finalOptions.getSyntax());
        return CoFHWorldParser.parse(tokens, origin, finalOptions, this.includeContext());
    }
}
