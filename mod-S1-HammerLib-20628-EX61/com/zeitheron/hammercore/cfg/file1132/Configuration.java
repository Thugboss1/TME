// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg.file1132;

import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileInputStream;
import java.util.Objects;
import java.util.HashMap;
import com.zeitheron.hammercore.cfg.file1132.io.ConfigEntryCategory;
import java.io.File;
import com.zeitheron.hammercore.cfg.file1132.io.ConfigSerializerBigDecimal;
import com.zeitheron.hammercore.cfg.file1132.io.ConfigSerializerDouble;
import com.zeitheron.hammercore.cfg.file1132.io.ConfigSerializerFloat;
import com.zeitheron.hammercore.cfg.file1132.io.ConfigSerializerBigInt;
import com.zeitheron.hammercore.cfg.file1132.io.ConfigSerializerLong;
import com.zeitheron.hammercore.cfg.file1132.io.ConfigSerializerInt;
import com.zeitheron.hammercore.cfg.file1132.io.ConfigSerializerStringArray;
import com.zeitheron.hammercore.cfg.file1132.io.ConfigSerializerBoolean;
import com.zeitheron.hammercore.cfg.file1132.io.ConfigSerializerString;
import com.zeitheron.hammercore.cfg.file1132.io.ConfigSerializerCategory;
import java.util.Map;

public class Configuration
{
    static final Map<String, ConfigEntrySerializer<?>> serializers;
    public static final ConfigSerializerCategory SERIALIZER_CATEGORY;
    public static final ConfigSerializerString SERIALIZER_STRING;
    public static final ConfigSerializerBoolean SERIALIZER_BIT;
    public static final ConfigSerializerStringArray SERIALIZER_STRING_ARRAY;
    public static final ConfigSerializerInt SERIALIZER_INT;
    public static final ConfigSerializerLong SERIALIZER_LONG;
    public static final ConfigSerializerBigInt SERIALIZER_BIG_INT;
    public static final ConfigSerializerFloat SERIALIZER_FLOAT;
    public static final ConfigSerializerDouble SERIALIZER_DOUBLE;
    public static final ConfigSerializerBigDecimal SERIALIZER_BIG_DECIMAL;
    public final File config;
    public final Map<String, ConfigEntryCategory> categories;
    String comment;
    boolean changed;
    String hlversion;
    
    public static Map<String, ConfigEntrySerializer<?>> getSerializers() {
        return Configuration.serializers;
    }
    
    public Configuration(final File config) {
        this.categories = new HashMap<String, ConfigEntryCategory>();
        this.config = config;
        this.load();
    }
    
    public boolean hasChanged() {
        return this.changed;
    }
    
    public String getComment() {
        return this.comment;
    }
    
    public void markChanged() {
        this.changed = true;
    }
    
    public ConfigEntryCategory getCategory(final String s) {
        if (!this.categories.containsKey(s)) {
            final ConfigEntryCategory c;
            this.categories.put(s, c = new ConfigEntryCategory(this));
            c.setName(s);
        }
        return this.categories.get(s);
    }
    
    public void setComment(final String comment) {
        if (!Objects.equals(comment, this.comment)) {
            this.comment = comment;
        }
    }
    
    public String getHLVersion() {
        return this.hlversion;
    }
    
    public void load() {
        if (this.config.isFile()) {
            try (final BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(this.config), StandardCharsets.UTF_8))) {
                String r;
                for (r = reader.readLine(); r.startsWith("# "); r = reader.readLine()) {}
                if (!r.startsWith("~ Saved With Hammer Lib ")) {
                    throw new IOException("Config doesn't have version that it was saved with! (" + r + ")");
                }
                final String ver = r.substring(24);
                final StringBuilder lines = new StringBuilder();
                String ln;
                while ((ln = reader.readLine()) != null) {
                    lines.append(ln).append('\n');
                }
                final ReaderHelper rh = new ReaderHelper(lines.toString());
                final Map<String, ConfigEntryCategory> categories = new HashMap<String, ConfigEntryCategory>();
                while (true) {
                    final ConfigEntryCategory cat = Configuration.SERIALIZER_CATEGORY.read(this, rh, 0);
                    if (cat == null || cat.getName() == null) {
                        break;
                    }
                    categories.put(cat.getName(), cat);
                }
                this.hlversion = ver;
                this.categories.clear();
                this.categories.putAll(categories);
            }
            catch (final Throwable ioe) {
                ioe.printStackTrace();
                this.config.renameTo(new File(this.config.getAbsolutePath() + ".errored"));
            }
        }
    }
    
    public void save() {
        try (final BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.config), StandardCharsets.UTF_8))) {
            if (this.comment != null) {
                this.writeComment(writer, this.comment);
            }
            final String version = Loader.instance().getIndexedModList().get("hammercore").getVersion();
            writer.write(String.format("~ Saved With Hammer Lib %s\n\n", version));
            for (final ConfigEntryCategory cat : this.categories.values().stream().sorted((a, b) -> a.getName().compareTo(b.getName())).collect((Collector<? super ConfigEntryCategory, ?, List<? super ConfigEntryCategory>>)Collectors.toList())) {
                Configuration.SERIALIZER_CATEGORY.write(this, writer, cat, 0);
                writer.write(10);
            }
        }
        catch (final IOException ex) {}
        this.changed = false;
    }
    
    protected void writeComment(final BufferedWriter writer, final String comment) throws IOException {
        final String[] split;
        final String[] commentLines = split = comment.split("\n");
        for (final String ln : split) {
            writer.write("# " + ln + "\n");
        }
    }
    
    static {
        serializers = new HashMap<String, ConfigEntrySerializer<?>>();
        SERIALIZER_CATEGORY = new ConfigSerializerCategory();
        SERIALIZER_STRING = new ConfigSerializerString();
        SERIALIZER_BIT = new ConfigSerializerBoolean();
        SERIALIZER_STRING_ARRAY = new ConfigSerializerStringArray();
        SERIALIZER_INT = new ConfigSerializerInt();
        SERIALIZER_LONG = new ConfigSerializerLong();
        SERIALIZER_BIG_INT = new ConfigSerializerBigInt();
        SERIALIZER_FLOAT = new ConfigSerializerFloat();
        SERIALIZER_DOUBLE = new ConfigSerializerDouble();
        SERIALIZER_BIG_DECIMAL = new ConfigSerializerBigDecimal();
    }
}
