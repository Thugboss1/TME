// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.configuration;

import java.io.BufferedReader;
import java.util.Iterator;
import java.io.Writer;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.FileOutputStream;
import org.apache.commons.io.IOUtils;
import java.io.IOException;
import java.io.Reader;
import java.io.FileReader;
import codechicken.lib.util.ResourceUtils;
import java.io.File;

public class ConfigFile extends ConfigTag
{
    protected File file;
    protected boolean isLoading;
    
    public ConfigFile(final File file) {
        this(file, true);
    }
    
    public ConfigFile(final File file, final boolean load) {
        this(file.getName(), file, load);
    }
    
    public ConfigFile(final String prefix, final File file, final boolean load) {
        super(prefix, null);
        this.file = file;
        if (load) {
            this.load();
        }
    }
    
    public void load() {
        ResourceUtils.tryCreateFile(this.file);
        this.isLoading = true;
        this.clear();
        ConfigReader reader = null;
        try {
            reader = new ConfigReader(new FileReader(this.file));
            this.parseTag(reader);
        }
        catch (final IOException e) {
            throw new ConfigException(e);
        }
        finally {
            IOUtils.closeQuietly((Reader)reader);
            this.isLoading = false;
        }
    }
    
    public void write(final File file) {
        PrintWriter writer = null;
        try {
            writer = new PrintWriter(new FileOutputStream(file));
            for (final String comment : this.comment) {
                this.writeLine(writer, 0, "#" + comment, new Object[0]);
            }
            this.writeTag(writer, 0);
        }
        catch (final IOException e) {
            throw new ConfigException(e);
        }
        finally {
            IOUtils.closeQuietly((Writer)writer);
        }
    }
    
    @Override
    public void save() {
        if (this.isDirty()) {
            this.write(this.file);
            this.onSave();
        }
    }
    
    protected static class ConfigReader extends BufferedReader
    {
        private int line;
        
        public ConfigReader(final Reader in, final int sz) {
            super(in, sz);
        }
        
        public ConfigReader(final Reader in) {
            super(in);
        }
        
        @Override
        public String readLine() throws IOException {
            ++this.line;
            return super.readLine();
        }
        
        public int getCurrLine() {
            return this.line;
        }
    }
    
    public static class ConfigException extends RuntimeException
    {
        public ConfigException() {
        }
        
        public ConfigException(final String message) {
            super(message);
        }
        
        public ConfigException(final Throwable throwable) {
            super(throwable);
        }
        
        public ConfigException(final String message, final Throwable throwable) {
            super(message, throwable);
        }
    }
}
