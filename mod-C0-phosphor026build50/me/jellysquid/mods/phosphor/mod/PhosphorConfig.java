// 
// Decompiled by Procyon v0.6.0
// 

package me.jellysquid.mods.phosphor.mod;

import com.google.gson.GsonBuilder;
import java.io.Writer;
import java.io.FileWriter;
import java.io.Reader;
import java.io.File;
import java.io.IOException;
import java.io.FileReader;
import com.google.gson.annotations.SerializedName;
import com.google.gson.Gson;

public class PhosphorConfig
{
    private static final Gson gson;
    private static PhosphorConfig INSTANCE;
    @SerializedName("enable_illegal_thread_access_warnings")
    public boolean enableIllegalThreadAccessWarnings;
    @SerializedName("enable_phosphor")
    public boolean enablePhosphor;
    @SerializedName("show_patreon_message")
    public boolean showPatreonMessage;
    
    public PhosphorConfig() {
        this.enableIllegalThreadAccessWarnings = true;
        this.enablePhosphor = true;
        this.showPatreonMessage = true;
    }
    
    public static PhosphorConfig instance() {
        return PhosphorConfig.INSTANCE;
    }
    
    public static PhosphorConfig loadConfig() {
        if (PhosphorConfig.INSTANCE != null) {
            return PhosphorConfig.INSTANCE;
        }
        final File file = getConfigFile();
        PhosphorConfig config;
        if (!file.exists()) {
            config = new PhosphorConfig();
            config.saveConfig();
        }
        else {
            try (final Reader reader = new FileReader(file)) {
                config = (PhosphorConfig)PhosphorConfig.gson.fromJson(reader, (Class)PhosphorConfig.class);
            }
            catch (final IOException e) {
                throw new RuntimeException("Failed to deserialize config from disk", e);
            }
        }
        return PhosphorConfig.INSTANCE = config;
    }
    
    public void saveConfig() {
        final File dir = getConfigDirectory();
        if (!dir.exists()) {
            if (!dir.mkdirs()) {
                throw new RuntimeException("Could not create configuration directory at '" + dir.getAbsolutePath() + "'");
            }
        }
        else if (!dir.isDirectory()) {
            throw new RuntimeException("Configuration directory at '" + dir.getAbsolutePath() + "' is not a directory");
        }
        try (final Writer writer = new FileWriter(getConfigFile())) {
            PhosphorConfig.gson.toJson((Object)this, (Appendable)writer);
        }
        catch (final IOException e) {
            throw new RuntimeException("Failed to serialize config to disk", e);
        }
    }
    
    private static File getConfigDirectory() {
        return new File("config");
    }
    
    private static File getConfigFile() {
        return new File(getConfigDirectory(), "phosphor.json");
    }
    
    private static Gson createGson() {
        return new GsonBuilder().setPrettyPrinting().create();
    }
    
    static {
        gson = createGson();
    }
}
