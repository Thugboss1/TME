// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.util;

import java.io.IOException;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

public class FileUtil
{
    public static byte[] read(final InputStream input) throws IOException {
        final ByteArrayOutputStream output = new ByteArrayOutputStream();
        final byte[] buffer = new byte[65536];
        while (input.available() > 0) {
            final int bytesRead = input.read(buffer);
            output.write(buffer, 0, bytesRead);
        }
        return output.toByteArray();
    }
}
