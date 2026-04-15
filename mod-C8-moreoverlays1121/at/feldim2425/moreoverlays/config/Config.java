// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays.config;

import java.util.List;
import java.util.Arrays;
import java.util.HashSet;
import net.minecraft.init.Items;
import java.util.Set;

public class Config
{
    public static int light_UpRange;
    public static int light_DownRange;
    public static int light_HRange;
    public static boolean light_IgnoreLayer;
    public static int light_SaveLevel;
    public static int chunk_EdgeRadius;
    public static boolean chunk_ShowMiddle;
    public static Set<String> itemsearch_matchNbt;
    public static int render_chunkEdgeColor;
    public static int render_chunkGridColor;
    public static int render_chunkMiddleColor;
    public static float render_chunkLineWidth;
    public static int render_spawnAColor;
    public static int render_spawnNColor;
    public static float render_spawnLineWidth;
    
    public static void loadValues() {
        ConfigHandler.config.setCategoryComment("lightoverlay", "Settings for the light / mobspawn overlay");
        Config.light_UpRange = ConfigHandler.config.get("lightoverlay", "uprange", 4, "Range of the lightoverlay (positive Y)").getInt();
        Config.light_DownRange = ConfigHandler.config.get("lightoverlay", "downrange", 16, "Range of the lightoverlay (negative Y)").getInt();
        Config.light_HRange = ConfigHandler.config.get("lightoverlay", "hrange", 16, "Range of the lightoverlay (Horizontal N,E,S,W)").getInt();
        Config.light_IgnoreLayer = ConfigHandler.config.get("lightoverlay", "ignoreLayer", false, "Ignore if there in no 2 Block space to spawn. (Less lag if true)").getBoolean();
        Config.light_SaveLevel = ConfigHandler.config.get("lightoverlay", "saveLevel", 8, "Minimum save light level where no mobs can spawn").getInt();
        ConfigHandler.config.setCategoryComment("chunkbounds", "Settings for the chunk bounds overlay");
        Config.chunk_EdgeRadius = ConfigHandler.config.get("chunkbounds", "radius", 1, "Radius (in Chunks) to show the edges (red line)").getInt();
        Config.chunk_ShowMiddle = ConfigHandler.config.get("chunkbounds", "middle", true, "Show the middle of the current Chunk (yellow line)").getBoolean();
        ConfigHandler.config.setCategoryComment("itemsearch", "Settings for the item search feature");
        final String[] item_useNBT = ConfigHandler.config.get("itemsearch", "matchNBT", new String[] { Items.field_151134_bR.getRegistryName().toString() }, "Items where the NBT of an Item matters and should not be ignored").getStringList();
        Config.itemsearch_matchNbt = new HashSet<String>();
        Arrays.asList(item_useNBT).forEach(item -> Config.itemsearch_matchNbt.add(item));
        ConfigHandler.config.setCategoryComment("rendersettings", "Settings for lines & colors\nValues: 0xRRGGBB (Hex)");
        Config.render_chunkEdgeColor = ConfigHandler.config.get("rendersettings", "chunk_edge_color", 16711680, "Color for the chunk edge").getInt();
        Config.render_chunkGridColor = ConfigHandler.config.get("rendersettings", "chunk_grid_color", 65280, "Color for the chunk grid").getInt();
        Config.render_chunkMiddleColor = ConfigHandler.config.get("rendersettings", "chunk_mid_color", 16776960, "Color for the middle chunk line").getInt();
        Config.render_chunkLineWidth = (float)ConfigHandler.config.get("rendersettings", "chunk_line_width", 1.5, "Line width for chunk boundaries").getDouble();
        Config.render_spawnAColor = ConfigHandler.config.get("rendersettings", "spawn_always_color", 16711680, "Color the X that marks \"Spawns always possible\"").getInt();
        Config.render_spawnNColor = ConfigHandler.config.get("rendersettings", "spawn_night_color", 16776960, "Color the X that marks \"Spawns at night possible\"").getInt();
        Config.render_spawnLineWidth = (float)ConfigHandler.config.get("rendersettings", "spawn_line_width", 2, "Line width for spawn indication").getDouble();
        if (ConfigHandler.config.hasChanged()) {
            ConfigHandler.config.save();
        }
    }
    
    public static void getCategories(final List<String> list) {
        list.add("lightoverlay");
        list.add("chunkbounds");
        list.add("itemsearch");
        list.add("rendersettings");
    }
}
