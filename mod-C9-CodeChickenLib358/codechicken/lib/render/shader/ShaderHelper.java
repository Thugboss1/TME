// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.shader;

import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.io.InputStream;

public class ShaderHelper
{
    public static String appendShader(final String parent, final InputStream toAppend) throws IOException {
        final String appendage = readShader(toAppend);
        return parent + "\n" + appendage;
    }
    
    public static String readShader(final InputStream stream) throws IOException {
        final StringBuilder sb = new StringBuilder();
        final BufferedReader bin = new BufferedReader(new InputStreamReader(stream));
        String line;
        while ((line = bin.readLine()) != null) {
            sb.append(line).append('\n');
        }
        stream.close();
        return sb.toString();
    }
    
    public static InputStream getStream(final String location) {
        return ShaderHelper.class.getResourceAsStream(location);
    }
}
