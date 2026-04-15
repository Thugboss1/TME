// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.utils;

import java.util.Objects;
import java.util.Iterator;
import java.util.stream.Stream;

public class Joiner
{
    public static final Joiner NEW_LINE;
    private final String splitter;
    private boolean skipNull;
    
    public Joiner(final String splitter) {
        this.skipNull = false;
        this.splitter = splitter;
    }
    
    public static Joiner on(final String between) {
        return new Joiner(between);
    }
    
    public static Joiner on(final String between, final boolean skipNull) {
        final Joiner j = on(between);
        j.skipNull = skipNull;
        return j;
    }
    
    public String join(final Iterable<?> join) {
        return this.join(join.iterator());
    }
    
    public String join(final Stream<?> join) {
        return this.join(join.iterator());
    }
    
    public String join(final Iterator<?> join) {
        final StringBuilder b = new StringBuilder();
        while (join.hasNext()) {
            final Object o = join.next();
            if (this.skipNull && o == null) {
                continue;
            }
            final boolean more = join.hasNext();
            b.append(Objects.toString(o));
            if (!more) {
                continue;
            }
            b.append(this.splitter);
        }
        return b.toString();
    }
    
    public String[] split(final String par) {
        return par.split(this.splitter);
    }
    
    static {
        NEW_LINE = on("\n");
    }
}
