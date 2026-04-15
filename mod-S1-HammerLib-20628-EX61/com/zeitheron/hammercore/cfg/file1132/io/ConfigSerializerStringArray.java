// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg.file1132.io;

import com.zeitheron.hammercore.cfg.file1132.IConfigEntry;
import java.util.Arrays;
import com.zeitheron.hammercore.cfg.file1132.ReaderHelper;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import java.io.BufferedWriter;
import com.zeitheron.hammercore.cfg.file1132.Configuration;
import com.zeitheron.hammercore.cfg.file1132.ConfigEntrySerializer;

public final class ConfigSerializerStringArray extends ConfigEntrySerializer<ConfigEntryStringArray>
{
    public ConfigSerializerStringArray() {
        super("SA");
    }
    
    @Override
    public void write(final Configuration config, final BufferedWriter writer, final ConfigEntryStringArray entry, final int indents) throws IOException {
        if (entry.getDescription() != null) {
            final List<String> strings = new ArrayList<String>();
            for (final String k : entry.initialValue) {
                strings.add("\"" + k + "\"");
            }
            this.writeComment(writer, entry.getDescription() + " (Default: " + strings + ")", indents);
        }
        this.writeIndents(writer, indents);
        writer.write("+" + this.type + ":" + entry.getSerializedName() + "=[\n");
        for (final String e : entry.value) {
            int i = 0;
            for (final String s : e.split("\n")) {
                this.writeIndents(writer, indents + ((i < 1) ? 2 : 0));
                writer.write(s + "\n");
                ++i;
            }
        }
        this.writeIndents(writer, indents);
        writer.write("]\n\n");
    }
    
    @Override
    public ConfigEntryStringArray read(final Configuration config, final ReaderHelper reader, final int indents) throws IOException {
        final ConfigEntryStringArray cat = new ConfigEntryStringArray(config, null);
        reader.until('+', true);
        if (reader.eat(this.type, true) && reader.eat(':', true)) {
            final String name = reader.until('=', true);
            if (reader.eat('[', true)) {
                cat.name = name;
                final char[] ics = new char[indents + 2];
                Arrays.fill(ics, ' ');
                ics[0] = '\n';
                ics[indents + 1] = ']';
                String sub;
                for (sub = reader.getRest(), sub = sub.substring(0, sub.indexOf("\n]")); sub.startsWith("\n") || sub.startsWith(" "); sub = sub.substring(1)) {}
                final int il = sub.length();
                cat.value = sub.split("\n  ");
                reader.pop(reader.push() + il);
            }
        }
        return cat;
    }
}
