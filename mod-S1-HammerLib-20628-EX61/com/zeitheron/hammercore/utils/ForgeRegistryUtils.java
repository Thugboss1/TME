// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import org.apache.logging.log4j.LogManager;
import java.util.Iterator;
import net.minecraft.util.registry.RegistrySimple;
import net.minecraft.util.IntIdentityHashBiMap;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.registry.RegistryNamespaced;
import java.util.Collection;
import java.lang.reflect.Field;
import net.minecraft.item.Item;
import net.minecraftforge.registries.GameData;
import net.minecraft.block.Block;
import com.google.common.collect.Multimap;
import java.util.Map;
import com.google.common.collect.BiMap;
import net.minecraftforge.registries.ForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistry;
import org.apache.logging.log4j.Logger;

public class ForgeRegistryUtils
{
    public static final Logger LOGGER;
    
    public static <V extends IForgeRegistryEntry<V>> V deleteEntry(final IForgeRegistry<V> registry, final ResourceLocation path) {
        if (!ForgeRegistry.class.isAssignableFrom(registry.getClass())) {
            return null;
        }
        try {
            BiMap<Integer, V> ids = null;
            BiMap<ResourceLocation, V> names = null;
            Multimap<ResourceLocation, V> overrides = null;
            BiMap<V, ?> ownersReverse = null;
            Map<ResourceLocation, ResourceLocation> aliases = null;
            Map<ResourceLocation, ?> slaves = null;
            Field f = ForgeRegistry.class.getDeclaredField("ids");
            f.setAccessible(true);
            ids = (BiMap<Integer, V>)f.get(registry);
            f = ForgeRegistry.class.getDeclaredField("aliases");
            f.setAccessible(true);
            aliases = (Map)f.get(registry);
            f = ForgeRegistry.class.getDeclaredField("names");
            f.setAccessible(true);
            names = (BiMap<ResourceLocation, V>)f.get(registry);
            f = ForgeRegistry.class.getDeclaredField("overrides");
            f.setAccessible(true);
            overrides = (Multimap<ResourceLocation, V>)f.get(registry);
            f = ForgeRegistry.class.getDeclaredField("owners");
            f.setAccessible(true);
            ownersReverse = (BiMap<V, ?>)((BiMap)f.get(registry)).inverse();
            f = ForgeRegistry.class.getDeclaredField("slaves");
            f.setAccessible(true);
            slaves = (Map)f.get(registry);
            final V prev = (V)names.remove((Object)path);
            final ResourceLocation alias = aliases.remove(path);
            final Collection<V> ovs = overrides.removeAll((Object)path);
            final Object overrideOwner = ownersReverse.remove((Object)prev);
            final int id = (int)ids.inverse().remove((Object)prev);
            ForgeRegistryUtils.LOGGER.info("Removed entry \"" + path + "\" from registry of " + registry.getRegistrySuperType().getName() + ". Info: Alias - \"" + alias + "\"; Overrides removed: " + ovs.size() + "; ID: " + id + "; OverrideOwner: " + overrideOwner + "; Registry Slaves: " + slaves.keySet());
            if (prev instanceof Block) {
                GameData.getBlockItemMap().remove((Object)prev);
                ForgeRegistryUtils.LOGGER.info("Removed Block-to-Item mapping for Block " + prev.getRegistryName());
            }
            else if (prev instanceof Item) {
                GameData.getBlockItemMap().inverse().remove((Object)prev);
                ForgeRegistryUtils.LOGGER.info("Removed Block-to-Item mapping for Block " + prev.getRegistryName());
            }
            return prev;
        }
        catch (final Throwable err) {
            err.printStackTrace();
            return null;
        }
    }
    
    public static RegistryNamespaced<ResourceLocation, Class<? extends TileEntity>> getTileEntityRegistry() {
        RegistryNamespaced<ResourceLocation, Class<? extends TileEntity>> registry = null;
        final Field f = TileEntity.class.getDeclaredFields()[1];
        f.setAccessible(true);
        try {
            registry = (RegistryNamespaced<ResourceLocation, Class<? extends TileEntity>>)f.get(null);
        }
        catch (final IllegalArgumentException | IllegalAccessException e) {
            e.printStackTrace();
        }
        return registry;
    }
    
    public static void overrideTileEntity(final String id, final Class<? extends TileEntity> type) {
        final RegistryNamespaced<ResourceLocation, Class<? extends TileEntity>> registry = getTileEntityRegistry();
        removeKey(registry, new ResourceLocation(id));
        registry.func_82595_a((Object)new ResourceLocation(id), (Object)type);
    }
    
    public static <K, V> V removeKey(final RegistryNamespaced<K, V> registry, final K key) {
        final V val = (V)registry.func_82594_a((Object)key);
        try {
            Field f = RegistryNamespaced.class.getDeclaredFields()[0];
            f.setAccessible(true);
            final IntIdentityHashBiMap ids = (IntIdentityHashBiMap)f.get(registry);
            final IntIdentityHashBiMap ids2 = new IntIdentityHashBiMap(256);
            for (final Object va : ids) {
                if (va != val) {
                    ids2.func_186814_a(va, ids.func_186815_a(va));
                }
            }
            ReflectionUtil.setFinalField(f, registry, ids2);
            f = RegistryNamespaced.class.getDeclaredFields()[1];
            f.setAccessible(true);
            final Map<V, K> inverseObjectRegistry = (Map<V, K>)f.get(registry);
            inverseObjectRegistry.remove(val);
            f = RegistrySimple.class.getDeclaredFields()[1];
            f.setAccessible(true);
            final Map<K, V> registryObjects = (Map<K, V>)f.get(registry);
            registryObjects.remove(key);
            f = RegistrySimple.class.getDeclaredFields()[2];
            f.setAccessible(true);
            f.set(registry, null);
            ForgeRegistryUtils.LOGGER.warn("WARNING: Removed \"" + val + "\" from registry \"" + registry + "\"");
            return val;
        }
        catch (final Throwable err) {
            err.printStackTrace();
            return null;
        }
    }
    
    static {
        LOGGER = LogManager.getLogger();
    }
}
