// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util;

import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Arrays;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.ITextComponent;
import java.util.UUID;
import java.util.List;
import com.feed_the_beast.ftblib.lib.io.Bits;
import net.minecraft.util.IStringSerializable;
import javax.annotation.Nullable;
import java.util.regex.Pattern;
import java.text.DecimalFormat;
import java.util.Map;
import java.util.Comparator;

public class StringUtils
{
    public static final String ALLOWED_TEXT_CHARS = " .-_!@#$%^&*()+=\\/,<>?'\"[]{}|;:`~";
    public static final char FORMATTING_CHAR = '§';
    public static final String[] EMPTY_ARRAY;
    public static final char[] HEX;
    public static final int FLAG_ID_ALLOW_EMPTY = 1;
    public static final int FLAG_ID_FIX = 2;
    public static final int FLAG_ID_ONLY_LOWERCASE = 4;
    public static final int FLAG_ID_ONLY_UNDERLINE = 8;
    public static final int FLAG_ID_ONLY_UNDERLINE_OR_PERIOD = 24;
    public static final int FLAG_ID_DEFAULTS = 14;
    public static final Comparator<Object> IGNORE_CASE_COMPARATOR;
    public static final Comparator<Object> ID_COMPARATOR;
    public static final Map<String, String> TEMP_MAP;
    public static final DecimalFormat DOUBLE_FORMATTER_00;
    public static final DecimalFormat DOUBLE_FORMATTER_0;
    public static final int[] INT_SIZE_TABLE;
    private static final Pattern NOT_SNAKE_CASE_PATTERN;
    private static final Pattern REPEATING_UNDERSCORE_PATTERN;
    private static final Pattern FORMATTING_CODE_PATTERN;
    
    public static String unformatted(final String string) {
        return string.isEmpty() ? string : StringUtils.FORMATTING_CODE_PATTERN.matcher(string).replaceAll("");
    }
    
    public static String addFormatting(final String string) {
        return StringUtils.FORMATTING_CODE_PATTERN.matcher(string).replaceAll("§$1");
    }
    
    public static String toSnakeCase(final String string) {
        return string.isEmpty() ? string : StringUtils.REPEATING_UNDERSCORE_PATTERN.matcher(StringUtils.NOT_SNAKE_CASE_PATTERN.matcher(unformatted(string).toLowerCase()).replaceAll("_")).replaceAll("_");
    }
    
    public static String emptyIfNull(@Nullable final Object o) {
        return (o == null) ? "" : o.toString();
    }
    
    public static String getRawID(final Object o) {
        if (o instanceof IStringSerializable) {
            return ((IStringSerializable)o).func_176610_l();
        }
        if (o instanceof IWithID) {
            return ((IWithID)o).getId();
        }
        if (o instanceof Enum) {
            return ((Enum)o).name();
        }
        return String.valueOf(o);
    }
    
    public static String getID(final Object o, final int flags) {
        String id = getRawID(o);
        if (flags == 0) {
            return id;
        }
        final boolean fix = Bits.getFlag(flags, 2);
        if (!fix && id.isEmpty() && !Bits.getFlag(flags, 1)) {
            throw new NullPointerException("ID can't be empty!");
        }
        if (Bits.getFlag(flags, 4)) {
            if (fix) {
                id = id.toLowerCase();
            }
            else if (!id.equals(id.toLowerCase())) {
                throw new IllegalArgumentException("ID can't contain uppercase characters!");
            }
        }
        if (Bits.getFlag(flags, 8)) {
            if (fix) {
                id = id.toLowerCase();
            }
            else if (!id.equals(id.toLowerCase())) {
                throw new IllegalArgumentException("ID can't contain uppercase characters!");
            }
        }
        if (Bits.getFlag(flags, 8)) {
            final boolean allowPeriod = Bits.getFlag(flags, 16);
            final char[] chars = id.toCharArray();
            for (int i = 0; i < chars.length; ++i) {
                if ((chars[i] != '.' || !allowPeriod) && !isTextChar(chars[i], true)) {
                    if (!fix) {
                        throw new IllegalArgumentException("ID contains invalid character: '" + chars[i] + "'!");
                    }
                    chars[i] = '_';
                }
            }
            id = new String(chars);
        }
        return id;
    }
    
    public static String[] shiftArray(@Nullable final String[] s) {
        if (s == null || s.length <= 1) {
            return StringUtils.EMPTY_ARRAY;
        }
        final String[] s2 = new String[s.length - 1];
        System.arraycopy(s, 1, s2, 0, s2.length);
        return s2;
    }
    
    public static boolean isASCIIChar(final char c) {
        return c > '\0' && c < '\u0100';
    }
    
    public static boolean isTextChar(final char c, final boolean onlyAZ09) {
        return isASCIIChar(c) && ((c >= '0' && c <= '9') || (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (!onlyAZ09 && " .-_!@#$%^&*()+=\\/,<>?'\"[]{}|;:`~".indexOf(c) != -1));
    }
    
    public static void replace(final List<String> txt, final String s, final String s1) {
        if (!txt.isEmpty()) {
            for (int i = 0; i < txt.size(); ++i) {
                String s2 = txt.get(i);
                if (s2 != null && s2.length() > 0) {
                    s2 = s2.replace(s, s1);
                    txt.set(i, s2);
                }
            }
        }
    }
    
    public static String replace(final String s, final char c, final char with) {
        if (s.isEmpty()) {
            return s;
        }
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); ++i) {
            final char c2 = s.charAt(i);
            sb.append((c2 == c) ? with : c2);
        }
        return sb.toString();
    }
    
    public static String joinSpaceUntilEnd(final int startIndex, final CharSequence[] o) {
        if (startIndex < 0 || o.length <= startIndex) {
            return "";
        }
        final StringBuilder sb = new StringBuilder();
        for (int i = startIndex; i < o.length; ++i) {
            sb.append(o[i]);
            if (i != o.length - 1) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }
    
    public static String firstUppercase(final String s) {
        if (s.length() == 0) {
            return s;
        }
        final char c = Character.toUpperCase(s.charAt(0));
        if (s.length() == 1) {
            return Character.toString(c);
        }
        return c + s.substring(1);
    }
    
    public static String fillString(final CharSequence s, final char fill, final int length) {
        final int sl = s.length();
        final char[] c = new char[Math.max(sl, length)];
        for (int i = 0; i < c.length; ++i) {
            if (i >= sl) {
                c[i] = fill;
            }
            else {
                c[i] = s.charAt(i);
            }
        }
        return new String(c);
    }
    
    public static String removeAllWhitespace(final String s) {
        final char[] chars = new char[s.length()];
        int j = 0;
        for (int i = 0; i < chars.length; ++i) {
            final char c = s.charAt(i);
            if (c > ' ') {
                chars[j] = c;
                ++j;
            }
        }
        return new String(chars, 0, j);
    }
    
    public static String formatDouble0(final double value) {
        final String s = StringUtils.DOUBLE_FORMATTER_0.format(value);
        return s.endsWith(".00") ? s.substring(0, s.length() - 2) : s;
    }
    
    public static String formatDouble00(final double value) {
        final String s = StringUtils.DOUBLE_FORMATTER_00.format(value);
        return s.endsWith(".00") ? s.substring(0, s.length() - 3) : s;
    }
    
    public static String formatDouble(final double value, final boolean fancy) {
        if (Double.isNaN(value)) {
            return "NaN";
        }
        if (value == Double.POSITIVE_INFINITY) {
            return "+Inf";
        }
        if (value == Double.NEGATIVE_INFINITY) {
            return "-Inf";
        }
        if (value == 9.223372036854776E18) {
            return "2^63-1";
        }
        if (value == -9.223372036854776E18) {
            return "-2^63";
        }
        if (value == 0.0) {
            return "0";
        }
        if (!fancy) {
            return formatDouble00(value);
        }
        if (value >= 1.0E9) {
            return formatDouble00(value / 1.0E9) + "B";
        }
        if (value >= 1000000.0) {
            return formatDouble00(value / 1000000.0) + "M";
        }
        if (value >= 10000.0) {
            return formatDouble00(value / 1000.0) + "K";
        }
        return formatDouble00(value);
    }
    
    public static String formatDouble(final double value) {
        return formatDouble(value, false);
    }
    
    public static String getTimeString(long millis) {
        boolean neg = false;
        if (millis < 0L) {
            neg = true;
            millis = -millis;
        }
        final StringBuilder sb = new StringBuilder();
        if (millis < 1000L) {
            if (neg) {
                sb.append('-');
            }
            sb.append(millis);
            sb.append('m');
            sb.append('s');
            return sb.toString();
        }
        final long secs = millis / 1000L;
        if (neg) {
            sb.append('-');
        }
        final long h = secs / 3600L % 24L;
        final long m = secs / 60L % 60L;
        final long s = secs % 60L;
        if (secs >= 86400L) {
            sb.append(secs / 86400L);
            sb.append('d');
            sb.append(' ');
        }
        if (h > 0L || secs >= 86400L) {
            if (h < 10L) {
                sb.append('0');
            }
            sb.append(h);
            sb.append(':');
        }
        if (m < 10L) {
            sb.append('0');
        }
        sb.append(m);
        sb.append(':');
        if (s < 10L) {
            sb.append('0');
        }
        sb.append(s);
        return sb.toString();
    }
    
    public static String fromUUID(@Nullable final UUID id) {
        if (id != null) {
            final long msb = id.getMostSignificantBits();
            final long lsb = id.getLeastSignificantBits();
            final StringBuilder sb = new StringBuilder(32);
            digitsUUID(sb, msb >> 32, 8);
            digitsUUID(sb, msb >> 16, 4);
            digitsUUID(sb, msb, 4);
            digitsUUID(sb, lsb >> 48, 4);
            digitsUUID(sb, lsb, 12);
            return sb.toString();
        }
        return "";
    }
    
    private static void digitsUUID(final StringBuilder sb, final long val, final int digits) {
        final long hi = 1L << digits * 4;
        final String s = Long.toHexString(hi | (val & hi - 1L));
        sb.append(s, 1, s.length());
    }
    
    @Nullable
    public static UUID fromString(@Nullable final String s) {
        if (s == null || (s.length() != 32 && s.length() != 36)) {
            return null;
        }
        try {
            if (s.indexOf(45) != -1) {
                return UUID.fromString(s);
            }
            final int l = s.length();
            final StringBuilder sb = new StringBuilder(36);
            for (int i = 0; i < l; ++i) {
                sb.append(s.charAt(i));
                if (i == 7 || i == 11 || i == 15 || i == 19) {
                    sb.append('-');
                }
            }
            return UUID.fromString(sb.toString());
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static Map<String, String> parse(final Map<String, String> map, final String s) {
        if (map == StringUtils.TEMP_MAP) {
            map.clear();
        }
        for (final String entry : s.split(",")) {
            final String[] val = entry.split("=");
            for (final String key : val[0].split("&")) {
                map.put(key, val[1]);
            }
        }
        return map;
    }
    
    public static ITextComponent color(final ITextComponent component, @Nullable final TextFormatting color) {
        component.func_150256_b().func_150238_a(color);
        return component;
    }
    
    public static ITextComponent bold(final ITextComponent component, final boolean value) {
        component.func_150256_b().func_150227_a(Boolean.valueOf(value));
        return component;
    }
    
    public static ITextComponent italic(final ITextComponent component, final boolean value) {
        component.func_150256_b().func_150217_b(Boolean.valueOf(value));
        return component;
    }
    
    public static ITextComponent underlined(final ITextComponent component, final boolean value) {
        component.func_150256_b().func_150228_d(Boolean.valueOf(value));
        return component;
    }
    
    public static String fixTabs(final String string, final int tabSize) {
        String with;
        if (tabSize == 2) {
            with = "  ";
        }
        else if (tabSize == 4) {
            with = "    ";
        }
        else {
            final char[] c = new char[tabSize];
            Arrays.fill(c, ' ');
            with = new String(c);
        }
        return string.replace("\t", with);
    }
    
    public static int stringSize(final int x) {
        int i;
        for (i = 0; x > StringUtils.INT_SIZE_TABLE[i]; ++i) {}
        return i + 1;
    }
    
    public static String add0s(final int number, final int max) {
        final int size = stringSize(max);
        final int nsize = stringSize(number);
        final StringBuilder builder = new StringBuilder(size);
        for (int i = 0; i < size - nsize; ++i) {
            builder.append('0');
        }
        builder.append(number);
        return builder.toString();
    }
    
    public static String camelCaseToWords(final String key) {
        final StringBuilder builder = new StringBuilder();
        boolean pu = false;
        for (int i = 0; i < key.length(); ++i) {
            char c = key.charAt(i);
            final boolean u = Character.isUpperCase(c);
            if (!pu && u) {
                builder.append(' ');
            }
            pu = u;
            if (i == 0) {
                c = Character.toUpperCase(c);
            }
            builder.append(c);
        }
        return builder.toString();
    }
    
    static {
        EMPTY_ARRAY = new String[0];
        HEX = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F' };
        IGNORE_CASE_COMPARATOR = ((o1, o2) -> String.valueOf(o1).compareToIgnoreCase(String.valueOf(o2)));
        ID_COMPARATOR = ((o1, o2) -> getID(o1, 2).compareToIgnoreCase(getID(o2, 2)));
        TEMP_MAP = new HashMap<String, String>();
        DOUBLE_FORMATTER_00 = new DecimalFormat("#0.00");
        DOUBLE_FORMATTER_0 = new DecimalFormat("#0.0");
        INT_SIZE_TABLE = new int[] { 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE };
        NOT_SNAKE_CASE_PATTERN = Pattern.compile("[^a-z0-9_]");
        REPEATING_UNDERSCORE_PATTERN = Pattern.compile("_{2,}");
        FORMATTING_CODE_PATTERN = Pattern.compile("(?i)[\\&§]([0-9A-FK-OR])");
        StringUtils.DOUBLE_FORMATTER_00.setRoundingMode(RoundingMode.DOWN);
        StringUtils.DOUBLE_FORMATTER_0.setRoundingMode(RoundingMode.DOWN);
    }
}
