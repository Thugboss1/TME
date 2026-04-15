// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import java.util.HashSet;
import java.util.HashMap;
import org.apache.commons.lang3.text.WordUtils;
import javax.annotation.Nullable;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.common.util.ModFixs;
import net.minecraftforge.common.util.CompoundDataFixer;
import net.minecraft.util.datafix.IFixableData;
import net.minecraft.util.datafix.IFixType;
import net.minecraft.util.datafix.FixTypes;
import net.minecraftforge.fml.common.FMLCommonHandler;
import forestry.core.tiles.TileEntityDataFixable;
import java.util.regex.Pattern;
import java.util.Set;
import java.util.Map;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class MigrationHelper
{
    private static Map<String, String> blockRemappings;
    private static Map<String, String> itemRemappings;
    private static Map<String, String> tileRemappings;
    private static Set<String> ignoredMappings;
    public static Pattern underscores;
    
    public static void registerFixable() {
        final TileEntityDataFixable tileFixable = new TileEntityDataFixable();
        final CompoundDataFixer fixer = FMLCommonHandler.instance().getDataFixer();
        final ModFixs modFixs = fixer.init("forestry", tileFixable.func_188216_a());
        modFixs.registerFix((IFixType)FixTypes.BLOCK_ENTITY, (IFixableData)tileFixable);
    }
    
    public static void addBlockName(final String blockName) {
        add(blockName, MigrationHelper.blockRemappings);
    }
    
    public static void addItemName(final String itemName) {
        add(itemName, MigrationHelper.itemRemappings);
    }
    
    public static void addTileName(final String tileName) {
        add(tileName, MigrationHelper.tileRemappings);
    }
    
    private static void add(final String name, final Map<String, String> remappings) {
        final String nameWithoutUnderscores = MigrationHelper.underscores.matcher(name).replaceAll("");
        if (!name.equals(nameWithoutUnderscores) && !remappings.containsKey(nameWithoutUnderscores)) {
            remappings.put(nameWithoutUnderscores, name);
        }
    }
    
    @SubscribeEvent
    public static void onMissingBlockMappings(final RegistryEvent.MissingMappings<Block> event) {
        for (final RegistryEvent.MissingMappings.Mapping<Block> missingMapping : event.getMappings()) {
            final ResourceLocation resourceLocation = missingMapping.key;
            final String resourcePath = resourceLocation.func_110623_a();
            if (MigrationHelper.ignoredMappings.contains(resourcePath)) {
                missingMapping.ignore();
            }
            else {
                if (!MigrationHelper.blockRemappings.containsKey(resourcePath)) {
                    continue;
                }
                final ResourceLocation remappedResourceLocation = new ResourceLocation(resourceLocation.func_110624_b(), (String)MigrationHelper.blockRemappings.get(resourcePath));
                if (!ForgeRegistries.BLOCKS.containsKey(remappedResourceLocation)) {
                    continue;
                }
                final Block remappedBlock = (Block)ForgeRegistries.BLOCKS.getValue(remappedResourceLocation);
                if (remappedBlock == null || remappedBlock == Blocks.field_150350_a) {
                    continue;
                }
                missingMapping.remap((IForgeRegistryEntry)remappedBlock);
            }
        }
    }
    
    @SubscribeEvent
    public static void onMissingItemMappings(final RegistryEvent.MissingMappings<Item> event) {
        for (final RegistryEvent.MissingMappings.Mapping<Item> missingMapping : event.getMappings()) {
            final ResourceLocation resourceLocation = missingMapping.key;
            final String resourcePath = resourceLocation.func_110623_a();
            if (MigrationHelper.ignoredMappings.contains(resourcePath)) {
                missingMapping.ignore();
            }
            else {
                if (!MigrationHelper.itemRemappings.containsKey(resourcePath)) {
                    continue;
                }
                final ResourceLocation remappedResourceLocation = new ResourceLocation(resourceLocation.func_110624_b(), (String)MigrationHelper.itemRemappings.get(resourcePath));
                if (!ForgeRegistries.ITEMS.containsKey(remappedResourceLocation)) {
                    continue;
                }
                final Item remappedItem = (Item)ForgeRegistries.ITEMS.getValue(remappedResourceLocation);
                if (remappedItem == null || remappedItem == Items.field_190931_a) {
                    continue;
                }
                missingMapping.remap((IForgeRegistryEntry)remappedItem);
            }
        }
    }
    
    @Nullable
    public static String getRemappedTileName(final String resourcePath) {
        if (MigrationHelper.tileRemappings.containsKey(resourcePath)) {
            return "forestry:" + MigrationHelper.tileRemappings.get(resourcePath);
        }
        return null;
    }
    
    private MigrationHelper() {
    }
    
    public static void addTileRemappingName(final String oldName, final String remappedName) {
        MigrationHelper.tileRemappings.put("forestry." + WordUtils.uncapitalize(oldName), remappedName);
    }
    
    static {
        MigrationHelper.blockRemappings = new HashMap<String, String>();
        MigrationHelper.itemRemappings = new HashMap<String, String>();
        MigrationHelper.tileRemappings = new HashMap<String, String>();
        (MigrationHelper.ignoredMappings = new HashSet<String>()).add("greenhouse.sprinkler");
        MigrationHelper.itemRemappings.put("greenhouse.plain", "greenhouse");
        MigrationHelper.blockRemappings.put("greenhouse.plain", "greenhouse");
        MigrationHelper.itemRemappings.put("greenhouse.gearbox", "greenhouse");
        MigrationHelper.blockRemappings.put("greenhouse.gearbox", "greenhouse");
        MigrationHelper.itemRemappings.put("greenhouse.control", "greenhouse");
        MigrationHelper.blockRemappings.put("greenhouse.control", "greenhouse");
        MigrationHelper.itemRemappings.put("greenhouse.fan", "climatiser");
        MigrationHelper.blockRemappings.put("greenhouse.fan", "climatiser");
        MigrationHelper.blockRemappings.put("greenhouse.heater", "climatiser");
        MigrationHelper.itemRemappings.put("greenhouse.heater", "climatiser");
        MigrationHelper.blockRemappings.put("greenhouse.dehumidifier", "climatiser");
        MigrationHelper.itemRemappings.put("greenhouse.dehumidifier", "climatiser");
        MigrationHelper.blockRemappings.put("greenhouse.humidifier", "climatiser");
        MigrationHelper.itemRemappings.put("greenhouse.humidifier", "climatiser");
        MigrationHelper.itemRemappings.put("greenhouse.dryer", "climatiser");
        MigrationHelper.blockRemappings.put("greenhouse.dryer", "climatiser");
        MigrationHelper.itemRemappings.put("pile_dirt", "loam");
        MigrationHelper.blockRemappings.put("pile_dirt", "loam");
        MigrationHelper.itemRemappings.put("pile_wood", "wood_pile");
        MigrationHelper.blockRemappings.put("pile_wood", "wood_pile");
        MigrationHelper.blockRemappings.put("pile_ash", "ash_block_0");
        MigrationHelper.blockRemappings.put("ash_block", "ash_block_0");
        addTileRemappingName("Alveary", "alveary_plain");
        addTileRemappingName("Swarm", "hive_wild");
        addTileRemappingName("AlvearySwarmer", "alveary_swarmer");
        addTileRemappingName("AlvearyHeater", "alveary_heater");
        addTileRemappingName("AlvearyFan", "alveary_fan");
        addTileRemappingName("AlvearyHygro", "alveary_hygro");
        addTileRemappingName("AlvearyStabiliser", "alveary_stabiliser");
        addTileRemappingName("AlvearySieve", "alveary_sieve");
        addTileRemappingName("Candle", "candle");
        addTileRemappingName("Sapling", "sapling");
        addTileRemappingName("Leaves", "leaves");
        addTileRemappingName("Pods", "pods");
        addTileRemappingName("Farm", "farm");
        addTileRemappingName("FarmGearbox", "farm_gearbox");
        addTileRemappingName("FarmHatch", "farm_hatch");
        addTileRemappingName("FarmValve", "farm_valve");
        addTileRemappingName("FarmControl", "farm_control");
        addTileRemappingName("Cocoon", "cocoon");
        addTileRemappingName("GeneticFilter", "genetic_filter");
        MigrationHelper.underscores = Pattern.compile("_");
    }
}
