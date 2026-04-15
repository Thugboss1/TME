// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.input;

import java.util.List;
import java.util.Arrays;

public class StringUtils
{
    public static String convertFormatCodes(final String input, final String oldPrefix, final String newPrefix) {
        return input.replaceAll(oldPrefix + "0", newPrefix + "0").replaceAll(oldPrefix + "1", newPrefix + "1").replaceAll(oldPrefix + "2", newPrefix + "2").replaceAll(oldPrefix + "3", newPrefix + "3").replaceAll(oldPrefix + "4", newPrefix + "4").replaceAll(oldPrefix + "5", newPrefix + "5").replaceAll(oldPrefix + "6", newPrefix + "6").replaceAll(oldPrefix + "7", newPrefix + "7").replaceAll(oldPrefix + "8", newPrefix + "8").replaceAll(oldPrefix + "9", newPrefix + "9").replaceAll(oldPrefix + "a", newPrefix + "a").replaceAll(oldPrefix + "b", newPrefix + "b").replaceAll(oldPrefix + "c", newPrefix + "c").replaceAll(oldPrefix + "d", newPrefix + "d").replaceAll(oldPrefix + "e", newPrefix + "e").replaceAll(oldPrefix + "f", newPrefix + "f").replaceAll(oldPrefix + "k", newPrefix + "k").replaceAll(oldPrefix + "l", newPrefix + "l").replaceAll(oldPrefix + "m", newPrefix + "m").replaceAll(oldPrefix + "n", newPrefix + "n").replaceAll(oldPrefix + "o", newPrefix + "o").replaceAll(oldPrefix + "r", newPrefix + "r");
    }
    
    public static String replaceAllExceptOf(final String in, final String replaceWith, final String... keepChars) {
        String s = "";
        final List<String> l = Arrays.asList(keepChars);
        for (int i = 0; i < in.length(); ++i) {
            final char c = in.charAt(i);
            if (l.contains(String.valueOf(c))) {
                s += c;
            }
            else {
                s += replaceWith;
            }
        }
        return s;
    }
    
    public static String[] splitLines(final String in, final String separator) {
        if (!in.contains(separator)) {
            return new String[] { in };
        }
        return in.split(separator);
    }
}
