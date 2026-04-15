// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg.file1132;

import java.util.Arrays;
import java.io.BufferedWriter;
import java.io.IOException;

public abstract class ConfigEntrySerializer<T extends IConfigEntry>
{
    public final String type;
    
    public ConfigEntrySerializer(final String type) {
        if (Configuration.serializers.get(type) != null) {
            throw new IllegalArgumentException("Duplicate config serializer for key '" + type + "'!");
        }
        Configuration.serializers.put(type, this);
        this.type = type;
    }
    
    public abstract T read(final Configuration p0, final ReaderHelper p1, final int p2) throws IOException;
    
    public abstract void write(final Configuration p0, final BufferedWriter p1, final T p2, final int p3) throws IOException;
    
    protected void writeComment(final BufferedWriter writer, final String comment, final int indents) throws IOException {
        final String[] split;
        final String[] commentLines = split = comment.split("\n");
        for (final String ln : split) {
            this.writeIndents(writer, indents);
            writer.write("# " + ln + "\n");
        }
    }
    
    protected void writeIndents(final BufferedWriter writer, final int indents) throws IOException {
        final char[] write = new char[indents];
        Arrays.fill(write, ' ');
        writer.write(write);
    }
}
