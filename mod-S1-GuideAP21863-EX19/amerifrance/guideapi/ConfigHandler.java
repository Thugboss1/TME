// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi;

import com.google.common.collect.Maps;
import java.util.Iterator;
import amerifrance.guideapi.api.GuideAPI;
import java.io.File;
import net.minecraftforge.common.config.Configuration;
import amerifrance.guideapi.api.impl.Book;
import java.util.Map;

public class ConfigHandler
{
    public static final Map<Book, Boolean> SPAWN_BOOKS;
    public static Configuration config;
    public static boolean enableLogging;
    public static boolean canSpawnWithBooks;
    
    public static void init(final File file) {
        ConfigHandler.config = new Configuration(file);
        syncConfig();
    }
    
    public static void syncConfig() {
        String category = "Books";
        ConfigHandler.config.addCustomCategoryComment(category, "All settings related to Books.");
        ConfigHandler.canSpawnWithBooks = ConfigHandler.config.getBoolean("canSpawnWithBooks", category, true, "Allows books to spawn with new players.\nThis is a global override for all books.");
        category = "General";
        ConfigHandler.config.addCustomCategoryComment(category, "Miscellaneous settings.");
        ConfigHandler.enableLogging = ConfigHandler.config.getBoolean("enableLogging", category, true, "Enables extra information being printed to the console.");
        ConfigHandler.config.save();
    }
    
    public static void handleBookConfigs() {
        for (final Book book : GuideAPI.getBooks().values()) {
            ConfigHandler.SPAWN_BOOKS.put(book, ConfigHandler.config.getBoolean(book.getRegistryName().toString(), "Books.Spawn", book.shouldSpawnWithBook(), ""));
        }
        ConfigHandler.config.setCategoryComment("Books.Spawn", "If true, the user will spawn with the book.\nThis defaults to the value the book owner has set and is overridden by this config.");
        ConfigHandler.config.save();
    }
    
    static {
        SPAWN_BOOKS = Maps.newHashMap();
    }
}
