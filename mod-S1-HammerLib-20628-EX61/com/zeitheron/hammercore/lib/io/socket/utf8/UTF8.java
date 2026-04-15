// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.utf8;

import java.util.List;
import java.util.ArrayList;

public final class UTF8
{
    private static final String INVALID_CONTINUATION_BYTE = "Invalid continuation byte";
    private static int[] byteArray;
    private static int byteCount;
    private static int byteIndex;
    
    private UTF8() {
    }
    
    public static String encode(final String string) throws UTF8Exception {
        return encode(string, new Options());
    }
    
    public static String encode(final String string, final Options opts) throws UTF8Exception {
        final boolean strict = opts.strict;
        final int[] codePoints = ucs2decode(string);
        final int length = codePoints.length;
        int index = -1;
        final StringBuilder byteString = new StringBuilder();
        while (++index < length) {
            final int codePoint = codePoints[index];
            byteString.append(encodeCodePoint(codePoint, strict));
        }
        return byteString.toString();
    }
    
    public static String decode(final String byteString) throws UTF8Exception {
        return decode(byteString, new Options());
    }
    
    public static String decode(final String byteString, final Options opts) throws UTF8Exception {
        final boolean strict = opts.strict;
        UTF8.byteArray = ucs2decode(byteString);
        UTF8.byteCount = UTF8.byteArray.length;
        UTF8.byteIndex = 0;
        final List<Integer> codePoints = new ArrayList<Integer>();
        int tmp;
        while ((tmp = decodeSymbol(strict)) != -1) {
            codePoints.add(tmp);
        }
        return ucs2encode(listToArray(codePoints));
    }
    
    private static int[] ucs2decode(final String string) {
        final int length = string.length();
        final int[] output = new int[string.codePointCount(0, length)];
        int counter = 0;
        int value;
        for (int i = 0; i < length; i += Character.charCount(value)) {
            value = string.codePointAt(i);
            output[counter++] = value;
        }
        return output;
    }
    
    private static String encodeCodePoint(int codePoint, final boolean strict) throws UTF8Exception {
        final StringBuilder symbol = new StringBuilder();
        if ((codePoint & 0xFFFFFF80) == 0x0) {
            return symbol.append(Character.toChars(codePoint)).toString();
        }
        if ((codePoint & 0xFFFFF800) == 0x0) {
            symbol.append(Character.toChars((codePoint >> 6 & 0x1F) | 0xC0));
        }
        else if ((codePoint & 0xFFFF0000) == 0x0) {
            if (!checkScalarValue(codePoint, strict)) {
                codePoint = 65533;
            }
            symbol.append(Character.toChars((codePoint >> 12 & 0xF) | 0xE0));
            symbol.append(createByte(codePoint, 6));
        }
        else if ((codePoint & 0xFFE00000) == 0x0) {
            symbol.append(Character.toChars((codePoint >> 18 & 0x7) | 0xF0));
            symbol.append(createByte(codePoint, 12));
            symbol.append(createByte(codePoint, 6));
        }
        symbol.append(Character.toChars((codePoint & 0x3F) | 0x80));
        return symbol.toString();
    }
    
    private static char[] createByte(final int codePoint, final int shift) {
        return Character.toChars((codePoint >> shift & 0x3F) | 0x80);
    }
    
    private static int decodeSymbol(final boolean strict) throws UTF8Exception {
        if (UTF8.byteIndex > UTF8.byteCount) {
            throw new UTF8Exception("Invalid byte index");
        }
        if (UTF8.byteIndex == UTF8.byteCount) {
            return -1;
        }
        final int byte1 = UTF8.byteArray[UTF8.byteIndex] & 0xFF;
        ++UTF8.byteIndex;
        if ((byte1 & 0x80) == 0x0) {
            return byte1;
        }
        if ((byte1 & 0xE0) == 0xC0) {
            final int byte2 = readContinuationByte();
            final int codePoint = (byte1 & 0x1F) << 6 | byte2;
            if (codePoint >= 128) {
                return codePoint;
            }
            throw new UTF8Exception("Invalid continuation byte");
        }
        else {
            if ((byte1 & 0xF0) != 0xE0) {
                if ((byte1 & 0xF8) == 0xF0) {
                    final int byte2 = readContinuationByte();
                    final int byte3 = readContinuationByte();
                    final int byte4 = readContinuationByte();
                    final int codePoint = (byte1 & 0xF) << 18 | byte2 << 12 | byte3 << 6 | byte4;
                    if (codePoint >= 65536 && codePoint <= 1114111) {
                        return codePoint;
                    }
                }
                throw new UTF8Exception("Invalid continuation byte");
            }
            final int byte2 = readContinuationByte();
            final int byte3 = readContinuationByte();
            final int codePoint = (byte1 & 0xF) << 12 | byte2 << 6 | byte3;
            if (codePoint >= 2048) {
                return checkScalarValue(codePoint, strict) ? codePoint : 65533;
            }
            throw new UTF8Exception("Invalid continuation byte");
        }
    }
    
    private static int readContinuationByte() throws UTF8Exception {
        if (UTF8.byteIndex >= UTF8.byteCount) {
            throw new UTF8Exception("Invalid byte index");
        }
        final int continuationByte = UTF8.byteArray[UTF8.byteIndex] & 0xFF;
        ++UTF8.byteIndex;
        if ((continuationByte & 0xC0) == 0x80) {
            return continuationByte & 0x3F;
        }
        throw new UTF8Exception("Invalid continuation byte");
    }
    
    private static String ucs2encode(final int[] array) {
        final StringBuilder output = new StringBuilder();
        for (final int value : array) {
            output.appendCodePoint(value);
        }
        return output.toString();
    }
    
    private static boolean checkScalarValue(final int codePoint, final boolean strict) throws UTF8Exception {
        if (codePoint < 55296 || codePoint > 57343) {
            return true;
        }
        if (strict) {
            throw new UTF8Exception("Lone surrogate U+" + Integer.toHexString(codePoint).toUpperCase() + " is not a scalar value");
        }
        return false;
    }
    
    private static int[] listToArray(final List<Integer> list) {
        final int size = list.size();
        final int[] array = new int[size];
        for (int i = 0; i < size; ++i) {
            array[i] = list.get(i);
        }
        return array;
    }
    
    public static class Options
    {
        public boolean strict;
        
        public Options() {
            this.strict = true;
        }
    }
}
