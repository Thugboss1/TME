// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.util;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;

public class MissingMappingsHandler
{
    @SubscribeEvent
    public void missingBlockMappings(final RegistryEvent.MissingMappings<Block> event) {
        for (final RegistryEvent.MissingMappings.Mapping<Block> entry : event.getAllMappings()) {
            final String path = entry.key.func_110623_a();
            replaceOldChestBlock(path, entry);
        }
    }
    
    @SubscribeEvent
    public void missingItemMappings(final RegistryEvent.MissingMappings<Item> event) {
        for (final RegistryEvent.MissingMappings.Mapping<Item> entry : event.getAllMappings()) {
            final String path = entry.key.func_110623_a();
            replaceOldChestItem(path, entry);
            replaceOldUpgrades(path, entry);
            replaceNewUpgrades(path, entry);
        }
    }
    
    private static void replaceOldChestBlock(String path, final RegistryEvent.MissingMappings.Mapping<Block> mapping) {
        if (path.endsWith("blockironchest")) {
            path = path.replace("blockironchest", "iron_chest");
            final ResourceLocation newRes = new ResourceLocation(mapping.key.func_110624_b(), path);
            final Block block = (Block)ForgeRegistries.BLOCKS.getValue(newRes);
            if (block != null) {
                mapping.remap((IForgeRegistryEntry)block);
            }
        }
    }
    
    private static void replaceOldChestItem(String path, final RegistryEvent.MissingMappings.Mapping<Item> mapping) {
        if (path.endsWith("blockironchest")) {
            path = path.replace("blockironchest", "iron_chest");
            final ResourceLocation newRes = new ResourceLocation(mapping.key.func_110624_b(), path);
            final Item item = (Item)ForgeRegistries.ITEMS.getValue(newRes);
            if (item != null) {
                mapping.remap((IForgeRegistryEntry)item);
            }
        }
    }
    
    private static void replaceOldUpgrades(String path, final RegistryEvent.MissingMappings.Mapping<Item> mapping) {
        if (path.endsWith("irongoldupgrade")) {
            path = path.replace("irongoldupgrade", "iron_gold_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
        if (path.endsWith("golddiamondupgrade")) {
            path = path.replace("golddiamondupgrade", "gold_diamond_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
        if (path.endsWith("coppersilverupgrade")) {
            path = path.replace("coppersilverupgrade", "copper_silver_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
        if (path.endsWith("silvergoldupgrade")) {
            path = path.replace("silvergoldupgrade", "silver_gold_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
        if (path.endsWith("copperironupgrade")) {
            path = path.replace("copperironupgrade", "copper_iron_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
        if (path.endsWith("diamondcrystalupgrade")) {
            path = path.replace("diamondcrystalupgrade", "diamond_crystal_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
        if (path.endsWith("woodironupgrade")) {
            path = path.replace("woodironupgrade", "wood_iron_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
        if (path.endsWith("woodcopperupgrade")) {
            path = path.replace("woodcopperupgrade", "wood_copper_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
        if (path.endsWith("diamondobsidianupgrade")) {
            path = path.replace("diamondobsidianupgrade", "diamond_obsidian_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
    }
    
    private static void replaceNewUpgrades(String path, final RegistryEvent.MissingMappings.Mapping<Item> mapping) {
        if (path.endsWith("iron_gold_upgrade")) {
            path = path.replace("iron_gold_upgrade", "iron_gold_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
        if (path.endsWith("gold_diamond_upgrade")) {
            path = path.replace("gold_diamond_upgrade", "gold_diamond_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
        if (path.endsWith("copper_silver_upgrade")) {
            path = path.replace("copper_silver_upgrade", "copper_silver_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
        if (path.endsWith("silver_gold_upgrade")) {
            path = path.replace("silver_gold_upgrade", "silver_gold_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
        if (path.endsWith("copper_iron_upgrade")) {
            path = path.replace("copper_iron_upgrade", "copper_iron_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
        if (path.endsWith("diamond_crystal_upgrade")) {
            path = path.replace("diamond_crystal_upgrade", "diamond_crystal_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
        if (path.endsWith("wood_iron_upgrade")) {
            path = path.replace("wood_iron_upgrade", "wood_iron_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
        if (path.endsWith("wood_copper_upgrade")) {
            path = path.replace("wood_copper_upgrade", "wood_copper_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
        if (path.endsWith("diamond_obsidian_upgrade")) {
            path = path.replace("diamond_obsidian_upgrade", "diamond_obsidian_chest_upgrade");
            replaceUpgradeItem(path, mapping);
        }
    }
    
    private static void replaceUpgradeItem(final String path, final RegistryEvent.MissingMappings.Mapping<Item> mapping) {
        final ResourceLocation newRes = new ResourceLocation(mapping.key.func_110624_b(), path);
        final Item item = (Item)ForgeRegistries.ITEMS.getValue(newRes);
        if (item != null) {
            mapping.remap((IForgeRegistryEntry)item);
        }
    }
}
