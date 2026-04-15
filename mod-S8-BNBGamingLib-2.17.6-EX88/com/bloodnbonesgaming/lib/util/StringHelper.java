// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util;

import java.util.ArrayList;
import java.util.List;

public class StringHelper
{
    public static String build(final Object... objects) {
        final StringBuilder builder = new StringBuilder();
        for (final Object object : objects) {
            builder.append(object);
        }
        return builder.toString();
    }
    
    public static String repeat(final char c, final int length) {
        final StringBuilder a = new StringBuilder();
        for (int b = 0; b < length; ++b) {
            a.append(c);
        }
        return a.toString();
    }
    
    public static String[] recursiveBuild(final List<String>[] options, final String delimeter) {
        if (options.length == 0) {
            return new String[0];
        }
        if (options.length == 1) {
            return options[0].toArray(new String[options[0].size()]);
        }
        final List<String>[] smallCopy = new List[options.length - 1];
        System.arraycopy(options, 1, smallCopy, 0, options.length - 1);
        final String[] recursed = recursiveBuild(smallCopy, delimeter);
        final String[] finalArray = new String[recursed.length * options[0].size()];
        for (int i = 0; i < options[0].size(); ++i) {
            for (int j = 0; j < recursed.length; ++j) {
                finalArray[i * recursed.length + j] = options[0].get(i) + delimeter + recursed[j];
            }
        }
        return finalArray;
    }
    
    public static int[] findAllIndexsOf(final String haystack, final String needle) {
        int index = haystack.indexOf(needle);
        final List<Integer> list = new ArrayList<Integer>();
        while (index != -1) {
            list.add(index);
            index = haystack.indexOf(haystack, index + 1);
        }
        if (list.size() > 0) {
            final int[] indexs = new int[list.size()];
            for (int i = 0; i < list.size(); ++i) {
                indexs[i] = list.get(i);
            }
            return indexs;
        }
        return null;
    }
}
