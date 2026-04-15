// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg.file1132.io;

import com.zeitheron.hammercore.cfg.file1132.IConfigEntry;
import java.math.BigDecimal;
import com.zeitheron.hammercore.cfg.file1132.ReaderHelper;
import java.io.IOException;
import java.io.BufferedWriter;
import com.zeitheron.hammercore.cfg.file1132.Configuration;
import com.zeitheron.hammercore.cfg.file1132.ConfigEntrySerializer;

public class ConfigSerializerBigDecimal extends ConfigEntrySerializer<ConfigEntryBigDecimal>
{
    public ConfigSerializerBigDecimal() {
        super("BD");
    }
    
    @Override
    public void write(final Configuration config, final BufferedWriter writer, final ConfigEntryBigDecimal entry, final int indents) throws IOException {
        if (entry.getDescription() != null) {
            String range;
            if (entry.min != null) {
                range = "[" + entry.min + ";";
            }
            else {
                range = "(-Inf;";
            }
            if (entry.max != null) {
                range = range + entry.max + "]";
            }
            else {
                range += "+Inf)";
            }
            this.writeComment(writer, entry.getDescription() + " (Default: " + entry.initialValue + ", Range: " + range + ")", indents);
        }
        this.writeIndents(writer, indents);
        writer.write("+" + this.type + ":" + entry.getSerializedName() + "=" + entry.getValue() + "\n\n");
    }
    
    @Override
    public ConfigEntryBigDecimal read(final Configuration config, final ReaderHelper reader, final int indents) throws IOException {
        final ConfigEntryBigDecimal lnt = new ConfigEntryBigDecimal(config, null);
        reader.until('+', true);
        if (reader.eat(this.type, true) && reader.eat(':', true)) {
            final String name = reader.until('=', true);
            String value = reader.getRest();
            if (value.contains("\n")) {
                value = value.substring(0, value.indexOf(10));
            }
            lnt.name = name;
            try {
                lnt.value = new BigDecimal(value);
                if (lnt.min != null) {
                    lnt.value = lnt.value.max(lnt.min);
                }
                if (lnt.max != null) {
                    lnt.value = lnt.value.min(lnt.max);
                }
            }
            catch (final NumberFormatException nfe) {
                lnt.value = null;
            }
        }
        return lnt;
    }
}
