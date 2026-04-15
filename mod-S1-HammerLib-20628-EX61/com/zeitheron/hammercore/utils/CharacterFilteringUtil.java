// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import java.util.Collection;
import java.util.HashSet;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class CharacterFilteringUtil
{
    private static final Set<Character> allowedchars;
    public static final char[] NUM_FILTER;
    public static final char[] SYMBOL_FILTER;
    public static final char[] EN_FILTER;
    
    private static List<Character> chars() {
        final List<Character> c = new ArrayList<Character>();
        try {
            final Field[] fields;
            final Field[] fs = fields = CharacterFilteringUtil.class.getFields();
            for (final Field f : fields) {
                if (f.getType().isAssignableFrom(char[].class)) {
                    final char[] array;
                    final char[] charArr = array = (char[])f.get(null);
                    for (final char cs : array) {
                        c.add(cs);
                    }
                }
            }
        }
        catch (final Throwable err) {
            err.printStackTrace();
        }
        return c;
    }
    
    public static boolean charRetained(final char in) {
        return CharacterFilteringUtil.allowedchars.contains(Character.toLowerCase(in)) || CharacterFilteringUtil.allowedchars.contains(Character.toUpperCase(in));
    }
    
    public static String filter(final String input) {
        String otp = "";
        for (int i = 0; i < input.length(); ++i) {
            if (charRetained(input.charAt(i))) {
                otp += input.charAt(i);
            }
        }
        return otp;
    }
    
    static {
        allowedchars = new HashSet<Character>();
        NUM_FILTER = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9' };
        SYMBOL_FILTER = new char[] { '!', '@', '#', '$', '%', '^', '&', '*', '(', ')', '-', '=', '/', '+', '\'', '\\', '\"', ';', '.', ',', ' ', ':', '<', '>', '[', ']', '{', '}', '_' };
        EN_FILTER = new char[] { 'q', 'w', 'e', 'r', 't', 'y', 'u', 'i', 'o', 'p', 'a', 's', 'd', 'f', 'g', 'h', 'j', 'k', 'l', 'z', 'x', 'c', 'v', 'b', 'n', 'm' };
        CharacterFilteringUtil.allowedchars.addAll(chars());
    }
}
