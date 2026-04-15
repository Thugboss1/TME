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

public class ConfigSerializerDouble extends ConfigEntrySerializer<ConfigEntryDouble>
{
    public ConfigSerializerDouble() {
        super("D");
    }
    
    @Override
    public void write(final Configuration config, final BufferedWriter writer, final ConfigEntryDouble entry, final int indents) throws IOException {
        if (entry.getDescription() != null) {
            this.writeComment(writer, entry.getDescription() + " (Default: " + entry.initialValue + ", Range: [" + entry.min + ";" + entry.max + "])", indents);
        }
        this.writeIndents(writer, indents);
        writer.write("+" + this.type + ":" + entry.getSerializedName() + "=" + entry.getValue() + "\n\n");
    }
    
    @Override
    public ConfigEntryDouble read(final Configuration config, final ReaderHelper reader, final int indents) throws IOException {
        final ConfigEntryDouble lnt = new ConfigEntryDouble(config, null);
        reader.until('+', true);
        if (reader.eat(this.type, true) && reader.eat(':', true)) {
            final String name = reader.until('=', true);
            String value = reader.getRest();
            if (value.contains("\n")) {
                value = value.substring(0, value.indexOf(10));
            }
            lnt.name = name;
            try {
                lnt.value = Math.max(lnt.min, Math.min(lnt.max, Double.parseDouble(value)));
            }
            catch (final NumberFormatException nfe) {
                lnt.value = null;
            }
        }
        return lnt;
    }
}
