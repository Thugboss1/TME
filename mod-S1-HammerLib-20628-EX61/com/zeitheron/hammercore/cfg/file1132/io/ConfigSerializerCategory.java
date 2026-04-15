// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg.file1132.io;

import java.util.Arrays;
import com.zeitheron.hammercore.cfg.file1132.ReaderHelper;
import java.io.IOException;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.zeitheron.hammercore.cfg.file1132.IConfigEntry;
import java.util.List;
import java.io.BufferedWriter;
import com.zeitheron.hammercore.cfg.file1132.Configuration;
import com.zeitheron.hammercore.cfg.file1132.ConfigEntrySerializer;

public final class ConfigSerializerCategory extends ConfigEntrySerializer<ConfigEntryCategory>
{
    public ConfigSerializerCategory() {
        super("C");
    }
    
    @Override
    public void write(final Configuration config, final BufferedWriter writer, final ConfigEntryCategory entry, final int indents) throws IOException {
        if (entry.getDescription() != null) {
            this.writeComment(writer, entry.getDescription() + "\n", indents);
        }
        this.writeIndents(writer, indents);
        writer.write("+" + this.type + ":" + entry.getName() + "={\n");
        for (final IConfigEntry e : entry.entries.values().stream().sorted((a, b) -> a.getName().compareTo(b.getName())).collect((Collector<? super IConfigEntry, ?, List<? super IConfigEntry>>)Collectors.toList())) {
            final ConfigEntrySerializer s = e.getSerializer();
            s.write(config, writer, e, indents + 2);
        }
        this.writeIndents(writer, indents);
        writer.write("}\n\n");
    }
    
    @Override
    public ConfigEntryCategory read(final Configuration config, final ReaderHelper reader, final int indents) throws IOException {
        final ConfigEntryCategory cat = new ConfigEntryCategory(config);
        reader.until('+', true);
        if (reader.eat(this.type, true) && reader.eat(':', true)) {
            final String name = reader.until('=', true);
            if (reader.eat('{', true)) {
                cat.name = name;
                final char[] ics = new char[indents + 2];
                Arrays.fill(ics, ' ');
                ics[0] = '\n';
                ics[indents + 1] = '}';
                String sub = reader.getRest();
                sub = sub.substring(0, sub.indexOf("\n}"));
                final int il = sub.length();
                sub = sub.replaceAll("\n  ", "\n");
                final ReaderHelper child = new ReaderHelper(sub);
                while (true) {
                    final int pos = child.push();
                    child.until('+', true);
                    if (child.currentLine().contains("#")) {
                        child.until('\n', true);
                    }
                    else {
                        final String c = child.until(':', true);
                        final ConfigEntrySerializer<?> s = Configuration.getSerializers().get(c);
                        child.pop(pos);
                        if (s == null) {
                            break;
                        }
                        final IConfigEntry e = (IConfigEntry)s.read(config, child, indents + 2);
                        if (e == null || e.getName() == null) {
                            break;
                        }
                        cat.entries.put(e.getName(), e);
                    }
                }
                reader.pop(reader.push() + il);
            }
        }
        return cat;
    }
}
