// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos;

import net.minecraftforge.common.config.Property;
import net.minecraftforge.common.config.Configuration;

public class ModConfigs
{
    public static boolean CosArmorGuiButton_Hidden;
    public static int CosArmorGuiButton_Left;
    public static int CosArmorGuiButton_Top;
    public static boolean CosArmorToggleButton_Hidden;
    public static int CosArmorToggleButton_Left;
    public static int CosArmorToggleButton_Top;
    public static boolean CosArmorToggleButton_Baubles;
    public static boolean CosArmorKeepThroughDeath;
    public static boolean CosArmorDisableRecipeBook;
    private static Configuration lastConfig;
    
    public static Configuration getLastConfig() {
        return ModConfigs.lastConfig;
    }
    
    public static void loadConfigs(final Configuration config) {
        ModConfigs.lastConfig = config;
        Property prop = config.get("general", "CosArmorGuiButton_Hidden", false);
        prop.setComment("Hide CosArmorGuiButton? (this has no effect on the server side)");
        ModConfigs.CosArmorGuiButton_Hidden = prop.getBoolean();
        prop = config.get("general", "CosArmorGuiButton_Left", 65);
        prop.setComment("The distance from left of the inventory gui for CosArmorGuiButton. (this has no effect on the server side)");
        ModConfigs.CosArmorGuiButton_Left = prop.getInt();
        prop = config.get("general", "CosArmorGuiButton_Top", 67);
        prop.setComment("The distance from top of the inventory gui for CosArmorGuiButton. (this has no effect on the server side)");
        ModConfigs.CosArmorGuiButton_Top = prop.getInt();
        prop = config.get("general", "CosArmorToggleButton_Hidden", false);
        prop.setComment("Hide CosArmorToggleButton? (this has no effect on the server side)");
        ModConfigs.CosArmorToggleButton_Hidden = prop.getBoolean();
        prop = config.get("general", "CosArmorToggleButton_Left", 59);
        prop.setComment("The distance from left of the inventory gui for CosArmorToggleButton. (this has no effect on the server side)");
        ModConfigs.CosArmorToggleButton_Left = prop.getInt();
        prop = config.get("general", "CosArmorToggleButton_Top", 72);
        prop.setComment("The distance from top of the inventory gui for CosArmorToggleButton. (this has no effect on the server side)");
        ModConfigs.CosArmorToggleButton_Top = prop.getInt();
        prop = config.get("general", "CosArmorToggleButton_Baubles", true);
        prop.setComment("Add buttons to bauble slots so that you can hide them. (this has no effect on the server side)");
        ModConfigs.CosArmorToggleButton_Baubles = prop.getBoolean();
        prop = config.get("general", "CosArmorKeepThroughDeath", false);
        prop.setComment("If you want to keep your cosmetic slots through death, change this to true. (if you are on a server, only the setting on the server side will take effect)");
        ModConfigs.CosArmorKeepThroughDeath = prop.getBoolean();
        prop = config.get("general", "CosArmorDisableRecipeBook", false);
        prop.setComment("If you want to disable the RecipeBook in CosmeticArmorInventory, change this to true. (you need to make sure this is same as the server to avoid potential de-sync issues)");
        ModConfigs.CosArmorDisableRecipeBook = prop.getBoolean();
        if (config.hasChanged()) {
            config.save();
        }
    }
    
    static {
        ModConfigs.CosArmorGuiButton_Hidden = false;
        ModConfigs.CosArmorGuiButton_Left = 65;
        ModConfigs.CosArmorGuiButton_Top = 67;
        ModConfigs.CosArmorToggleButton_Hidden = false;
        ModConfigs.CosArmorToggleButton_Left = 59;
        ModConfigs.CosArmorToggleButton_Top = 72;
        ModConfigs.CosArmorToggleButton_Baubles = true;
        ModConfigs.CosArmorKeepThroughDeath = false;
        ModConfigs.CosArmorDisableRecipeBook = false;
    }
}
