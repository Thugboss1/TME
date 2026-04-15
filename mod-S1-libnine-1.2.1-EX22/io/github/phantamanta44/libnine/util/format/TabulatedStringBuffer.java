// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.format;

import java.util.stream.Stream;
import java.util.Arrays;
import java.util.stream.Collector;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.function.Function;
import java.util.List;

public class TabulatedStringBuffer
{
    private final List<StringBuilder> lines;
    private int indentSize;
    private String indent;
    private boolean dirty;
    
    public TabulatedStringBuffer(final List<String> initial) {
        this.indentSize = 0;
        this.indent = "";
        this.dirty = false;
        this.lines = initial.stream().map((Function<? super Object, ?>)StringBuilder::new).collect((Collector<? super Object, ?, List<StringBuilder>>)Collectors.toCollection((Supplier<R>)ArrayList::new));
    }
    
    public TabulatedStringBuffer(final String[] initial) {
        this.indentSize = 0;
        this.indent = "";
        this.dirty = false;
        this.lines = Arrays.stream(initial).map((Function<? super String, ?>)StringBuilder::new).collect((Collector<? super Object, ?, List<StringBuilder>>)Collectors.toCollection((Supplier<R>)ArrayList::new));
    }
    
    public TabulatedStringBuffer(final String initial) {
        this(initial.split("\n"));
    }
    
    public TabulatedStringBuffer() {
        this.indentSize = 0;
        this.indent = "";
        this.dirty = false;
        this.lines = new ArrayList<StringBuilder>();
    }
    
    public TabulatedStringBuffer append(final String text) {
        if (!text.isEmpty()) {
            final String[] newLines = text.split("\n");
            if (this.lines.isEmpty()) {
                this.lines.add(new StringBuilder(this.getIndent()).append(newLines[0]));
            }
            else {
                this.lines.get(this.lines.size() - 1).append(newLines[0]);
            }
            if (newLines.length > 1) {
                for (int i = 1; i < newLines.length; ++i) {
                    this.appendLine(newLines[i]);
                }
            }
        }
        return this;
    }
    
    public TabulatedStringBuffer appendLine(final String line) {
        this.lines.add(new StringBuilder(this.getIndent()).append(line));
        return this;
    }
    
    public TabulatedStringBuffer newLine() {
        this.lines.add(new StringBuilder(this.getIndent()));
        return this;
    }
    
    public TabulatedStringBuffer indent() {
        this.indentSize += 2;
        this.dirty = true;
        return this;
    }
    
    public TabulatedStringBuffer outdent() {
        this.indentSize = Math.max(this.indentSize - 2, 0);
        this.dirty = true;
        return this;
    }
    
    private String getIndent() {
        if (this.dirty) {
            int length = this.indent.length();
            if (this.indentSize > length) {
                final StringBuilder buf = new StringBuilder(this.indent);
                while (length < this.indentSize) {
                    buf.append("  ");
                    length += 2;
                }
                this.indent = buf.toString();
            }
            else {
                this.indent = this.indent.substring(0, this.indentSize);
            }
            this.dirty = false;
        }
        return this.indent;
    }
    
    public Stream<String> getLines() {
        return this.lines.stream().map((Function<? super Object, ? extends String>)StringBuilder::toString);
    }
    
    @Override
    public String toString() {
        return String.join("\n", this.lines);
    }
}
