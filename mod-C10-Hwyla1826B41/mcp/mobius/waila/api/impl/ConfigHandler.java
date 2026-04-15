// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api.impl;

import mcp.mobius.waila.addons.core.HUDHandlerEntities;
import mcp.mobius.waila.config.FormattingConfig;
import org.apache.commons.lang3.StringEscapeUtils;
import mcp.mobius.waila.config.OverlayConfig;
import org.apache.commons.io.FileUtils;
import java.io.File;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.common.config.Property;
import mcp.mobius.waila.Waila;
import mcp.mobius.waila.utils.Constants;
import java.util.Set;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import net.minecraftforge.common.config.Configuration;
import java.util.Map;
import mcp.mobius.waila.api.IWailaConfigHandler;

public class ConfigHandler implements IWailaConfigHandler
{
    private static ConfigHandler _instance;
    public Map<String, Boolean> forcedConfigs;
    public Configuration config;
    private LinkedHashMap<String, ConfigModule> modules;
    private ArrayList<String> serverconfigs;
    
    private ConfigHandler() {
        this.forcedConfigs = new HashMap<String, Boolean>();
        this.config = null;
        this.modules = new LinkedHashMap<String, ConfigModule>();
        this.serverconfigs = new ArrayList<String>();
        ConfigHandler._instance = this;
    }
    
    public void addModule(final String modName, final HashMap<String, String> options) {
        this.addModule(modName, new ConfigModule(modName, options));
    }
    
    public void addModule(final String modName, final ConfigModule options) {
        this.modules.put(modName, options);
    }
    
    @Override
    public Set<String> getModuleNames() {
        return this.modules.keySet();
    }
    
    @Override
    public HashMap<String, String> getConfigKeys(final String modName) {
        if (this.modules.containsKey(modName)) {
            return this.modules.get(modName).options;
        }
        return null;
    }
    
    private void saveModuleKey(final String modName, final String key) {
        this.saveModuleKey(modName, key, Constants.CFG_DEFAULT_VALUE);
    }
    
    private void saveModuleKey(final String modName, final String key, final boolean defvalue) {
        this.config.get("modules", key, defvalue);
        this.config.get("server_forcing", key, false);
        this.config.save();
    }
    
    public void addConfig(final String modName, final String key, final String name) {
        this.addConfig(modName, key, name, Constants.CFG_DEFAULT_VALUE);
    }
    
    public void addConfig(final String modName, final String key, final String name, final boolean defvalue) {
        this.saveModuleKey(modName, key, defvalue);
        if (!this.modules.containsKey(modName)) {
            this.modules.put(modName, new ConfigModule(modName));
        }
        this.modules.get(modName).addOption(key, name);
    }
    
    public void addConfigServer(final String modName, final String key, final String name) {
        this.addConfigServer(modName, key, name, Constants.CFG_DEFAULT_VALUE);
    }
    
    public void addConfigServer(final String modName, final String key, final String name, final boolean defvalue) {
        this.saveModuleKey(modName, key, defvalue);
        if (!this.modules.containsKey(modName)) {
            this.modules.put(modName, new ConfigModule(modName));
        }
        this.modules.get(modName).addOption(key, name);
        this.serverconfigs.add(key);
    }
    
    @Override
    public boolean getConfig(final String key) {
        return this.getConfig(key, Constants.CFG_DEFAULT_VALUE);
    }
    
    @Override
    public boolean getConfig(final String key, final boolean defvalue) {
        if (this.serverconfigs.contains(key) && !Waila.instance.serverPresent) {
            return false;
        }
        if (this.forcedConfigs.containsKey(key)) {
            return this.forcedConfigs.get(key);
        }
        final Property prop = this.config.get("modules", key, defvalue);
        return prop.getBoolean(defvalue);
    }
    
    public boolean isServerRequired(final String key) {
        return this.serverconfigs.contains(key);
    }
    
    public boolean getConfig(final String category, final String key, final boolean default_) {
        final Property prop = this.config.get(category, key, default_);
        return prop.getBoolean(default_);
    }
    
    public void setConfig(final String category, final String key, final boolean state) {
        this.config.getCategory(category).put(key, new Property(key, String.valueOf(state), Property.Type.BOOLEAN));
        this.config.save();
    }
    
    public String getConfig(final String category, final String key, final String default_) {
        final Property prop = this.config.get(category, key, default_);
        return prop.getString();
    }
    
    public void setConfig(final String category, final String key, final String value) {
        this.config.getCategory(category).put(key, new Property(key, value, Property.Type.STRING));
        this.config.save();
    }
    
    public int getConfig(final String category, final String key, final int default_) {
        final Property prop = this.config.get(category, key, default_);
        return prop.getInt();
    }
    
    public void setConfig(final String category, final String key, final int state) {
        this.config.getCategory(category).put(key, new Property(key, String.valueOf(state), Property.Type.INTEGER));
        this.config.save();
    }
    
    public boolean showTooltip() {
        return this.getConfig("general", "waila.cfg.show", true);
    }
    
    public boolean hideFromList() {
        return this.getConfig("general", "waila.cfg.hidefromlist", true);
    }
    
    public boolean hideFromDebug() {
        return this.getConfig("general", "waila.cfg.hidefromdebug", true);
    }
    
    public boolean showItem() {
        return this.getConfig("general", "waila.cfg.showitem", true);
    }
    
    public void loadDefaultConfig(final FMLPreInitializationEvent event) {
        final File configFile = new File(Waila.configDir, "waila.cfg");
        try {
            FileUtils.forceMkdir(Waila.configDir);
            final File file = event.getSuggestedConfigurationFile();
            if (file.exists() && !configFile.exists()) {
                FileUtils.moveFile(file, configFile);
            }
        }
        catch (final Exception e) {
            Waila.LOGGER.error("Error migrating config to new location");
        }
        (this.config = new Configuration(configFile)).get("general", "waila.cfg.show", true);
        this.config.get("general", "waila.cfg.showmode", true);
        this.config.get("general", "waila.cfg.liquid", false);
        this.config.get("general", "waila.cfg.metadata", false);
        this.config.get("general", "waila.cfg.keybind", true);
        this.config.get("general", "waila.cfg.newfilters", true);
        this.config.get("general", "waila.cfg.hidefromlist", true);
        this.config.get("general", "waila.cfg.hidefromdebug", false);
        this.config.get("general", "waila.cfg.showitem", true);
        this.config.get("general", "waila.cfg.tts", false);
        OverlayConfig.posX = this.config.get("general", "waila.cfg.posx", 5000).getInt();
        OverlayConfig.posY = this.config.get("general", "waila.cfg.posy", 100).getInt();
        OverlayConfig.scale = this.config.get("general", "waila.cfg.scale", 100).getInt() / 100.0f;
        OverlayConfig.updateColors();
        FormattingConfig.modNameFormat = StringEscapeUtils.unescapeJava(this.config.get("general", "waila.cfg.modnameformat", StringEscapeUtils.escapeJava("§9§o%s")).getString());
        FormattingConfig.blockFormat = StringEscapeUtils.unescapeJava(this.config.get("general", "waila.cfg.blocknameformat", StringEscapeUtils.escapeJava("§f%s")).getString());
        FormattingConfig.fluidFormat = StringEscapeUtils.unescapeJava(this.config.get("general", "waila.cfg.fluidnameformat", StringEscapeUtils.escapeJava("§f%s")).getString());
        FormattingConfig.entityFormat = StringEscapeUtils.unescapeJava(this.config.get("general", "waila.cfg.entitynameformat", StringEscapeUtils.escapeJava("§f%s")).getString());
        FormattingConfig.metaFormat = StringEscapeUtils.unescapeJava(this.config.get("general", "waila.cfg.metadataformat", StringEscapeUtils.escapeJava("§7[%s@%d]")).getString());
        HUDHandlerEntities.nhearts = this.config.get("general", "waila.cfg.heartsperline", 20).getInt();
        HUDHandlerEntities.maxhpfortext = (float)this.config.get("general", "waila.cfg.maxhpbeforetext", 40).getInt();
        final Property rateLimiterProp = this.config.get("client", "waila.cfg.ratelimiter", 250);
        rateLimiterProp.setMinValue(250);
        rateLimiterProp.setComment("The amount of time in milliseconds (1000ms = 1s) between queries to the server for Tile Entity and Entity data. There is an enforced minimum of 250 (or every 1/4 of a second).");
        MetaDataProvider.rateLimiter = rateLimiterProp.getInt();
        if (MetaDataProvider.rateLimiter < 250) {
            MetaDataProvider.rateLimiter = 250;
        }
        this.config.getCategory("modules").setComment("Those are the config keys defined in modules.\nServer side, it is used to enforce keys client side using the next section.");
        this.config.getCategory("server_forcing").setComment("Any key set to true here will ensure that the client is using the configuration set in the 'module' section above.\nThis is useful for enforcing false to 'cheating' keys like silverfish.");
        this.config.save();
    }
    
    public static ConfigHandler instance() {
        return (ConfigHandler._instance == null) ? new ConfigHandler() : ConfigHandler._instance;
    }
    
    static {
        ConfigHandler._instance = null;
    }
}
