// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg.file1132.io;

import com.zeitheron.hammercore.cfg.file1132.IConfigEntry;
import com.zeitheron.hammercore.cfg.file1132.ReaderHelper;
import java.io.IOException;
import java.io.BufferedWriter;
import com.zeitheron.hammercore.cfg.file1132.Configuration;
import com.zeitheron.hammercore.cfg.file1132.ConfigEntrySerializer;

public class ConfigSerializerBoolean extends ConfigEntrySerializer<ConfigEntryBoolean>
{
    public ConfigSerializerBoolean() {
        super("B");
    }
    
    @Override
    public void write(final Configuration config, final BufferedWriter writer, final ConfigEntryBoolean entry, final int indents) throws IOException {
        if (entry.getDescription() != null) {
            this.writeComment(writer, entry.getDescription() + " (Default: " + entry.initialValue + ")", indents);
        }
        this.writeIndents(writer, indents);
        writer.write("+" + this.type + ":" + entry.getSerializedName() + "=" + entry.getValue() + "\n\n");
    }
    
    @Override
    public ConfigEntryBoolean read(final Configuration config, final ReaderHelper reader, final int indents) throws IOException {
        final ConfigEntryBoolean lnt = new ConfigEntryBoolean(config, null);
        reader.until('+', true);
        if (reader.eat(this.type, true) && reader.eat(':', true)) {
            final String name = reader.until('=', true);
            String value = reader.getRest();
            if (value.contains("\n")) {
                value = value.substring(0, value.indexOf(10));
            }
            lnt.name = name;
            try {
                lnt.value = Boolean.parseBoolean(value);
            }
            catch (final NumberFormatException nfe) {
                lnt.value = null;
            }
        }
        return lnt;
    }
}
