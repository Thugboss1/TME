// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

public class Internal
{
    public static final byte[] EMPTY_BYTE_ARRAY;
    public static final ByteBuffer EMPTY_BYTE_BUFFER;
    
    public static boolean isValidUtf8(final byte[] byteArray) {
        return Utf8.isValidUtf8(byteArray);
    }
    
    public static String toStringUtf8(final byte[] bytes) {
        try {
            return new String(bytes, "UTF-8");
        }
        catch (final UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }
    
    static {
        EMPTY_BYTE_ARRAY = new byte[0];
        EMPTY_BYTE_BUFFER = ByteBuffer.wrap(Internal.EMPTY_BYTE_ARRAY);
    }
    
    public interface EnumLiteMap<T extends EnumLite>
    {
        T findValueByNumber(final int p0);
    }
    
    public interface EnumLite
    {
        int getNumber();
    }
}
