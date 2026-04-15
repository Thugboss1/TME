// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.pulsar.config;

import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Property;
import javax.annotation.Nonnull;
import slimeknights.mantle.pulsar.pulse.PulseMeta;
import java.util.Locale;
import java.io.File;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.common.config.Configuration;

public class ForgeCFG implements IConfiguration
{
    private Configuration config;
    private final String confPath;
    private final String description;
    
    public ForgeCFG(final String confName, final String description) {
        this.confPath = Loader.instance().getConfigDir().toString() + File.separator + confName + ".cfg";
        this.description = description.toLowerCase(Locale.US);
    }
    
    @Override
    public void load() {
        (this.config = new Configuration(new File(this.confPath), "1")).load();
    }
    
    @Override
    public boolean isModuleEnabled(@Nonnull final PulseMeta meta) {
        final Property prop = this.config.get(this.description, meta.getId(), meta.isDefaultEnabled(), meta.getDescription());
        prop.setRequiresMcRestart(true);
        return prop.getBoolean(meta.isEnabled());
    }
    
    @Override
    public void flush() {
        if (this.config.hasChanged()) {
            this.config.save();
        }
    }
    
    public Configuration getConfig() {
        return this.config;
    }
    
    public ConfigCategory getCategory() {
        return this.config.getCategory(this.description);
    }
}
