// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json;

import java.io.FileNotFoundException;
import com.google.gson.Gson;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import com.google.gson.GsonBuilder;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.File;

public class JsonConfigLoader<T>
{
    private final Class<T> clazz;
    private final File file;
    private final T defaultConfig;
    
    public JsonConfigLoader(final File file, final Class<T> clazz, final T defaultConfig) {
        this.file = file;
        this.clazz = clazz;
        this.defaultConfig = defaultConfig;
    }
    
    public void createNew() {
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new FileWriter(this.file));
            writer.write(new GsonBuilder().setPrettyPrinting().create().toJson((Object)this.defaultConfig));
            writer.close();
        }
        catch (final IOException e1) {
            e1.printStackTrace();
            if (writer != null) {
                try {
                    writer.close();
                }
                catch (final IOException e1) {
                    e1.printStackTrace();
                }
            }
        }
        finally {
            if (writer != null) {
                try {
                    writer.close();
                }
                catch (final IOException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }
    
    public T load() {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(this.file));
            return (T)new Gson().fromJson((Reader)reader, (Class)this.clazz);
        }
        catch (final FileNotFoundException e) {
            this.createNew();
            if (reader != null) {
                try {
                    reader.close();
                }
                catch (final IOException e2) {
                    e2.printStackTrace();
                }
            }
        }
        finally {
            if (reader != null) {
                try {
                    reader.close();
                }
                catch (final IOException e3) {
                    e3.printStackTrace();
                }
            }
        }
        return this.defaultConfig;
    }
}
