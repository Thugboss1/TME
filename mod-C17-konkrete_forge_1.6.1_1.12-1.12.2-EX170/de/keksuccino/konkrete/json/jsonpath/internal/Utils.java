// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal;

import de.keksuccino.konkrete.json.jsonpath.JsonPathException;
import java.io.StringWriter;
import java.io.IOException;
import java.io.Closeable;
import java.util.Iterator;

public final class Utils
{
    public static String join(final String delimiter, final String wrap, final Iterable<?> objs) {
        final Iterator<?> iter = objs.iterator();
        if (!iter.hasNext()) {
            return "";
        }
        final StringBuilder buffer = new StringBuilder();
        buffer.append(wrap).append(iter.next()).append(wrap);
        while (iter.hasNext()) {
            buffer.append(delimiter).append(wrap).append(iter.next()).append(wrap);
        }
        return buffer.toString();
    }
    
    public static String join(final String delimiter, final Iterable<?> objs) {
        return join(delimiter, "", objs);
    }
    
    public static String concat(final CharSequence... strings) {
        if (strings.length == 0) {
            return "";
        }
        if (strings.length == 1) {
            return strings[0].toString();
        }
        int length = 0;
        int indexOfSingleNonEmptyString = -1;
        for (int i = 0; i < strings.length; ++i) {
            final CharSequence charSequence = strings[i];
            final int len = charSequence.length();
            length += len;
            if (indexOfSingleNonEmptyString != -2 && len > 0) {
                if (indexOfSingleNonEmptyString == -1) {
                    indexOfSingleNonEmptyString = i;
                }
                else {
                    indexOfSingleNonEmptyString = -2;
                }
            }
        }
        if (length == 0) {
            return "";
        }
        if (indexOfSingleNonEmptyString > 0) {
            return strings[indexOfSingleNonEmptyString].toString();
        }
        final StringBuilder sb = new StringBuilder(length);
        for (final CharSequence charSequence2 : strings) {
            sb.append(charSequence2);
        }
        return sb.toString();
    }
    
    public static void closeQuietly(final Closeable closeable) {
        try {
            if (closeable != null) {
                closeable.close();
            }
        }
        catch (final IOException ex) {}
    }
    
    public static String escape(final String str, final boolean escapeSingleQuote) {
        if (str == null) {
            return null;
        }
        final int len = str.length();
        final StringWriter writer = new StringWriter(len * 2);
        for (int i = 0; i < len; ++i) {
            final char ch = str.charAt(i);
            if (ch > '\u0fff') {
                writer.write("\\u" + hex(ch));
            }
            else if (ch > '\u00ff') {
                writer.write("\\u0" + hex(ch));
            }
            else if (ch > '\u007f') {
                writer.write("\\u00" + hex(ch));
            }
            else if (ch < ' ') {
                switch (ch) {
                    case '\b': {
                        writer.write(92);
                        writer.write(98);
                        break;
                    }
                    case '\n': {
                        writer.write(92);
                        writer.write(110);
                        break;
                    }
                    case '\t': {
                        writer.write(92);
                        writer.write(116);
                        break;
                    }
                    case '\f': {
                        writer.write(92);
                        writer.write(102);
                        break;
                    }
                    case '\r': {
                        writer.write(92);
                        writer.write(114);
                        break;
                    }
                    default: {
                        if (ch > '\u000f') {
                            writer.write("\\u00" + hex(ch));
                            break;
                        }
                        writer.write("\\u000" + hex(ch));
                        break;
                    }
                }
            }
            else {
                switch (ch) {
                    case '\'': {
                        if (escapeSingleQuote) {
                            writer.write(92);
                        }
                        writer.write(39);
                        break;
                    }
                    case '\"': {
                        writer.write(92);
                        writer.write(34);
                        break;
                    }
                    case '\\': {
                        writer.write(92);
                        writer.write(92);
                        break;
                    }
                    case '/': {
                        writer.write(92);
                        writer.write(47);
                        break;
                    }
                    default: {
                        writer.write(ch);
                        break;
                    }
                }
            }
        }
        return writer.toString();
    }
    
    public static String unescape(final String str) {
        if (str == null) {
            return null;
        }
        final int len = str.length();
        final StringWriter writer = new StringWriter(len);
        final StringBuilder unicode = new StringBuilder(4);
        boolean hadSlash = false;
        boolean inUnicode = false;
        for (int i = 0; i < len; ++i) {
            final char ch = str.charAt(i);
            if (inUnicode) {
                unicode.append(ch);
                if (unicode.length() != 4) {
                    continue;
                }
                try {
                    final int value = Integer.parseInt(unicode.toString(), 16);
                    writer.write((char)value);
                    unicode.setLength(0);
                    inUnicode = false;
                    hadSlash = false;
                    continue;
                }
                catch (final NumberFormatException nfe) {
                    throw new JsonPathException("Unable to parse unicode value: " + (Object)unicode, nfe);
                }
            }
            if (hadSlash) {
                hadSlash = false;
                switch (ch) {
                    case '\\': {
                        writer.write(92);
                        break;
                    }
                    case '\'': {
                        writer.write(39);
                        break;
                    }
                    case '\"': {
                        writer.write(34);
                        break;
                    }
                    case 'r': {
                        writer.write(13);
                        break;
                    }
                    case 'f': {
                        writer.write(12);
                        break;
                    }
                    case 't': {
                        writer.write(9);
                        break;
                    }
                    case 'n': {
                        writer.write(10);
                        break;
                    }
                    case 'b': {
                        writer.write(8);
                        break;
                    }
                    case 'u': {
                        inUnicode = true;
                        break;
                    }
                    default: {
                        writer.write(ch);
                        break;
                    }
                }
            }
            else if (ch == '\\') {
                hadSlash = true;
            }
            else {
                writer.write(ch);
            }
        }
        if (hadSlash) {
            writer.write(92);
        }
        return writer.toString();
    }
    
    public static String hex(final char ch) {
        return Integer.toHexString(ch).toUpperCase();
    }
    
    public static boolean isEmpty(final CharSequence cs) {
        return cs == null || cs.length() == 0;
    }
    
    static int indexOf(final CharSequence cs, final CharSequence searchChar, final int start) {
        return cs.toString().indexOf(searchChar.toString(), start);
    }
    
    public static <T> T notNull(final T object, final String message) {
        if (object == null) {
            throw new IllegalArgumentException(message);
        }
        return object;
    }
    
    public static <T> T notNull(final T object, final String message, final Object... values) {
        if (object == null) {
            throw new IllegalArgumentException(String.format(message, values));
        }
        return object;
    }
    
    public static void isTrue(final boolean expression, final String message) {
        if (!expression) {
            throw new IllegalArgumentException(message);
        }
    }
    
    public static void onlyOneIsTrue(final String message, final boolean... expressions) {
        if (!onlyOneIsTrueNonThrow(expressions)) {
            throw new IllegalArgumentException(message);
        }
    }
    
    public static boolean onlyOneIsTrueNonThrow(final boolean... expressions) {
        int count = 0;
        for (final boolean expression : expressions) {
            if (expression && ++count > 1) {
                return false;
            }
        }
        return 1 == count;
    }
    
    public static <T extends CharSequence> T notEmpty(final T chars, final String message) {
        if (chars == null || chars.length() == 0) {
            throw new IllegalArgumentException(message);
        }
        return chars;
    }
    
    public static byte[] notEmpty(final byte[] bytes, final String message) {
        if (bytes == null || bytes.length == 0) {
            throw new IllegalArgumentException(message);
        }
        return bytes;
    }
    
    public static <T extends CharSequence> T notEmpty(final T chars, final String message, final Object... values) {
        if (chars == null || chars.length() == 0) {
            throw new IllegalArgumentException(String.format(message, values));
        }
        return chars;
    }
    
    public static String toString(final Object o) {
        if (null == o) {
            return null;
        }
        return o.toString();
    }
    
    private Utils() {
    }
}
