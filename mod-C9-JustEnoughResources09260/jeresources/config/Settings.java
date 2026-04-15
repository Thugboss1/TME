// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.config;

import jeresources.jei.JEIConfig;
import jeresources.registry.EnchantmentRegistry;
import jeresources.jei.dungeon.DungeonCategory;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;

public final class Settings
{
    public static int ITEMS_PER_ROW;
    public static int ITEMS_PER_COLUMN;
    public static Side side;
    public static boolean useDIYdata;
    public static String[] excludedEnchants;
    public static String[] hiddenCategories;
    public static boolean gameLoaded;
    public static boolean showDevData;
    public static List<Integer> excludedDimensions;
    
    public static void reload() {
        if (Settings.side == Side.CLIENT) {
            DungeonCategory.reloadSettings();
        }
        if (Settings.gameLoaded) {
            EnchantmentRegistry.getInstance().removeAll(Settings.excludedEnchants);
            JEIConfig.resetCategories();
            JEIConfig.hideCategories(Settings.hiddenCategories);
        }
    }
    
    static {
        Settings.gameLoaded = false;
    }
}
