// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.recipe;

import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import java.io.FileNotFoundException;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import net.minecraftforge.oredict.OreDictionary;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.io.Reader;
import com.google.gson.stream.JsonReader;
import java.io.FileReader;
import java.nio.file.DirectoryStream;
import java.io.OutputStream;
import java.io.InputStream;
import java.util.Iterator;
import java.nio.file.Path;
import java.util.ArrayList;
import java.io.IOException;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.io.File;
import java.util.LinkedList;
import net.minecraft.world.biome.Biome;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import java.util.List;

public class LaserDrillEntry
{
    public static List<ResourceLocation> default_files;
    public static List<LaserDrillEntry>[] LASER_DRILL_ENTRIES;
    public static List<LaserDrillEntryExtended> LASER_DRILL_UNIQUE_VALUES;
    private int laserMeta;
    private ItemStack stack;
    private int weight;
    private List<Biome> whitelist;
    private List<Biome> blacklist;
    
    public LaserDrillEntry(final int laserMeta, final ItemStack stack, final int weight, final List<Biome> whitelist, final List<Biome> blacklist) {
        this.laserMeta = laserMeta;
        this.stack = stack;
        this.weight = weight;
        this.whitelist = whitelist;
        this.blacklist = blacklist;
    }
    
    public static void addOreFile(final ResourceLocation l) {
        if (LaserDrillEntry.default_files == null) {
            LaserDrillEntry.default_files = new LinkedList<ResourceLocation>();
        }
        LaserDrillEntry.default_files.add(l);
    }
    
    public static void loadLaserConfigs(final File configDir) {
        final Path ores_path = configDir.toPath().resolve("laser_drill_ores");
        if (!Files.exists(ores_path, new LinkOption[0])) {
            ores_path.toFile().mkdir();
        }
        for (final ResourceLocation l : LaserDrillEntry.default_files) {
            final Path l_path = ores_path.resolve(l.func_110623_a());
            if (!Files.exists(l_path, new LinkOption[0])) {
                InputStream in = null;
                try {
                    in = LaserDrillEntry.class.getClassLoader().getResourceAsStream("assets/" + l.func_110624_b() + "/" + l.func_110623_a());
                    final OutputStream out = new FileOutputStream(l_path.toFile());
                    final byte[] buffer = new byte[4096];
                    int read;
                    while ((read = in.read(buffer)) > 0) {
                        out.write(buffer, 0, read);
                    }
                    out.close();
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
        }
        LaserDrillEntry.LASER_DRILL_ENTRIES = new LinkedList[256];
        for (int i = 0; i < LaserDrillEntry.LASER_DRILL_ENTRIES.length; ++i) {
            LaserDrillEntry.LASER_DRILL_ENTRIES[i] = new LinkedList<LaserDrillEntry>();
        }
        LaserDrillEntry.LASER_DRILL_UNIQUE_VALUES = new ArrayList<LaserDrillEntryExtended>();
        try {
            final DirectoryStream<Path> ds = Files.newDirectoryStream(ores_path, "*.{json}");
            for (final Path p : ds) {
                loadConfig(p.toFile());
            }
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
    }
    
    public static void loadConfig(final File f) {
        try {
            final JsonReader j = new JsonReader((Reader)new FileReader(f));
            final JsonArray head = new JsonParser().parse(j).getAsJsonArray();
            for (final JsonElement o : head) {
                final JsonObject ore = o.getAsJsonObject();
                final String itemName = ore.getAsJsonPrimitive("item").getAsString();
                ItemStack itemStack;
                if (itemName.startsWith("ore")) {
                    if (!OreDictionary.doesOreNameExist(itemName) || OreDictionary.getOres(itemName).size() <= 0) {
                        continue;
                    }
                    itemStack = ((ItemStack)OreDictionary.getOres(itemName).get(0)).func_77946_l();
                }
                else {
                    final String[] item_strings = itemName.split(":");
                    final ResourceLocation item_location = new ResourceLocation(item_strings[0], item_strings[1]);
                    final Item item = (Item)ForgeRegistries.ITEMS.getValue(item_location);
                    if (item == null) {
                        continue;
                    }
                    if (item_strings.length > 2) {
                        itemStack = new ItemStack(item, 1, Integer.parseInt(item_strings[2]));
                    }
                    else {
                        itemStack = new ItemStack(item);
                    }
                }
                if (itemStack.func_190926_b()) {
                    continue;
                }
                final int color = ore.getAsJsonPrimitive("color").getAsInt();
                final JsonArray rarities = ore.getAsJsonArray("rarity");
                for (final JsonElement r : rarities) {
                    final JsonObject rarity_data = r.getAsJsonObject();
                    final List<Biome> whitelist = new LinkedList<Biome>();
                    final List<Biome> blacklist = new LinkedList<Biome>();
                    final String[] blacklist_strings = rarity_data.getAsJsonPrimitive("blacklist").getAsString().split(",");
                    for (int i = 0; i < blacklist_strings.length; ++i) {
                        if (!blacklist_strings[i].isEmpty()) {
                            final Biome biome = (Biome)ForgeRegistries.BIOMES.getValue(new ResourceLocation(blacklist_strings[i].trim()));
                            if (biome != null) {
                                blacklist.add(biome);
                            }
                        }
                    }
                    final String[] whitelist_strings = rarity_data.getAsJsonPrimitive("whitelist").getAsString().split(",");
                    for (int k = 0; k < whitelist_strings.length; ++k) {
                        if (!whitelist_strings[k].isEmpty()) {
                            final Biome biome2 = (Biome)ForgeRegistries.BIOMES.getValue(new ResourceLocation(whitelist_strings[k].trim()));
                            if (biome2 != null) {
                                whitelist.add(biome2);
                            }
                        }
                    }
                    final int amount = rarity_data.get("weight").getAsInt();
                    final int min_depth = rarity_data.get("depth_min").getAsInt();
                    final int max_depth = rarity_data.get("depth_max").getAsInt();
                    for (int d = min_depth; d <= max_depth; ++d) {
                        LaserDrillEntry.LASER_DRILL_ENTRIES[d].add(new LaserDrillEntry(color, itemStack, amount, whitelist, blacklist));
                    }
                    findForOre(itemStack, new LaserDrillEntryExtended(color, itemStack)).getRarities().add(new OreRarity(amount, whitelist, blacklist, max_depth, min_depth));
                }
            }
            j.close();
        }
        catch (final FileNotFoundException e) {
            e.printStackTrace();
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
    }
    
    public static LaserDrillEntryExtended findForOre(final ItemStack itemStack, final LaserDrillEntryExtended defaultEntry) {
        for (final LaserDrillEntryExtended laserDrillUniqueValue : LaserDrillEntry.LASER_DRILL_UNIQUE_VALUES) {
            if (itemStack.func_77969_a(laserDrillUniqueValue.getStack())) {
                return laserDrillUniqueValue;
            }
        }
        LaserDrillEntry.LASER_DRILL_UNIQUE_VALUES.add(defaultEntry);
        return defaultEntry;
    }
    
    public int getLaserMeta() {
        return this.laserMeta;
    }
    
    public ItemStack getStack() {
        return this.stack;
    }
    
    public int getWeight() {
        return this.weight;
    }
    
    public List<Biome> getBlacklist() {
        return this.blacklist;
    }
    
    public List<Biome> getWhitelist() {
        return this.whitelist;
    }
    
    @Override
    public String toString() {
        return this.stack.func_82833_r();
    }
    
    static {
        LaserDrillEntry.default_files = null;
    }
    
    public static class LaserDrillEntryExtended
    {
        private int laserMeta;
        private ItemStack stack;
        private List<OreRarity> rarities;
        
        public LaserDrillEntryExtended(final int laserMeta, final ItemStack stack) {
            this.laserMeta = laserMeta;
            this.stack = stack;
            this.rarities = new ArrayList<OreRarity>();
        }
        
        public int getLaserMeta() {
            return this.laserMeta;
        }
        
        public ItemStack getStack() {
            return this.stack;
        }
        
        public List<OreRarity> getRarities() {
            return this.rarities;
        }
    }
    
    public static class OreRarity
    {
        private int weight;
        private List<Biome> whitelist;
        private List<Biome> blacklist;
        private int maxY;
        private int minY;
        
        public OreRarity(final int weight, final List<Biome> whitelist, final List<Biome> blacklist, final int maxY, final int minY) {
            this.weight = weight;
            this.whitelist = whitelist;
            this.blacklist = blacklist;
            this.maxY = maxY;
            this.minY = minY;
        }
        
        public int getWeight() {
            return this.weight;
        }
        
        public List<Biome> getWhitelist() {
            return this.whitelist;
        }
        
        public List<Biome> getBlacklist() {
            return this.blacklist;
        }
        
        public int getMaxY() {
            return this.maxY;
        }
        
        public int getMinY() {
            return this.minY;
        }
    }
}
