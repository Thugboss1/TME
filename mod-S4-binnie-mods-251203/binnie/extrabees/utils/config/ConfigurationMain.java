// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.utils.config;

import net.minecraftforge.common.config.Configuration;

public class ConfigurationMain implements IConfigurable
{
    private static final String WORLDGEN = "World-Gen";
    private static boolean canQuarryMineHives;
    private static float waterHiveRate;
    private static float rockHiveRate;
    private static float netherHiveRate;
    private static float marbleHiveRate;
    
    public static boolean isCanQuarryMineHives() {
        return ConfigurationMain.canQuarryMineHives;
    }
    
    public static float getWaterHiveRate() {
        return ConfigurationMain.waterHiveRate;
    }
    
    public static float getRockHiveRate() {
        return ConfigurationMain.rockHiveRate;
    }
    
    public static float getNetherHiveRate() {
        return ConfigurationMain.netherHiveRate;
    }
    
    public static float getMarbleHiveRate() {
        return ConfigurationMain.marbleHiveRate;
    }
    
    @Override
    public void configure(final Configuration config) {
        ConfigurationMain.canQuarryMineHives = config.getBoolean("canQuarryMineHives", "general", true, "Sets whether a quarry will be able to mine hives or not.");
        config.addCustomCategoryComment("World-Gen", "WorldGen settings for ExtraBees");
        ConfigurationMain.waterHiveRate = config.getFloat("waterHiveRate", "World-Gen", 2.0f, 0.0f, 10.0f, "Sets the worldgen spawn chance for water hives.");
        ConfigurationMain.rockHiveRate = config.getFloat("rockHiveRate", "World-Gen", 2.0f, 0.0f, 10.0f, "Sets the worldgen spawn chance for rock hives.");
        ConfigurationMain.netherHiveRate = config.getFloat("netherHiveRate", "World-Gen", 2.0f, 0.0f, 10.0f, "Sets the worldgen spawn chance for nether hives.");
        ConfigurationMain.marbleHiveRate = config.getFloat("marbleHiveRate", "World-Gen", 2.0f, 0.0f, 10.0f, "Sets the worldgen spawn chance for marble hives.");
    }
    
    static {
        ConfigurationMain.canQuarryMineHives = true;
        ConfigurationMain.waterHiveRate = 2.0f;
        ConfigurationMain.rockHiveRate = 2.0f;
        ConfigurationMain.netherHiveRate = 2.0f;
        ConfigurationMain.marbleHiveRate = 2.0f;
    }
}
