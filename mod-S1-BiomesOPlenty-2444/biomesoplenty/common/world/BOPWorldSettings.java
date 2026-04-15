// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world;

import com.google.gson.GsonBuilder;
import java.io.File;
import biomesoplenty.core.BiomesOPlenty;
import biomesoplenty.api.config.IConfigObj;
import biomesoplenty.common.util.config.BOPConfig;
import com.google.gson.JsonElement;
import java.util.Locale;
import com.google.gson.JsonObject;
import com.google.gson.Gson;
import biomesoplenty.api.config.IBOPWorldSettings;

public class BOPWorldSettings implements IBOPWorldSettings
{
    public static Gson serializer;
    public LandMassScheme landScheme;
    public TemperatureVariationScheme tempScheme;
    public RainfallVariationScheme rainScheme;
    public BiomeSize biomeSize;
    public float amplitude;
    public boolean generateBopGems;
    public boolean generatePoisonIvy;
    public boolean generateBerryBushes;
    public boolean generateThorns;
    public boolean generateQuicksand;
    public boolean generateLiquidPoison;
    public boolean generateHotSprings;
    public boolean generateNetherHives;
    public boolean generateEndFeatures;
    public int seaLevel;
    public boolean useCaves;
    public boolean useDungeons;
    public int dungeonChance;
    public boolean useStrongholds;
    public boolean useVillages;
    public boolean useMineShafts;
    public boolean useTemples;
    public boolean useMonuments;
    public boolean useRavines;
    public boolean useWaterLakes;
    public int waterLakeChance;
    public boolean useLavaLakes;
    public int lavaLakeChance;
    public boolean useLavaOceans;
    public boolean useMansions;
    public float coordinateScale;
    public float heightScale;
    public float upperLimitScale;
    public float lowerLimitScale;
    public float mainNoiseScaleX;
    public float mainNoiseScaleY;
    public float mainNoiseScaleZ;
    
    public BOPWorldSettings() {
        this.landScheme = LandMassScheme.VANILLA;
        this.tempScheme = TemperatureVariationScheme.MEDIUM_ZONES;
        this.rainScheme = RainfallVariationScheme.MEDIUM_ZONES;
        this.biomeSize = BiomeSize.MEDIUM;
        this.amplitude = 1.0f;
        this.generateBopGems = true;
        this.generatePoisonIvy = false;
        this.generateBerryBushes = true;
        this.generateThorns = true;
        this.generateQuicksand = true;
        this.generateLiquidPoison = true;
        this.generateHotSprings = true;
        this.generateNetherHives = true;
        this.generateEndFeatures = true;
        this.setDefault();
    }
    
    public BOPWorldSettings(final String jsonString) {
        this.landScheme = LandMassScheme.VANILLA;
        this.tempScheme = TemperatureVariationScheme.MEDIUM_ZONES;
        this.rainScheme = RainfallVariationScheme.MEDIUM_ZONES;
        this.biomeSize = BiomeSize.MEDIUM;
        this.amplitude = 1.0f;
        this.generateBopGems = true;
        this.generatePoisonIvy = false;
        this.generateBerryBushes = true;
        this.generateThorns = true;
        this.generateQuicksand = true;
        this.generateLiquidPoison = true;
        this.generateHotSprings = true;
        this.generateNetherHives = true;
        this.generateEndFeatures = true;
        this.setDefault();
        this.fromJson(jsonString);
    }
    
    public String toJson() {
        final JsonObject obj = new JsonObject();
        obj.addProperty("landScheme", this.landScheme.name().toLowerCase(Locale.ENGLISH));
        obj.addProperty("tempScheme", this.tempScheme.name().toLowerCase(Locale.ENGLISH));
        obj.addProperty("rainScheme", this.rainScheme.name().toLowerCase(Locale.ENGLISH));
        obj.addProperty("biomeSize", this.biomeSize.name().toLowerCase(Locale.ENGLISH));
        obj.addProperty("amplitude", (Number)this.amplitude);
        obj.addProperty("generateBopOre", Boolean.valueOf(this.generateBopGems));
        obj.addProperty("generatePoisonIvy", Boolean.valueOf(this.generatePoisonIvy));
        obj.addProperty("generateBerryBushes", Boolean.valueOf(this.generateBerryBushes));
        obj.addProperty("generateThorns", Boolean.valueOf(this.generateThorns));
        obj.addProperty("generateQuicksand", Boolean.valueOf(this.generateQuicksand));
        obj.addProperty("generateLiquidPoison", Boolean.valueOf(this.generateLiquidPoison));
        obj.addProperty("generateHotSprings", Boolean.valueOf(this.generateHotSprings));
        obj.addProperty("generateNetherHives", Boolean.valueOf(this.generateNetherHives));
        obj.addProperty("generateEndFeatures", Boolean.valueOf(this.generateEndFeatures));
        obj.addProperty("mainNoiseScaleX", (Number)this.mainNoiseScaleX);
        obj.addProperty("mainNoiseScaleY", (Number)this.mainNoiseScaleY);
        obj.addProperty("mainNoiseScaleZ", (Number)this.mainNoiseScaleZ);
        obj.addProperty("coordinateScale", (Number)this.coordinateScale);
        obj.addProperty("heightScale", (Number)this.heightScale);
        obj.addProperty("upperLimitScale", (Number)this.upperLimitScale);
        obj.addProperty("lowerLimitScale", (Number)this.lowerLimitScale);
        return BOPWorldSettings.serializer.toJson((JsonElement)obj);
    }
    
    public void fromJson(final String jsonString) {
        this.fromConfigObj(new BOPConfig.ConfigObj(jsonString));
    }
    
    public void fromConfigObj(final IConfigObj worldConfig) {
        this.landScheme = worldConfig.getEnum("landScheme", this.landScheme, LandMassScheme.class);
        this.tempScheme = worldConfig.getEnum("tempScheme", this.tempScheme, TemperatureVariationScheme.class);
        this.rainScheme = worldConfig.getEnum("rainScheme", this.rainScheme, RainfallVariationScheme.class);
        this.biomeSize = worldConfig.getEnum("biomeSize", this.biomeSize, BiomeSize.class);
        this.amplitude = worldConfig.getFloat("amplitude", this.amplitude);
        this.generateBopGems = worldConfig.getBool("generateBopOre", this.generateBopGems);
        this.generatePoisonIvy = worldConfig.getBool("generatePoisonIvy", this.generatePoisonIvy);
        this.generateBerryBushes = worldConfig.getBool("generateBerryBushes", this.generateBerryBushes);
        this.generateThorns = worldConfig.getBool("generateThorns", this.generateThorns);
        this.generateQuicksand = worldConfig.getBool("generateQuicksand", this.generateQuicksand);
        this.generateLiquidPoison = worldConfig.getBool("generateLiquidPoison", this.generateLiquidPoison);
        this.generateHotSprings = worldConfig.getBool("generateHotSprings", this.generateHotSprings);
        this.generateNetherHives = worldConfig.getBool("generateNetherHives", this.generateNetherHives);
        this.generateEndFeatures = worldConfig.getBool("generateEndFeatures", this.generateEndFeatures);
        this.mainNoiseScaleX = worldConfig.getFloat("mainNoiseScaleX", this.mainNoiseScaleX);
        this.mainNoiseScaleY = worldConfig.getFloat("mainNoiseScaleY", this.mainNoiseScaleY);
        this.mainNoiseScaleZ = worldConfig.getFloat("mainNoiseScaleZ", this.mainNoiseScaleZ);
        this.coordinateScale = worldConfig.getFloat("coordinateScale", this.coordinateScale);
        this.heightScale = worldConfig.getFloat("heightScale", this.heightScale);
        this.upperLimitScale = worldConfig.getFloat("upperLimitScale", this.upperLimitScale);
        this.lowerLimitScale = worldConfig.getFloat("lowerLimitScale", this.lowerLimitScale);
    }
    
    public void setDefault() {
        this.landScheme = LandMassScheme.VANILLA;
        this.tempScheme = TemperatureVariationScheme.MEDIUM_ZONES;
        this.rainScheme = RainfallVariationScheme.MEDIUM_ZONES;
        this.biomeSize = BiomeSize.MEDIUM;
        this.amplitude = 1.0f;
        this.generateBopGems = true;
        this.generatePoisonIvy = false;
        this.generateBerryBushes = true;
        this.generateThorns = true;
        this.generateQuicksand = true;
        this.generateLiquidPoison = true;
        this.generateHotSprings = true;
        this.generateNetherHives = true;
        this.generateEndFeatures = true;
        this.seaLevel = 63;
        this.useCaves = true;
        this.useDungeons = true;
        this.dungeonChance = 8;
        this.useStrongholds = true;
        this.useVillages = true;
        this.useMineShafts = true;
        this.useTemples = true;
        this.useMonuments = true;
        this.useMansions = true;
        this.useRavines = true;
        this.useWaterLakes = true;
        this.waterLakeChance = 4;
        this.useLavaLakes = true;
        this.lavaLakeChance = 80;
        this.useLavaOceans = false;
        this.mainNoiseScaleX = 80.0f;
        this.mainNoiseScaleY = 160.0f;
        this.mainNoiseScaleZ = 80.0f;
        this.coordinateScale = 684.412f;
        this.heightScale = 684.412f;
        this.upperLimitScale = 512.0f;
        this.lowerLimitScale = 512.0f;
        final IConfigObj worldConfig = new BOPConfig.ConfigFileObj(new File(BiomesOPlenty.configDirectory, "world.json"));
        this.fromConfigObj(worldConfig);
    }
    
    @Override
    public boolean isEnabled(final GeneratorType type) {
        switch (type) {
            case GEMS: {
                return this.generateBopGems;
            }
            case POISON_IVY: {
                return this.generatePoisonIvy;
            }
            case BERRY_BUSHES: {
                return this.generateBerryBushes;
            }
            case THORNS: {
                return this.generateThorns;
            }
            case QUICKSAND: {
                return this.generateQuicksand;
            }
            case LIQUID_POISON: {
                return this.generateLiquidPoison;
            }
            case HOT_SPRINGS: {
                return this.generateHotSprings;
            }
            case NETHER_HIVES: {
                return this.generateNetherHives;
            }
            case END_FEATURES: {
                return this.generateEndFeatures;
            }
            default: {
                return true;
            }
        }
    }
    
    static {
        BOPWorldSettings.serializer = new GsonBuilder().create();
    }
    
    public enum LandMassScheme
    {
        VANILLA, 
        CONTINENTS, 
        ARCHIPELAGO;
    }
    
    public enum TemperatureVariationScheme
    {
        LATITUDE, 
        SMALL_ZONES, 
        MEDIUM_ZONES, 
        LARGE_ZONES, 
        RANDOM;
    }
    
    public enum RainfallVariationScheme
    {
        SMALL_ZONES, 
        MEDIUM_ZONES, 
        LARGE_ZONES, 
        RANDOM;
    }
    
    public enum BiomeSize
    {
        TINY(2), 
        SMALL(3), 
        MEDIUM(4), 
        LARGE(5), 
        HUGE(6);
        
        private final int value;
        
        private BiomeSize(final int value) {
            this.value = value;
        }
        
        public int getValue() {
            return this.value;
        }
    }
}
