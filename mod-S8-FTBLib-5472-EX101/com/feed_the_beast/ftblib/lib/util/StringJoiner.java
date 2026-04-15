// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util;

import java.util.Iterator;
import java.util.Collection;
import java.util.function.Function;

public abstract class StringJoiner
{
    private static final Function<Object, String> DEFAULT_STRING_GETTER;
    
    public static StringJoiner with(final String string) {
        if (string.isEmpty()) {
            return WithString.WITH_NOTHING;
        }
        if (string.length() == 1) {
            return with(string.charAt(0));
        }
        if (string.equals(WithString.WITH_COMMA_AND_SPACE.s)) {
            return WithString.WITH_COMMA_AND_SPACE;
        }
        return new WithString(string);
    }
    
    public static StringJoiner with(final char character) {
        switch (character) {
            case ',': {
                return WithChar.WITH_COMMA;
            }
            case '.': {
                return WithChar.WITH_PERIOD;
            }
            case ' ': {
                return WithChar.WITH_SPACE;
            }
            default: {
                return new WithChar(character);
            }
        }
    }
    
    public static StringJoiner properties() {
        return new PropertiesJoiner();
    }
    
    protected abstract void append(final StringBuilder p0);
    
    public String joinObjects(final Object... objects) {
        if (objects.length == 0) {
            return "";
        }
        if (objects.length == 1) {
            return String.valueOf(objects[0]);
        }
        final StringBuilder builder = new StringBuilder();
        boolean first = true;
        for (final Object object : objects) {
            if (first) {
                first = false;
            }
            else {
                this.append(builder);
            }
            builder.append(object);
        }
        return builder.toString();
    }
    
    public String joinStrings(final String[] strings, final int start, final int end) {
        if (strings.length == 0) {
            return "";
        }
        if (strings.length == 1 && start == 0) {
            return strings[0];
        }
        final StringBuilder builder = new StringBuilder();
        for (int i = start; i < end; ++i) {
            if (i > start) {
                this.append(builder);
            }
            builder.append(strings[i]);
        }
        return builder.toString();
    }
    
    public String joinStrings(final String[] strings) {
        return this.joinStrings(strings, 0, strings.length);
    }
    
    public <T> String join(final Iterable<T> objects, final Function<T, String> stringGetter) {
        if (objects instanceof Collection) {
            final Collection<T> c = (Collection)objects;
            if (c.isEmpty()) {
                return "";
            }
            if (c.size() == 1) {
                return stringGetter.apply(c.iterator().next());
            }
        }
        final StringBuilder builder = new StringBuilder();
        boolean first = true;
        for (final T object : objects) {
            if (first) {
                first = false;
            }
            else {
                this.append(builder);
            }
            builder.append(stringGetter.apply(object));
        }
        return builder.toString();
    }
    
    public String join(final Iterable iterable) {
        return this.join(iterable, StringJoiner.DEFAULT_STRING_GETTER);
    }
    
    static {
        DEFAULT_STRING_GETTER = String::valueOf;
    }
    
    private static class WithString extends StringJoiner
    {
        private static final WithString WITH_NOTHING;
        private static final WithString WITH_COMMA_AND_SPACE;
        private final String s;
        
        private WithString(final String _s) {
            this.s = _s;
        }
        
        @Override
        protected void append(final StringBuilder builder) {
            builder.append(this.s);
        }
        
        static {
            WITH_NOTHING = new WithString("");
            WITH_COMMA_AND_SPACE = new WithString(", ");
        }
    }
    
    private static class WithChar extends StringJoiner
    {
        private static final WithChar WITH_COMMA;
        private static final WithChar WITH_PERIOD;
        private static final WithChar WITH_SPACE;
        private final char c;
        
        private WithChar(final char _c) {
            this.c = _c;
        }
        
        @Override
        protected void append(final StringBuilder builder) {
            builder.append(this.c);
        }
        
        static {
            WITH_COMMA = new WithChar(',');
            WITH_PERIOD = new WithChar('.');
            WITH_SPACE = new WithChar(' ');
        }
    }
    
    private static class PropertiesJoiner extends StringJoiner
    {
        private int index;
        
        private PropertiesJoiner() {
            this.index = 0;
        }
        
        @Override
        protected void append(final StringBuilder builder) {
            if (this.index % 2 == 0) {
                builder.append(", ");
            }
            else {
                builder.append('=');
            }
            ++this.index;
        }
    }
}
