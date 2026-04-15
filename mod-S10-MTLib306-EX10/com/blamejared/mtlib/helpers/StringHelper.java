// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.mtlib.helpers;

import java.util.Iterator;
import java.util.Collection;
import java.util.ListIterator;
import java.util.List;

public class StringHelper
{
    public static List<String> toLowerCase(final List<String> stringList) {
        final ListIterator<String> iterator = stringList.listIterator();
        while (iterator.hasNext()) {
            iterator.set(iterator.next().toLowerCase());
        }
        return stringList;
    }
    
    public static String join(final Collection<String> list, String conjunction) {
        final StringBuilder sb = new StringBuilder();
        if (conjunction == null) {
            conjunction = ", ";
        }
        if (list != null && !list.isEmpty()) {
            for (final String string : list) {
                sb.append(string).append(conjunction);
            }
            sb.setLength(sb.length() - conjunction.length());
        }
        return sb.toString();
    }
    
    public static String wildcardToRegex(final String expression) {
        if (expression == null) {
            return null;
        }
        final StringBuilder sb = new StringBuilder();
        sb.append('^');
        for (int i = 0; i < expression.length(); ++i) {
            final char c = expression.charAt(i);
            switch (c) {
                case '*': {
                    sb.append(".*");
                    break;
                }
                case '?': {
                    sb.append('.');
                    break;
                }
                case '$':
                case '(':
                case ')':
                case '.':
                case '[':
                case '\\':
                case ']':
                case '^':
                case '{':
                case '|':
                case '}': {
                    sb.append('\\').append(c);
                    break;
                }
                default: {
                    sb.append(c);
                    break;
                }
            }
        }
        sb.append('$');
        return sb.toString();
    }
}
