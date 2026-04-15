// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.config;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.item.Item;
import slimeknights.mantle.configurate.objectmapping.serialize.TypeSerializer;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.block.Block;
import slimeknights.mantle.configurate.objectmapping.serialize.TypeSerializers;
import java.lang.annotation.Annotation;
import slimeknights.mantle.configurate.objectmapping.serialize.ConfigSerializable;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.ArrayList;
import java.nio.file.Files;
import java.util.Collection;
import java.util.Arrays;
import java.lang.reflect.Field;
import java.util.List;
import slimeknights.mantle.configurate.objectmapping.ObjectMappingException;
import com.google.common.reflect.TypeToken;
import slimeknights.mantle.configurate.loader.AtomicFiles;
import java.nio.charset.StandardCharsets;
import java.io.Reader;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import slimeknights.mantle.configurate.ConfigurationNode;
import java.io.IOException;
import slimeknights.mantle.configurate.ConfigurationOptions;
import slimeknights.mantle.configurate.hocon.HoconConfigurationLoader;
import slimeknights.mantle.configurate.objectmapping.Setting;
import slimeknights.mantle.configurate.commented.CommentedConfigurationNode;
import slimeknights.mantle.configurate.loader.ConfigurationLoader;
import java.io.File;
import java.io.Serializable;

public abstract class AbstractConfigFile implements Serializable
{
    private static boolean initialized;
    File file;
    ConfigurationLoader<CommentedConfigurationNode> loader;
    private boolean needsSaving;
    @Setting("_VERSION")
    private int configVersion;
    
    public AbstractConfigFile() {
        this.needsSaving = true;
        this.file = null;
        this.loader = null;
    }
    
    public AbstractConfigFile(final File configFolder, final String name) {
        this(new File(configFolder, name + ".cfg"));
    }
    
    public AbstractConfigFile(final File configFile) {
        this.needsSaving = true;
        configFile.getParentFile().mkdirs();
        this.file = configFile;
        this.loader = HoconConfigurationLoader.builder().setFile(this.file).build();
    }
    
    public CommentedConfigurationNode load() throws IOException {
        return this.loader.load(ConfigurationOptions.defaults().setShouldCopyDefaults(true));
    }
    
    public void save(final ConfigurationNode node) throws IOException {
        this.loader.save(node);
    }
    
    public String getName() {
        return this.file.getName();
    }
    
    public abstract void insertDefaults();
    
    protected abstract int getConfigVersion();
    
    void setConfigVersion() {
        if (this.configVersion != this.getConfigVersion()) {
            this.configVersion = this.getConfigVersion();
            this.setNeedsSaving();
        }
    }
    
    public AbstractConfigFile loadFromPacket(final byte[] packetData) {
        final ConfigurationLoader<CommentedConfigurationNode> packetDataLoader = HoconConfigurationLoader.builder().setSource(() -> {
            new(java.io.BufferedReader.class)();
            new InputStreamReader(new ByteArrayInputStream(packetData));
            final InputStreamReader inputStreamReader;
            new BufferedReader(inputStreamReader);
            return;
        }).setSink(AtomicFiles.createAtomicWriterFactory(this.file.toPath(), StandardCharsets.UTF_8)).build();
        try {
            final CommentedConfigurationNode node = packetDataLoader.load(ConfigurationOptions.defaults().setShouldCopyDefaults(true));
            try {
                return node.getValue((com.google.common.reflect.TypeToken<AbstractConfigFile>)TypeToken.of((Class)this.getClass()));
            }
            catch (final ObjectMappingException e) {
                e.printStackTrace();
            }
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
        return null;
    }
    
    public static List<Field> getAllFields(List<Field> fields, final Class<?> type) {
        if (type != AbstractConfigFile.class) {
            fields.addAll(Arrays.asList(type.getDeclaredFields()));
            if (type.getSuperclass() != null && AbstractConfigFile.class.isAssignableFrom(type.getSuperclass())) {
                fields = getAllFields(fields, type.getSuperclass());
            }
        }
        return fields;
    }
    
    public byte[] getPacketData() {
        try {
            return Files.readAllBytes(this.file.toPath());
        }
        catch (final IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public boolean sync(final AbstractConfigFile other) {
        return this.sync(other, this);
    }
    
    public boolean sync(final Object other, final Object that) {
        if (other.getClass() != that.getClass()) {
            return false;
        }
        final List<Field> fieldsToProcess = new ArrayList<Field>();
        getAllFields(fieldsToProcess, that.getClass());
        for (final Field field : fieldsToProcess) {
            this.syncField(other, that, field);
        }
        return this.needsSaving();
    }
    
    private void syncField(final Object other, final Object that, final Field field) {
        try {
            if (Modifier.isTransient(field.getModifiers())) {
                return;
            }
            if (Modifier.isStatic(field.getModifiers())) {
                return;
            }
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            final Object original = field.get(that);
            final Object remote = field.get(other);
            if (field.getType().isAnnotationPresent(ConfigSerializable.class)) {
                this.sync(remote, original);
            }
            else if (!original.equals(remote)) {
                field.set(that, remote);
                this.setNeedsSaving();
            }
        }
        catch (final IllegalAccessException e) {
            e.printStackTrace();
        }
    }
    
    public void setNeedsSaving() {
        this.needsSaving = true;
    }
    
    public boolean needsSaving() {
        return this.needsSaving;
    }
    
    public void clearNeedsSaving() {
        this.needsSaving = false;
    }
    
    public static void init() {
        if (AbstractConfigFile.initialized) {
            return;
        }
        TypeSerializers.getDefaultSerializers().registerType((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)Block.class), (TypeSerializer<? super Object>)new RegistrySerializer<Block>() {
            @Override
            IForgeRegistry<Block> getRegistry() {
                return (IForgeRegistry<Block>)ForgeRegistries.BLOCKS;
            }
        });
        TypeSerializers.getDefaultSerializers().registerType((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)Item.class), (TypeSerializer<? super Object>)new RegistrySerializer<Item>() {
            @Override
            IForgeRegistry<Item> getRegistry() {
                return (IForgeRegistry<Item>)ForgeRegistries.ITEMS;
            }
        });
        TypeSerializers.getDefaultSerializers().registerType((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)BlockMeta.class), (TypeSerializer<? super Object>)BlockMeta.SERIALIZER);
        AbstractConfigFile.initialized = true;
    }
    
    static {
        AbstractConfigFile.initialized = false;
    }
    
    private abstract static class RegistrySerializer<T extends IForgeRegistryEntry<T>> implements TypeSerializer<T>
    {
        abstract IForgeRegistry<T> getRegistry();
        
        @Override
        public T deserialize(final TypeToken<?> typeToken, final ConfigurationNode configurationNode) throws ObjectMappingException {
            return (T)this.getRegistry().getValue(new ResourceLocation(configurationNode.getString()));
        }
        
        @Override
        public void serialize(final TypeToken<?> typeToken, final T t, final ConfigurationNode configurationNode) throws ObjectMappingException {
            configurationNode.setValue(t.getRegistryName());
        }
    }
}
