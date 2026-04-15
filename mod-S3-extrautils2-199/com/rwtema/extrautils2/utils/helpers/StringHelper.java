// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import javax.annotation.Nullable;
import javax.annotation.Nonnegative;
import java.text.NumberFormat;
import java.util.Locale;
import gnu.trove.map.hash.TIntIntHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.LinkedHashMap;

public class StringHelper
{
    private static final LinkedHashMap<String, Integer> roman_numerals;
    
    public static String capitalizeProp(final String s) {
        final StringBuilder builder = new StringBuilder();
        final String[] split = s.split("[\\s_-]+");
        for (int i = 0; i < split.length; ++i) {
            if (i > 0) {
                builder.append(" ");
            }
            builder.append(capFirst(split[i], true));
        }
        return builder.toString();
    }
    
    public static String capFirst(final String s) {
        return capFirst(s, false);
    }
    
    public static String capFirst(final String s, final boolean lowerCaseRest) {
        if (s == null) {
            return null;
        }
        final int n = s.length();
        if (n == 0) {
            return s;
        }
        if (n == 1) {
            return s.toUpperCase();
        }
        return s.substring(0, 1).toUpperCase() + (lowerCaseRest ? s.substring(1).toLowerCase() : s.substring(1));
    }
    
    public static String sepWords(final String input) {
        final StringBuilder builder = new StringBuilder();
        boolean prevWasWhiteSpace = true;
        for (final char c : input.toCharArray()) {
            if (Character.isWhitespace(c) || c == '_') {
                prevWasWhiteSpace = true;
            }
            else {
                if (Character.isUpperCase(c) && !prevWasWhiteSpace) {
                    builder.append(" ");
                }
                prevWasWhiteSpace = false;
            }
            builder.append(c);
        }
        return builder.toString();
    }
    
    public static String toRomanNumeral(final int num) {
        int i = num;
        final StringBuilder builder = new StringBuilder();
        for (final Map.Entry<String, Integer> entry : StringHelper.roman_numerals.entrySet()) {
            final int value = entry.getValue();
            for (int mathes = i / value, j = 0; j < mathes; ++j) {
                builder.append(entry.getKey());
            }
            i %= value;
        }
        return builder.toString();
    }
    
    public static ArrayList<String> formatTabsToTableSpaced(final ArrayList<String> strings) {
        final TIntIntHashMap lens = new TIntIntHashMap(10, 0.5f, 0, 0);
        for (final String string : strings) {
            final String[] split = string.split("\t");
            for (int i = 0; i < split.length; ++i) {
                final int n = split[i].length();
                if (lens.get(i) < n) {
                    lens.put(i, n);
                }
            }
        }
        int n2 = 0;
        for (int j = 0; j < lens.size(); ++j) {
            n2 += lens.get(j) + 2;
            lens.put(j, n2);
        }
        final ArrayList<String> result = new ArrayList<String>();
        for (final String string2 : strings) {
            final StringBuilder builder = new StringBuilder();
            final String[] split2 = string2.split("\t");
            for (int k = 0; k < split2.length; ++k) {
                builder.append(split2[k]);
                n2 = lens.get(k);
                while (builder.length() < n2) {
                    builder.append(" ");
                }
            }
            result.add(builder.toString());
        }
        return result;
    }
    
    public static String niceFormat(final double v) {
        String format;
        if (v == (int)v) {
            format = String.format(Locale.ENGLISH, "%d", (int)v);
        }
        else {
            format = String.format(Locale.ENGLISH, "%.2f", v);
        }
        return format;
    }
    
    public static String erasePrefix(final String string, final String prefix) {
        if (string.startsWith(prefix)) {
            return string.substring(prefix.length());
        }
        return string;
    }
    
    public static String formatPercent(final double v) {
        return NumberFormat.getPercentInstance(Locale.UK).format(v);
    }
    
    public static String format(final int number) {
        return NumberFormat.getInstance(Locale.UK).format(number);
    }
    
    public static String format(final double number) {
        return NumberFormat.getInstance(Locale.UK).format(number);
    }
    
    public static String format(final float number) {
        return NumberFormat.getInstance(Locale.UK).format(number);
    }
    
    public static String formatDurationSeconds(@Nonnegative final long ticks, final boolean incExtras) {
        final long t = ticks % 20L;
        final long s = ticks % 1200L / 20L;
        final long m = ticks % 72000L / 1200L;
        final long h = ticks % 1728000L / 72000L;
        final long d = ticks / 1728000L;
        final StringBuilder builder = new StringBuilder();
        boolean flag = d > 0L;
        if (flag) {
            builder.append(d).append("d");
        }
        flag |= (h > 0L);
        if (h > 0L || (incExtras && flag)) {
            builder.append(h).append("h");
        }
        flag |= (m > 0L);
        if (m > 0L || (incExtras && flag)) {
            builder.append(m).append("m");
        }
        if (s > 0L || t > 0L || incExtras) {
            if (t == 0L && !incExtras) {
                builder.append(s).append("s");
            }
            else {
                builder.append(String.format("%.2f", s + t / 20.0f)).append("s");
            }
        }
        return builder.toString();
    }
    
    public static boolean isBlank(@Nullable final String s) {
        return s == null || s.trim().isEmpty();
    }
    
    static {
        (roman_numerals = new LinkedHashMap<String, Integer>()).put("M", 1000);
        StringHelper.roman_numerals.put("CM", 900);
        StringHelper.roman_numerals.put("D", 500);
        StringHelper.roman_numerals.put("CD", 400);
        StringHelper.roman_numerals.put("C", 100);
        StringHelper.roman_numerals.put("XC", 90);
        StringHelper.roman_numerals.put("L", 50);
        StringHelper.roman_numerals.put("XL", 40);
        StringHelper.roman_numerals.put("X", 10);
        StringHelper.roman_numerals.put("IX", 9);
        StringHelper.roman_numerals.put("V", 5);
        StringHelper.roman_numerals.put("IV", 4);
        StringHelper.roman_numerals.put("I", 1);
    }
}
