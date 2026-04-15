// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.pulsar.internal;

import com.google.gson.GsonBuilder;
import java.io.Writer;
import com.google.gson.stream.JsonWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.io.FileNotFoundException;
import com.google.gson.reflect.TypeToken;
import java.io.Reader;
import com.google.gson.stream.JsonReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.util.HashMap;
import javax.annotation.Nonnull;
import slimeknights.mantle.pulsar.pulse.PulseMeta;
import java.io.File;
import net.minecraftforge.fml.common.Loader;
import java.util.Map;
import org.apache.logging.log4j.Logger;
import com.google.gson.Gson;
import javax.annotation.ParametersAreNonnullByDefault;
import slimeknights.mantle.pulsar.config.IConfiguration;

@ParametersAreNonnullByDefault
public class Configuration implements IConfiguration
{
    private static final int CONFIG_LEVEL = 1;
    private static final Gson gson;
    private final String confPath;
    private final Logger logger;
    private Map<String, ConfigEntry> modules;
    
    public Configuration(final String confName, final Logger logger) {
        this.confPath = Loader.instance().getConfigDir().toString() + File.separator + confName + ".json";
        this.logger = logger;
    }
    
    @Override
    public void load() {
        this.getModulesFromJson();
    }
    
    @Override
    public boolean isModuleEnabled(@Nonnull final PulseMeta meta) {
        final ConfigEntry entry = this.modules.get(meta.getId());
        if (entry == null) {
            this.modules.put(meta.getId(), new ConfigEntry(meta.isDefaultEnabled(), meta.getDescription()));
            return meta.isEnabled();
        }
        return entry.getEnabled();
    }
    
    @Override
    public void flush() {
        this.writeModulesToJson();
    }
    
    private void getModulesFromJson() {
        final File f = new File(this.confPath);
        if (!f.exists()) {
            this.logger.info("Couldn't find config file; will generate a new one later.");
            this.modules = new HashMap<String, ConfigEntry>();
            return;
        }
        if (!f.canRead() || !f.canWrite()) {
            throw new FileNotReadWritableException("Could not read/write Pulsar config: " + this.confPath);
        }
        try {
            try {
                this.modules = this.parseV1Config(f);
            }
            catch (final Exception ex) {
                this.logger.warn("Failed to parse " + f.getName() + " using the v1 parser; trying the v0 parser.");
                final Map<String, ConfigEntry> conf = this.parseV0Config(f);
                this.logger.info("Found valid v0 configuration. Upgrading it.");
                this.modules = conf;
                this.writeModulesToJson();
                this.logger.info("Upgrade complete! Config is now in v1 format.");
            }
        }
        catch (final Exception ex) {
            this.logger.warn("Invalid config file. Discarding.");
            ex.printStackTrace();
            this.modules = new HashMap<String, ConfigEntry>();
        }
    }
    
    private Map<String, ConfigEntry> parseV0Config(final File f) throws Exception {
        try {
            final JsonReader reader = new JsonReader((Reader)new InputStreamReader(new FileInputStream(f)));
            final Map<String, Boolean> m = (Map<String, Boolean>)Configuration.gson.fromJson(reader, new TypeToken<HashMap<String, Boolean>>() {}.getType());
            if (m == null) {
                throw new NullPointerException("Gson returned null.");
            }
            final Map<String, ConfigEntry> out = new HashMap<String, ConfigEntry>();
            for (final Map.Entry<String, Boolean> e : m.entrySet()) {
                out.put(e.getKey(), new ConfigEntry(e.getValue()));
            }
            return out;
        }
        catch (final FileNotFoundException fnfe) {
            throw new RuntimeException("This shouldn't be possible... " + fnfe);
        }
    }
    
    private Map<String, ConfigEntry> parseV1Config(final File f) throws Exception {
        try {
            final JsonReader reader = new JsonReader((Reader)new InputStreamReader(new FileInputStream(f)));
            final GsonConfig c = (GsonConfig)Configuration.gson.fromJson(reader, (Type)GsonConfig.class);
            if (c.getConfigVersion() > 1) {
                throw new RuntimeException("Pulsar config is from a newer version! Remove it! " + f.getAbsolutePath());
            }
            if (c.getModules() == null) {
                throw new IllegalArgumentException("Not a valid GsonConfig. Try v0 parsing.");
            }
            return c.getModules();
        }
        catch (final FileNotFoundException fnfe) {
            throw new RuntimeException("This shouldn't be possible... " + fnfe);
        }
    }
    
    private void writeModulesToJson() {
        try {
            final JsonWriter writer = new JsonWriter((Writer)new OutputStreamWriter(new FileOutputStream(new File(this.confPath))));
            writer.setIndent("  ");
            final GsonConfig out = new GsonConfig(1, this.modules);
            Configuration.gson.toJson((Object)out, (Type)GsonConfig.class, writer);
            writer.close();
        }
        catch (final Exception ex) {
            this.logger.warn("Could not write config? " + this.confPath);
        }
    }
    
    static {
        gson = new GsonBuilder().setPrettyPrinting().create();
    }
    
    private static class FileNotReadWritableException extends RuntimeException
    {
        public FileNotReadWritableException(final String message) {
            super(message);
        }
    }
    
    private static class ConfigEntry
    {
        private Boolean enabled;
        private String description;
        
        public ConfigEntry(final Boolean enabled) {
            this.description = null;
            this.enabled = enabled;
        }
        
        public ConfigEntry(final Boolean enabled, final String description) {
            this(enabled);
            this.description = description;
        }
        
        public Boolean getEnabled() {
            return this.enabled;
        }
        
        public void setEnabled(final Boolean enabled) {
            this.enabled = enabled;
        }
        
        public String getDescription() {
            return this.description;
        }
    }
    
    private static class GsonConfig
    {
        private int CONFIG_VERSION;
        private Map<String, ConfigEntry> modules;
        
        public GsonConfig(final int version, final Map<String, ConfigEntry> modules) {
            this.CONFIG_VERSION = 0;
            this.CONFIG_VERSION = version;
            this.modules = modules;
        }
        
        public int getConfigVersion() {
            return this.CONFIG_VERSION;
        }
        
        public Map<String, ConfigEntry> getModules() {
            return this.modules;
        }
    }
}
