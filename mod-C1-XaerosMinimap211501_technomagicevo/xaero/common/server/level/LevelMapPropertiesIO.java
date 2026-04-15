// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.server.level;

import java.io.FileNotFoundException;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.nio.file.Path;

public class LevelMapPropertiesIO
{
    public static final String FILE_NAME = "xaeromap.txt";
    
    public void load(final Path file, final LevelMapProperties dest) throws IOException {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new InputStreamReader(new FileInputStream(file.toFile()), "UTF8"));
            dest.read(reader);
        }
        catch (final UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
        finally {
            if (reader != null) {
                reader.close();
            }
        }
    }
    
    public void save(final Path file, final LevelMapProperties dest) {
        PrintWriter writer = null;
        try {
            writer = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file.toFile()), StandardCharsets.UTF_8));
            dest.write(writer);
        }
        catch (final FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        finally {
            if (writer != null) {
                writer.close();
            }
        }
    }
}
