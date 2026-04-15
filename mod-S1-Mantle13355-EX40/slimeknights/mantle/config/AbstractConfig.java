// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.config;

import java.util.Iterator;
import slimeknights.mantle.configurate.ConfigurationNode;
import slimeknights.mantle.configurate.commented.CommentedConfigurationNode;
import slimeknights.mantle.configurate.objectmapping.ObjectMappingException;
import java.io.IOException;
import com.google.common.reflect.TypeToken;
import java.util.ArrayList;
import java.util.function.Function;
import java.util.List;

public abstract class AbstractConfig
{
    List<AbstractConfigFile> configFileList;
    private List<Function<?, ?>> configFiles;
    
    public AbstractConfig() {
        this.configFileList = new ArrayList<AbstractConfigFile>();
        this.configFiles = new ArrayList<Function<?, ?>>();
    }
    
    public void save() {
        this.configFiles.forEach(function -> function.apply(null));
    }
    
    public <T extends AbstractConfigFile> T load(final T configFile, final Class<T> clazz) {
        try {
            final CommentedConfigurationNode node = configFile.load();
            final T val = node.getValue((com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)clazz), configFile);
            val.loader = configFile.loader;
            val.file = configFile.file;
            val.insertDefaults();
            val.setConfigVersion();
            this.configFileList.add(val);
            this.configFiles.add(configFile1 -> {
                this.save(val, clazz);
                return Boolean.valueOf(true);
            });
            return val;
        }
        catch (final IOException | ObjectMappingException e) {
            e.printStackTrace();
            return configFile;
        }
    }
    
    public <T extends AbstractConfigFile> void save(final T configFile, final Class<T> clazz) {
        if (configFile.needsSaving()) {
            try {
                final CommentedConfigurationNode node = configFile.load();
                node.setValue((com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)clazz), configFile);
                configFile.save(node);
            }
            catch (final IOException | ObjectMappingException e) {
                e.printStackTrace();
            }
        }
        configFile.clearNeedsSaving();
    }
    
    public static boolean syncConfig(final AbstractConfig config, final List<AbstractConfigFile> files) {
        boolean changed = false;
        if (config.configFileList.size() != files.size()) {
            return false;
        }
        final Iterator<AbstractConfigFile> iterLocal = config.configFileList.iterator();
        final Iterator<AbstractConfigFile> iterRemote = files.iterator();
        while (iterLocal.hasNext() && iterRemote.hasNext()) {
            changed |= iterLocal.next().sync(iterRemote.next());
        }
        if (changed) {
            config.save();
        }
        return changed;
    }
}
