// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

public class Chars
{
    @Deprecated
    public static final char POWER_OF_TWO = '²';
    @Deprecated
    public static final char POWER_OF_THREE = '³';
    public static final char DEGREE_SIGN = '°';
    public static final char RHO = '\u03c1';
    public static final char SQRT = '\u221a';
    public static final char PI = '\u1d28';
    public static final char PSI = '\u1d2a';
    public static final char SECTION_SIGN = '§';
    public static final char PLUS_MINUS_SIGN = '±';
    public static final char MICRO_SIGN = 'µ';
    public static final char MULTIPLICATION_SIGN = '\u00d7';
    public static final char DIVISION_SIGN = '\u00f7';
    public static final char BULLET = '\u2022';
    public static final char INFINITY = '\u221e';
    public static final char INTERSECTION = '\u2229';
    public static final char ALMOST_EQUAL_TO = '\u2248';
    public static final char NOT_EQUAL_TO = '\u2260';
    public static final char IDENTICAL_TO = '\u2261';
    public static final char LESS_EQUAL_TO = '\u2264';
    public static final char GREATER_EQUAL_TO = '\u2265';
    public static final char BLACK_UP_POINTING_TRIANLE = '\u25b2';
    public static final char BLACK_RIGHT_POINTING_TRIANGLE = '\u25ba';
    public static final char BLACK_DOWN_POINTING_TRIANGLE = '\u25bc';
    public static final char BLACK_LEFT_POINTING_TRIANGLE = '\u25c4';
    public static final char BLACK_CIRCLE = '\u25cf';
    public static final char SUPERSCRIPT_0 = '\u2070';
    public static final char SUPERSCRIPT_1 = '¹';
    public static final char SUPERSCRIPT_2 = '²';
    public static final char SUPERSCRIPT_3 = '³';
    public static final char SUPERSCRIPT_4 = '\u2074';
    public static final char SUPERSCRIPT_5 = '\u2075';
    public static final char SUPERSCRIPT_6 = '\u2076';
    public static final char SUPERSCRIPT_7 = '\u2077';
    public static final char SUPERSCRIPT_8 = '\u2078';
    public static final char SUPERSCRIPT_9 = '\u2079';
    public static final char SUPERSCRIPT_MINUS = '\u02c9';
    
    public static String superscript(final long i) {
        String v = i + "";
        final StringBuilder s = new StringBuilder();
        while (!v.isEmpty()) {
            switch (v.charAt(0)) {
                case '0': {
                    s.append('\u2070');
                    break;
                }
                case '1': {
                    s.append('¹');
                    break;
                }
                case '2': {
                    s.append('²');
                    break;
                }
                case '3': {
                    s.append('³');
                    break;
                }
                case '4': {
                    s.append('\u2074');
                    break;
                }
                case '5': {
                    s.append('\u2075');
                    break;
                }
                case '6': {
                    s.append('\u2076');
                    break;
                }
                case '7': {
                    s.append('\u2077');
                    break;
                }
                case '8': {
                    s.append('\u2078');
                    break;
                }
                case '9': {
                    s.append('\u2079');
                    break;
                }
                case '-': {
                    s.append('\u02c9');
                    break;
                }
            }
            v = v.substring(1);
        }
        return s.toString();
    }
}
