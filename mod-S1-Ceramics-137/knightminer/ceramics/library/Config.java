// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.library;

import com.google.gson.JsonSyntaxException;
import net.minecraft.util.JsonUtils;
import java.util.function.BooleanSupplier;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IConditionFactory;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.common.config.Configuration;

public class Config
{
    public static boolean bucketEnabled;
    public static boolean bucketSand;
    public static boolean placeClayBucket;
    public static boolean bucketHotFluids;
    public static boolean shearsEnabled;
    public static boolean armorEnabled;
    public static boolean barrelEnabled;
    public static boolean porcelainEnabled;
    public static boolean porcelainOredictSmelting;
    public static boolean fancyBricksEnabled;
    public static boolean brickWallEnabled;
    public static boolean faucetEnabled;
    public static boolean rainbowClayEnabled;
    public static boolean rawClayArmorEnabled;
    public static int barrelClayCapacity;
    public static int barrelPorcelainCapacity;
    static Configuration configFile;
    
    private Config() {
    }
    
    public static void load(final FMLPreInitializationEvent event) {
        Config.configFile = new Configuration(event.getSuggestedConfigurationFile(), "0.1", false);
        Config.bucketEnabled = Config.configFile.getBoolean("bucket", "enabled", true, "Enables the clay bucket, an alternative to the iron bucket that breaks from hot liquids");
        Config.configFile.moveProperty("enabled", "bucketSand", "bucket");
        Config.configFile.renameProperty("bucket", "bucketSand", "sand");
        Config.bucketSand = Config.configFile.getBoolean("sand", "bucket", true, "Allows the clay bucket to pick up sand and gravel, because why not?");
        Config.configFile.moveProperty("enabled", "placeClayBucket", "bucket");
        Config.placeClayBucket = (Config.configFile.getBoolean("placeClayBucket", "bucket", false, "Allows the unfired clay bucket to be placed in the world, for the sake of block based kilns. Normal clay buckets remain unplaceable") && Config.bucketEnabled);
        Config.bucketHotFluids = Config.configFile.getBoolean("hotFluids", "bucket", true, "If true, the clay bucket can hold hot fluids and breaks when emptying. If false they cannot be picked up at all");
        Config.shearsEnabled = Config.configFile.getBoolean("shears", "enabled", true, "Enables the clay shears, faster than iron shears but less duribility");
        Config.armorEnabled = Config.configFile.getBoolean("armor", "enabled", true, "Enables the clay armor, an early game alternative to leather");
        Config.rawClayArmorEnabled = (Config.configFile.getBoolean("rawClayArmorEnabled", "enabled", true, "Allows you to create armor out of clay directly which has one durability and terriable protection.") && Config.armorEnabled);
        Config.barrelEnabled = Config.configFile.getBoolean("barrel", "enabled", true, "Enables the clay barrel, a liquid tank that can be expanded upwards");
        Config.porcelainEnabled = Config.configFile.getBoolean("porcelain", "enabled", true, "Enables porcelain, a whiter clay that produces true colors when dyed");
        Config.porcelainOredictSmelting = Config.configFile.getBoolean("oredictSmelting", "porcelain", Config.porcelainOredictSmelting, "Pulls recipes from the oredict for smelting porcelain bricks. If disabled just adds one static recipe using ceramics porcelain");
        Config.fancyBricksEnabled = Config.configFile.getBoolean("fancyBricks", "enabled", true, "Enables four additional decorative bricks");
        Config.rainbowClayEnabled = Config.configFile.getBoolean("rainbowClay", "enabled", true, "Enables clay bricks and blocks with a rainbow animation. Includes brick slabs, stairs, and walls.");
        Config.brickWallEnabled = Config.configFile.getBoolean("brickWall", "enabled", true, "Enables walls made of vanilla bricks. Mainly here if another mod provides this feature (e.g. Quark)");
        Config.faucetEnabled = Config.configFile.getBoolean("porcelainFaucet", "enabled", true, "Enables faucets and channels for moving fluids. If porcelain is not enabled, they will be made from normal clay instead of porcelain.");
        Config.barrelClayCapacity = Config.configFile.getInt("capacityClay", "barrel", 4, 1, 100, "Storage capacity for clay barrels in buckets. This determines the base and the amount each extension adds. Changing this will require breaking and replacing the barrel to update.");
        Config.barrelPorcelainCapacity = Config.configFile.getInt("capacityPorcelain", "barrel", 6, 1, 100, "Storage capacity for porcelain barrels in buckets. This determines the base and the amount each extension adds. Changing this will require breaking and replacing the barrel to update.");
        if (Config.configFile.hasChanged()) {
            Config.configFile.save();
        }
    }
    
    static {
        Config.bucketEnabled = true;
        Config.bucketSand = true;
        Config.placeClayBucket = false;
        Config.bucketHotFluids = true;
        Config.shearsEnabled = true;
        Config.armorEnabled = true;
        Config.barrelEnabled = true;
        Config.porcelainEnabled = true;
        Config.porcelainOredictSmelting = true;
        Config.fancyBricksEnabled = true;
        Config.brickWallEnabled = true;
        Config.faucetEnabled = true;
        Config.rainbowClayEnabled = true;
        Config.rawClayArmorEnabled = true;
        Config.barrelClayCapacity = 4;
        Config.barrelPorcelainCapacity = 6;
    }
    
    public static class ConditionConfig implements IConditionFactory
    {
        public BooleanSupplier parse(final JsonContext context, final JsonObject json) {
            final String enabled = JsonUtils.func_151200_h(json, "enabled");
            return () -> configEnabled(enabled);
        }
        
        private static boolean configEnabled(final String config) {
            switch (config) {
                case "barrel": {
                    return Config.barrelEnabled;
                }
                case "bucket": {
                    return Config.bucketEnabled;
                }
                case "bucket_block": {
                    return Config.placeClayBucket;
                }
                case "armor": {
                    return Config.armorEnabled;
                }
                case "raw_armor": {
                    return Config.rawClayArmorEnabled;
                }
                case "faucet": {
                    return Config.faucetEnabled;
                }
                case "fancy_bricks": {
                    return Config.fancyBricksEnabled;
                }
                case "brick_wall": {
                    return Config.brickWallEnabled;
                }
                case "rainbow_clay": {
                    return Config.rainbowClayEnabled;
                }
                case "porcelain": {
                    return Config.porcelainEnabled;
                }
                case "shears": {
                    return Config.shearsEnabled;
                }
                default: {
                    throw new JsonSyntaxException("Config option '" + config + "' does not exist");
                }
            }
        }
    }
}
