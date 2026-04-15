// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.util;

import java.util.ArrayList;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.type.natives.IJavaMethod;
import java.util.List;
import java.util.Iterator;

public class StringUtil
{
    private StringUtil() {
    }
    
    public static String join(final String[] values, final String separator) {
        final StringBuilder result = new StringBuilder();
        boolean first = true;
        for (final String value : values) {
            if (first) {
                first = false;
            }
            else {
                result.append(separator);
            }
            result.append(value);
        }
        return result.toString();
    }
    
    public static String join(final Iterable<String> values, final String separator) {
        final StringBuilder result = new StringBuilder();
        boolean first = true;
        for (final String value : values) {
            if (first) {
                first = false;
            }
            else {
                result.append('.');
            }
            result.append(value);
        }
        return result.toString();
    }
    
    public static String methodMatchingError(final List<IJavaMethod> methods, final Expression... arguments) {
        if (methods.isEmpty()) {
            return "§cno method with that name available";
        }
        final StringBuilder message = new StringBuilder();
        if (methods.size() == 1) {
            message.append("a method ");
        }
        else {
            message.append(methods.size()).append(" methods ");
        }
        message.append("available but §4none§r matches the parameters (");
        boolean first = true;
        for (final Expression value : arguments) {
            if (first) {
                first = false;
            }
            else {
                message.append(", ");
            }
            message.append(value.getType().toString());
        }
        message.append(")");
        message.append("\nThis is §ousually§r an error in your script, not in the mod");
        for (final IJavaMethod meth : methods) {
            message.append(meth.getErrorDescription());
        }
        return message.toString();
    }
    
    public static String[] split(final String value, final char delimiter) {
        if (value == null) {
            return null;
        }
        final ArrayList<String> result = new ArrayList<String>();
        int start = 0;
        for (int i = 0; i < value.length(); ++i) {
            if (value.charAt(i) == delimiter) {
                result.add(value.substring(start, i));
                start = i + 1;
            }
        }
        result.add(value.substring(start));
        return result.toArray(new String[result.size()]);
    }
    
    public static String[] splitParagraphs(final String value) {
        final String[] lines = split(value, '\n');
        for (int i = 0; i < lines.length; ++i) {
            lines[i] = lines[i].trim();
        }
        final ArrayList<String> output = new ArrayList<String>();
        StringBuilder current = new StringBuilder();
        for (final String line : lines) {
            if (line.length() == 0) {
                if (current.length() > 0) {
                    output.add(current.toString());
                    current = new StringBuilder();
                }
            }
            else {
                current.append(' ').append(line);
            }
        }
        if (current.length() > 0) {
            output.add(current.toString());
        }
        return output.toArray(new String[output.size()]);
    }
    
    public static String unescapeString(String oldstr) {
        if ((oldstr.charAt(0) == '\"' && oldstr.charAt(oldstr.length() - 1) == '\"') || oldstr.charAt(0) != '\'' || oldstr.charAt(oldstr.length() - 1) != '\'') {}
        oldstr = oldstr.substring(1, oldstr.length() - 1);
        final StringBuilder newstr = new StringBuilder(oldstr.length());
        boolean saw_backslash = false;
        for (int i = 0; i < oldstr.length(); ++i) {
            int cp = oldstr.codePointAt(i);
            if (oldstr.codePointAt(i) > 65535) {
                ++i;
            }
            if (!saw_backslash) {
                if (cp == 92) {
                    saw_backslash = true;
                }
                else {
                    newstr.append(Character.toChars(cp));
                }
            }
            else {
                switch (cp) {
                    case 92: {
                        newstr.append('\\');
                        break;
                    }
                    case 114: {
                        newstr.append('\r');
                        break;
                    }
                    case 110: {
                        newstr.append('\n');
                        break;
                    }
                    case 102: {
                        newstr.append('\f');
                        break;
                    }
                    case 98: {
                        newstr.append("\\b");
                        break;
                    }
                    case 116: {
                        newstr.append('\t');
                        break;
                    }
                    case 97: {
                        newstr.append('\u0007');
                        break;
                    }
                    case 101: {
                        newstr.append('\u001b');
                        break;
                    }
                    case 34:
                    case 39: {
                        newstr.append(Character.toChars(cp));
                        break;
                    }
                    case 99: {
                        if (++i == oldstr.length()) {}
                        cp = oldstr.codePointAt(i);
                        if (cp > 127) {}
                        newstr.append(Character.toChars(cp ^ 0x40));
                        break;
                    }
                    case 49:
                    case 50:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57: {
                        --i;
                    }
                    case 48: {
                        if (i + 1 == oldstr.length()) {
                            newstr.append(Character.toChars(0));
                            break;
                        }
                        ++i;
                        int digits = 0;
                        for (int j = 0; j <= 2; ++j) {
                            if (i + j == oldstr.length()) {
                                break;
                            }
                            final int ch = oldstr.charAt(i + j);
                            if (ch < 48) {
                                break;
                            }
                            if (ch > 55) {
                                break;
                            }
                            ++digits;
                        }
                        if (digits == 0) {
                            --i;
                            newstr.append('\0');
                            break;
                        }
                        int value = 0;
                        try {
                            value = Integer.parseInt(oldstr.substring(i, i + digits), 8);
                        }
                        catch (final NumberFormatException ex) {}
                        newstr.append(Character.toChars(value));
                        i += digits - 1;
                        break;
                    }
                    case 120: {
                        if (i + 2 > oldstr.length()) {}
                        ++i;
                        boolean saw_brace = false;
                        if (oldstr.charAt(i) == '{') {
                            ++i;
                            saw_brace = true;
                        }
                        int j;
                        for (j = 0; j < 8; ++j) {
                            if (!saw_brace && j == 2) {
                                break;
                            }
                            final int ch = oldstr.charAt(i + j);
                            if (ch > 127) {}
                            if (saw_brace && ch == 125) {
                                break;
                            }
                            if ((ch >= 48 && ch <= 57) || (ch >= 97 && ch <= 102) || ch < 65 || ch > 70) {}
                        }
                        if (j == 0) {}
                        int value = 0;
                        try {
                            value = Integer.parseInt(oldstr.substring(i, i + j), 16);
                        }
                        catch (final NumberFormatException ex2) {}
                        newstr.append(Character.toChars(value));
                        if (saw_brace) {
                            ++j;
                        }
                        i += j - 1;
                        break;
                    }
                    case 117: {
                        if (i + 4 > oldstr.length()) {}
                        ++i;
                        int k;
                        for (k = 0; k < 4; ++k) {
                            if (oldstr.charAt(i + k) > '\u007f') {}
                        }
                        int value2 = 0;
                        try {
                            value2 = Integer.parseInt(oldstr.substring(i, i + k), 16);
                        }
                        catch (final NumberFormatException ex3) {}
                        newstr.append(Character.toChars(value2));
                        i += k - 1;
                        break;
                    }
                    case 85: {
                        if (i + 8 > oldstr.length()) {}
                        ++i;
                        int k;
                        for (k = 0; k < 8; ++k) {
                            if (oldstr.charAt(i + k) > '\u007f') {}
                        }
                        int value2 = 0;
                        try {
                            value2 = Integer.parseInt(oldstr.substring(i, i + k), 16);
                        }
                        catch (final NumberFormatException ex4) {}
                        newstr.append(Character.toChars(value2));
                        i += k - 1;
                        break;
                    }
                    default: {
                        newstr.append('\\');
                        newstr.append(Character.toChars(cp));
                        break;
                    }
                }
                saw_backslash = false;
            }
        }
        if (saw_backslash) {
            newstr.append('\\');
        }
        return newstr.toString();
    }
    
    private static String uniplus(final String s) {
        if (s.length() == 0) {
            return "";
        }
        final StringBuilder sb = new StringBuilder(2 + 3 * s.length());
        sb.append("U+");
        for (int i = 0; i < s.length(); ++i) {
            sb.append(String.format("%X", s.codePointAt(i)));
            if (s.codePointAt(i) > 65535) {
                ++i;
            }
            if (i + 1 < s.length()) {
                sb.append(".");
            }
        }
        return sb.toString();
    }
    
    public static String capitalize(final String string) {
        return string.substring(0, 1).toUpperCase() + string.substring(1);
    }
}
