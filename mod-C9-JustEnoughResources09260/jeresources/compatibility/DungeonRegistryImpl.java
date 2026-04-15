// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.compatibility;

import java.util.HashMap;
import java.util.LinkedList;
import net.minecraft.world.storage.loot.LootTableManager;
import net.minecraft.world.World;
import jeresources.util.LootTableHelper;
import jeresources.registry.DungeonRegistry;
import jeresources.util.LogHelper;
import net.minecraft.world.storage.loot.LootTable;
import javax.annotation.Nonnull;
import jeresources.entry.DungeonEntry;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraft.util.Tuple;
import java.util.List;
import jeresources.api.IDungeonRegistry;

public class DungeonRegistryImpl implements IDungeonRegistry
{
    private static List<Tuple<String, String>> categoryMapping;
    private static Map<String, ResourceLocation> rawRegisters;
    private static List<DungeonEntry> preppedRegisters;
    
    protected DungeonRegistryImpl() {
    }
    
    @Override
    public void registerCategory(@Nonnull final String category, @Nonnull final String localization) {
        DungeonRegistryImpl.categoryMapping.add((Tuple<String, String>)new Tuple((Object)category, (Object)localization));
    }
    
    @Override
    public void registerChest(@Nonnull final String category, @Nonnull final ResourceLocation tableLocation) {
        DungeonRegistryImpl.rawRegisters.put(category, tableLocation);
    }
    
    @Override
    public void registerChest(@Nonnull final String category, @Nonnull final LootTable lootTable) {
        try {
            DungeonRegistryImpl.preppedRegisters.add(new DungeonEntry(category, lootTable));
        }
        catch (final Exception e) {
            LogHelper.debug("Bad dungeon chest registry for category %s", category);
        }
    }
    
    protected static void commit() {
        DungeonRegistryImpl.categoryMapping.forEach(t -> DungeonRegistry.addCategoryMapping((String)t.func_76341_a(), (String)t.func_76340_b()));
        DungeonRegistryImpl.preppedRegisters.forEach(entry -> DungeonRegistry.getInstance().registerDungeonEntry(entry));
        final World world = CompatBase.getWorld();
        final LootTableManager manager = LootTableHelper.getManager(world);
        DungeonRegistryImpl.rawRegisters.entrySet().stream().map(entry -> {
            try {
                return new DungeonEntry(entry.getKey(), manager.func_186521_a((ResourceLocation)entry.getValue()));
            }
            catch (final Exception e) {
                LogHelper.debug("Bad dungeon chest registry for category %s", entry.getKey());
                return null;
            }
        }).forEach(entry -> DungeonRegistry.getInstance().registerDungeonEntry(entry));
    }
    
    static {
        DungeonRegistryImpl.categoryMapping = new LinkedList<Tuple<String, String>>();
        DungeonRegistryImpl.rawRegisters = new HashMap<String, ResourceLocation>();
        DungeonRegistryImpl.preppedRegisters = new LinkedList<DungeonEntry>();
    }
}
