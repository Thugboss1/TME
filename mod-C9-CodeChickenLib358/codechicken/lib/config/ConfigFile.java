// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.config;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.File;

@Deprecated
public class ConfigFile extends ConfigTagParent
{
    public static final byte[] crlf;
    public File file;
    private boolean loading;
    
    public ConfigFile(final File file) {
        this.newlinemode = 2;
        this.load(file);
    }
    
    protected ConfigFile() {
    }
    
    protected void load(final File file) {
        try {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
        this.file = file;
        this.loadConfig();
    }
    
    protected void loadConfig() {
        this.loading = true;
        try {
            final BufferedReader reader = new BufferedReader(new FileReader(this.file));
            while (true) {
                reader.mark(2000);
                final String line = reader.readLine();
                if (line == null || !line.startsWith("#")) {
                    break;
                }
                if (this.comment == null || this.comment.equals("")) {
                    this.comment = line.substring(1);
                }
                else {
                    this.comment = this.comment + "\n" + line.substring(1);
                }
            }
            reader.reset();
            this.loadChildren(reader);
            reader.close();
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
        this.loading = false;
    }
    
    @Override
    public ConfigFile setComment(final String header) {
        super.setComment(header);
        return this;
    }
    
    @Override
    public ConfigFile setSortMode(final int mode) {
        super.setSortMode(mode);
        return this;
    }
    
    @Override
    public String getNameQualifier() {
        return "";
    }
    
    public static String readLine(final BufferedReader reader) throws IOException {
        final String line = reader.readLine();
        return (line == null) ? null : line.replace("\t", "");
    }
    
    public static void writeLine(final PrintWriter writer, final String line, final int tabs) {
        for (int i = 0; i < tabs; ++i) {
            writer.print('\t');
        }
        writer.println(line);
    }
    
    @Override
    public void saveConfig() {
        if (this.loading) {
            return;
        }
        PrintWriter writer;
        try {
            writer = new PrintWriter(this.file);
        }
        catch (final FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        this.writeComment(writer, 0);
        writeLine(writer, "", 0);
        this.saveTagTree(writer, 0, "");
        writer.flush();
        writer.close();
    }
    
    public boolean isLoading() {
        return this.loading;
    }
    
    static {
        crlf = new byte[] { 13, 10 };
    }
}
