// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import org.jetbrains.annotations.NotNull;

public class BitEncoding
{
    private static final boolean FORCE_8TO7_ENCODING;
    
    private BitEncoding() {
    }
    
    private static void addModuloByte(@NotNull final byte[] data, final int increment) {
        if (data == null) {
            $$$reportNull$$$0(4);
        }
        for (int i = 0, n = data.length; i < n; ++i) {
            data[i] = (byte)(data[i] + increment & 0x7F);
        }
    }
    
    @NotNull
    public static byte[] decodeBytes(@NotNull String[] data) {
        if (data == null) {
            $$$reportNull$$$0(7);
        }
        if (data.length > 0 && !data[0].isEmpty()) {
            final char possibleMarker = data[0].charAt(0);
            if (possibleMarker == '\0') {
                final byte[] stringsToBytes = UtfEncodingKt.stringsToBytes(dropMarker(data));
                if (stringsToBytes == null) {
                    $$$reportNull$$$0(8);
                }
                return stringsToBytes;
            }
            if (possibleMarker == '\uffff') {
                data = dropMarker(data);
            }
        }
        final byte[] bytes = combineStringArrayIntoBytes(data);
        addModuloByte(bytes, 127);
        return decode7to8(bytes);
    }
    
    @NotNull
    private static String[] dropMarker(@NotNull final String[] data) {
        if (data == null) {
            $$$reportNull$$$0(9);
        }
        final String[] result = data.clone();
        result[0] = result[0].substring(1);
        final String[] array = result;
        if (array == null) {
            $$$reportNull$$$0(10);
        }
        return array;
    }
    
    @NotNull
    private static byte[] combineStringArrayIntoBytes(@NotNull final String[] data) {
        if (data == null) {
            $$$reportNull$$$0(11);
        }
        int resultLength = 0;
        for (final String s : data) {
            assert s.length() <= 65535 : "String is too long: " + s.length();
            resultLength += s.length();
        }
        final byte[] result = new byte[resultLength];
        int p = 0;
        for (final String s2 : data) {
            for (int i = 0, n = s2.length(); i < n; ++i) {
                result[p++] = (byte)s2.charAt(i);
            }
        }
        final byte[] array = result;
        if (array == null) {
            $$$reportNull$$$0(12);
        }
        return array;
    }
    
    @NotNull
    private static byte[] decode7to8(@NotNull final byte[] data) {
        if (data == null) {
            $$$reportNull$$$0(13);
        }
        final int resultLength = 7 * data.length / 8;
        final byte[] result = new byte[resultLength];
        int byteIndex = 0;
        int bit = 0;
        for (int i = 0; i < resultLength; ++i) {
            final int firstPart = (data[byteIndex] & 0xFF) >>> bit;
            ++byteIndex;
            final int secondPart = (data[byteIndex] & (1 << bit + 1) - 1) << 7 - bit;
            result[i] = (byte)(firstPart + secondPart);
            if (bit == 6) {
                ++byteIndex;
                bit = 0;
            }
            else {
                ++bit;
            }
        }
        final byte[] array = result;
        if (array == null) {
            $$$reportNull$$$0(14);
        }
        return array;
    }
    
    static {
        String use8to7;
        try {
            use8to7 = System.getProperty("kotlin.jvm.serialization.use8to7");
        }
        catch (final SecurityException e) {
            use8to7 = null;
        }
        FORCE_8TO7_ENCODING = "true".equals(use8to7);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 1,  3,  6,  8,  10,  12,  14 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "data";
                break;
            }
            case 1:
            case 3:
            case 6:
            case 8:
            case 10:
            case 12:
            case 14: {
                array[0] = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
                break;
            }
            case 1: {
                array[1] = "encodeBytes";
                break;
            }
            case 3: {
                array[1] = "encode8to7";
                break;
            }
            case 6: {
                array[1] = "splitBytesToStringArray";
                break;
            }
            case 8: {
                array[1] = "decodeBytes";
                break;
            }
            case 10: {
                array[1] = "dropMarker";
                break;
            }
            case 12: {
                array[1] = "combineStringArrayIntoBytes";
                break;
            }
            case 14: {
                array[1] = "decode7to8";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "encodeBytes";
                break;
            }
            case 1:
            case 3:
            case 6:
            case 8:
            case 10:
            case 12:
            case 14: {
                break;
            }
            case 2: {
                array[2] = "encode8to7";
                break;
            }
            case 4: {
                array[2] = "addModuloByte";
                break;
            }
            case 5: {
                array[2] = "splitBytesToStringArray";
                break;
            }
            case 7: {
                array[2] = "decodeBytes";
                break;
            }
            case 9: {
                array[2] = "dropMarker";
                break;
            }
            case 11: {
                array[2] = "combineStringArrayIntoBytes";
                break;
            }
            case 13: {
                array[2] = "decode7to8";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 1,  3,  6,  8,  10,  12,  14 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 1,  3,  6,  8,  10,  12,  14 -> new IllegalStateException(format);
        };
    }
}
