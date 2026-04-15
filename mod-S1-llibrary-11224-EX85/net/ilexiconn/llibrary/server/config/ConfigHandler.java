// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.config;

import java.lang.reflect.Constructor;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.Objects;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Set;
import com.google.common.collect.SetMultimap;
import net.ilexiconn.llibrary.LLibrary;
import java.io.File;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.common.config.Configuration;
import java.util.HashMap;
import java.util.Map;

@Deprecated
public enum ConfigHandler
{
    INSTANCE;
    
    private Map<Class<?>, Class<EntryProperty>> entryPropertyClasses;
    private Map<String, ConfigContainer> configContainers;
    
    private ConfigHandler() {
        this.entryPropertyClasses = new HashMap<Class<?>, Class<EntryProperty>>();
        this.configContainers = new HashMap<String, ConfigContainer>();
    }
    
    public <T> void registerEntryPropertyClass(final Class<T> type, final Class<EntryProperty> entryAdapter) {
        this.entryPropertyClasses.put(type, entryAdapter);
    }
    
    public boolean hasConfigForID(final String modid) {
        return this.configContainers.containsKey(modid);
    }
    
    public Configuration getConfigForID(final String modid) {
        final ConfigContainer configContainer = this.configContainers.get(modid);
        if (configContainer != null) {
            return configContainer.forgeConfiguration;
        }
        return null;
    }
    
    @Deprecated
    public Object getObjectForID(final String modid) {
        final ConfigContainer configContainer = this.configContainers.get(modid);
        if (configContainer != null) {
            return configContainer.wrappedConfig;
        }
        return null;
    }
    
    public <T> T getObjectForID(final String modid, final Class<T> type) {
        final ConfigContainer configContainer = this.configContainers.get(modid);
        if (configContainer != null) {
            return type.cast(configContainer.wrappedConfig);
        }
        return null;
    }
    
    public void saveConfigForID(final String modid) {
        final ConfigContainer configContainer = this.configContainers.get(modid);
        if (configContainer != null) {
            configContainer.save();
        }
    }
    
    public void loadConfigForID(final String modid) {
        final ConfigContainer configContainer = this.configContainers.get(modid);
        if (configContainer != null) {
            configContainer.load();
        }
    }
    
    public void injectConfig(final ModContainer mod, final ASMDataTable data) {
        final SetMultimap<String, ASMDataTable.ASMData> annotations = (SetMultimap<String, ASMDataTable.ASMData>)data.getAnnotationsFor(mod);
        if (annotations != null) {
            final Set<ASMDataTable.ASMData> targetList = annotations.get((Object)Config.class.getName());
            final ClassLoader classLoader = (ClassLoader)Loader.instance().getModClassLoader();
            for (final ASMDataTable.ASMData target : targetList) {
                try {
                    final Class<?> targetClass = Class.forName(target.getClassName(), true, classLoader);
                    final Field field = targetClass.getDeclaredField(target.getObjectName());
                    field.setAccessible(true);
                    final Class<?> configClass = field.getType();
                    final File configFile = new File(".", "config" + File.separator + mod.getModId() + ".cfg");
                    field.set(null, this.registerConfig(mod, configFile, configClass.newInstance()));
                }
                catch (final Exception e) {
                    LLibrary.LOGGER.fatal("Failed to inject config for mod container {}", (Object)e, (Object)mod);
                }
            }
        }
    }
    
    private <T> T registerConfig(final ModContainer mod, final File file, final T config) {
        final ConfigContainer configContainer = new ConfigContainer(mod, config, new Configuration(file));
        this.configContainers.put(mod.getModId(), configContainer);
        configContainer.load();
        configContainer.save();
        return config;
    }
    
    private class ConfigContainer
    {
        public final Object wrappedConfig;
        public final Configuration forgeConfiguration;
        private final List<EntryProperty> entryProperties;
        
        public ConfigContainer(final ModContainer mod, final Object wrappedConfig, final Configuration forgeConfiguration) {
            this.wrappedConfig = wrappedConfig;
            this.forgeConfiguration = forgeConfiguration;
            this.entryProperties = Arrays.stream(wrappedConfig.getClass().getFields()).filter(field -> field.isAnnotationPresent(ConfigEntry.class)).map(field -> {
                Class<? extends EntryProperty> entryPropertyClass = EntryProperty.getBuiltInPropertyClass(field.getType());
                if (entryPropertyClass == null) {
                    entryPropertyClass = ConfigHandler.this.entryPropertyClasses.get(field.getType());
                }
                if (entryPropertyClass != null) {
                    try {
                        final Constructor<? extends EntryProperty> constructor = entryPropertyClass.getConstructor(Object.class, Field.class, Configuration.class);
                        return (EntryProperty)constructor.newInstance(wrappedConfig, field, forgeConfiguration);
                    }
                    catch (final Exception e) {
                        LLibrary.LOGGER.error("Failed to create property entry {} for mod {}", (Object)field.getName(), (Object)mod.getName(), (Object)e);
                        return null;
                    }
                }
                LLibrary.LOGGER.error("Found unsupported config entry {} for mod {}", (Object)field.getName(), (Object)mod.getName());
                return null;
            }).filter(Objects::nonNull).collect((Collector<? super Object, ?, List<EntryProperty>>)Collectors.toList());
        }
        
        public void save() {
            this.entryProperties.forEach(EntryProperty::save);
            this.forgeConfiguration.save();
        }
        
        public void load() {
            this.entryProperties.forEach(EntryProperty::load);
        }
        
        public void reset() {
            this.entryProperties.forEach(EntryProperty::reset);
        }
    }
}
