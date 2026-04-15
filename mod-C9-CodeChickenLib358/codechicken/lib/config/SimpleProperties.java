// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.config;

import java.util.Iterator;
import java.util.Map;
import java.io.PrintStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.io.File;
import java.util.HashMap;

@Deprecated
public class SimpleProperties
{
    public HashMap<String, String> propertyMap;
    public File propertyFile;
    public boolean saveOnChange;
    public String encoding;
    private boolean loading;
    
    public SimpleProperties(final File file, final boolean saveOnChange, final String encoding) {
        this.propertyMap = new HashMap<String, String>();
        this.saveOnChange = false;
        this.loading = false;
        this.propertyFile = file;
        this.saveOnChange = saveOnChange;
        this.encoding = encoding;
    }
    
    public SimpleProperties(final File file, final boolean saveOnChange) {
        this(file, saveOnChange, Charset.defaultCharset().name());
    }
    
    public SimpleProperties(final File file) {
        this(file, true);
    }
    
    public void load() {
        this.clear();
        this.loading = true;
        try {
            final BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(this.propertyFile), this.encoding));
            while (true) {
                final String read = reader.readLine();
                if (read == null) {
                    break;
                }
                final int equalIndex = read.indexOf(61);
                if (equalIndex == -1) {
                    continue;
                }
                this.setProperty(read.substring(0, equalIndex), read.substring(equalIndex + 1));
            }
            reader.close();
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
        this.loading = false;
    }
    
    public void save() {
        try {
            final PrintStream writer = new PrintStream(this.propertyFile);
            for (final Map.Entry<String, String> entry : this.propertyMap.entrySet()) {
                writer.println(entry.getKey() + "=" + entry.getValue());
            }
            writer.close();
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public void clear() {
        this.propertyMap.clear();
    }
    
    public boolean hasProperty(final String key) {
        return this.propertyMap.containsKey(key);
    }
    
    public void removeProperty(final String key) {
        if (this.propertyMap.remove(key) != null && this.saveOnChange && !this.loading) {
            this.save();
        }
    }
    
    public void setProperty(final String key, final int value) {
        this.setProperty(key, Integer.toString(value));
    }
    
    public void setProperty(final String key, final boolean value) {
        this.setProperty(key, Boolean.toString(value));
    }
    
    public void setProperty(final String key, final String value) {
        this.propertyMap.put(key, value);
        if (this.saveOnChange && !this.loading) {
            this.save();
        }
    }
    
    public int getProperty(final String property, final int defaultvalue) {
        try {
            return Integer.parseInt(this.getProperty(property, Integer.toString(defaultvalue)));
        }
        catch (final NumberFormatException nfe) {
            return defaultvalue;
        }
    }
    
    public boolean getProperty(final String property, final boolean defaultvalue) {
        try {
            return Boolean.parseBoolean(this.getProperty(property, Boolean.toString(defaultvalue)));
        }
        catch (final NumberFormatException nfe) {
            return defaultvalue;
        }
    }
    
    public String getProperty(final String property, final String defaultvalue) {
        final String value = this.propertyMap.get(property);
        if (value == null) {
            this.setProperty(property, defaultvalue);
            return defaultvalue;
        }
        return value;
    }
    
    public String getProperty(final String property) {
        return this.propertyMap.get(property);
    }
}
